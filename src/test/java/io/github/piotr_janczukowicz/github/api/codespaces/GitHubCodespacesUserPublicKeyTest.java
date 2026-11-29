package io.github.piotr_janczukowicz.github.api.codespaces;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCodespacesUserPublicKeyTest {

    @Test
    void constructor_shouldRefuseNull_whenKeyIdIsNull() {
        final GitHubCodespacesUserPublicKeyBuilder builder = GitHubCodespacesUserPublicKeyBuilder.builder(
                        CodespacesCatalogFixtures.codespacesUserPublicKey())
                .keyId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("keyId");
    }

    @Test
    void constructor_shouldRefuseNull_whenKeyIsNull() {
        final GitHubCodespacesUserPublicKeyBuilder builder = GitHubCodespacesUserPublicKeyBuilder.builder(
                        CodespacesCatalogFixtures.codespacesUserPublicKey())
                .key(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("key");
    }
}
