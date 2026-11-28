package io.github.skybby15.allround.Repository;

import io.github.skybby15.allround.DTO.Filters.SphereFilter;
import io.github.skybby15.allround.Model.Sphere;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ApplicationScoped
public class SphereRepository implements PanacheRepository<Sphere> {

  public List<Sphere> findByFilter(SphereFilter filter, Long userId) {
    List<String> conditions = new ArrayList<>();
    Map<String, Object> params = new HashMap<>();

    if (filter.ownerId() != null) {
        conditions.add("s.owner.id = :ownerId");
        params.put("ownerId", filter.ownerId());
    }

    if (Boolean.TRUE.equals(filter.favorites())) {
        conditions.add("EXISTS (SELECT 1 FROM FavoriteSphere f WHERE f.sphere = s AND f.user.id = :favUserId)");
        params.put("favUserId", userId);
    }

    String query = "SELECT s FROM Sphere s" +
        (conditions.isEmpty() ? "" : " WHERE " + String.join(" AND ", conditions));

    return find(query, params).list();
  }
}
