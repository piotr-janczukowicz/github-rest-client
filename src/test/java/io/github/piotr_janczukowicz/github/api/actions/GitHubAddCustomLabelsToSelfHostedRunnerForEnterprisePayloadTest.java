package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAddCustomLabelsToSelfHostedRunnerForEnterprisePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenLabelsIsNull() {
        final GitHubAddCustomLabelsToSelfHostedRunnerForEnterprisePayloadBuilder builder =
                GitHubAddCustomLabelsToSelfHostedRunnerForEnterprisePayloadBuilder.builder(
                                ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForEnterprisePayload())
                        .labels(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("labels");
    }

    @Test
    void constructor_shouldRefuse_whenLabelsHasTooFewItems() {
        final GitHubAddCustomLabelsToSelfHostedRunnerForEnterprisePayloadBuilder builder =
                GitHubAddCustomLabelsToSelfHostedRunnerForEnterprisePayloadBuilder.builder(
                                ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForEnterprisePayload())
                        .labels(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenLabelsHasTooManyItems() {
        final GitHubAddCustomLabelsToSelfHostedRunnerForEnterprisePayloadBuilder builder =
                GitHubAddCustomLabelsToSelfHostedRunnerForEnterprisePayloadBuilder.builder(
                                ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForEnterprisePayload())
                        .labels(IntStream.rangeClosed(0, 100)
                                .mapToObj(i -> "item-" + i)
                                .toList());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyLabels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubAddCustomLabelsToSelfHostedRunnerForEnterprisePayload value =
                GitHubAddCustomLabelsToSelfHostedRunnerForEnterprisePayloadBuilder.builder(
                                ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForEnterprisePayload())
                        .labels(source)
                        .build();

        source.clear();

        assertThat(value.labels()).isEqualTo(List.of("item-0"));
    }
}
