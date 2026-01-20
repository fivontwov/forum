package com.fivontwov.dto;

import com.dpp.ddp_study_management.proto.UserResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Long id;
    private String username;
    private String name;
    private String email;
    private String role;
    private String createdAt;

    public static UserDTO fromGrpcResponse(UserResponse response) {
        UserDTO dto = new UserDTO();
        dto.setId(response.getId());
        dto.setUsername(response.getUsername());
        dto.setName(response.getName());
        dto.setEmail(response.getEmail());
        dto.setRole(response.getRole());
        dto.setCreatedAt(response.getCreatedAt());
        return dto;
    }
}
