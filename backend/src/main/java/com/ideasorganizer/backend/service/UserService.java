package com.ideasorganizer.backend.service;

import java.util.List;


import com.ideasorganizer.backend.dto.UserDto;

public interface UserService {

    List<UserDto> list();

    UserDto get(Long id);

    UserDto saveOrUpdate(UserDto userDto);

    List<UserDto> saveOrUpdate(List<UserDto> userDto);

    void delete(UserDto userDto);

    void delete(List<UserDto> userDtos);

    void updatePassword(Long id, String password);
}
