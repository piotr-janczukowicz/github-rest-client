package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubAddProjectItemPayload(
        GitHubProjectItemContentType type,
        @Nullable Long id,
        @Nullable String owner,
        @Nullable String repo,
        @Nullable Integer number) {
    public GitHubAddProjectItemPayload {
        requireNonNull(type, "type");
        if ((id == null && (owner == null || repo == null || number == null))
                || (id != null && owner != null && repo != null && number != null)) {
            throw new IllegalArgumentException("exactly one of id or (owner and repo and number) is required");
        }
        if ((owner == null || repo == null || number == null) && (owner != null || repo != null || number != null)) {
            throw new IllegalArgumentException("owner, repo and number must all be given or all be null");
        }
    }
}
