package com.sanctionco.jmail;

import java.util.Objects;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.function.Consumer;

/**
 * Contains information about an email address validation, including success or failure,
 * the parsed email address (if success), and the failure reason (if failure).
 */
public final class EmailValidationResult {

    private final boolean success;

    private final Email emailAddress;

    private final FailureReason failureReason;

    EmailValidationResult(boolean success, Email emailAddress, FailureReason failureReason) {
        this.success = success;
        this.emailAddress = emailAddress;
        this.failureReason = failureReason;
    }

    static EmailValidationResult failure(FailureReason failureReason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static EmailValidationResult success(Email email) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return if the email address validation was a success or not.
     *
     * @return true if the validation was successful, or false if it was not
     */
    public boolean isSuccess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return if the email address validation was a failure or not.
     *
     * @return true if the validation was not successful, or false if it was
     */
    public boolean isFailure() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the parsed {@link Email} object.
     *
     * @return the parsed {@link Email} or {@code Optional.empty()} if the validation failed
     */
    public Optional<Email> getEmail() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the reason for failure. If the validation was successful, this method will return
     * {@code FailureReason.NONE}.
     *
     * @return the {@link FailureReason} that describes why the email address failed validation
     */
    public FailureReason getFailureReason() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If the email address is valid, performs the given action with the valid email address,
     * otherwise does nothing.
     *
     * @param action the action to be performed, if the email address is valid
     */
    public void ifValid(Consumer<Email> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If the email address is valid, performs the given action with the valid email address,
     * otherwise performs the given failure action with the failure reason.
     *
     * @param action the action to be performed, if the email address is valid
     * @param failureAction the action to be performed, if the email address is invalid
     */
    public void ifValidOrElse(Consumer<Email> action, Consumer<FailureReason> failureAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
