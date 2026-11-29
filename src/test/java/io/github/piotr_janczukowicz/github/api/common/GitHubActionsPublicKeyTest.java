package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubActionsPublicKeyTest {

    @Test
    void constructor_shouldRefuseNull_whenKeyIdIsNull() {
        final GitHubActionsPublicKeyBuilder builder = GitHubActionsPublicKeyBuilder.builder(
                        CommonCatalogFixtures.actionsPublicKey())
                .keyId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("keyId");
    }

    @Test
    void constructor_shouldRefuseNull_whenKeyIsNull() {
        final GitHubActionsPublicKeyBuilder builder = GitHubActionsPublicKeyBuilder.builder(
                        CommonCatalogFixtures.actionsPublicKey())
                .key(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("key");
    }
}
