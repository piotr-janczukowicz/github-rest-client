package io.github.piotr_janczukowicz.github.api.codespaces;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
@Deprecated
public record GitHubSetCodespacesAccessUsersPayload(List<String> selectedUsernames) {
    public GitHubSetCodespacesAccessUsersPayload {
        selectedUsernames =
                ListUtils.copyOf(requireSizeAtMost(selectedUsernames, 100, "selectedUsernames"), "selectedUsernames");
    }
}
