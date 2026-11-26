package io.github.skybby15.allround.Exception.Common;

import io.github.skybby15.allround.Exception.ApiException;
import jakarta.ws.rs.core.Response.Status;

public class AuthenticatedUserNotFoundException extends ApiException {
  private static String code = "USER_NOT_FOUND";

  public AuthenticatedUserNotFoundException() {
    super(Status.NOT_FOUND, code, "The authenticated user was not found");
  }

  public AuthenticatedUserNotFoundException(String message) {
    super(Status.NOT_FOUND, code, message);
  }
}
