package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubCodeScanningOptionsBuilder {

    private OptionalNull<Boolean> allowAdvanced;

    private GitHubCodeScanningOptionsBuilder() {}

    public static GitHubCodeScanningOptionsBuilder builder() {
        return new GitHubCodeScanningOptionsBuilder();
    }

    public static GitHubCodeScanningOptionsBuilder builder(final GitHubCodeScanningOptions from) {
        return new GitHubCodeScanningOptionsBuilder()
                .allowAdvanced(from.allowAdvanced());
    }

    public GitHubCodeScanningOptionsBuilder allowAdvanced(final OptionalNull<Boolean> allowAdvanced) {
        this.allowAdvanced = allowAdvanced;
        return this;
    }

    public GitHubCodeScanningOptions build() {
        return new GitHubCodeScanningOptions(allowAdvanced);
    }
}
