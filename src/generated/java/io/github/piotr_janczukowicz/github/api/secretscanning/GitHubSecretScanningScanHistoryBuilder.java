package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSecretScanningScanHistoryBuilder {

    private List<GitHubSecretScanningScan> incrementalScans;
    private List<GitHubSecretScanningScan> patternUpdateScans;
    private List<GitHubSecretScanningScan> backfillScans;
    private List<GitHubSecretScanningCustomPatternBackfillScan> customPatternBackfillScans;
    private List<GitHubSecretScanningScan> genericSecretsBackfillScans;

    private GitHubSecretScanningScanHistoryBuilder() {}

    public static GitHubSecretScanningScanHistoryBuilder builder() {
        return new GitHubSecretScanningScanHistoryBuilder();
    }

    public static GitHubSecretScanningScanHistoryBuilder builder(final GitHubSecretScanningScanHistory from) {
        return new GitHubSecretScanningScanHistoryBuilder()
                .incrementalScans(from.incrementalScans())
                .patternUpdateScans(from.patternUpdateScans())
                .backfillScans(from.backfillScans())
                .customPatternBackfillScans(from.customPatternBackfillScans())
                .genericSecretsBackfillScans(from.genericSecretsBackfillScans());
    }

    public GitHubSecretScanningScanHistoryBuilder incrementalScans(final List<GitHubSecretScanningScan> incrementalScans) {
        this.incrementalScans = incrementalScans;
        return this;
    }

    public GitHubSecretScanningScanHistoryBuilder patternUpdateScans(final List<GitHubSecretScanningScan> patternUpdateScans) {
        this.patternUpdateScans = patternUpdateScans;
        return this;
    }

    public GitHubSecretScanningScanHistoryBuilder backfillScans(final List<GitHubSecretScanningScan> backfillScans) {
        this.backfillScans = backfillScans;
        return this;
    }

    public GitHubSecretScanningScanHistoryBuilder customPatternBackfillScans(final List<GitHubSecretScanningCustomPatternBackfillScan> customPatternBackfillScans) {
        this.customPatternBackfillScans = customPatternBackfillScans;
        return this;
    }

    public GitHubSecretScanningScanHistoryBuilder genericSecretsBackfillScans(final List<GitHubSecretScanningScan> genericSecretsBackfillScans) {
        this.genericSecretsBackfillScans = genericSecretsBackfillScans;
        return this;
    }

    public GitHubSecretScanningScanHistory build() {
        return new GitHubSecretScanningScanHistory(incrementalScans, patternUpdateScans, backfillScans, customPatternBackfillScans, genericSecretsBackfillScans);
    }
}
