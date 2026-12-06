package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeScanningAlertInstanceListMessageBuilder {

    private String text;

    private GitHubCodeScanningAlertInstanceListMessageBuilder() {}

    public static GitHubCodeScanningAlertInstanceListMessageBuilder builder() {
        return new GitHubCodeScanningAlertInstanceListMessageBuilder();
    }

    public static GitHubCodeScanningAlertInstanceListMessageBuilder builder(final GitHubCodeScanningAlertInstanceListMessage from) {
        return new GitHubCodeScanningAlertInstanceListMessageBuilder()
                .text(from.text());
    }

    public GitHubCodeScanningAlertInstanceListMessageBuilder text(final String text) {
        this.text = text;
        return this;
    }

    public GitHubCodeScanningAlertInstanceListMessage build() {
        return new GitHubCodeScanningAlertInstanceListMessage(text);
    }
}
