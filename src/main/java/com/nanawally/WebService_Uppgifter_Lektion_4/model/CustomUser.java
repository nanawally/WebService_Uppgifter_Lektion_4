package com.nanawally.WebService_Uppgifter_Lektion_4.model;

public record CustomUser(
        int Id,
        String username,
        String password,
        boolean isEnabled
) {
}
