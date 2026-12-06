package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubUpdateEnterprisePatternConfigsPayloadBuilder {

    private OptionalNull<String> patternConfigVersion;
    private List<GitHubUpdateEnterprisePatternConfigsProviderPatternSetting> providerPatternSettings;
    private List<GitHubUpdateEnterprisePatternConfigsCustomPatternSetting> customPatternSettings;

    private GitHubUpdateEnterprisePatternConfigsPayloadBuilder() {}

    public static GitHubUpdateEnterprisePatternConfigsPayloadBuilder builder() {
        return new GitHubUpdateEnterprisePatternConfigsPayloadBuilder();
    }

    public static GitHubUpdateEnterprisePatternConfigsPayloadBuilder builder(final GitHubUpdateEnterprisePatternConfigsPayload from) {
        return new GitHubUpdateEnterprisePatternConfigsPayloadBuilder()
                .patternConfigVersion(from.patternConfigVersion())
                .providerPatternSettings(from.providerPatternSettings())
                .customPatternSettings(from.customPatternSettings());
    }

    public GitHubUpdateEnterprisePatternConfigsPayloadBuilder patternConfigVersion(final OptionalNull<String> patternConfigVersion) {
        this.patternConfigVersion = patternConfigVersion;
        return this;
    }

    public GitHubUpdateEnterprisePatternConfigsPayloadBuilder providerPatternSettings(final List<GitHubUpdateEnterprisePatternConfigsProviderPatternSetting> providerPatternSettings) {
        this.providerPatternSettings = providerPatternSettings;
        return this;
    }

    public GitHubUpdateEnterprisePatternConfigsPayloadBuilder customPatternSettings(final List<GitHubUpdateEnterprisePatternConfigsCustomPatternSetting> customPatternSettings) {
        this.customPatternSettings = customPatternSettings;
        return this;
    }

    public GitHubUpdateEnterprisePatternConfigsPayload build() {
        return new GitHubUpdateEnterprisePatternConfigsPayload(patternConfigVersion, providerPatternSettings, customPatternSettings);
    }
}
