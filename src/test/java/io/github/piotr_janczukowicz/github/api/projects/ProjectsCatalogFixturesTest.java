package io.github.piotr_janczukowicz.github.api.projects;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectsCatalogFixturesTest {

    @Test
    void addProjectFieldBasic_shouldEqualItsBuilderCopy() {
        final GitHubAddProjectFieldBasic fixture = ProjectsCatalogFixtures.addProjectFieldBasic();

        assertThat(GitHubAddProjectFieldBasicBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void addProjectFieldIssueField_shouldEqualItsBuilderCopy() {
        final GitHubAddProjectFieldIssueField fixture = ProjectsCatalogFixtures.addProjectFieldIssueField();

        assertThat(GitHubAddProjectFieldIssueFieldBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void addProjectFieldIteration_shouldEqualItsBuilderCopy() {
        final GitHubAddProjectFieldIteration fixture = ProjectsCatalogFixtures.addProjectFieldIteration();

        assertThat(GitHubAddProjectFieldIterationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void addProjectFieldSingleSelect_shouldEqualItsBuilderCopy() {
        final GitHubAddProjectFieldSingleSelect fixture = ProjectsCatalogFixtures.addProjectFieldSingleSelect();

        assertThat(GitHubAddProjectFieldSingleSelectBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void addProjectItemPayload_shouldEqualItsBuilderCopy() {
        final GitHubAddProjectItemPayload fixture = ProjectsCatalogFixtures.addProjectItemPayload();

        assertThat(GitHubAddProjectItemPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createDraftItemPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateDraftItemPayload fixture = ProjectsCatalogFixtures.createDraftItemPayload();

        assertThat(GitHubCreateDraftItemPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createProjectViewPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateProjectViewPayload fixture = ProjectsCatalogFixtures.createProjectViewPayload();

        assertThat(GitHubCreateProjectViewPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listProjectItemsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListProjectItemsFilter fixture = ProjectsCatalogFixtures.listProjectItemsFilter();

        assertThat(GitHubListProjectItemsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listProjectViewItemsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListProjectViewItemsFilter fixture = ProjectsCatalogFixtures.listProjectViewItemsFilter();

        assertThat(GitHubListProjectViewItemsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listProjectsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListProjectsFilter fixture = ProjectsCatalogFixtures.listProjectsFilter();

        assertThat(GitHubListProjectsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void project_shouldEqualItsBuilderCopy() {
        final GitHubProject fixture = ProjectsCatalogFixtures.project();

        assertThat(GitHubProjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectField_shouldEqualItsBuilderCopy() {
        final GitHubProjectField fixture = ProjectsCatalogFixtures.projectField();

        assertThat(GitHubProjectFieldBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectFieldConfiguration_shouldEqualItsBuilderCopy() {
        final GitHubProjectFieldConfiguration fixture = ProjectsCatalogFixtures.projectFieldConfiguration();

        assertThat(GitHubProjectFieldConfigurationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void projectFieldIterationConfiguration_shouldEqualItsBuilderCopy() {
        final GitHubProjectFieldIterationConfiguration fixture =
                ProjectsCatalogFixtures.projectFieldIterationConfiguration();

        assertThat(GitHubProjectFieldIterationConfigurationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void projectFieldIterationConfigurationIteration_shouldEqualItsBuilderCopy() {
        final GitHubProjectFieldIterationConfigurationIteration fixture =
                ProjectsCatalogFixtures.projectFieldIterationConfigurationIteration();

        assertThat(GitHubProjectFieldIterationConfigurationIterationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void projectFieldSingleSelectOption_shouldEqualItsBuilderCopy() {
        final GitHubProjectFieldSingleSelectOption fixture = ProjectsCatalogFixtures.projectFieldSingleSelectOption();

        assertThat(GitHubProjectFieldSingleSelectOptionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void projectFormattedText_shouldEqualItsBuilderCopy() {
        final GitHubProjectFormattedText fixture = ProjectsCatalogFixtures.projectFormattedText();

        assertThat(GitHubProjectFormattedTextBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectItem_shouldEqualItsBuilderCopy() {
        final GitHubProjectItem fixture = ProjectsCatalogFixtures.projectItem();

        assertThat(GitHubProjectItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectItemSimple_shouldEqualItsBuilderCopy() {
        final GitHubProjectItemSimple fixture = ProjectsCatalogFixtures.projectItemSimple();

        assertThat(GitHubProjectItemSimpleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectIterationSetting_shouldEqualItsBuilderCopy() {
        final GitHubProjectIterationSetting fixture = ProjectsCatalogFixtures.projectIterationSetting();

        assertThat(GitHubProjectIterationSettingBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void projectSingleSelectOption_shouldEqualItsBuilderCopy() {
        final GitHubProjectSingleSelectOption fixture = ProjectsCatalogFixtures.projectSingleSelectOption();

        assertThat(GitHubProjectSingleSelectOptionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void projectStatusUpdate_shouldEqualItsBuilderCopy() {
        final GitHubProjectStatusUpdate fixture = ProjectsCatalogFixtures.projectStatusUpdate();

        assertThat(GitHubProjectStatusUpdateBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectView_shouldEqualItsBuilderCopy() {
        final GitHubProjectView fixture = ProjectsCatalogFixtures.projectView();

        assertThat(GitHubProjectViewBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void projectViewSort_shouldEqualItsBuilderCopy() {
        final GitHubProjectViewSort fixture = ProjectsCatalogFixtures.projectViewSort();

        assertThat(GitHubProjectViewSortBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateProjectItemFieldPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateProjectItemFieldPayload fixture = ProjectsCatalogFixtures.updateProjectItemFieldPayload();

        assertThat(GitHubUpdateProjectItemFieldPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateProjectItemPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateProjectItemPayload fixture = ProjectsCatalogFixtures.updateProjectItemPayload();

        assertThat(GitHubUpdateProjectItemPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
