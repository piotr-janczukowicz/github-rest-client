package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCodeScanningSarifsStatusBuilder {

    private GitHubCodeScanningSarifsStatusProcessingStatus processingStatus;
    private String analysesUrl;
    private List<String> errors;

    private GitHubCodeScanningSarifsStatusBuilder() {}

    public static GitHubCodeScanningSarifsStatusBuilder builder() {
        return new GitHubCodeScanningSarifsStatusBuilder();
    }

    public static GitHubCodeScanningSarifsStatusBuilder builder(final GitHubCodeScanningSarifsStatus from) {
        return new GitHubCodeScanningSarifsStatusBuilder()
                .processingStatus(from.processingStatus())
                .analysesUrl(from.analysesUrl())
                .errors(from.errors());
    }

    public GitHubCodeScanningSarifsStatusBuilder processingStatus(final GitHubCodeScanningSarifsStatusProcessingStatus processingStatus) {
        this.processingStatus = processingStatus;
        return this;
    }

    public GitHubCodeScanningSarifsStatusBuilder analysesUrl(final String analysesUrl) {
        this.analysesUrl = analysesUrl;
        return this;
    }

    public GitHubCodeScanningSarifsStatusBuilder errors(final List<String> errors) {
        this.errors = errors;
        return this;
    }

    public GitHubCodeScanningSarifsStatus build() {
        return new GitHubCodeScanningSarifsStatus(processingStatus, analysesUrl, errors);
    }
}
