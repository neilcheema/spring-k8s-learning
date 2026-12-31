package web.exception;

import java.sql.SQLException;
import java.util.stream.Collectors;

import org.springframework.core.NestedExceptionUtils;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import lombok.extern.slf4j.Slf4j;

/** Catches exceptions from every controller and turns them into JSON errors. */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

  @ExceptionHandler(ApiException.class)
  public ProblemDetail handleApi(ApiException ex) {
    return ProblemDetail.forStatusAndDetail(ex.getStatus(), ex.getMessage());
  }

  @ExceptionHandler(DataIntegrityViolationException.class)
  public ProblemDetail handleDataIntegrity(DataIntegrityViolationException ex) {
    String detail = "The request conflicts with the database rules";
    if (NestedExceptionUtils.getMostSpecificCause(ex) instanceof SQLException sql) {
      if ("23505".equals(sql.getSQLState())) {
        detail = "A record with the same unique value already exists";
      } else if ("23503".equals(sql.getSQLState())) {
        detail = "A related record is missing, or this record is still in use";
      }
    }
    return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, detail);
  }

  @ExceptionHandler(Exception.class)
  public ProblemDetail handleUnexpected(Exception ex) {
    log.error("Unexpected error", ex);
    return ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR, "Unexpected error");
  }

  @Override
  protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
      HttpHeaders headers, HttpStatusCode status, WebRequest request) {
    String detail = ex.getBindingResult().getFieldErrors().stream()
        .map(error -> error.getField() + " " + error.getDefaultMessage())
        .sorted()
        .collect(Collectors.joining(", "));
    ex.getBody().setDetail(detail);
    return handleExceptionInternal(ex, ex.getBody(), headers, status, request);
  }
}
