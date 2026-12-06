package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeSecurityConfigurationCodeScanningOptionsBuilder {

    private Boolean allowAdvanced;

    private GitHubCodeSecurityConfigurationCodeScanningOptionsBuilder() {}

    public static GitHubCodeSecurityConfigurationCodeScanningOptionsBuilder builder() {
        return new GitHubCodeSecurityConfigurationCodeScanningOptionsBuilder();
    }

    public static GitHubCodeSecurityConfigurationCodeScanningOptionsBuilder builder(final GitHubCodeSecurityConfigurationCodeScanningOptions from) {
        return new GitHubCodeSecurityConfigurationCodeScanningOptionsBuilder()
                .allowAdvanced(from.allowAdvanced());
    }

    public GitHubCodeSecurityConfigurationCodeScanningOptionsBuilder allowAdvanced(final Boolean allowAdvanced) {
        this.allowAdvanced = allowAdvanced;
        return this;
    }

    public GitHubCodeSecurityConfigurationCodeScanningOptions build() {
        return new GitHubCodeSecurityConfigurationCodeScanningOptions(allowAdvanced);
    }
}
