package com.capsuleai.personalcontext.adapter.in.web;

import com.capsuleai.personalcontext.application.AppPreferencesRevisionConflictException;
import com.capsuleai.personalcontext.application.AppPreferencesValidationException;
import com.capsuleai.personalcontext.application.LocationRevisionConflictException;
import com.capsuleai.personalcontext.application.LocationValidationException;
import com.capsuleai.personalcontext.application.OptionalContextRevisionConflictException;
import com.capsuleai.personalcontext.application.OptionalContextValidationException;
import com.capsuleai.personalcontext.application.PreferenceFieldViolation;
import com.capsuleai.personalcontext.application.PreferencesRevisionConflictException;
import com.capsuleai.personalcontext.application.PreferencesValidationException;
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

/**
 * RFC 9457 problem responses for Personal Context, with the same body shape and shared codes as Identity
 * and Wardrobe (S3-INT-01, OPEN-S3-01). Scoped to this package; no body echoes submitted values.
 */
@RestControllerAdvice(basePackageClasses = PersonalContextApiExceptionHandler.class)
public class PersonalContextApiExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(PersonalContextApiExceptionHandler.class);

    @ExceptionHandler(PreferencesValidationException.class)
    public ResponseEntity<ProblemDetail> handleValidation(PreferencesValidationException exception) {
        ProblemDetail problem = problem(HttpStatus.BAD_REQUEST, "VALIDATION_FAILED",
                "Some choices are not available. Correct them and submit again; nothing was saved.");
        problem.setProperty("fieldErrors", fieldErrors(exception.violations()));
        return respond(problem);
    }

    @ExceptionHandler(PreferencesRevisionConflictException.class)
    public ResponseEntity<ProblemDetail> handleConflict(PreferencesRevisionConflictException exception) {
        return respond(problem(HttpStatus.CONFLICT, "REVISION_CONFLICT",
                "Your preferences changed after you opened them, so this change was not applied. Reload them, "
                        + "review the current choices and submit again."));
    }

    /** US-PROF-002: the same body shape as preferences; no submitted value is echoed. */
    @ExceptionHandler(OptionalContextValidationException.class)
    public ResponseEntity<ProblemDetail> handleOptionalContextValidation(OptionalContextValidationException exception) {
        ProblemDetail problem = problem(HttpStatus.BAD_REQUEST, "VALIDATION_FAILED",
                "Some choices are not available. Correct them and submit again; nothing was saved.");
        problem.setProperty("fieldErrors", fieldErrors(exception.violations()));
        return respond(problem);
    }

    @ExceptionHandler(OptionalContextRevisionConflictException.class)
    public ResponseEntity<ProblemDetail> handleOptionalContextConflict(OptionalContextRevisionConflictException exception) {
        return respond(problem(HttpStatus.CONFLICT, "REVISION_CONFLICT",
                "Your optional profile information changed after you opened it, so this change was not applied. "
                        + "Reload it, review it and submit again."));
    }

    /** US-CTX-001: the same body shape; no submitted coordinate or label is echoed. */
    @ExceptionHandler(LocationValidationException.class)
    public ResponseEntity<ProblemDetail> handleLocationValidation(LocationValidationException exception) {
        ProblemDetail problem = problem(HttpStatus.BAD_REQUEST, "VALIDATION_FAILED",
                "This location cannot be used. Correct it and submit again; your saved location is unchanged.");
        problem.setProperty("fieldErrors", fieldErrors(exception.violations()));
        return respond(problem);
    }

    @ExceptionHandler(LocationRevisionConflictException.class)
    public ResponseEntity<ProblemDetail> handleLocationConflict(LocationRevisionConflictException exception) {
        return respond(problem(HttpStatus.CONFLICT, "REVISION_CONFLICT",
                "Your location changed after you opened it, so this change was not applied. Reload it, review it "
                        + "and submit again."));
    }

    @ExceptionHandler(AppPreferencesValidationException.class)
    public ResponseEntity<ProblemDetail> handleAppPreferencesValidation(AppPreferencesValidationException exception) {
        ProblemDetail problem = problem(HttpStatus.BAD_REQUEST, "VALIDATION_FAILED",
                "Some app preferences are missing or invalid. Correct them and submit again; nothing was saved.");
        problem.setProperty("fieldErrors", fieldErrors(exception.violations()));
        return respond(problem);
    }

    @ExceptionHandler(AppPreferencesRevisionConflictException.class)
    public ResponseEntity<ProblemDetail> handleAppPreferencesConflict(
            AppPreferencesRevisionConflictException exception) {
        return respond(problem(HttpStatus.CONFLICT, "REVISION_CONFLICT",
                "Your app preferences changed after you opened them, so this change was not applied. Reload them, "
                        + "review them and submit again."));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ProblemDetail> handleUnreadableBody(HttpMessageNotReadableException exception) {
        return respond(problem(HttpStatus.BAD_REQUEST, "MALFORMED_REQUEST",
                "The request body is missing or is not valid JSON."));
    }

    @ExceptionHandler({DataAccessResourceFailureException.class, TransientDataAccessResourceException.class})
    public ResponseEntity<ProblemDetail> handleDataAccess(DataAccessException exception) {
        log.error("Personal Context persistence operation failed", exception);
        return outcomeNotConfirmed();
    }

    @ExceptionHandler(CannotCreateTransactionException.class)
    public ResponseEntity<ProblemDetail> handleTransactionNotStarted(CannotCreateTransactionException exception) {
        if (!(exception.getCause() instanceof SQLException)) {
            throw exception;
        }
        log.error("Personal Context transaction could not be started", exception);
        return outcomeNotConfirmed();
    }

    private static List<Map<String, String>> fieldErrors(List<PreferenceFieldViolation> violations) {
        return violations.stream()
                .map(violation -> {
                    Map<String, String> error = new LinkedHashMap<>();
                    error.put("field", violation.field());
                    error.put("code", violation.problem().name());
                    return error;
                })
                .toList();
    }

    private static ResponseEntity<ProblemDetail> outcomeNotConfirmed() {
        return respond(problem(HttpStatus.SERVICE_UNAVAILABLE, "TEMPORARILY_UNAVAILABLE",
                "Your personal context could not be reached, so the outcome is not confirmed. Reload it before "
                        + "retrying; a change repeated with the same expectedRevision is never applied twice."));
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