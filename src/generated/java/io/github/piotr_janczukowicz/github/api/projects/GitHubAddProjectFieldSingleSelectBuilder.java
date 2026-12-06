package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAddProjectFieldSingleSelectBuilder {

    private String name;
    private GitHubAddProjectFieldSingleSelectDataType dataType;
    private List<GitHubProjectFieldSingleSelectOption> singleSelectOptions;

    private GitHubAddProjectFieldSingleSelectBuilder() {}

    public static GitHubAddProjectFieldSingleSelectBuilder builder() {
        return new GitHubAddProjectFieldSingleSelectBuilder();
    }

    public static GitHubAddProjectFieldSingleSelectBuilder builder(final GitHubAddProjectFieldSingleSelect from) {
        return new GitHubAddProjectFieldSingleSelectBuilder()
                .name(from.name())
                .dataType(from.dataType())
                .singleSelectOptions(from.singleSelectOptions());
    }

    public GitHubAddProjectFieldSingleSelectBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubAddProjectFieldSingleSelectBuilder dataType(final GitHubAddProjectFieldSingleSelectDataType dataType) {
        this.dataType = dataType;
        return this;
    }

    public GitHubAddProjectFieldSingleSelectBuilder singleSelectOptions(final List<GitHubProjectFieldSingleSelectOption> singleSelectOptions) {
        this.singleSelectOptions = singleSelectOptions;
        return this;
    }

    public GitHubAddProjectFieldSingleSelect build() {
        return new GitHubAddProjectFieldSingleSelect(name, dataType, singleSelectOptions);
    }
}
