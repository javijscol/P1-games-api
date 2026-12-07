package com.joyfe.games.service;

import com.joyfe.games.model.MembershipType;

// Cómo se calcula la multa por devolver tarde. Hay dos políticas.
public interface FinePolicy {

    int fineCents(MembershipType type, long daysLate);
}
