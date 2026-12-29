package com.capsuleai.wardrobeintelligence.adapter.in.web;

import com.capsuleai.wardrobeintelligence.application.GapNotFoundException;
import com.capsuleai.wardrobeintelligence.application.InsightFieldViolation;
import com.capsuleai.wardrobeintelligence.application.InsightValidationException;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.dao.TransientDataAccessResourceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.transaction.CannotCreateTransactionException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

/** RFC 9457 problem responses for Wardrobe Intelligence, scoped strictly to this web package. */
@RestControllerAdvice(basePackageClasses = WardrobeInsightsApiExceptionHandler.class)
public class WardrobeInsightsApiExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(WardrobeInsightsApiExceptionHandler.class);

    @ExceptionHandler(InsightValidationException.class)
    public ResponseEntity<ProblemDetail> handleValidation(InsightValidationException exception) {
        ProblemDetail problem = problem(HttpStatus.BAD_REQUEST, "VALIDATION_FAILED",
                "Some request fields are missing or invalid. Correct them and submit again.");
        problem.setProperty("fieldErrors", fieldErrors(exception.violations()));
        return respond(problem);
    }

    @ExceptionHandler(GapNotFoundException.class)
    public ResponseEntity<ProblemDetail> handleNotFound(GapNotFoundException exception) {
        return respond(problem(HttpStatus.NOT_FOUND, exception.code(), exception.getMessage()));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ProblemDetail> handleUnreadableBody(HttpMessageNotReadableException exception) {
        return respond(problem(HttpStatus.BAD_REQUEST, "MALFORMED_REQUEST",
                "The request body is missing or is not valid JSON."));
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ProblemDetail> handleTypeMismatch(MethodArgumentTypeMismatchException exception) {
        ProblemDetail problem = problem(HttpStatus.BAD_REQUEST, "VALIDATION_FAILED",
                "A request parameter has an invalid format.");
        Map<String, String> error = new LinkedHashMap<>();
        error.put("field", exception.getName());
        error.put("code", "INVALID_FORMAT");
        problem.setProperty("fieldErrors", List.of(error));
        return respond(problem);
    }

    @ExceptionHandler({DataAccessResourceFailureException.class, TransientDataAccessResourceException.class})
    public ResponseEntity<ProblemDetail> handleDataAccess(DataAccessException exception) {
        log.error("Wardrobe Intelligence persistence operation failed", exception);
        return temporarilyUnavailable();
    }

    @ExceptionHandler(CannotCreateTransactionException.class)
    public ResponseEntity<ProblemDetail> handleTransactionNotStarted(CannotCreateTransactionException exception) {
        if (!(exception.getCause() instanceof SQLException)) {
            throw exception;
        }
        log.error("Wardrobe Intelligence transaction could not be started", exception);
        return temporarilyUnavailable();
    }

    private static List<Map<String, String>> fieldErrors(List<InsightFieldViolation> violations) {
        return violations.stream()
                .map(v -> {
                    Map<String, String> entry = new LinkedHashMap<>();
                    entry.put("field", v.field());
                    entry.put("code", v.code());
                    return entry;
                })
                .toList();
    }

    private static ResponseEntity<ProblemDetail> temporarilyUnavailable() {
        return respond(problem(HttpStatus.SERVICE_UNAVAILABLE, "TEMPORARILY_UNAVAILABLE",
                "Wardrobe insights could not be reached right now. Please try again shortly."));
    }

    private static ProblemDetail problem(HttpStatus status, String code, String detail) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, detail);
        problem.setProperty("code", code);
        return problem;
    }

    private static ResponseEntity<ProblemDetail> respond(ProblemDetail problem) {
        return ResponseEntity.status(problem.getStatus())
                .contentType(MediaType.APPLICATION_PROBLEM_JSON)
                .body(problem);
    }
}
