package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import java.time.Instant;

@Generated
public final class GitHubListPublicKeysFilterBuilder {

    private GitHubDirection direction;
    private GitHubListPublicKeysSort sort;
    private Instant since;

    private GitHubListPublicKeysFilterBuilder() {}

    public static GitHubListPublicKeysFilterBuilder builder() {
        return new GitHubListPublicKeysFilterBuilder();
    }

    public static GitHubListPublicKeysFilterBuilder builder(final GitHubListPublicKeysFilter from) {
        return new GitHubListPublicKeysFilterBuilder()
                .direction(from.direction())
                .sort(from.sort())
                .since(from.since());
    }

    public GitHubListPublicKeysFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListPublicKeysFilterBuilder sort(final GitHubListPublicKeysSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListPublicKeysFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubListPublicKeysFilter build() {
        return new GitHubListPublicKeysFilter(direction, sort, since);
    }
}
