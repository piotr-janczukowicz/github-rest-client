package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubCodeScanningAlertInstanceListBuilder {

    private String ref;
    private String analysisKey;
    private String environment;
    private String category;
    private GitHubCodeScanningAlertInstanceState state;
    private String commitSha;
    private GitHubCodeScanningAlertInstanceListMessage message;
    private GitHubCodeScanningAlertLocation location;
    private String htmlUrl;
    private List<@Nullable GitHubCodeScanningAlertClassification> classifications;

    private GitHubCodeScanningAlertInstanceListBuilder() {}

    public static GitHubCodeScanningAlertInstanceListBuilder builder() {
        return new GitHubCodeScanningAlertInstanceListBuilder();
    }

    public static GitHubCodeScanningAlertInstanceListBuilder builder(final GitHubCodeScanningAlertInstanceList from) {
        return new GitHubCodeScanningAlertInstanceListBuilder()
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

    public GitHubCodeScanningAlertInstanceListBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubCodeScanningAlertInstanceListBuilder analysisKey(final String analysisKey) {
        this.analysisKey = analysisKey;
        return this;
    }

    public GitHubCodeScanningAlertInstanceListBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitHubCodeScanningAlertInstanceListBuilder category(final String category) {
        this.category = category;
        return this;
    }

    public GitHubCodeScanningAlertInstanceListBuilder state(final GitHubCodeScanningAlertInstanceState state) {
        this.state = state;
        return this;
    }

    public GitHubCodeScanningAlertInstanceListBuilder commitSha(final String commitSha) {
        this.commitSha = commitSha;
        return this;
    }

    public GitHubCodeScanningAlertInstanceListBuilder message(final GitHubCodeScanningAlertInstanceListMessage message) {
        this.message = message;
        return this;
    }

    public GitHubCodeScanningAlertInstanceListBuilder location(final GitHubCodeScanningAlertLocation location) {
        this.location = location;
        return this;
    }

    public GitHubCodeScanningAlertInstanceListBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubCodeScanningAlertInstanceListBuilder classifications(final List<@Nullable GitHubCodeScanningAlertClassification> classifications) {
        this.classifications = classifications;
        return this;
    }

    public GitHubCodeScanningAlertInstanceList build() {
        return new GitHubCodeScanningAlertInstanceList(ref, analysisKey, environment, category, state, commitSha, message, location, htmlUrl, classifications);
    }
}
