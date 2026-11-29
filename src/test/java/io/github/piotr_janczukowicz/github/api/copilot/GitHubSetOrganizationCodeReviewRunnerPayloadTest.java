package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSetOrganizationCodeReviewRunnerPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenRunnerTypeIsNull() {
        final GitHubSetOrganizationCodeReviewRunnerPayloadBuilder builder =
                GitHubSetOrganizationCodeReviewRunnerPayloadBuilder.builder(
                                CopilotCatalogFixtures.setOrganizationCodeReviewRunnerPayload())
                        .runnerType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("runnerType");
    }

    @Test
    void constructor_shouldCopyRunnerLabels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubSetOrganizationCodeReviewRunnerPayload value =
                GitHubSetOrganizationCodeReviewRunnerPayloadBuilder.builder(
                                CopilotCatalogFixtures.setOrganizationCodeReviewRunnerPayload())
                        .runnerLabels(OptionalNull.of(source))
                        .build();

        source.clear();

        assertThat(value.runnerLabels()).isEqualTo(OptionalNull.of(List.of("item-0")));
    }

    @Test
    void constructor_shouldKeepRunnerLabelsCleared_whenRunnerLabelsIsOfNull() {
        final GitHubSetOrganizationCodeReviewRunnerPayload value =
                GitHubSetOrganizationCodeReviewRunnerPayloadBuilder.builder(
                                CopilotCatalogFixtures.setOrganizationCodeReviewRunnerPayload())
                        .runnerLabels(OptionalNull.ofNull())
                        .build();

        assertThat(value.runnerLabels()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void constructor_shouldLeaveRunnerLabelsNull_whenRunnerLabelsIsNull() {
        final GitHubSetOrganizationCodeReviewRunnerPayload value =
                GitHubSetOrganizationCodeReviewRunnerPayloadBuilder.builder(
                                CopilotCatalogFixtures.setOrganizationCodeReviewRunnerPayload())
                        .runnerLabels(null)
                        .build();

        assertThat(value.runnerLabels()).isNull();
    }
}
