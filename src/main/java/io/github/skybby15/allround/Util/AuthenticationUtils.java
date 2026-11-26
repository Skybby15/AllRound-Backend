package io.github.skybby15.allround.Util;

import io.github.skybby15.allround.Exception.Common.AuthenticatedUserNotFoundException;
import io.github.skybby15.allround.Model.User;
import io.github.skybby15.allround.Repository.UserRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class AuthenticationUtils {
  @Inject UserRepository userRepository;

  public User findAuthenticatedUser(Long userId) throws AuthenticatedUserNotFoundException {
    return userRepository
        .findByIdOptional(userId)
        .orElseThrow(() -> new AuthenticatedUserNotFoundException());
  }
}
