package com.ideasorganizer.backend.controller;

import com.ideasorganizer.backend.dto.UserDto;
import com.ideasorganizer.backend.service.UserService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @GetMapping
    public List<UserDto> list() {
        return userService.list();
    }

    @GetMapping("/{id}")
    public UserDto get(@PathVariable Long id) {
        return userService.get(id);
    }

    @PutMapping("/save-or-update")
    public UserDto saveOrUpdate(@RequestBody UserDto userDto) {
        return userService.saveOrUpdate(userDto);
    }

    @PutMapping("/save-or-update-list")
    public List<UserDto> saveOrUpdate(@RequestBody List<UserDto> userDtos) {
        return userService.saveOrUpdate(userDtos);
    }

    @DeleteMapping("delete")
    public void delete(@RequestBody UserDto userDto) {
        userService.delete(userDto);
    }

    @DeleteMapping("/delete-list")
    public void delete(@RequestBody List<UserDto> userDtos) {
        userService.delete(userDtos);
    }

    @PutMapping("{id}/update-password/{password}")
    public void updatePassword(@PathVariable Long id, @PathVariable String password) {
        userService.updatePassword(id, password);
    }
}
