package io.github.piotr_janczukowicz.github.api.deploykeys;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DeployKeysCatalogFixturesTest {

    @Test
    void createDeployKeyPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateDeployKeyPayload fixture = DeployKeysCatalogFixtures.createDeployKeyPayload();

        assertThat(GitHubCreateDeployKeyPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deployKey_shouldEqualItsBuilderCopy() {
        final GitHubDeployKey fixture = DeployKeysCatalogFixtures.deployKey();

        assertThat(GitHubDeployKeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
