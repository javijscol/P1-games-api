package games.dto;

import games.model.MembershipType;

public record MemberResponse(String id, String name, String email, MembershipType type) {
}
