package io.github.piotr_janczukowicz.github.api.ratelimit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRateLimitResourcesTest {

    @Test
    void constructor_shouldRefuseNull_whenCoreIsNull() {
        final GitHubRateLimitResourcesBuilder builder = GitHubRateLimitResourcesBuilder.builder(
                        RateLimitCatalogFixtures.rateLimitResources())
                .core(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("core");
    }

    @Test
    void constructor_shouldRefuseNull_whenSearchIsNull() {
        final GitHubRateLimitResourcesBuilder builder = GitHubRateLimitResourcesBuilder.builder(
                        RateLimitCatalogFixtures.rateLimitResources())
                .search(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("search");
    }
}
