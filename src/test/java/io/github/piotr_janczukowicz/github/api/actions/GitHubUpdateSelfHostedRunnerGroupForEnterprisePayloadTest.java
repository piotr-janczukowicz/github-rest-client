package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateSelfHostedRunnerGroupForEnterprisePayloadTest {

    @Test
    void constructor_shouldCopySelectedWorkflows_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateSelfHostedRunnerGroupForEnterprisePayload value =
                GitHubUpdateSelfHostedRunnerGroupForEnterprisePayloadBuilder.builder(
                                ActionsCatalogFixtures.updateSelfHostedRunnerGroupForEnterprisePayload())
                        .selectedWorkflows(source)
                        .build();

        source.clear();

        assertThat(value.selectedWorkflows()).isEqualTo(List.of("item-0"));
    }
}
