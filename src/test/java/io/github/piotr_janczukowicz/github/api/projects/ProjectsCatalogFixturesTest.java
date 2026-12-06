package io.github.piotr_janczukowicz.github.api.projects;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAddProjectFieldBasicIsCopied() {
        final GitHubAddProjectFieldBasic fixture = ProjectsCatalogFixtures.addProjectFieldBasic();

        assertThat(GitHubAddProjectFieldBasicBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddProjectFieldIssueFieldIsCopied() {
        final GitHubAddProjectFieldIssueField fixture = ProjectsCatalogFixtures.addProjectFieldIssueField();

        assertThat(GitHubAddProjectFieldIssueFieldBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddProjectFieldIterationIsCopied() {
        final GitHubAddProjectFieldIteration fixture = ProjectsCatalogFixtures.addProjectFieldIteration();

        assertThat(GitHubAddProjectFieldIterationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddProjectFieldSingleSelectIsCopied() {
        final GitHubAddProjectFieldSingleSelect fixture = ProjectsCatalogFixtures.addProjectFieldSingleSelect();

        assertThat(GitHubAddProjectFieldSingleSelectBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddProjectItemPayloadIsCopied() {
        final GitHubAddProjectItemPayload fixture = ProjectsCatalogFixtures.addProjectItemPayload();

        assertThat(GitHubAddProjectItemPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateDraftItemPayloadIsCopied() {
        final GitHubCreateDraftItemPayload fixture = ProjectsCatalogFixtures.createDraftItemPayload();

        assertThat(GitHubCreateDraftItemPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateProjectViewPayloadIsCopied() {
        final GitHubCreateProjectViewPayload fixture = ProjectsCatalogFixtures.createProjectViewPayload();

        assertThat(GitHubCreateProjectViewPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListProjectItemsFilterIsCopied() {
        final GitHubListProjectItemsFilter fixture = ProjectsCatalogFixtures.listProjectItemsFilter();

        assertThat(GitHubListProjectItemsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListProjectViewItemsFilterIsCopied() {
        final GitHubListProjectViewItemsFilter fixture = ProjectsCatalogFixtures.listProjectViewItemsFilter();

        assertThat(GitHubListProjectViewItemsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListProjectsFilterIsCopied() {
        final GitHubListProjectsFilter fixture = ProjectsCatalogFixtures.listProjectsFilter();

        assertThat(GitHubListProjectsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIsCopied() {
        final GitHubProject fixture = ProjectsCatalogFixtures.project();

        assertThat(GitHubProjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectFieldIsCopied() {
        final GitHubProjectField fixture = ProjectsCatalogFixtures.projectField();

        assertThat(GitHubProjectFieldBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectFieldConfigurationIsCopied() {
        final GitHubProjectFieldConfiguration fixture = ProjectsCatalogFixtures.projectFieldConfiguration();

        assertThat(GitHubProjectFieldConfigurationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectFieldIterationConfigurationIsCopied() {
        final GitHubProjectFieldIterationConfiguration fixture =
                ProjectsCatalogFixtures.projectFieldIterationConfiguration();

        assertThat(GitHubProjectFieldIterationConfigurationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectFieldIterationConfigurationIterationIsCopied() {
        final GitHubProjectFieldIterationConfigurationIteration fixture =
                ProjectsCatalogFixtures.projectFieldIterationConfigurationIteration();

        assertThat(GitHubProjectFieldIterationConfigurationIterationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectFieldSingleSelectOptionIsCopied() {
        final GitHubProjectFieldSingleSelectOption fixture = ProjectsCatalogFixtures.projectFieldSingleSelectOption();

        assertThat(GitHubProjectFieldSingleSelectOptionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectFormattedTextIsCopied() {
        final GitHubProjectFormattedText fixture = ProjectsCatalogFixtures.projectFormattedText();

        assertThat(GitHubProjectFormattedTextBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectItemIsCopied() {
        final GitHubProjectItem fixture = ProjectsCatalogFixtures.projectItem();

        assertThat(GitHubProjectItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectItemSimpleIsCopied() {
        final GitHubProjectItemSimple fixture = ProjectsCatalogFixtures.projectItemSimple();

        assertThat(GitHubProjectItemSimpleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIterationSettingIsCopied() {
        final GitHubProjectIterationSetting fixture = ProjectsCatalogFixtures.projectIterationSetting();

        assertThat(GitHubProjectIterationSettingBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSingleSelectOptionIsCopied() {
        final GitHubProjectSingleSelectOption fixture = ProjectsCatalogFixtures.projectSingleSelectOption();

        assertThat(GitHubProjectSingleSelectOptionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectStatusUpdateIsCopied() {
        final GitHubProjectStatusUpdate fixture = ProjectsCatalogFixtures.projectStatusUpdate();

        assertThat(GitHubProjectStatusUpdateBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectViewIsCopied() {
        final GitHubProjectView fixture = ProjectsCatalogFixtures.projectView();

        assertThat(GitHubProjectViewBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectViewSortIsCopied() {
        final GitHubProjectViewSort fixture = ProjectsCatalogFixtures.projectViewSort();

        assertThat(GitHubProjectViewSortBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateProjectItemFieldPayloadIsCopied() {
        final GitHubUpdateProjectItemFieldPayload fixture = ProjectsCatalogFixtures.updateProjectItemFieldPayload();

        assertThat(GitHubUpdateProjectItemFieldPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateProjectItemPayloadIsCopied() {
        final GitHubUpdateProjectItemPayload fixture = ProjectsCatalogFixtures.updateProjectItemPayload();

        assertThat(GitHubUpdateProjectItemPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
