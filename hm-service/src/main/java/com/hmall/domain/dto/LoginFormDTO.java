package com.hmall.domain.dto;

import com.hmall.domain.validation.LoginGroup;
import com.hmall.domain.validation.RegisterGroup;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;

@Data
@Schema(description = "登录表单实体")
public class LoginFormDTO {
    @Schema(description = "用户名", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "用户名不能为空",groups = {LoginGroup.class, RegisterGroup.class})
    private String username;
    @NotBlank(message = "密码不能为空",groups = {LoginGroup.class, RegisterGroup.class})
    @Size(min = 6, max = 12,groups = { RegisterGroup.class})
    @Schema(description = "密码", requiredMode = Schema.RequiredMode.REQUIRED)
    private String password;
    @Schema(description = "是否记住我")
    private Boolean rememberMe = false;
}
