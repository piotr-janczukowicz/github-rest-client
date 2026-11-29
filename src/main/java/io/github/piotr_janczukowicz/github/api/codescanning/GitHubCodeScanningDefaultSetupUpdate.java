package io.github.piotr_janczukowicz.github.api.codescanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCodeScanningDefaultSetupUpdate(
        @Nullable GitHubCodeScanningDefaultSetupUpdateState state,
        @Nullable GitHubCodeScanningDefaultSetupUpdateRunnerType runnerType,
        @Nullable OptionalNull<String> runnerLabel,
        @Nullable GitHubCodeScanningDefaultSetupUpdateQuerySuite querySuite,
        @Nullable GitHubCodeScanningDefaultSetupUpdateThreatModel threatModel,
        @Nullable List<GitHubCodeScanningDefaultSetupUpdateLanguage> languages) {
    public GitHubCodeScanningDefaultSetupUpdate {
        languages = ListUtils.copy(languages);
    }
}
