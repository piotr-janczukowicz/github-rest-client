package io.github.piotr_janczukowicz.github.api.checks;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ChecksCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCheckAnnotationIsCopied() {
        final GitHubCheckAnnotation fixture = ChecksCatalogFixtures.checkAnnotation();

        assertThat(GitHubCheckAnnotationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCheckRunIsCopied() {
        final GitHubCheckRun fixture = ChecksCatalogFixtures.checkRun();

        assertThat(GitHubCheckRunBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCheckRunCheckSuiteIsCopied() {
        final GitHubCheckRunCheckSuite fixture = ChecksCatalogFixtures.checkRunCheckSuite();

        assertThat(GitHubCheckRunCheckSuiteBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCheckRunOutputIsCopied() {
        final GitHubCheckRunOutput fixture = ChecksCatalogFixtures.checkRunOutput();

        assertThat(GitHubCheckRunOutputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCheckRunsPageIsCopied() {
        final GitHubCheckRunsPage fixture = ChecksCatalogFixtures.checkRunsPage();

        assertThat(GitHubCheckRunsPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCheckSuiteIsCopied() {
        final GitHubCheckSuite fixture = ChecksCatalogFixtures.checkSuite();

        assertThat(GitHubCheckSuiteBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCheckSuiteAutoTriggerCheckIsCopied() {
        final GitHubCheckSuiteAutoTriggerCheck fixture = ChecksCatalogFixtures.checkSuiteAutoTriggerCheck();

        assertThat(GitHubCheckSuiteAutoTriggerCheckBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCheckSuitePreferenceIsCopied() {
        final GitHubCheckSuitePreference fixture = ChecksCatalogFixtures.checkSuitePreference();

        assertThat(GitHubCheckSuitePreferenceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCheckSuitePreferencesIsCopied() {
        final GitHubCheckSuitePreferences fixture = ChecksCatalogFixtures.checkSuitePreferences();

        assertThat(GitHubCheckSuitePreferencesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCheckSuitesPageIsCopied() {
        final GitHubCheckSuitesPage fixture = ChecksCatalogFixtures.checkSuitesPage();

        assertThat(GitHubCheckSuitesPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCheckRunActionIsCopied() {
        final GitHubCreateCheckRunAction fixture = ChecksCatalogFixtures.createCheckRunAction();

        assertThat(GitHubCreateCheckRunActionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCheckRunAnnotationIsCopied() {
        final GitHubCreateCheckRunAnnotation fixture = ChecksCatalogFixtures.createCheckRunAnnotation();

        assertThat(GitHubCreateCheckRunAnnotationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCheckRunImageIsCopied() {
        final GitHubCreateCheckRunImage fixture = ChecksCatalogFixtures.createCheckRunImage();

        assertThat(GitHubCreateCheckRunImageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCheckRunOutputIsCopied() {
        final GitHubCreateCheckRunOutput fixture = ChecksCatalogFixtures.createCheckRunOutput();

        assertThat(GitHubCreateCheckRunOutputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCheckRunPayloadIsCopied() {
        final GitHubCreateCheckRunPayload fixture = ChecksCatalogFixtures.createCheckRunPayload();

        assertThat(GitHubCreateCheckRunPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateSuitePayloadIsCopied() {
        final GitHubCreateSuitePayload fixture = ChecksCatalogFixtures.createSuitePayload();

        assertThat(GitHubCreateSuitePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentSimpleIsCopied() {
        final GitHubDeploymentSimple fixture = ChecksCatalogFixtures.deploymentSimple();

        assertThat(GitHubDeploymentSimpleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListCheckRunsForRefFilterIsCopied() {
        final GitHubListCheckRunsForRefFilter fixture = ChecksCatalogFixtures.listCheckRunsForRefFilter();

        assertThat(GitHubListCheckRunsForRefFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListCheckRunsForSuiteFilterIsCopied() {
        final GitHubListCheckRunsForSuiteFilter fixture = ChecksCatalogFixtures.listCheckRunsForSuiteFilter();

        assertThat(GitHubListCheckRunsForSuiteFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListSuitesForRefFilterIsCopied() {
        final GitHubListSuitesForRefFilter fixture = ChecksCatalogFixtures.listSuitesForRefFilter();

        assertThat(GitHubListSuitesForRefFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetCheckSuitePreferencesPayloadIsCopied() {
        final GitHubSetCheckSuitePreferencesPayload fixture = ChecksCatalogFixtures.setCheckSuitePreferencesPayload();

        assertThat(GitHubSetCheckSuitePreferencesPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetSuitesPreferencesAutoTriggerCheckIsCopied() {
        final GitHubSetSuitesPreferencesAutoTriggerCheck fixture =
                ChecksCatalogFixtures.setSuitesPreferencesAutoTriggerCheck();

        assertThat(GitHubSetSuitesPreferencesAutoTriggerCheckBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateCheckRunActionIsCopied() {
        final GitHubUpdateCheckRunAction fixture = ChecksCatalogFixtures.updateCheckRunAction();

        assertThat(GitHubUpdateCheckRunActionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateCheckRunAnnotationIsCopied() {
        final GitHubUpdateCheckRunAnnotation fixture = ChecksCatalogFixtures.updateCheckRunAnnotation();

        assertThat(GitHubUpdateCheckRunAnnotationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateCheckRunImageIsCopied() {
        final GitHubUpdateCheckRunImage fixture = ChecksCatalogFixtures.updateCheckRunImage();

        assertThat(GitHubUpdateCheckRunImageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateCheckRunOutputIsCopied() {
        final GitHubUpdateCheckRunOutput fixture = ChecksCatalogFixtures.updateCheckRunOutput();

        assertThat(GitHubUpdateCheckRunOutputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateCheckRunPayloadIsCopied() {
        final GitHubUpdateCheckRunPayload fixture = ChecksCatalogFixtures.updateCheckRunPayload();

        assertThat(GitHubUpdateCheckRunPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
