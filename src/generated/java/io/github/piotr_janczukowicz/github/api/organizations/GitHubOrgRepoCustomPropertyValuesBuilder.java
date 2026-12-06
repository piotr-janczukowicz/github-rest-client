package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertyValue;
import java.util.List;

@Generated
public final class GitHubOrgRepoCustomPropertyValuesBuilder {

    private long repositoryId;
    private String repositoryName;
    private String repositoryFullName;
    private List<GitHubCustomPropertyValue> properties;

    private GitHubOrgRepoCustomPropertyValuesBuilder() {}

    public static GitHubOrgRepoCustomPropertyValuesBuilder builder() {
        return new GitHubOrgRepoCustomPropertyValuesBuilder();
    }

    public static GitHubOrgRepoCustomPropertyValuesBuilder builder(final GitHubOrgRepoCustomPropertyValues from) {
        return new GitHubOrgRepoCustomPropertyValuesBuilder()
                .repositoryId(from.repositoryId())
                .repositoryName(from.repositoryName())
                .repositoryFullName(from.repositoryFullName())
                .properties(from.properties());
    }

    public GitHubOrgRepoCustomPropertyValuesBuilder repositoryId(final long repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubOrgRepoCustomPropertyValuesBuilder repositoryName(final String repositoryName) {
        this.repositoryName = repositoryName;
        return this;
    }

    public GitHubOrgRepoCustomPropertyValuesBuilder repositoryFullName(final String repositoryFullName) {
        this.repositoryFullName = repositoryFullName;
        return this;
    }

    public GitHubOrgRepoCustomPropertyValuesBuilder properties(final List<GitHubCustomPropertyValue> properties) {
        this.properties = properties;
        return this;
    }

    public GitHubOrgRepoCustomPropertyValues build() {
        return new GitHubOrgRepoCustomPropertyValues(repositoryId, repositoryName, repositoryFullName, properties);
    }
}
