package io.github.piotr_janczukowicz.github.api.migrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSetLfsPreferencePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenUseLfsIsNull() {
        final GitHubSetLfsPreferencePayloadBuilder builder = GitHubSetLfsPreferencePayloadBuilder.builder(
                        MigrationsCatalogFixtures.setLfsPreferencePayload())
                .useLfs(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("useLfs");
    }
}
