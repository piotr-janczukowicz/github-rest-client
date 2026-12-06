package io.github.piotr_janczukowicz.github.api.checks;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubSetCheckSuitePreferencesPayload(
        @Nullable List<GitHubSetSuitesPreferencesAutoTriggerCheck> autoTriggerChecks) {
    public GitHubSetCheckSuitePreferencesPayload {
        autoTriggerChecks = ListUtils.copy(autoTriggerChecks);
    }
}
