package com.joyfe.games.dto;

import com.joyfe.games.model.MembershipType;

public record MemberResponse(String id, String name, String email, MembershipType type) {
}
