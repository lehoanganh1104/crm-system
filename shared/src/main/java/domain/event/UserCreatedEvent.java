package domain.event;

import lombok.Builder;

@Builder
public record UserCreatedEvent(
        Long userId,
        String username,
        String email,
        String fullName
) {}