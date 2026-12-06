package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningCustomPatternValidationErrorBuilder {

    private GitHubSecretScanningCustomPatternValidationErrorCode code;
    private String message;

    private GitHubSecretScanningCustomPatternValidationErrorBuilder() {}

    public static GitHubSecretScanningCustomPatternValidationErrorBuilder builder() {
        return new GitHubSecretScanningCustomPatternValidationErrorBuilder();
    }

    public static GitHubSecretScanningCustomPatternValidationErrorBuilder builder(final GitHubSecretScanningCustomPatternValidationError from) {
        return new GitHubSecretScanningCustomPatternValidationErrorBuilder()
                .code(from.code())
                .message(from.message());
    }

    public GitHubSecretScanningCustomPatternValidationErrorBuilder code(final GitHubSecretScanningCustomPatternValidationErrorCode code) {
        this.code = code;
        return this;
    }

    public GitHubSecretScanningCustomPatternValidationErrorBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubSecretScanningCustomPatternValidationError build() {
        return new GitHubSecretScanningCustomPatternValidationError(code, message);
    }
}
