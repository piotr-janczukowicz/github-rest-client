package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSetCustomLabelsForSelfHostedRunnerForEnterprisePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenLabelsIsNull() {
        final GitHubSetCustomLabelsForSelfHostedRunnerForEnterprisePayloadBuilder builder =
                GitHubSetCustomLabelsForSelfHostedRunnerForEnterprisePayloadBuilder.builder(
                                ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForEnterprisePayload())
                        .labels(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("labels");
    }

    @Test
    void constructor_shouldRefuse_whenLabelsHasTooManyItems() {
        final GitHubSetCustomLabelsForSelfHostedRunnerForEnterprisePayloadBuilder builder =
                GitHubSetCustomLabelsForSelfHostedRunnerForEnterprisePayloadBuilder.builder(
                                ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForEnterprisePayload())
                        .labels(IntStream.rangeClosed(0, 100)
                                .mapToObj(i -> "item-" + i)
                                .toList());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyLabels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubSetCustomLabelsForSelfHostedRunnerForEnterprisePayload value =
                GitHubSetCustomLabelsForSelfHostedRunnerForEnterprisePayloadBuilder.builder(
                                ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForEnterprisePayload())
                        .labels(source)
                        .build();

        source.clear();

        assertThat(value.labels()).isEqualTo(List.of("item-0"));
    }
}
