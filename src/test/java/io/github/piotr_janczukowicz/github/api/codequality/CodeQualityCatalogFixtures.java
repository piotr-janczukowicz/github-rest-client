package io.github.piotr_janczukowicz.github.api.codequality;

import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import java.time.Instant;
import java.util.List;

public final class CodeQualityCatalogFixtures {

    private CodeQualityCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubCodeQualityFinding codeQualityFinding() {
        return GitHubCodeQualityFindingBuilder.builder()
                .number(1)
                .state(GitHubCodeQualityFindingState.OPEN)
                .url("url")
                .rule(codeQualityFindingRule())
                .location(codeQualityFindingLocation())
                .message(codeQualityFindingMessage())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubCodeQualityFindingLocation codeQualityFindingLocation() {
        return GitHubCodeQualityFindingLocationBuilder.builder()
                .path("path")
                .startLine(1)
                .startColumn(1)
                .endLine(1)
                .endColumn(1)
                .build();
    }

    public static GitHubCodeQualityFindingMessage codeQualityFindingMessage() {
        return GitHubCodeQualityFindingMessageBuilder.builder()
                .text("text")
                .markdown("markdown")
                .build();
    }

    public static GitHubCodeQualityFindingRule codeQualityFindingRule() {
        return GitHubCodeQualityFindingRuleBuilder.builder()
                .id("id")
                .title("title")
                .description("description")
                .help("help")
                .severity(GitHubCodeQualityFindingRuleSeverity.ERROR)
                .category(GitHubCodeQualityFindingRuleCategory.NONE)
                .build();
    }

    public static GitHubCodeQualitySetup codeQualitySetup() {
        return GitHubCodeQualitySetupBuilder.builder()
                .state(GitHubCodeQualitySetupState.CONFIGURED)
                .languages(List.of(GitHubCodeQualitySetupLanguage.CSHARP))
                .runnerType(GitHubCodeQualitySetupRunnerType.STANDARD)
                .runnerLabel("code-scanning")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .schedule(GitHubCodeQualitySetupSchedule.WEEKLY)
                .aiFindingsOption(GitHubCodeQualitySetupAiFindingsOption.DISABLED)
                .build();
    }

    public static GitHubCodeQualitySetupUpdate codeQualitySetupUpdate() {
        return GitHubCodeQualitySetupUpdateBuilder.builder()
                .state(GitHubCodeQualitySetupUpdateState.CONFIGURED)
                .build();
    }

    public static GitHubCodeQualitySetupUpdateResponse codeQualitySetupUpdateResponse() {
        return GitHubCodeQualitySetupUpdateResponseBuilder.builder()
                .runId(3_000_000_000L)
                .runUrl("run_url")
                .build();
    }

    public static GitHubListFindingsForRepoFilter listFindingsForRepoFilter() {
        return GitHubListFindingsForRepoFilterBuilder.builder()
                .direction(GitHubDirection.ASC)
                .state(GitHubListFindingsForRepoState.OPEN)
                .build();
    }
}
