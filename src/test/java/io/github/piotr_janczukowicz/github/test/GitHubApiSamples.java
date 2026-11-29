package io.github.piotr_janczukowicz.github.test;

import io.github.piotr_janczukowicz.github.api.copilot.GitHubCopilotContentExclusionRule;
import io.github.piotr_janczukowicz.github.api.copilot.GitHubCopilotEnterpriseContentExclusionRule;
import io.github.piotr_janczukowicz.github.api.repositories.GitHubContentResult;
import io.github.piotr_janczukowicz.github.api.repositories.RepositoriesCatalogFixtures;
import java.util.List;

/** Values of the value unions that API answers hold, for the generated API tests. */
public final class GitHubApiSamples {

    private GitHubApiSamples() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubContentResult gitHubContentResult() {
        return GitHubContentResult.of(List.of(RepositoriesCatalogFixtures.contentDirectoryEntry()));
    }

    public static GitHubCopilotContentExclusionRule gitHubCopilotContentExclusionRule() {
        return GitHubCopilotContentExclusionRule.of("text");
    }

    public static GitHubCopilotEnterpriseContentExclusionRule gitHubCopilotEnterpriseContentExclusionRule() {
        return GitHubCopilotEnterpriseContentExclusionRule.of("text");
    }
}
