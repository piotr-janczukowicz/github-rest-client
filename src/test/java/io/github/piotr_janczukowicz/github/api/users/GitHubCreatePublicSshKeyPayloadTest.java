package io.github.piotr_janczukowicz.github.api.users;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreatePublicSshKeyPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenKeyIsNull() {
        final GitHubCreatePublicSshKeyPayloadBuilder builder = GitHubCreatePublicSshKeyPayloadBuilder.builder(
                        UsersCatalogFixtures.createPublicSshKeyPayload())
                .key(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("key");
    }

    @Test
    void constructor_shouldRefuse_whenKeyDoesNotMatchThePattern() {
        final GitHubCreatePublicSshKeyPayloadBuilder builder = GitHubCreatePublicSshKeyPayloadBuilder.builder(
                        UsersCatalogFixtures.createPublicSshKeyPayload())
                .key("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("key");
    }
}
