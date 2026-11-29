package io.github.piotr_janczukowicz.github.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateDeploymentPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenRefIsNull() {
        final GitHubCreateDeploymentPayloadBuilder builder = GitHubCreateDeploymentPayloadBuilder.builder(
                        DeploymentsCatalogFixtures.createDeploymentPayload())
                .ref(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("ref");
    }

    @Test
    void constructor_shouldCopyRequiredContexts_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCreateDeploymentPayload value = GitHubCreateDeploymentPayloadBuilder.builder(
                        DeploymentsCatalogFixtures.createDeploymentPayload())
                .requiredContexts(source)
                .build();

        source.clear();

        assertThat(value.requiredContexts()).isEqualTo(List.of("item-0"));
    }
}
