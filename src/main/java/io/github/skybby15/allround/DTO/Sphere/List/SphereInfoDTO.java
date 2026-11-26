package io.github.skybby15.allround.DTO.Sphere.List;

import lombok.Builder;

@Builder
public record SphereInfoDTO(Long id, Long ownerId, String name, boolean isUserFavorite) {}
