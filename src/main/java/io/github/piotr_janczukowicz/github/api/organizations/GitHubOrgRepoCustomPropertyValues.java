package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertyValue;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubOrgRepoCustomPropertyValues(
        long repositoryId,
        String repositoryName,
        String repositoryFullName,
        List<GitHubCustomPropertyValue> properties) {
    public GitHubOrgRepoCustomPropertyValues {
        requireNonNull(repositoryName, "repositoryName");
        requireNonNull(repositoryFullName, "repositoryFullName");
        requireNonNull(properties, "properties");
    }
}
