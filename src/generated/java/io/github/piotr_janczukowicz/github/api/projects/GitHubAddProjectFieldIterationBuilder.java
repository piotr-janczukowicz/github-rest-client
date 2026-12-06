package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddProjectFieldIterationBuilder {

    private String name;
    private GitHubAddProjectFieldIterationDataType dataType;
    private GitHubProjectFieldIterationConfiguration iterationConfiguration;

    private GitHubAddProjectFieldIterationBuilder() {}

    public static GitHubAddProjectFieldIterationBuilder builder() {
        return new GitHubAddProjectFieldIterationBuilder();
    }

    public static GitHubAddProjectFieldIterationBuilder builder(final GitHubAddProjectFieldIteration from) {
        return new GitHubAddProjectFieldIterationBuilder()
                .name(from.name())
                .dataType(from.dataType())
                .iterationConfiguration(from.iterationConfiguration());
    }

    public GitHubAddProjectFieldIterationBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubAddProjectFieldIterationBuilder dataType(final GitHubAddProjectFieldIterationDataType dataType) {
        this.dataType = dataType;
        return this;
    }

    public GitHubAddProjectFieldIterationBuilder iterationConfiguration(final GitHubProjectFieldIterationConfiguration iterationConfiguration) {
        this.iterationConfiguration = iterationConfiguration;
        return this;
    }

    public GitHubAddProjectFieldIteration build() {
        return new GitHubAddProjectFieldIteration(name, dataType, iterationConfiguration);
    }
}
