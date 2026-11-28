package io.github.skybby15.allround.DTO.Filters;

import lombok.Builder;

@Builder
public record SphereFilter(
    Long ownerId,
    boolean favorites
) {}
