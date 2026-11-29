package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPublicMonitoringAlertGistReferenceTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitHubPublicMonitoringAlertGistReferenceBuilder builder =
                GitHubPublicMonitoringAlertGistReferenceBuilder.builder(
                                CommonCatalogFixtures.publicMonitoringAlertGistReference())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }
}
