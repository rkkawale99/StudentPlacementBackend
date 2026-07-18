
package com.rkktechnology.placements.ResObj;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AuthResponse {
    private String token;
    private String role;
    private Long userId;
    private String message;
}
