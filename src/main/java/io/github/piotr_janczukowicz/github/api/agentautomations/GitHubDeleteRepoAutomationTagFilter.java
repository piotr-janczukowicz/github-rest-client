package io.github.piotr_janczukowicz.github.api.agentautomations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public record GitHubDeleteRepoAutomationTagFilter(String expectedTagVersion) {
    public GitHubDeleteRepoAutomationTagFilter {
        requireNotBlank(expectedTagVersion, "expectedTagVersion");
    }

    public static GitHubDeleteRepoAutomationTagFilter of(final String expectedTagVersion) {
        return GitHubDeleteRepoAutomationTagFilterBuilder.builder()
                .expectedTagVersion(expectedTagVersion)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("expected_tag_version", expectedTagVersion)
                .build();
    }
}
