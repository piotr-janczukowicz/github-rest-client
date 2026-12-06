package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddProjectFieldBasicBuilder {

    private String name;
    private GitHubAddProjectFieldBasicDataType dataType;

    private GitHubAddProjectFieldBasicBuilder() {}

    public static GitHubAddProjectFieldBasicBuilder builder() {
        return new GitHubAddProjectFieldBasicBuilder();
    }

    public static GitHubAddProjectFieldBasicBuilder builder(final GitHubAddProjectFieldBasic from) {
        return new GitHubAddProjectFieldBasicBuilder()
                .name(from.name())
                .dataType(from.dataType());
    }

    public GitHubAddProjectFieldBasicBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubAddProjectFieldBasicBuilder dataType(final GitHubAddProjectFieldBasicDataType dataType) {
        this.dataType = dataType;
        return this;
    }

    public GitHubAddProjectFieldBasic build() {
        return new GitHubAddProjectFieldBasic(name, dataType);
    }
}
