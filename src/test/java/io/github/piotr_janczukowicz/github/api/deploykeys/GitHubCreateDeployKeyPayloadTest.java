package io.github.piotr_janczukowicz.github.api.deploykeys;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateDeployKeyPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenKeyIsNull() {
        final GitHubCreateDeployKeyPayloadBuilder builder = GitHubCreateDeployKeyPayloadBuilder.builder(
                        DeployKeysCatalogFixtures.createDeployKeyPayload())
                .key(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("key");
    }
}
