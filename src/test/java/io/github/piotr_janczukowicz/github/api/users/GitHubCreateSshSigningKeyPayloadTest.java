package io.github.piotr_janczukowicz.github.api.users;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateSshSigningKeyPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenKeyIsNull() {
        final GitHubCreateSshSigningKeyPayloadBuilder builder = GitHubCreateSshSigningKeyPayloadBuilder.builder(
                        UsersCatalogFixtures.createSshSigningKeyPayload())
                .key(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("key");
    }

    @Test
    void constructor_shouldRefuse_whenKeyDoesNotMatchThePattern() {
        final GitHubCreateSshSigningKeyPayloadBuilder builder = GitHubCreateSshSigningKeyPayloadBuilder.builder(
                        UsersCatalogFixtures.createSshSigningKeyPayload())
                .key("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("key");
    }
}
