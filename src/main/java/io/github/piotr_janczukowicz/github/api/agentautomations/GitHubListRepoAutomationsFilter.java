package io.github.piotr_janczukowicz.github.api.agentautomations;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public record GitHubListRepoAutomationsFilter(
        @Nullable GitHubAutomationListType type,
        @Nullable String tagId,
        @Nullable Boolean isTagMembershipIncluded) {
    public static GitHubListRepoAutomationsFilter empty() {
        return GitHubListRepoAutomationsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("type", type, GitHubAutomationListType::value)
                .text("tag_id", tagId)
                .value("is_tag_membership_included", isTagMembershipIncluded)
                .build();
    }
}
