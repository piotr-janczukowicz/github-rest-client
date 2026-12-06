package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectViewSortBuilder {

    private long fieldId;
    private GitHubProjectViewSortDirection direction;

    private GitHubProjectViewSortBuilder() {}

    public static GitHubProjectViewSortBuilder builder() {
        return new GitHubProjectViewSortBuilder();
    }

    public static GitHubProjectViewSortBuilder builder(final GitHubProjectViewSort from) {
        return new GitHubProjectViewSortBuilder()
                .fieldId(from.fieldId())
                .direction(from.direction());
    }

    public GitHubProjectViewSortBuilder fieldId(final long fieldId) {
        this.fieldId = fieldId;
        return this;
    }

    public GitHubProjectViewSortBuilder direction(final GitHubProjectViewSortDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubProjectViewSort build() {
        return new GitHubProjectViewSort(fieldId, direction);
    }
}
