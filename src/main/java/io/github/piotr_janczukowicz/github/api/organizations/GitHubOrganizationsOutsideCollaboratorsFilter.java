package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubOrganizationsOutsideCollaboratorsFilter(
        @Nullable GitHubOrganizationOutsideCollaboratorsKind filter) {
    public static GitHubOrganizationsOutsideCollaboratorsFilter empty() {
        return GitHubOrganizationsOutsideCollaboratorsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("filter", filter, GitHubOrganizationOutsideCollaboratorsKind::value)
                .build();
    }
}
