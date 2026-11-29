package io.github.piotr_janczukowicz.github.api.codespaces;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
@Deprecated
public record GitHubSetCodespacesAccessPayload(
        GitHubCodespacesAccessVisibility visibility,
        @Nullable List<String> selectedUsernames) {
    public GitHubSetCodespacesAccessPayload {
        requireNonNull(visibility, "visibility");
        selectedUsernames = ListUtils.copy(requireSizeAtMost(selectedUsernames, 100, "selectedUsernames"));
        if (visibility == GitHubCodespacesAccessVisibility.SELECTED_MEMBERS && selectedUsernames == null) {
            throw new IllegalArgumentException("selectedUsernames is required when visibility is selected_members");
        }
    }
}
