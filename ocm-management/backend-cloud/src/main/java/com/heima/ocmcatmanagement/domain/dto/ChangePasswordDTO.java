package com.heima.ocmcatmanagement.domain.dto;

import lombok.Data;

@Data
public class ChangePasswordDTO {
    private String oldPassword;
    private String newPassword;
    private String newPasswordAgain;
}
