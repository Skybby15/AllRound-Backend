CREATE TABLE FavoriteSpheres (
    sphere_id BIGINT NOT NULL REFERENCES Spheres(id) ON DELETE CASCADE,
    user_id BIGINT NOT NULL REFERENCES Users(id) ON DELETE CASCADE,
    PRIMARY KEY (sphere_id, user_id)
);