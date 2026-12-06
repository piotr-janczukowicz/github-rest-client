package io.github.piotr_janczukowicz.github.api.collaborators;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubRepositoryCollaboratorPermission(
        String permission,
        String roleName,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubCollaborator user) {
    public GitHubRepositoryCollaboratorPermission {
        requireNonNull(permission, "permission");
        requireNonNull(roleName, "roleName");
    }
}
