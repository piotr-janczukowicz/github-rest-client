package io.github.piotr_janczukowicz.github.api.privateregistries;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPrivateRegistriesPublicKeyTest {

    @Test
    void constructor_shouldRefuseNull_whenKeyIdIsNull() {
        final GitHubPrivateRegistriesPublicKeyBuilder builder = GitHubPrivateRegistriesPublicKeyBuilder.builder(
                        PrivateRegistriesCatalogFixtures.privateRegistriesPublicKey())
                .keyId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("keyId");
    }

    @Test
    void constructor_shouldRefuseNull_whenKeyIsNull() {
        final GitHubPrivateRegistriesPublicKeyBuilder builder = GitHubPrivateRegistriesPublicKeyBuilder.builder(
                        PrivateRegistriesCatalogFixtures.privateRegistriesPublicKey())
                .key(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("key");
    }
}
