package io.github.piotr_janczukowicz.github.api.collaborators;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListCollaboratorsFilter(
        @Nullable GitHubCollaboratorAffiliation affiliation,
        @Nullable GitHubCollaboratorPermission permission) {
    public static GitHubListCollaboratorsFilter empty() {
        return GitHubListCollaboratorsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("affiliation", affiliation, GitHubCollaboratorAffiliation::value)
                .value("permission", permission, GitHubCollaboratorPermission::value)
                .build();
    }
}
