package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeScanningAlertInstanceMessageBuilder {

    private String text;
    private String markdown;

    private GitHubCodeScanningAlertInstanceMessageBuilder() {}

    public static GitHubCodeScanningAlertInstanceMessageBuilder builder() {
        return new GitHubCodeScanningAlertInstanceMessageBuilder();
    }

    public static GitHubCodeScanningAlertInstanceMessageBuilder builder(final GitHubCodeScanningAlertInstanceMessage from) {
        return new GitHubCodeScanningAlertInstanceMessageBuilder()
                .text(from.text())
                .markdown(from.markdown());
    }

    public GitHubCodeScanningAlertInstanceMessageBuilder text(final String text) {
        this.text = text;
        return this;
    }

    public GitHubCodeScanningAlertInstanceMessageBuilder markdown(final String markdown) {
        this.markdown = markdown;
        return this;
    }

    public GitHubCodeScanningAlertInstanceMessage build() {
        return new GitHubCodeScanningAlertInstanceMessage(text, markdown);
    }
}
