package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubListProjectViewItemsFilterBuilder {

    private List<String> fields;

    private GitHubListProjectViewItemsFilterBuilder() {}

    public static GitHubListProjectViewItemsFilterBuilder builder() {
        return new GitHubListProjectViewItemsFilterBuilder();
    }

    public static GitHubListProjectViewItemsFilterBuilder builder(final GitHubListProjectViewItemsFilter from) {
        return new GitHubListProjectViewItemsFilterBuilder()
                .fields(from.fields());
    }

    public GitHubListProjectViewItemsFilterBuilder fields(final List<String> fields) {
        this.fields = fields;
        return this;
    }

    public GitHubListProjectViewItemsFilter build() {
        return new GitHubListProjectViewItemsFilter(fields);
    }
}
