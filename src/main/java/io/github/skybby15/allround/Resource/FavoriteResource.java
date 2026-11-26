package io.github.skybby15.allround.Resource;

import io.github.skybby15.allround.DTO.FavoriteSphere.Create.CreateFavoriteSphereRequest;
import io.github.skybby15.allround.DTO.FavoriteSphere.Remove.RemoveFavoriteSphereRequest;
import io.github.skybby15.allround.Service.FavoriteSphereService;
import io.quarkus.security.Authenticated;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.jwt.JsonWebToken;

@Path("/favorites")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class FavoriteResource {
  @Inject FavoriteSphereService favoriteSphereService;
  @Inject JsonWebToken jwt;

  @POST
  @Authenticated
  public Response addFavorite(CreateFavoriteSphereRequest request) {
    Long userId = Long.valueOf(jwt.getSubject());

    favoriteSphereService.addFavorite(request, userId);

    return Response.ok().build();
  }

  @DELETE
  @Authenticated
  public Response removeFavorite(RemoveFavoriteSphereRequest request) {
    Long userId = Long.valueOf(jwt.getSubject());

    favoriteSphereService.removeFavorite(request, userId);

    return Response.ok().build();
  }

  // TODO
  // public Response getUserFavorites()
  // {
  //     return Response.ok().build();
  // }

}
