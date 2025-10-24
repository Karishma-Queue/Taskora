package com.karishma.taskora.model.dto;

import com.karishma.taskora.model.enums.RoleType;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data

public class SignupDTO {
    private String name;
    private String email;
    private String password;
    private RoleType role;
    private String department;
    private String jobTitle;
    private MultipartFile profilePicture;
}
