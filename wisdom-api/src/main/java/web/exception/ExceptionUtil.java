package web.exception;

import java.util.UUID;

import org.springframework.http.HttpStatus;

/** One place to create the exceptions the controllers throw. */
public final class ExceptionUtil {
  private ExceptionUtil() {
  }

  public static ApiException notFound(String resource, UUID id) {
    return new ApiException(HttpStatus.NOT_FOUND, resource + " not found: " + id);
  }

  public static ApiException badRequest(String message) {
    return new ApiException(HttpStatus.BAD_REQUEST, message);
  }
}
