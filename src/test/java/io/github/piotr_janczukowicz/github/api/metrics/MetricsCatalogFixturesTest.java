package io.github.piotr_janczukowicz.github.api.metrics;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MetricsCatalogFixturesTest {

    @Test
    void cloneTraffic_shouldEqualItsBuilderCopy() {
        final GitHubCloneTraffic fixture = MetricsCatalogFixtures.cloneTraffic();

        assertThat(GitHubCloneTrafficBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void commitActivity_shouldEqualItsBuilderCopy() {
        final GitHubCommitActivity fixture = MetricsCatalogFixtures.commitActivity();

        assertThat(GitHubCommitActivityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void communityHealthFile_shouldEqualItsBuilderCopy() {
        final GitHubCommunityHealthFile fixture = MetricsCatalogFixtures.communityHealthFile();

        assertThat(GitHubCommunityHealthFileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void communityProfile_shouldEqualItsBuilderCopy() {
        final GitHubCommunityProfile fixture = MetricsCatalogFixtures.communityProfile();

        assertThat(GitHubCommunityProfileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void communityProfileFiles_shouldEqualItsBuilderCopy() {
        final GitHubCommunityProfileFiles fixture = MetricsCatalogFixtures.communityProfileFiles();

        assertThat(GitHubCommunityProfileFilesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void contentTraffic_shouldEqualItsBuilderCopy() {
        final GitHubContentTraffic fixture = MetricsCatalogFixtures.contentTraffic();

        assertThat(GitHubContentTrafficBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void contributorActivity_shouldEqualItsBuilderCopy() {
        final GitHubContributorActivity fixture = MetricsCatalogFixtures.contributorActivity();

        assertThat(GitHubContributorActivityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void contributorActivityWeek_shouldEqualItsBuilderCopy() {
        final GitHubContributorActivityWeek fixture = MetricsCatalogFixtures.contributorActivityWeek();

        assertThat(GitHubContributorActivityWeekBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getClonesFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetClonesFilter fixture = MetricsCatalogFixtures.getClonesFilter();

        assertThat(GitHubGetClonesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void participationStats_shouldEqualItsBuilderCopy() {
        final GitHubParticipationStats fixture = MetricsCatalogFixtures.participationStats();

        assertThat(GitHubParticipationStatsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void referrerTraffic_shouldEqualItsBuilderCopy() {
        final GitHubReferrerTraffic fixture = MetricsCatalogFixtures.referrerTraffic();

        assertThat(GitHubReferrerTrafficBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void traffic_shouldEqualItsBuilderCopy() {
        final GitHubTraffic fixture = MetricsCatalogFixtures.traffic();

        assertThat(GitHubTrafficBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void viewTraffic_shouldEqualItsBuilderCopy() {
        final GitHubViewTraffic fixture = MetricsCatalogFixtures.viewTraffic();

        assertThat(GitHubViewTrafficBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
