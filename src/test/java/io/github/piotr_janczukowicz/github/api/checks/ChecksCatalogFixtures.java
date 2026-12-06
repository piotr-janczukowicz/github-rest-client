package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubCheckSuiteConclusion;
import io.github.piotr_janczukowicz.github.api.common.GitHubCheckSuiteStatus;
import java.time.Instant;
import java.util.List;

public final class ChecksCatalogFixtures {

    private ChecksCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubCheckAnnotation checkAnnotation() {
        return GitHubCheckAnnotationBuilder.builder()
                .path("README.md")
                .startLine(1)
                .endLine(1)
                .startColumn(1)
                .endColumn(1)
                .annotationLevel("warning")
                .title("Spell Checker")
                .message("Check your spelling for 'banaas'.")
                .rawDetails("Do you mean 'bananas' or 'banana'?")
                .blobHref("blob_href")
                .build();
    }

    public static GitHubCheckRun checkRun() {
        return GitHubCheckRunBuilder.builder()
                .id(3_000_000_000L)
                .headSha("009b8a3a9ccbb128af87f9b1c0f4c62e8a304f6d")
                .nodeId("MDg6Q2hlY2tSdW40")
                .externalId("42")
                .url("https://api.github.com/repos/github/hello-world/check-runs/4")
                .htmlUrl("https://github.com/github/hello-world/runs/4")
                .detailsUrl("https://example.com")
                .status(GitHubCheckRunStatus.QUEUED)
                .conclusion(GitHubCheckRunConclusion.SUCCESS)
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .completedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .output(checkRunOutput())
                .name("test-coverage")
                .checkSuite(checkRunCheckSuite())
                .app(CommonCatalogFixtures.integration())
                .pullRequests(List.of(CommonCatalogFixtures.pullRequestMinimal()))
                .deployment(deploymentSimple())
                .build();
    }

    public static GitHubCheckRunCheckSuite checkRunCheckSuite() {
        return GitHubCheckRunCheckSuiteBuilder.builder().id(3_000_000_000L).build();
    }

    public static GitHubCheckRunOutput checkRunOutput() {
        return GitHubCheckRunOutputBuilder.builder()
                .title("title")
                .summary("summary")
                .text("text")
                .annotationsCount(1)
                .annotationsUrl("annotations_url")
                .build();
    }

    public static GitHubCheckRunsPage checkRunsPage() {
        return GitHubCheckRunsPageBuilder.builder()
                .totalCount(1)
                .checkRuns(List.of(checkRun()))
                .build();
    }

    public static GitHubCheckSuite checkSuite() {
        return GitHubCheckSuiteBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDEwOkNoZWNrU3VpdGU1")
                .headBranch("master")
                .headSha("009b8a3a9ccbb128af87f9b1c0f4c62e8a304f6d")
                .status(GitHubCheckSuiteStatus.QUEUED)
                .conclusion(GitHubCheckSuiteConclusion.SUCCESS)
                .url("https://api.github.com/repos/github/hello-world/check-suites/5")
                .before("146e867f55c26428e5f9fade55a9bbf5e95a7912")
                .after("d6fde92930d4715a2b49857d24b940956b26d2d3")
                .pullRequests(List.of(CommonCatalogFixtures.pullRequestMinimal()))
                .app(CommonCatalogFixtures.integration())
                .repository(CommonCatalogFixtures.minimalRepository())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .headCommit(CommonCatalogFixtures.simpleCommit())
                .latestCheckRunsCount(1)
                .checkRunsUrl("check_runs_url")
                .rerequestable(true)
                .runsRerequestable(true)
                .build();
    }

    public static GitHubCheckSuiteAutoTriggerCheck checkSuiteAutoTriggerCheck() {
        return GitHubCheckSuiteAutoTriggerCheckBuilder.builder()
                .appId(3_000_000_000L)
                .setting(true)
                .build();
    }

    public static GitHubCheckSuitePreference checkSuitePreference() {
        return GitHubCheckSuitePreferenceBuilder.builder()
                .preferences(checkSuitePreferences())
                .repository(CommonCatalogFixtures.minimalRepository())
                .build();
    }

    public static GitHubCheckSuitePreferences checkSuitePreferences() {
        return GitHubCheckSuitePreferencesBuilder.builder()
                .autoTriggerChecks(List.of(checkSuiteAutoTriggerCheck()))
                .build();
    }

    public static GitHubCheckSuitesPage checkSuitesPage() {
        return GitHubCheckSuitesPageBuilder.builder()
                .totalCount(1)
                .checkSuites(List.of(checkSuite()))
                .build();
    }

    public static GitHubCreateCheckRunAction createCheckRunAction() {
        return GitHubCreateCheckRunActionBuilder.builder()
                .label("label")
                .description("description")
                .identifier("identifier")
                .build();
    }

    public static GitHubCreateCheckRunAnnotation createCheckRunAnnotation() {
        return GitHubCreateCheckRunAnnotationBuilder.builder()
                .path("path")
                .startLine(1)
                .endLine(1)
                .startColumn(1)
                .endColumn(1)
                .annotationLevel(GitHubCreateCheckRunAnnotationLevel.NOTICE)
                .message("message")
                .title("title")
                .rawDetails("raw_details")
                .build();
    }

    public static GitHubCreateCheckRunImage createCheckRunImage() {
        return GitHubCreateCheckRunImageBuilder.builder()
                .alt("alt")
                .imageUrl("image_url")
                .caption("caption")
                .build();
    }

    public static GitHubCreateCheckRunOutput createCheckRunOutput() {
        return GitHubCreateCheckRunOutputBuilder.builder()
                .title("title")
                .summary("summary")
                .text("text")
                .annotations(List.of(createCheckRunAnnotation()))
                .images(List.of(createCheckRunImage()))
                .build();
    }

    public static GitHubCreateCheckRunPayload createCheckRunPayload() {
        return GitHubCreateCheckRunPayloadBuilder.builder()
                .name("name")
                .headSha("head_sha")
                .detailsUrl("details_url")
                .externalId("external_id")
                .status(GitHubCreateCheckRunStatus.QUEUED)
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .conclusion(GitHubCreateCheckRunConclusion.ACTION_REQUIRED)
                .completedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .output(createCheckRunOutput())
                .actions(List.of(createCheckRunAction()))
                .build();
    }

    public static GitHubCreateSuitePayload createSuitePayload() {
        return GitHubCreateSuitePayloadBuilder.builder().headSha("head_sha").build();
    }

    public static GitHubDeploymentSimple deploymentSimple() {
        return GitHubDeploymentSimpleBuilder.builder()
                .url("https://api.github.com/repos/octocat/example/deployments/1")
                .id(3_000_000_000L)
                .nodeId("MDEwOkRlcGxveW1lbnQx")
                .task("deploy")
                .originalEnvironment("staging")
                .environment("production")
                .description("Deploy request from hubot")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .statusesUrl("https://api.github.com/repos/octocat/example/deployments/1/statuses")
                .repositoryUrl("https://api.github.com/repos/octocat/example")
                .transientEnvironment(true)
                .productionEnvironment(true)
                .performedViaGithubApp(CommonCatalogFixtures.integration())
                .build();
    }

    public static GitHubListCheckRunsForRefFilter listCheckRunsForRefFilter() {
        return GitHubListCheckRunsForRefFilterBuilder.builder()
                .checkName("check_name")
                .status(GitHubCheckRunQueryStatus.QUEUED)
                .filter(GitHubCheckRunFilterMode.LATEST)
                .appId(3_000_000_000L)
                .build();
    }

    public static GitHubListCheckRunsForSuiteFilter listCheckRunsForSuiteFilter() {
        return GitHubListCheckRunsForSuiteFilterBuilder.builder()
                .checkName("check_name")
                .status(GitHubCheckRunQueryStatus.QUEUED)
                .filter(GitHubCheckRunFilterMode.LATEST)
                .build();
    }

    public static GitHubListSuitesForRefFilter listSuitesForRefFilter() {
        return GitHubListSuitesForRefFilterBuilder.builder()
                .appId(3_000_000_000L)
                .checkName("check_name")
                .build();
    }

    public static GitHubSetCheckSuitePreferencesPayload setCheckSuitePreferencesPayload() {
        return GitHubSetCheckSuitePreferencesPayloadBuilder.builder()
                .autoTriggerChecks(List.of(setSuitesPreferencesAutoTriggerCheck()))
                .build();
    }

    public static GitHubSetSuitesPreferencesAutoTriggerCheck setSuitesPreferencesAutoTriggerCheck() {
        return GitHubSetSuitesPreferencesAutoTriggerCheckBuilder.builder()
                .appId(3_000_000_000L)
                .setting(true)
                .build();
    }

    public static GitHubUpdateCheckRunAction updateCheckRunAction() {
        return GitHubUpdateCheckRunActionBuilder.builder()
                .label("label")
                .description("description")
                .identifier("identifier")
                .build();
    }

    public static GitHubUpdateCheckRunAnnotation updateCheckRunAnnotation() {
        return GitHubUpdateCheckRunAnnotationBuilder.builder()
                .path("path")
                .startLine(1)
                .endLine(1)
                .startColumn(1)
                .endColumn(1)
                .annotationLevel(GitHubUpdateCheckRunAnnotationLevel.NOTICE)
                .message("message")
                .title("title")
                .rawDetails("raw_details")
                .build();
    }

    public static GitHubUpdateCheckRunImage updateCheckRunImage() {
        return GitHubUpdateCheckRunImageBuilder.builder()
                .alt("alt")
                .imageUrl("image_url")
                .caption("caption")
                .build();
    }

    public static GitHubUpdateCheckRunOutput updateCheckRunOutput() {
        return GitHubUpdateCheckRunOutputBuilder.builder()
                .title("title")
                .summary("summary")
                .text("text")
                .annotations(List.of(updateCheckRunAnnotation()))
                .images(List.of(updateCheckRunImage()))
                .build();
    }

    public static GitHubUpdateCheckRunPayload updateCheckRunPayload() {
        return GitHubUpdateCheckRunPayloadBuilder.builder()
                .name("name")
                .detailsUrl("details_url")
                .externalId("external_id")
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .status(GitHubUpdateCheckRunStatus.QUEUED)
                .conclusion(GitHubUpdateCheckRunConclusion.ACTION_REQUIRED)
                .completedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .output(updateCheckRunOutput())
                .actions(List.of(updateCheckRunAction()))
                .build();
    }
}
