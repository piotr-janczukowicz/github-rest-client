package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPublicMonitoringRepositoryTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubPublicMonitoringRepositoryBuilder builder = GitHubPublicMonitoringRepositoryBuilder.builder(
                        CommonCatalogFixtures.publicMonitoringRepository())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenFullNameIsNull() {
        final GitHubPublicMonitoringRepositoryBuilder builder = GitHubPublicMonitoringRepositoryBuilder.builder(
                        CommonCatalogFixtures.publicMonitoringRepository())
                .fullName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fullName");
    }
}
