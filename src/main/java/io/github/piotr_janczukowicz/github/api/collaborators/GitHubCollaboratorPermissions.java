package io.github.piotr_janczukowicz.github.api.collaborators;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCollaboratorPermissions(
        boolean pull,
        @Nullable Boolean triage,
        boolean push,
        @Nullable Boolean maintain,
        boolean admin) {}
