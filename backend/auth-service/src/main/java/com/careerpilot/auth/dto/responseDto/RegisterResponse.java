package com.careerpilot.auth.dto.responseDto;

import java.util.UUID;

public record RegisterResponse(

        UUID id,

        String email,

        String message

) {
}
