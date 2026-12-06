package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitHubProjectFieldIterationConfigurationIterationBuilder {

    private String title;
    private LocalDate startDate;
    private int duration;

    private GitHubProjectFieldIterationConfigurationIterationBuilder() {}

    public static GitHubProjectFieldIterationConfigurationIterationBuilder builder() {
        return new GitHubProjectFieldIterationConfigurationIterationBuilder();
    }

    public static GitHubProjectFieldIterationConfigurationIterationBuilder builder(final GitHubProjectFieldIterationConfigurationIteration from) {
        return new GitHubProjectFieldIterationConfigurationIterationBuilder()
                .title(from.title())
                .startDate(from.startDate())
                .duration(from.duration());
    }

    public GitHubProjectFieldIterationConfigurationIterationBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubProjectFieldIterationConfigurationIterationBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitHubProjectFieldIterationConfigurationIterationBuilder duration(final int duration) {
        this.duration = duration;
        return this;
    }

    public GitHubProjectFieldIterationConfigurationIteration build() {
        return new GitHubProjectFieldIterationConfigurationIteration(title, startDate, duration);
    }
}
