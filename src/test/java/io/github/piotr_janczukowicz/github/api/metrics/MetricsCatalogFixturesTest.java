package io.github.piotr_janczukowicz.github.api.metrics;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MetricsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCloneTrafficIsCopied() {
        final GitHubCloneTraffic fixture = MetricsCatalogFixtures.cloneTraffic();

        assertThat(GitHubCloneTrafficBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitActivityIsCopied() {
        final GitHubCommitActivity fixture = MetricsCatalogFixtures.commitActivity();

        assertThat(GitHubCommitActivityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommunityHealthFileIsCopied() {
        final GitHubCommunityHealthFile fixture = MetricsCatalogFixtures.communityHealthFile();

        assertThat(GitHubCommunityHealthFileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommunityProfileIsCopied() {
        final GitHubCommunityProfile fixture = MetricsCatalogFixtures.communityProfile();

        assertThat(GitHubCommunityProfileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommunityProfileFilesIsCopied() {
        final GitHubCommunityProfileFiles fixture = MetricsCatalogFixtures.communityProfileFiles();

        assertThat(GitHubCommunityProfileFilesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContentTrafficIsCopied() {
        final GitHubContentTraffic fixture = MetricsCatalogFixtures.contentTraffic();

        assertThat(GitHubContentTrafficBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContributorActivityIsCopied() {
        final GitHubContributorActivity fixture = MetricsCatalogFixtures.contributorActivity();

        assertThat(GitHubContributorActivityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContributorActivityWeekIsCopied() {
        final GitHubContributorActivityWeek fixture = MetricsCatalogFixtures.contributorActivityWeek();

        assertThat(GitHubContributorActivityWeekBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetClonesFilterIsCopied() {
        final GitHubGetClonesFilter fixture = MetricsCatalogFixtures.getClonesFilter();

        assertThat(GitHubGetClonesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenParticipationStatsIsCopied() {
        final GitHubParticipationStats fixture = MetricsCatalogFixtures.participationStats();

        assertThat(GitHubParticipationStatsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReferrerTrafficIsCopied() {
        final GitHubReferrerTraffic fixture = MetricsCatalogFixtures.referrerTraffic();

        assertThat(GitHubReferrerTrafficBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTrafficIsCopied() {
        final GitHubTraffic fixture = MetricsCatalogFixtures.traffic();

        assertThat(GitHubTrafficBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenViewTrafficIsCopied() {
        final GitHubViewTraffic fixture = MetricsCatalogFixtures.viewTraffic();

        assertThat(GitHubViewTrafficBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
