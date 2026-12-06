package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public final class ProjectsCatalogFixtures {

    private ProjectsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubAddProjectFieldBasic addProjectFieldBasic() {
        return GitHubAddProjectFieldBasicBuilder.builder()
                .name("name")
                .dataType(GitHubAddProjectFieldBasicDataType.TEXT)
                .build();
    }

    public static GitHubAddProjectFieldIssueField addProjectFieldIssueField() {
        return GitHubAddProjectFieldIssueFieldBuilder.builder()
                .issueFieldId(3_000_000_000L)
                .build();
    }

    public static GitHubAddProjectFieldIteration addProjectFieldIteration() {
        return GitHubAddProjectFieldIterationBuilder.builder()
                .name("name")
                .dataType(GitHubAddProjectFieldIterationDataType.ITERATION)
                .iterationConfiguration(projectFieldIterationConfiguration())
                .build();
    }

    public static GitHubAddProjectFieldSingleSelect addProjectFieldSingleSelect() {
        return GitHubAddProjectFieldSingleSelectBuilder.builder()
                .name("name")
                .dataType(GitHubAddProjectFieldSingleSelectDataType.SINGLE_SELECT)
                .singleSelectOptions(List.of(projectFieldSingleSelectOption()))
                .build();
    }

    public static GitHubAddProjectItemPayload addProjectItemPayload() {
        return GitHubAddProjectItemPayloadBuilder.builder()
                .type(GitHubProjectItemContentType.ISSUE)
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubCreateDraftItemPayload createDraftItemPayload() {
        return GitHubCreateDraftItemPayloadBuilder.builder()
                .title("title")
                .body("body")
                .build();
    }

    public static GitHubCreateProjectViewPayload createProjectViewPayload() {
        return GitHubCreateProjectViewPayloadBuilder.builder()
                .name("Sprint Board")
                .layout(GitHubProjectViewLayout.TABLE)
                .filter("is:issue is:open")
                .visibleFields(List.of(3_000_000_000L))
                .sortBy(List.of(projectViewSort()))
                .groupBy(List.of(3_000_000_000L))
                .verticalGroupBy(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubListProjectItemsFilter listProjectItemsFilter() {
        return GitHubListProjectItemsFilterBuilder.builder()
                .q("q")
                .fields(List.of("text"))
                .build();
    }

    public static GitHubListProjectViewItemsFilter listProjectViewItemsFilter() {
        return GitHubListProjectViewItemsFilterBuilder.builder()
                .fields(List.of("text"))
                .build();
    }

    public static GitHubListProjectsFilter listProjectsFilter() {
        return GitHubListProjectsFilterBuilder.builder().q("q").build();
    }

    public static GitHubProject project() {
        return GitHubProjectBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .owner(CommonCatalogFixtures.simpleUser())
                .creator(CommonCatalogFixtures.simpleUser())
                .title("title")
                .description("description")
                .isPublic(true)
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .number(1)
                .shortDescription("short_description")
                .deletedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .deletedBy(CommonCatalogFixtures.simpleUser())
                .state(GitHubProjectState.OPEN)
                .latestStatusUpdate(projectStatusUpdate())
                .isTemplate(true)
                .build();
    }

    public static GitHubProjectField projectField() {
        return GitHubProjectFieldBuilder.builder()
                .id(3_000_000_000L)
                .issueFieldId(3_000_000_000L)
                .nodeId("node_id")
                .projectUrl("https://api.github.com/projects/1")
                .name("name")
                .dataType(GitHubProjectFieldDataType.ASSIGNEES)
                .options(List.of(projectSingleSelectOption()))
                .configuration(projectFieldConfiguration())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubProjectFieldConfiguration projectFieldConfiguration() {
        return GitHubProjectFieldConfigurationBuilder.builder()
                .startDay(1)
                .duration(1)
                .iterations(List.of(projectIterationSetting()))
                .build();
    }

    public static GitHubProjectFieldIterationConfiguration projectFieldIterationConfiguration() {
        return GitHubProjectFieldIterationConfigurationBuilder.builder()
                .startDate(LocalDate.parse("2026-01-01"))
                .duration(1)
                .iterations(List.of(projectFieldIterationConfigurationIteration()))
                .build();
    }

    public static GitHubProjectFieldIterationConfigurationIteration projectFieldIterationConfigurationIteration() {
        return GitHubProjectFieldIterationConfigurationIterationBuilder.builder()
                .title("title")
                .startDate(LocalDate.parse("2026-01-01"))
                .duration(1)
                .build();
    }

    public static GitHubProjectFieldSingleSelectOption projectFieldSingleSelectOption() {
        return GitHubProjectFieldSingleSelectOptionBuilder.builder()
                .name("name")
                .color(GitHubProjectFieldSingleSelectColor.BLUE)
                .description("description")
                .build();
    }

    public static GitHubProjectFormattedText projectFormattedText() {
        return GitHubProjectFormattedTextBuilder.builder()
                .raw("raw")
                .html("html")
                .build();
    }

    public static GitHubProjectItem projectItem() {
        return GitHubProjectItemBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .projectUrl("https://api.github.com/users/monalisa/2/projectsV2/3")
                .contentType(GitHubProjectItemContentType.ISSUE)
                .content(Map.of("key", "value"))
                .creator(CommonCatalogFixtures.simpleUser())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .archivedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .itemUrl("https://api.github.com/users/monalisa/2/projectsV2/items/3")
                .fields(List.of(Map.of("key", "value")))
                .build();
    }

    public static GitHubProjectItemSimple projectItemSimple() {
        return GitHubProjectItemSimpleBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .content(CommonCatalogFixtures.issue())
                .contentType(GitHubProjectItemContentType.ISSUE)
                .creator(CommonCatalogFixtures.simpleUser())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .archivedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .projectUrl("project_url")
                .itemUrl("item_url")
                .build();
    }

    public static GitHubProjectIterationSetting projectIterationSetting() {
        return GitHubProjectIterationSettingBuilder.builder()
                .id("id")
                .startDate(LocalDate.parse("2026-01-01"))
                .duration(1)
                .title(projectFormattedText())
                .completed(true)
                .build();
    }

    public static GitHubProjectSingleSelectOption projectSingleSelectOption() {
        return GitHubProjectSingleSelectOptionBuilder.builder()
                .id("id")
                .name(projectFormattedText())
                .description(projectFormattedText())
                .color("color")
                .build();
    }

    public static GitHubProjectStatusUpdate projectStatusUpdate() {
        return GitHubProjectStatusUpdateBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .projectNodeId("project_node_id")
                .creator(CommonCatalogFixtures.simpleUser())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .status(GitHubProjectStatus.INACTIVE)
                .startDate(LocalDate.parse("2026-01-01"))
                .targetDate(LocalDate.parse("2026-01-01"))
                .body("The project is off to a great start!")
                .build();
    }

    public static GitHubProjectView projectView() {
        return GitHubProjectViewBuilder.builder()
                .id(3_000_000_000L)
                .number(1)
                .name("name")
                .layout(GitHubProjectViewLayout.TABLE)
                .nodeId("node_id")
                .projectUrl("https://api.github.com/orgs/octocat/projectsV2/1")
                .htmlUrl("https://github.com/orgs/octocat/projects/1/views/1")
                .creator(CommonCatalogFixtures.simpleUser())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .filter("is:issue is:open")
                .visibleFields(List.of(3_000_000_000L))
                .sortBy(List.of(projectViewSort()))
                .groupBy(List.of(3_000_000_000L))
                .verticalGroupBy(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubProjectViewSort projectViewSort() {
        return GitHubProjectViewSortBuilder.builder()
                .fieldId(3_000_000_000L)
                .direction(GitHubProjectViewSortDirection.ASC)
                .build();
    }

    public static GitHubUpdateProjectItemFieldPayload updateProjectItemFieldPayload() {
        return GitHubUpdateProjectItemFieldPayloadBuilder.builder()
                .id(3_000_000_000L)
                .value(OptionalNull.of(GitHubUpdateProjectItemFieldValue.of("text")))
                .build();
    }

    public static GitHubUpdateProjectItemPayload updateProjectItemPayload() {
        return GitHubUpdateProjectItemPayloadBuilder.builder()
                .fields(List.of(updateProjectItemFieldPayload()))
                .build();
    }
}
