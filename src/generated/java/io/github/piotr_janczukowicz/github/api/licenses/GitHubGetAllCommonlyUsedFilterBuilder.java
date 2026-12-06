package io.github.piotr_janczukowicz.github.api.licenses;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetAllCommonlyUsedFilterBuilder {

    private Boolean featured;

    private GitHubGetAllCommonlyUsedFilterBuilder() {}

    public static GitHubGetAllCommonlyUsedFilterBuilder builder() {
        return new GitHubGetAllCommonlyUsedFilterBuilder();
    }

    public static GitHubGetAllCommonlyUsedFilterBuilder builder(final GitHubGetAllCommonlyUsedFilter from) {
        return new GitHubGetAllCommonlyUsedFilterBuilder()
                .featured(from.featured());
    }

    public GitHubGetAllCommonlyUsedFilterBuilder featured(final Boolean featured) {
        this.featured = featured;
        return this;
    }

    public GitHubGetAllCommonlyUsedFilter build() {
        return new GitHubGetAllCommonlyUsedFilter(featured);
    }
}
