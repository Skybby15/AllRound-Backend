package io.github.skybby15.allround.Service;

import io.github.skybby15.allround.DTO.Filters.SphereFilter;
import io.github.skybby15.allround.DTO.Sphere.Create.CreateSphereRequest;
import io.github.skybby15.allround.DTO.Sphere.Create.CreateSphereResponse;
import io.github.skybby15.allround.DTO.Sphere.Get.GetSphereDataResponse;
import io.github.skybby15.allround.DTO.Sphere.List.ListSphereResponse;
import io.github.skybby15.allround.DTO.Sphere.List.SphereInfoDTO;
import io.github.skybby15.allround.Exception.ApiException;
import io.github.skybby15.allround.Exception.Common.ItemNotFoundException;
import io.github.skybby15.allround.Exception.CreateSphere.CreateSphereInvalidSphereException;
import io.github.skybby15.allround.Model.Sphere;
import io.github.skybby15.allround.Model.User;
import io.github.skybby15.allround.Model.Ids.FavoriteSphereId;
import io.github.skybby15.allround.Repository.FavoriteSphereRepository;
import io.github.skybby15.allround.Repository.SphereRepository;
import io.github.skybby15.allround.Repository.UserRepository;
import io.github.skybby15.allround.Util.AuthenticationUtils;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.PersistenceException;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Set;

@ApplicationScoped
public class SphereService {
  @Inject SphereRepository sphereRepository;
  @Inject FavoriteSphereRepository favoriteSphereRepository;
  @Inject UserRepository userRepository;

  @Inject AuthenticationUtils authUtils;

  @Transactional
  public CreateSphereResponse createSphere(CreateSphereRequest request, Long userId)
      throws ApiException {
    User user = authUtils.findAuthenticatedUser(userId);

    Sphere newSphere = Sphere.builder().owner(user).name(request.name()).build();

    try {
      sphereRepository.persist(newSphere);
    } catch (PersistenceException e) {
      throw new CreateSphereInvalidSphereException(e.getMessage());
    }

    return CreateSphereResponse.builder().sphereId(newSphere.getId()).build();
  }

  public GetSphereDataResponse getSphereData(Long sphereId, Long userId) throws ApiException {

    authUtils.findAuthenticatedUser(userId);

    Sphere sphere = sphereRepository.findByIdOptional(sphereId).orElseThrow(() -> new ItemNotFoundException("Sphere"));

    boolean isFavorite =
        favoriteSphereRepository
            .findByIdOptional(new FavoriteSphereId(sphereId, userId))
            .isPresent();
    
    SphereInfoDTO sphereInfoDTO =
        SphereInfoDTO.builder()
            .id(sphere.getId())
            .ownerId(sphere.getOwner().getId())
            .name(sphere.getName())
            .isUserFavorite(isFavorite)
            .build();

    return new GetSphereDataResponse(sphereInfoDTO);
  }

  public ListSphereResponse getSpheresFiltered(SphereFilter filter, Long userId) throws ApiException {
    authUtils.findAuthenticatedUser(userId);

    List<Sphere> spheres = sphereRepository.findByFilter(filter, userId);

    List<Long> sphereIds = spheres.stream().map(s -> s.getId()).toList();

    Set<Long> favoriteSphereIds =
        favoriteSphereRepository.findFavoriteSphereIdsByUserIdAndSphereIds(userId, sphereIds);

    List<SphereInfoDTO> sphereDtos =
        spheres.stream()
            .map(
                sphere ->
                    SphereInfoDTO.builder()
                        .id(sphere.getId())
                        .ownerId(sphere.getOwner().getId())
                        .name(sphere.getName())
                        .isUserFavorite(favoriteSphereIds.contains(sphere.getId()))
                        .build())
            .toList();

    return ListSphereResponse.builder().spheres(sphereDtos).build();
  }
}
