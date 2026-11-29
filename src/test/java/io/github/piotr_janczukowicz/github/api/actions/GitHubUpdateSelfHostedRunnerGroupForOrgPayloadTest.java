package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateSelfHostedRunnerGroupForOrgPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubUpdateSelfHostedRunnerGroupForOrgPayloadBuilder builder =
                GitHubUpdateSelfHostedRunnerGroupForOrgPayloadBuilder.builder(
                                ActionsCatalogFixtures.updateSelfHostedRunnerGroupForOrgPayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldCopySelectedWorkflows_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateSelfHostedRunnerGroupForOrgPayload value =
                GitHubUpdateSelfHostedRunnerGroupForOrgPayloadBuilder.builder(
                                ActionsCatalogFixtures.updateSelfHostedRunnerGroupForOrgPayload())
                        .selectedWorkflows(source)
                        .build();

        source.clear();

        assertThat(value.selectedWorkflows()).isEqualTo(List.of("item-0"));
    }
}
