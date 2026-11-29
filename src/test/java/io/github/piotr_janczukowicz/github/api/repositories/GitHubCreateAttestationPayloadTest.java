package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateAttestationPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenBundleIsNull() {
        final GitHubCreateAttestationPayloadBuilder builder = GitHubCreateAttestationPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createAttestationPayload())
                .bundle(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("bundle");
    }
}
