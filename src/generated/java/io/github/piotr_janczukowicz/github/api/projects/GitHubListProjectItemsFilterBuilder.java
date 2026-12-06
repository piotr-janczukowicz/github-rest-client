package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubListProjectItemsFilterBuilder {

    private String q;
    private List<String> fields;

    private GitHubListProjectItemsFilterBuilder() {}

    public static GitHubListProjectItemsFilterBuilder builder() {
        return new GitHubListProjectItemsFilterBuilder();
    }

    public static GitHubListProjectItemsFilterBuilder builder(final GitHubListProjectItemsFilter from) {
        return new GitHubListProjectItemsFilterBuilder()
                .q(from.q())
                .fields(from.fields());
    }

    public GitHubListProjectItemsFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public GitHubListProjectItemsFilterBuilder fields(final List<String> fields) {
        this.fields = fields;
        return this;
    }

    public GitHubListProjectItemsFilter build() {
        return new GitHubListProjectItemsFilter(q, fields);
    }
}
