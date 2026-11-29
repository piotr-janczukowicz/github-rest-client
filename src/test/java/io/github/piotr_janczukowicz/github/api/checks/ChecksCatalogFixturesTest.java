package io.github.piotr_janczukowicz.github.api.checks;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ChecksCatalogFixturesTest {

    @Test
    void checkAnnotation_shouldEqualItsBuilderCopy() {
        final GitHubCheckAnnotation fixture = ChecksCatalogFixtures.checkAnnotation();

        assertThat(GitHubCheckAnnotationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void checkRun_shouldEqualItsBuilderCopy() {
        final GitHubCheckRun fixture = ChecksCatalogFixtures.checkRun();

        assertThat(GitHubCheckRunBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void checkRunCheckSuite_shouldEqualItsBuilderCopy() {
        final GitHubCheckRunCheckSuite fixture = ChecksCatalogFixtures.checkRunCheckSuite();

        assertThat(GitHubCheckRunCheckSuiteBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void checkRunOutput_shouldEqualItsBuilderCopy() {
        final GitHubCheckRunOutput fixture = ChecksCatalogFixtures.checkRunOutput();

        assertThat(GitHubCheckRunOutputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void checkRunsPage_shouldEqualItsBuilderCopy() {
        final GitHubCheckRunsPage fixture = ChecksCatalogFixtures.checkRunsPage();

        assertThat(GitHubCheckRunsPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void checkSuite_shouldEqualItsBuilderCopy() {
        final GitHubCheckSuite fixture = ChecksCatalogFixtures.checkSuite();

        assertThat(GitHubCheckSuiteBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void checkSuiteAutoTriggerCheck_shouldEqualItsBuilderCopy() {
        final GitHubCheckSuiteAutoTriggerCheck fixture = ChecksCatalogFixtures.checkSuiteAutoTriggerCheck();

        assertThat(GitHubCheckSuiteAutoTriggerCheckBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void checkSuitePreference_shouldEqualItsBuilderCopy() {
        final GitHubCheckSuitePreference fixture = ChecksCatalogFixtures.checkSuitePreference();

        assertThat(GitHubCheckSuitePreferenceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void checkSuitePreferences_shouldEqualItsBuilderCopy() {
        final GitHubCheckSuitePreferences fixture = ChecksCatalogFixtures.checkSuitePreferences();

        assertThat(GitHubCheckSuitePreferencesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void checkSuitesPage_shouldEqualItsBuilderCopy() {
        final GitHubCheckSuitesPage fixture = ChecksCatalogFixtures.checkSuitesPage();

        assertThat(GitHubCheckSuitesPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createCheckRunAction_shouldEqualItsBuilderCopy() {
        final GitHubCreateCheckRunAction fixture = ChecksCatalogFixtures.createCheckRunAction();

        assertThat(GitHubCreateCheckRunActionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createCheckRunAnnotation_shouldEqualItsBuilderCopy() {
        final GitHubCreateCheckRunAnnotation fixture = ChecksCatalogFixtures.createCheckRunAnnotation();

        assertThat(GitHubCreateCheckRunAnnotationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createCheckRunImage_shouldEqualItsBuilderCopy() {
        final GitHubCreateCheckRunImage fixture = ChecksCatalogFixtures.createCheckRunImage();

        assertThat(GitHubCreateCheckRunImageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createCheckRunOutput_shouldEqualItsBuilderCopy() {
        final GitHubCreateCheckRunOutput fixture = ChecksCatalogFixtures.createCheckRunOutput();

        assertThat(GitHubCreateCheckRunOutputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createCheckRunPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateCheckRunPayload fixture = ChecksCatalogFixtures.createCheckRunPayload();

        assertThat(GitHubCreateCheckRunPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createSuitePayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateSuitePayload fixture = ChecksCatalogFixtures.createSuitePayload();

        assertThat(GitHubCreateSuitePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deploymentSimple_shouldEqualItsBuilderCopy() {
        final GitHubDeploymentSimple fixture = ChecksCatalogFixtures.deploymentSimple();

        assertThat(GitHubDeploymentSimpleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listForRefFilter_shouldEqualItsBuilderCopy() {
        final GitHubListForRefFilter fixture = ChecksCatalogFixtures.listForRefFilter();

        assertThat(GitHubListForRefFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listForSuiteFilter_shouldEqualItsBuilderCopy() {
        final GitHubListForSuiteFilter fixture = ChecksCatalogFixtures.listForSuiteFilter();

        assertThat(GitHubListForSuiteFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listSuitesForRefFilter_shouldEqualItsBuilderCopy() {
        final GitHubListSuitesForRefFilter fixture = ChecksCatalogFixtures.listSuitesForRefFilter();

        assertThat(GitHubListSuitesForRefFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void setSuitesPreferencesAutoTriggerCheck_shouldEqualItsBuilderCopy() {
        final GitHubSetSuitesPreferencesAutoTriggerCheck fixture =
                ChecksCatalogFixtures.setSuitesPreferencesAutoTriggerCheck();

        assertThat(GitHubSetSuitesPreferencesAutoTriggerCheckBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setSuitesPreferencesPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetSuitesPreferencesPayload fixture = ChecksCatalogFixtures.setSuitesPreferencesPayload();

        assertThat(GitHubSetSuitesPreferencesPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateCheckRunAction_shouldEqualItsBuilderCopy() {
        final GitHubUpdateCheckRunAction fixture = ChecksCatalogFixtures.updateCheckRunAction();

        assertThat(GitHubUpdateCheckRunActionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateCheckRunAnnotation_shouldEqualItsBuilderCopy() {
        final GitHubUpdateCheckRunAnnotation fixture = ChecksCatalogFixtures.updateCheckRunAnnotation();

        assertThat(GitHubUpdateCheckRunAnnotationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateCheckRunImage_shouldEqualItsBuilderCopy() {
        final GitHubUpdateCheckRunImage fixture = ChecksCatalogFixtures.updateCheckRunImage();

        assertThat(GitHubUpdateCheckRunImageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateCheckRunOutput_shouldEqualItsBuilderCopy() {
        final GitHubUpdateCheckRunOutput fixture = ChecksCatalogFixtures.updateCheckRunOutput();

        assertThat(GitHubUpdateCheckRunOutputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateCheckRunPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateCheckRunPayload fixture = ChecksCatalogFixtures.updateCheckRunPayload();

        assertThat(GitHubUpdateCheckRunPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
