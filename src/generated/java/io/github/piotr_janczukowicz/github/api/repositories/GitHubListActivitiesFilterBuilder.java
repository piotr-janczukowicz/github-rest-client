package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;

@Generated
public final class GitHubListActivitiesFilterBuilder {

    private GitHubDirection direction;
    private String ref;
    private String actor;
    private GitHubRepositoryActivityTimePeriod timePeriod;
    private GitHubRepositoryActivityType activityType;

    private GitHubListActivitiesFilterBuilder() {}

    public static GitHubListActivitiesFilterBuilder builder() {
        return new GitHubListActivitiesFilterBuilder();
    }

    public static GitHubListActivitiesFilterBuilder builder(final GitHubListActivitiesFilter from) {
        return new GitHubListActivitiesFilterBuilder()
                .direction(from.direction())
                .ref(from.ref())
                .actor(from.actor())
                .timePeriod(from.timePeriod())
                .activityType(from.activityType());
    }

    public GitHubListActivitiesFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListActivitiesFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubListActivitiesFilterBuilder actor(final String actor) {
        this.actor = actor;
        return this;
    }

    public GitHubListActivitiesFilterBuilder timePeriod(final GitHubRepositoryActivityTimePeriod timePeriod) {
        this.timePeriod = timePeriod;
        return this;
    }

    public GitHubListActivitiesFilterBuilder activityType(final GitHubRepositoryActivityType activityType) {
        this.activityType = activityType;
        return this;
    }

    public GitHubListActivitiesFilter build() {
        return new GitHubListActivitiesFilter(direction, ref, actor, timePeriod, activityType);
    }
}
