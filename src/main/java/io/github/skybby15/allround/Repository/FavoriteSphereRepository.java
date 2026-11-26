package io.github.skybby15.allround.Repository;

import io.github.skybby15.allround.Model.FavoriteSphere;
import io.github.skybby15.allround.Model.Ids.FavoriteSphereId;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@ApplicationScoped
public class FavoriteSphereRepository
    implements PanacheRepositoryBase<FavoriteSphere, FavoriteSphereId> {

  public Set<Long> findFavoriteSphereIdsByUserIdAndSphereIds(Long userId, List<Long> sphereIds) {

    if (sphereIds.isEmpty()) {
      return Set.of();
    }

    return new HashSet<>(
        getEntityManager()
            .createQuery(
                "select favorite.sphere.id from FavoriteSphere favorite "
                    + "where favorite.user.id = :userId "
                    + "and favorite.sphere.id in :sphereIds",
                Long.class)
            .setParameter("userId", userId)
            .setParameter("sphereIds", sphereIds)
            .getResultList());
  }
}
