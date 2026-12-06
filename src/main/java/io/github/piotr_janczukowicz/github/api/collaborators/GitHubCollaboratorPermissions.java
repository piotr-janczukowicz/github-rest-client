package io.github.piotr_janczukowicz.github.api.collaborators;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCollaboratorPermissions(
        boolean pull,
        @Nullable Boolean triage,
        boolean push,
        @Nullable Boolean maintain,
        boolean admin) {}
