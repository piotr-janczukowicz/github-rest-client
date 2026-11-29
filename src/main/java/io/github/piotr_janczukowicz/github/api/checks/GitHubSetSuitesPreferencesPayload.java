package io.github.piotr_janczukowicz.github.api.checks;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSetSuitesPreferencesPayload(
        @Nullable List<GitHubSetSuitesPreferencesAutoTriggerCheck> autoTriggerChecks) {
    public GitHubSetSuitesPreferencesPayload {
        autoTriggerChecks = ListUtils.copy(autoTriggerChecks);
    }
}
