package io.github.piotr_janczukowicz.github.api.codequality;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCodeQualitySetup(
        @Nullable GitHubCodeQualitySetupState state,
        @Nullable List<GitHubCodeQualitySetupLanguage> languages,
        @Nullable GitHubCodeQualitySetupRunnerType runnerType,
        @Nullable String runnerLabel,
        @Nullable Instant updatedAt,
        @Nullable GitHubCodeQualitySetupSchedule schedule,
        @Nullable GitHubCodeQualitySetupAiFindingsOption aiFindingsOption) {}
