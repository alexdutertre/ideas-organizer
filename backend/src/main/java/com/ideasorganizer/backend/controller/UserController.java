package com.ideasorganizer.backend.controller;

import com.ideasorganizer.backend.dto.UserDto;
import com.ideasorganizer.backend.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@Tag(name = "Users", description = "Manage users and their account information")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @Operation(summary = "Get all users",
            description = "Retrieves all users registered in the application.")
    @ApiResponse(responseCode = "200", description = "Users retrieved successfully", content = @Content)
    @GetMapping
    public List<UserDto> list() {
        return userService.list();
    }

    @Operation(summary = "Get a user by its ID",
            description = "Retrieves a specific user using their unique identifier.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User retrieved successfully", content = @Content),
            @ApiResponse(responseCode = "404", description = "User not found", content = @Content)
    })
    @GetMapping("/{id}")
    public UserDto get(
            @Parameter(description = "ID of the user", required = true)
            @PathVariable Long id) {
        return userService.get(id);
    }

    @Operation(summary = "Add a new user or update an existing one",
            description = "Creates or updates a user's account information.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User saved successfully", content = @Content),
            @ApiResponse(responseCode = "404", description = "User not found when updating", content = @Content)
    })
    @PutMapping("/save-or-update")
    public UserDto saveOrUpdate(@RequestBody UserDto userDto) {
        return userService.saveOrUpdate(userDto);
    }

    @Operation(summary = "Update several users",
            description = "Updates several existing users in a single request.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Users updated successfully", content = @Content),
            @ApiResponse(responseCode = "400", description = "The provided list is empty", content = @Content),
            @ApiResponse(responseCode = "404", description = "No matching users were found", content = @Content),
            @ApiResponse(responseCode = "412", description = "The number of found users does not match the number provided", content = @Content)
    })
    @PutMapping("/save-or-update-list")
    public List<UserDto> saveOrUpdate(@RequestBody List<UserDto> userDtos) {
        return userService.saveOrUpdate(userDtos);
    }

    @Operation(summary = "Delete a user",
            description = "Deletes the user represented by the provided DTO.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User deleted successfully", content = @Content),
            @ApiResponse(responseCode = "404", description = "User not found", content = @Content)
    })
    @DeleteMapping("/delete")
    public void delete(@RequestBody UserDto userDto) {
        userService.delete(userDto);
    }

    @Operation(summary = "Delete several users",
            description = "Deletes all users represented by the provided list.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Users deleted successfully", content = @Content),
            @ApiResponse(responseCode = "400", description = "The provided list is empty", content = @Content)
    })
    @DeleteMapping("/delete-list")
    public void delete(@RequestBody List<UserDto> userDtos) {
        userService.delete(userDtos);
    }

    @Operation(summary = "Update a user's password",
            description = "Replaces the password of the user identified by the path parameter.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Password updated successfully", content = @Content),
            @ApiResponse(responseCode = "404", description = "User not found", content = @Content)
    })
    @PutMapping("/{id}/update-password/{password}")
    public void updatePassword(
            @Parameter(description = "ID of the user", required = true)
            @PathVariable Long id,
            @Parameter(description = "New password", required = true)
            @PathVariable String password) {
        userService.updatePassword(id, password);
    }
}
