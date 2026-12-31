package web.exception;

import org.springframework.http.HttpStatus;

import lombok.Getter;

/** Base exception for this API: a message plus the HTTP status to return. */
@Getter
public class ApiException extends RuntimeException {
  private final HttpStatus status;

  public ApiException(HttpStatus status, String message) {
    super(message);
    this.status = status;
  }
}
