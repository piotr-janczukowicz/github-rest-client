package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;

@Generated
public final class GitHubListActionsCachesFilterBuilder {

    private String ref;
    private String key;
    private GitHubActionsCacheListSort sort;
    private GitHubDirection direction;

    private GitHubListActionsCachesFilterBuilder() {}

    public static GitHubListActionsCachesFilterBuilder builder() {
        return new GitHubListActionsCachesFilterBuilder();
    }

    public static GitHubListActionsCachesFilterBuilder builder(final GitHubListActionsCachesFilter from) {
        return new GitHubListActionsCachesFilterBuilder()
                .ref(from.ref())
                .key(from.key())
                .sort(from.sort())
                .direction(from.direction());
    }

    public GitHubListActionsCachesFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubListActionsCachesFilterBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubListActionsCachesFilterBuilder sort(final GitHubActionsCacheListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListActionsCachesFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListActionsCachesFilter build() {
        return new GitHubListActionsCachesFilter(ref, key, sort, direction);
    }
}
