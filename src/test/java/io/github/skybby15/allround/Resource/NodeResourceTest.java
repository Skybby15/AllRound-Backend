package io.github.skybby15.allround.Resource;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.notNullValue;

import io.github.skybby15.allround.DTO.Node.Add.AddNodeRequest;
import io.github.skybby15.allround.DTO.Node.Add.NodeAddDTO;
import io.github.skybby15.allround.Model.Node;
import io.github.skybby15.allround.Model.NodeType;
import io.github.skybby15.allround.Model.Sphere;
import io.github.skybby15.allround.Model.User;
import io.github.skybby15.allround.Repository.NodeRepository;
import io.github.skybby15.allround.Repository.SphereRepository;
import io.github.skybby15.allround.Repository.UserRepository;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import io.smallrye.jwt.build.Jwt;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.time.Duration;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@QuarkusTest
public class NodeResourceTest {

  @Inject UserRepository userRepository;
  @Inject NodeRepository nodeRepository;
  @Inject SphereRepository sphereRepository;

  private User testUser;
  private Sphere testSphere;
  private Node testNode;

  @BeforeEach
  @Transactional
  void setupDatabaseState() {
    // 1. Create and save the User (No need for real passwords, just the entity)
    testUser =
        User.builder()
            .username("user1")
            .email("user1@email.com")
            .passwordHash("dummy-hash")
            .build();
    userRepository.persist(testUser);

    // 2. Create and save the parent container (Sphere)
    testSphere =
        Sphere.builder()
            .name("testSphere")
            .owner(testUser) // Link the container to the user
            .build();
    sphereRepository.persist(testSphere);

    // 3. Create and save the Node
    testNode =
        Node.builder()
            .name("testNode")
            .type(NodeType.FILE)
            .parent(null)
            .sphere(testSphere)
            .storagePath("test/path")
            .build();
    nodeRepository.persist(testNode);
  }

  @Nested
  class GetNodeData {}

  @Nested
  class CreateNode {

    @Test
    void success() { // TODO
      // 1. Generate a real token using the dynamically generated ID of the testUser
      String testToken =
          Jwt.issuer("allround-auth")
              .subject(testUser.getId().toString()) // ⬅️ This is what jwt.getSubject() will read
              .upn(testUser.getEmail())
              .claim("username", testUser.getUsername())
              .claim("type", "access")
              .expiresIn(Duration.ofMinutes(15))
              .sign();

      List<NodeAddDTO> list =
          List.of(
              new NodeAddDTO(
                  "newNode",
                  NodeType.FILE,
                  Optional.of("1"),
                  Optional.of(1L),
                  Optional.of("pdf"),
                  Optional.empty()));

      AddNodeRequest request = new AddNodeRequest(testSphere.getId(), null, list);

      given()
          .header("Authorization", "Bearer " + testToken)
          .contentType(ContentType.JSON)
          .body(request)
          .when()
          .post("/nodes")
          .then()
          .statusCode(201)
          .body(notNullValue());
    }
  }

  @Nested
  class GetNodeDownloadUrl {}

  @Nested
  class DeleteNode {}
}
