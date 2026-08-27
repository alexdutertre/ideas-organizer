package com.ideasorganizer.backend.service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

import org.apache.commons.collections4.CollectionUtils;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.ideasorganizer.backend.dto.UserDto;
import com.ideasorganizer.backend.mapper.UserMapper;
import com.ideasorganizer.backend.model.User;
import com.ideasorganizer.backend.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final UserMapper userMapper;

    private final PasswordEncoder passwordEncoder;

    @Override
    public List<UserDto> list() {
        return userMapper.toDtos(userRepository.findAll());
    }

    @Override
    public UserDto get(final Long id) {
        return userMapper.toDto(userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "No user was found with the ID " + id)));
    }

    @Override
    public UserDto saveOrUpdate(final UserDto userDto) {
        Long id = userDto.getId();
        User user = null;
        if (id != null) {
            user = userRepository.findById(id)
                    .orElse(null);
            if (user == null) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No user was found with the ID = " + id);
            }
        }
        modifyUserInformations(userDto, user, LocalDateTime.now());
        return userMapper.toDto(userRepository.save(user));
    }

    @Override
    public List<UserDto> saveOrUpdate(List<UserDto> userDtos) {
        if (CollectionUtils.isEmpty(userDtos)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No users was passed");
        }
        List<User> users = userRepository.findAllById(userDtos.stream()
                .map(UserDto::getId)
                .toList());
        if (CollectionUtils.isEmpty(users)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No users were found");
        }
        int nbUsers = userDtos.size();
        if (nbUsers != users.size()) {
            throw new ResponseStatusException(HttpStatus.PRECONDITION_FAILED,
                    "The number of users found doesn't match what was passed");
        }
        userDtos.sort(Comparator.comparing(UserDto::getId));
        users.sort(Comparator.comparing(User::getId));
        LocalDateTime now = LocalDateTime.now();
        for (int i = 0; i < nbUsers; i++) {
            modifyUserInformations(userDtos.get(i), users.get(i), now);
        }
        return userMapper.toDtos(userRepository.saveAll(users));
    }

    private void modifyUserInformations(final UserDto userDto, User user, LocalDateTime now) {
        user.setUsername(userDto.getUsername());
        user.setEmail(userDto.getEmail());
        if (user.getCreatedAt() == null) {
            user.setCreatedAt(now);
        }
        user.setUpdatedAt(now);
    }

    @Override
    public void delete(UserDto userDto) {
        Long id = userDto.getId();
        if (!userRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No user was found with the ID = " + id);
        }
        userRepository.delete(userMapper.toEntity(userDto));
    }

    @Override
    public void delete(List<UserDto> userDtos) {
        if (CollectionUtils.isEmpty(userDtos)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No users were passed");
        }
        userRepository.deleteAll(userMapper.toEntities(userDtos));
    }

    @Override
    @Transactional
    public void updatePassword(Long id, String password) {
        if (userRepository.updatePassword(id, passwordEncoder.encode(password)) == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No user was found with the ID = " + id);
        }
    }
}
