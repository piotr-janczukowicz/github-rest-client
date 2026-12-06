package io.github.piotr_janczukowicz.github.api.ratelimit;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RateLimitCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenRateLimitIsCopied() {
        final GitHubRateLimit fixture = RateLimitCatalogFixtures.rateLimit();

        assertThat(GitHubRateLimitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRateLimitOverviewIsCopied() {
        final GitHubRateLimitOverview fixture = RateLimitCatalogFixtures.rateLimitOverview();

        assertThat(GitHubRateLimitOverviewBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRateLimitResourcesIsCopied() {
        final GitHubRateLimitResources fixture = RateLimitCatalogFixtures.rateLimitResources();

        assertThat(GitHubRateLimitResourcesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
