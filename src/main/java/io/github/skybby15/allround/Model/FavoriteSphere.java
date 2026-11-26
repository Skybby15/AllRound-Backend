package io.github.skybby15.allround.Model;

import io.github.skybby15.allround.Model.Ids.FavoriteSphereId;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "FavoriteSpheres")
@Getter
@Setter
public class FavoriteSphere {

  @EmbeddedId private FavoriteSphereId id = new FavoriteSphereId();

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @MapsId("sphereId")
  @JoinColumn(name = "sphere_id", nullable = false)
  @OnDelete(action = OnDeleteAction.CASCADE)
  private Sphere sphere;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @MapsId("userId")
  @JoinColumn(name = "user_id", nullable = false)
  @OnDelete(action = OnDeleteAction.CASCADE)
  private User user;

  public FavoriteSphere() {}

  public FavoriteSphere(Sphere sphere, User user) {
    this.sphere = sphere;
    this.user = user;
    this.id = new FavoriteSphereId(sphere.getId(), user.getId());
  }
}
