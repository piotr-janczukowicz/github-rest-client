package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubListRepositoryAdvisoryCommentsFilterBuilder {

    private Instant since;

    private GitHubListRepositoryAdvisoryCommentsFilterBuilder() {}

    public static GitHubListRepositoryAdvisoryCommentsFilterBuilder builder() {
        return new GitHubListRepositoryAdvisoryCommentsFilterBuilder();
    }

    public static GitHubListRepositoryAdvisoryCommentsFilterBuilder builder(final GitHubListRepositoryAdvisoryCommentsFilter from) {
        return new GitHubListRepositoryAdvisoryCommentsFilterBuilder()
                .since(from.since());
    }

    public GitHubListRepositoryAdvisoryCommentsFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubListRepositoryAdvisoryCommentsFilter build() {
        return new GitHubListRepositoryAdvisoryCommentsFilter(since);
    }
}
