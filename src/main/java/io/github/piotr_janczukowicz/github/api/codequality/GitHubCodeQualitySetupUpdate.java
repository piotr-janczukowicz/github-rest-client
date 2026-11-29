package io.github.piotr_janczukowicz.github.api.codequality;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCodeQualitySetupUpdate(
        @Nullable GitHubCodeQualitySetupUpdateState state,
        @Nullable GitHubCodeQualitySetupUpdateRunnerType runnerType,
        @Nullable OptionalNull<String> runnerLabel,
        @Nullable List<GitHubCodeQualitySetupUpdateLanguage> languages,
        @Nullable GitHubCodeQualitySetupUpdateAiFindingsOption aiFindingsOption) {
    public GitHubCodeQualitySetupUpdate {
        languages = ListUtils.copy(languages);
        if (state == null
                && runnerType == null
                && runnerLabel == null
                && languages == null
                && aiFindingsOption == null) {
            throw new IllegalArgumentException(
                    "at least one of state, runnerType, runnerLabel, languages or aiFindingsOption is required");
        }
    }
}
