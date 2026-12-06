package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;

@Generated
public final class GitHubListRecentAnalysesFilterBuilder {

    private String toolName;
    private String toolGuid;
    private Integer pr;
    private String ref;
    private String sarifId;
    private GitHubDirection direction;
    private GitHubListRecentAnalysesSort sort;

    private GitHubListRecentAnalysesFilterBuilder() {}

    public static GitHubListRecentAnalysesFilterBuilder builder() {
        return new GitHubListRecentAnalysesFilterBuilder();
    }

    public static GitHubListRecentAnalysesFilterBuilder builder(final GitHubListRecentAnalysesFilter from) {
        return new GitHubListRecentAnalysesFilterBuilder()
                .toolName(from.toolName())
                .toolGuid(from.toolGuid())
                .pr(from.pr())
                .ref(from.ref())
                .sarifId(from.sarifId())
                .direction(from.direction())
                .sort(from.sort());
    }

    public GitHubListRecentAnalysesFilterBuilder toolName(final String toolName) {
        this.toolName = toolName;
        return this;
    }

    public GitHubListRecentAnalysesFilterBuilder toolGuid(final String toolGuid) {
        this.toolGuid = toolGuid;
        return this;
    }

    public GitHubListRecentAnalysesFilterBuilder pr(final Integer pr) {
        this.pr = pr;
        return this;
    }

    public GitHubListRecentAnalysesFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubListRecentAnalysesFilterBuilder sarifId(final String sarifId) {
        this.sarifId = sarifId;
        return this;
    }

    public GitHubListRecentAnalysesFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListRecentAnalysesFilterBuilder sort(final GitHubListRecentAnalysesSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListRecentAnalysesFilter build() {
        return new GitHubListRecentAnalysesFilter(toolName, toolGuid, pr, ref, sarifId, direction, sort);
    }
}
