package io.github.skybby15.allround.Model.Ids;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Setter
@Getter
public class FavoriteSphereId implements Serializable {

  @Column(name = "sphere_id", nullable = false)
  private Long sphereId;

  @Column(name = "user_id", nullable = false)
  private Long userId;

  public FavoriteSphereId() {}

  public FavoriteSphereId(Long sphereId, Long userId) {
    this.sphereId = sphereId;
    this.userId = userId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof FavoriteSphereId that)) return false;
    return Objects.equals(sphereId, that.sphereId) && Objects.equals(userId, that.userId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(sphereId, userId);
  }
}
