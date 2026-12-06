package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubUpdateSecretScanningPatternConfigsPayloadBuilder {

    private OptionalNull<String> patternConfigVersion;
    private List<GitHubSecretScanningProviderPatternSetting> providerPatternSettings;
    private List<GitHubSecretScanningCustomPatternSetting> customPatternSettings;

    private GitHubUpdateSecretScanningPatternConfigsPayloadBuilder() {}

    public static GitHubUpdateSecretScanningPatternConfigsPayloadBuilder builder() {
        return new GitHubUpdateSecretScanningPatternConfigsPayloadBuilder();
    }

    public static GitHubUpdateSecretScanningPatternConfigsPayloadBuilder builder(final GitHubUpdateSecretScanningPatternConfigsPayload from) {
        return new GitHubUpdateSecretScanningPatternConfigsPayloadBuilder()
                .patternConfigVersion(from.patternConfigVersion())
                .providerPatternSettings(from.providerPatternSettings())
                .customPatternSettings(from.customPatternSettings());
    }

    public GitHubUpdateSecretScanningPatternConfigsPayloadBuilder patternConfigVersion(final OptionalNull<String> patternConfigVersion) {
        this.patternConfigVersion = patternConfigVersion;
        return this;
    }

    public GitHubUpdateSecretScanningPatternConfigsPayloadBuilder providerPatternSettings(final List<GitHubSecretScanningProviderPatternSetting> providerPatternSettings) {
        this.providerPatternSettings = providerPatternSettings;
        return this;
    }

    public GitHubUpdateSecretScanningPatternConfigsPayloadBuilder customPatternSettings(final List<GitHubSecretScanningCustomPatternSetting> customPatternSettings) {
        this.customPatternSettings = customPatternSettings;
        return this;
    }

    public GitHubUpdateSecretScanningPatternConfigsPayload build() {
        return new GitHubUpdateSecretScanningPatternConfigsPayload(patternConfigVersion, providerPatternSettings, customPatternSettings);
    }
}
