package com.rkktechnology.placements.Services.ServiceImp;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public class CommonImp {
	public static String getEmail() {

        Authentication authentication = SecurityContextHolder
                .getContext()
                .getAuthentication();

        String email = authentication.getName();
        
        return email;
	}

}
