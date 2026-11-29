package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateSelfHostedRunnerGroupForEnterprisePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubCreateSelfHostedRunnerGroupForEnterprisePayloadBuilder builder =
                GitHubCreateSelfHostedRunnerGroupForEnterprisePayloadBuilder.builder(
                                ActionsCatalogFixtures.createSelfHostedRunnerGroupForEnterprisePayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldCopySelectedOrganizationIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubCreateSelfHostedRunnerGroupForEnterprisePayload value =
                GitHubCreateSelfHostedRunnerGroupForEnterprisePayloadBuilder.builder(
                                ActionsCatalogFixtures.createSelfHostedRunnerGroupForEnterprisePayload())
                        .selectedOrganizationIds(source)
                        .build();

        source.clear();

        assertThat(value.selectedOrganizationIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyRunners_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubCreateSelfHostedRunnerGroupForEnterprisePayload value =
                GitHubCreateSelfHostedRunnerGroupForEnterprisePayloadBuilder.builder(
                                ActionsCatalogFixtures.createSelfHostedRunnerGroupForEnterprisePayload())
                        .runners(source)
                        .build();

        source.clear();

        assertThat(value.runners()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopySelectedWorkflows_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCreateSelfHostedRunnerGroupForEnterprisePayload value =
                GitHubCreateSelfHostedRunnerGroupForEnterprisePayloadBuilder.builder(
                                ActionsCatalogFixtures.createSelfHostedRunnerGroupForEnterprisePayload())
                        .selectedWorkflows(source)
                        .build();

        source.clear();

        assertThat(value.selectedWorkflows()).isEqualTo(List.of("item-0"));
    }
}
