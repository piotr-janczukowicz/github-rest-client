package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitHubProjectFieldIterationConfigurationBuilder {

    private LocalDate startDate;
    private int duration;
    private List<GitHubProjectFieldIterationConfigurationIteration> iterations;

    private GitHubProjectFieldIterationConfigurationBuilder() {}

    public static GitHubProjectFieldIterationConfigurationBuilder builder() {
        return new GitHubProjectFieldIterationConfigurationBuilder();
    }

    public static GitHubProjectFieldIterationConfigurationBuilder builder(final GitHubProjectFieldIterationConfiguration from) {
        return new GitHubProjectFieldIterationConfigurationBuilder()
                .startDate(from.startDate())
                .duration(from.duration())
                .iterations(from.iterations());
    }

    public GitHubProjectFieldIterationConfigurationBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitHubProjectFieldIterationConfigurationBuilder duration(final int duration) {
        this.duration = duration;
        return this;
    }

    public GitHubProjectFieldIterationConfigurationBuilder iterations(final List<GitHubProjectFieldIterationConfigurationIteration> iterations) {
        this.iterations = iterations;
        return this;
    }

    public GitHubProjectFieldIterationConfiguration build() {
        return new GitHubProjectFieldIterationConfiguration(startDate, duration, iterations);
    }
}
