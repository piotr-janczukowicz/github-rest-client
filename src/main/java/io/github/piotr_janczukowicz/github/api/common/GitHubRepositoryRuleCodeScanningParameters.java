package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubRepositoryRuleCodeScanningParameters(
        List<GitHubRepositoryRuleParamsCodeScanningTool> codeScanningTools) {
    public GitHubRepositoryRuleCodeScanningParameters {
        codeScanningTools = ListUtils.copyOf(codeScanningTools, "codeScanningTools");
    }
}
