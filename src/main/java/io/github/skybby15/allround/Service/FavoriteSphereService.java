package io.github.skybby15.allround.Service;

import io.github.skybby15.allround.DTO.FavoriteSphere.Create.CreateFavoriteSphereRequest;
import io.github.skybby15.allround.DTO.FavoriteSphere.Create.CreateFavoriteSphereResponse;
import io.github.skybby15.allround.DTO.FavoriteSphere.Remove.RemoveFavoriteSphereRequest;
import io.github.skybby15.allround.DTO.FavoriteSphere.Remove.RemoveFavoriteSphereResponse;
import io.github.skybby15.allround.Exception.ApiException;
import io.github.skybby15.allround.Exception.Common.ItemNotFoundException;
import io.github.skybby15.allround.Exception.CreateFavoriteSphere.CreateFavoriteSphereInvalidEntryException;
import io.github.skybby15.allround.Model.FavoriteSphere;
import io.github.skybby15.allround.Model.Ids.FavoriteSphereId;
import io.github.skybby15.allround.Model.Sphere;
import io.github.skybby15.allround.Model.User;
import io.github.skybby15.allround.Repository.FavoriteSphereRepository;
import io.github.skybby15.allround.Repository.SphereRepository;
import io.github.skybby15.allround.Repository.UserRepository;
import io.github.skybby15.allround.Util.AuthenticationUtils;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.PersistenceException;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class FavoriteSphereService {

  @Inject FavoriteSphereRepository favoriteRepository;

  @Inject UserRepository userRepository;

  @Inject SphereRepository sphereRepository;

  @Inject AuthenticationUtils authUtils;

  @Transactional
  public CreateFavoriteSphereResponse addFavorite(CreateFavoriteSphereRequest request, Long userId)
      throws ApiException {
    User user = authUtils.findAuthenticatedUser(userId);

    Sphere sphere =
        sphereRepository
            .findByIdOptional(request.sphereId())
            .orElseThrow(() -> new ItemNotFoundException("Sphere"));

    try {
      FavoriteSphere favorite = new FavoriteSphere(sphere, user);
      favoriteRepository.persist(favorite);
    } catch (PersistenceException e) {
      throw new CreateFavoriteSphereInvalidEntryException(e.getMessage());
    }

    return new CreateFavoriteSphereResponse();
  }

  @Transactional
  public RemoveFavoriteSphereResponse removeFavorite(
      RemoveFavoriteSphereRequest request, Long userId) throws ApiException {
    User user = authUtils.findAuthenticatedUser(userId);

    Sphere sphere =
        sphereRepository
            .findByIdOptional(request.sphereId())
            .orElseThrow(() -> new ItemNotFoundException("Sphere"));

    FavoriteSphere favorite =
        favoriteRepository
            .findByIdOptional(new FavoriteSphereId(sphere.getId(), user.getId()))
            .orElseThrow(
                () ->
                    new ItemNotFoundException(
                        "FavoriteSphereEntry",
                        "The favorite entry for the given sphere and user does not exist."));

    favoriteRepository.delete(favorite);

    return new RemoveFavoriteSphereResponse();
  }
}
