package io.github.skybby15.allround.Exception.Common;

import io.github.skybby15.allround.Exception.ApiException;
import jakarta.ws.rs.core.Response.Status;

public class ItemNotFoundException extends ApiException {
  private static String partialCode = "_NOT_FOUND";

  public ItemNotFoundException(String item) {
    super(
        Status.NOT_FOUND,
        item.toUpperCase().concat(partialCode),
        "Item: " + item + " was not found.");
  }

  public ItemNotFoundException(String item, String message) {
    super(Status.NOT_FOUND, item.toUpperCase().concat(partialCode), message);
  }

  public ItemNotFoundException(String item, String message, Status status) {
    super(status, item.toUpperCase().concat(partialCode), message);
  }
}
