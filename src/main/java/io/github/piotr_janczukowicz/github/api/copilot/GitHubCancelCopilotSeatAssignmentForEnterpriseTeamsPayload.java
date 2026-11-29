package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonEmpty;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsPayload(List<String> selectedEnterpriseTeams) {
    public GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsPayload {
        selectedEnterpriseTeams = ListUtils.copyOf(
                requireNonEmpty(selectedEnterpriseTeams, "selectedEnterpriseTeams"), "selectedEnterpriseTeams");
    }
}
