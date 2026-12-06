package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListAlertInstancesFilterBuilder {

    private String ref;
    private Integer pr;

    private GitHubListAlertInstancesFilterBuilder() {}

    public static GitHubListAlertInstancesFilterBuilder builder() {
        return new GitHubListAlertInstancesFilterBuilder();
    }

    public static GitHubListAlertInstancesFilterBuilder builder(final GitHubListAlertInstancesFilter from) {
        return new GitHubListAlertInstancesFilterBuilder()
                .ref(from.ref())
                .pr(from.pr());
    }

    public GitHubListAlertInstancesFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubListAlertInstancesFilterBuilder pr(final Integer pr) {
        this.pr = pr;
        return this;
    }

    public GitHubListAlertInstancesFilter build() {
        return new GitHubListAlertInstancesFilter(ref, pr);
    }
}
