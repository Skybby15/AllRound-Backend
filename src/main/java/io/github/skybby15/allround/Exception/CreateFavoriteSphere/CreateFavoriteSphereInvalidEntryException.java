package io.github.skybby15.allround.Exception.CreateFavoriteSphere;

import io.github.skybby15.allround.Exception.ApiException;
import jakarta.ws.rs.core.Response.Status;

public class CreateFavoriteSphereInvalidEntryException extends ApiException {
  private static String code = "INVALID_ENTRY";

  public CreateFavoriteSphereInvalidEntryException(String message) {
    super(Status.NOT_FOUND, code, message);
  }
}
