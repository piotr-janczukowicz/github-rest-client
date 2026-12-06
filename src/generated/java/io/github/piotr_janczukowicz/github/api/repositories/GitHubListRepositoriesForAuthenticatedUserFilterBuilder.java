package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubListRepositoriesForAuthenticatedUserFilterBuilder {

    private GitHubAuthenticatedUserReposVisibility visibility;
    private String affiliation;
    private GitHubAuthenticatedUserReposType type;
    private GitHubReposSort sort;
    private GitHubReposSortDirection direction;
    private Instant since;
    private Instant before;

    private GitHubListRepositoriesForAuthenticatedUserFilterBuilder() {}

    public static GitHubListRepositoriesForAuthenticatedUserFilterBuilder builder() {
        return new GitHubListRepositoriesForAuthenticatedUserFilterBuilder();
    }

    public static GitHubListRepositoriesForAuthenticatedUserFilterBuilder builder(final GitHubListRepositoriesForAuthenticatedUserFilter from) {
        return new GitHubListRepositoriesForAuthenticatedUserFilterBuilder()
                .visibility(from.visibility())
                .affiliation(from.affiliation())
                .type(from.type())
                .sort(from.sort())
                .direction(from.direction())
                .since(from.since())
                .before(from.before());
    }

    public GitHubListRepositoriesForAuthenticatedUserFilterBuilder visibility(final GitHubAuthenticatedUserReposVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubListRepositoriesForAuthenticatedUserFilterBuilder affiliation(final String affiliation) {
        this.affiliation = affiliation;
        return this;
    }

    public GitHubListRepositoriesForAuthenticatedUserFilterBuilder type(final GitHubAuthenticatedUserReposType type) {
        this.type = type;
        return this;
    }

    public GitHubListRepositoriesForAuthenticatedUserFilterBuilder sort(final GitHubReposSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListRepositoriesForAuthenticatedUserFilterBuilder direction(final GitHubReposSortDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListRepositoriesForAuthenticatedUserFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubListRepositoriesForAuthenticatedUserFilterBuilder before(final Instant before) {
        this.before = before;
        return this;
    }

    public GitHubListRepositoriesForAuthenticatedUserFilter build() {
        return new GitHubListRepositoriesForAuthenticatedUserFilter(visibility, affiliation, type, sort, direction, since, before);
    }
}
