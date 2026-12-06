package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubProjectFieldConfigurationBuilder {

    private Integer startDay;
    private Integer duration;
    private List<GitHubProjectIterationSetting> iterations;

    private GitHubProjectFieldConfigurationBuilder() {}

    public static GitHubProjectFieldConfigurationBuilder builder() {
        return new GitHubProjectFieldConfigurationBuilder();
    }

    public static GitHubProjectFieldConfigurationBuilder builder(final GitHubProjectFieldConfiguration from) {
        return new GitHubProjectFieldConfigurationBuilder()
                .startDay(from.startDay())
                .duration(from.duration())
                .iterations(from.iterations());
    }

    public GitHubProjectFieldConfigurationBuilder startDay(final Integer startDay) {
        this.startDay = startDay;
        return this;
    }

    public GitHubProjectFieldConfigurationBuilder duration(final Integer duration) {
        this.duration = duration;
        return this;
    }

    public GitHubProjectFieldConfigurationBuilder iterations(final List<GitHubProjectIterationSetting> iterations) {
        this.iterations = iterations;
        return this;
    }

    public GitHubProjectFieldConfiguration build() {
        return new GitHubProjectFieldConfiguration(startDay, duration, iterations);
    }
}
