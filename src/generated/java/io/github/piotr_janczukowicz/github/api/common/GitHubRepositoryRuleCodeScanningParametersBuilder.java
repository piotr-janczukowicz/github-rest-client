package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryRuleCodeScanningParametersBuilder {

    private List<GitHubRepositoryRuleParamsCodeScanningTool> codeScanningTools;

    private GitHubRepositoryRuleCodeScanningParametersBuilder() {}

    public static GitHubRepositoryRuleCodeScanningParametersBuilder builder() {
        return new GitHubRepositoryRuleCodeScanningParametersBuilder();
    }

    public static GitHubRepositoryRuleCodeScanningParametersBuilder builder(final GitHubRepositoryRuleCodeScanningParameters from) {
        return new GitHubRepositoryRuleCodeScanningParametersBuilder()
                .codeScanningTools(from.codeScanningTools());
    }

    public GitHubRepositoryRuleCodeScanningParametersBuilder codeScanningTools(final List<GitHubRepositoryRuleParamsCodeScanningTool> codeScanningTools) {
        this.codeScanningTools = codeScanningTools;
        return this;
    }

    public GitHubRepositoryRuleCodeScanningParameters build() {
        return new GitHubRepositoryRuleCodeScanningParameters(codeScanningTools);
    }
}
