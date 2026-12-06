package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubCodeScanningAlertInstanceBuilder {

    private String ref;
    private String analysisKey;
    private String environment;
    private String category;
    private GitHubCodeScanningAlertState state;
    private String commitSha;
    private GitHubCodeScanningAlertInstanceMessage message;
    private GitHubCodeScanningAlertLocation location;
    private String htmlUrl;
    private List<@Nullable GitHubCodeScanningAlertClassification> classifications;

    private GitHubCodeScanningAlertInstanceBuilder() {}

    public static GitHubCodeScanningAlertInstanceBuilder builder() {
        return new GitHubCodeScanningAlertInstanceBuilder();
    }

    public static GitHubCodeScanningAlertInstanceBuilder builder(final GitHubCodeScanningAlertInstance from) {
        return new GitHubCodeScanningAlertInstanceBuilder()
                .ref(from.ref())
                .analysisKey(from.analysisKey())
                .environment(from.environment())
                .category(from.category())
                .state(from.state())
                .commitSha(from.commitSha())
                .message(from.message())
                .location(from.location())
                .htmlUrl(from.htmlUrl())
                .classifications(from.classifications());
    }

    public GitHubCodeScanningAlertInstanceBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubCodeScanningAlertInstanceBuilder analysisKey(final String analysisKey) {
        this.analysisKey = analysisKey;
        return this;
    }

    public GitHubCodeScanningAlertInstanceBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitHubCodeScanningAlertInstanceBuilder category(final String category) {
        this.category = category;
        return this;
    }

    public GitHubCodeScanningAlertInstanceBuilder state(final GitHubCodeScanningAlertState state) {
        this.state = state;
        return this;
    }

    public GitHubCodeScanningAlertInstanceBuilder commitSha(final String commitSha) {
        this.commitSha = commitSha;
        return this;
    }

    public GitHubCodeScanningAlertInstanceBuilder message(final GitHubCodeScanningAlertInstanceMessage message) {
        this.message = message;
        return this;
    }

    public GitHubCodeScanningAlertInstanceBuilder location(final GitHubCodeScanningAlertLocation location) {
        this.location = location;
        return this;
    }

    public GitHubCodeScanningAlertInstanceBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubCodeScanningAlertInstanceBuilder classifications(final List<@Nullable GitHubCodeScanningAlertClassification> classifications) {
        this.classifications = classifications;
        return this;
    }

    public GitHubCodeScanningAlertInstance build() {
        return new GitHubCodeScanningAlertInstance(ref, analysisKey, environment, category, state, commitSha, message, location, htmlUrl, classifications);
    }
}
