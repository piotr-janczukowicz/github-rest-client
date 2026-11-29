package io.github.piotr_janczukowicz.github.api.ratelimit;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RatelimitCatalogFixturesTest {

    @Test
    void rateLimit_shouldEqualItsBuilderCopy() {
        final GitHubRateLimit fixture = RatelimitCatalogFixtures.rateLimit();

        assertThat(GitHubRateLimitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void rateLimitOverview_shouldEqualItsBuilderCopy() {
        final GitHubRateLimitOverview fixture = RatelimitCatalogFixtures.rateLimitOverview();

        assertThat(GitHubRateLimitOverviewBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void rateLimitResources_shouldEqualItsBuilderCopy() {
        final GitHubRateLimitResources fixture = RatelimitCatalogFixtures.rateLimitResources();

        assertThat(GitHubRateLimitResourcesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
