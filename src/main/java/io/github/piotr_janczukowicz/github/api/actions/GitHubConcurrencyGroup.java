package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubConcurrencyGroup(
        String groupName, String groupUrl, int totalCount, List<GitHubConcurrencyGroupMember> groupMembers) {
    public GitHubConcurrencyGroup {
        requireNonNull(groupName, "groupName");
        requireNonNull(groupUrl, "groupUrl");
        requireNonNull(groupMembers, "groupMembers");
    }
}
