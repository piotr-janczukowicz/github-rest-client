package io.github.piotr_janczukowicz.github.api.metrics;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;

public final class MetricsCatalogFixtures {

    private MetricsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubCloneTraffic cloneTraffic() {
        return GitHubCloneTrafficBuilder.builder()
                .count(1)
                .uniques(1)
                .clones(List.of(traffic()))
                .build();
    }

    public static GitHubCommitActivity commitActivity() {
        return GitHubCommitActivityBuilder.builder()
                .days(List.of(1))
                .total(1)
                .week(3_000_000_000L)
                .build();
    }

    public static GitHubCommunityHealthFile communityHealthFile() {
        return GitHubCommunityHealthFileBuilder.builder()
                .url("url")
                .htmlUrl("html_url")
                .build();
    }

    public static GitHubCommunityProfile communityProfile() {
        return GitHubCommunityProfileBuilder.builder()
                .healthPercentage(1)
                .description("My first repository on GitHub!")
                .documentation("example.com")
                .files(communityProfileFiles())
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .contentReportsEnabled(true)
                .build();
    }

    public static GitHubCommunityProfileFiles communityProfileFiles() {
        return GitHubCommunityProfileFilesBuilder.builder()
                .codeOfConduct(CommonCatalogFixtures.codeOfConductSimple())
                .codeOfConductFile(communityHealthFile())
                .license(CommonCatalogFixtures.licenseSimple())
                .contributing(communityHealthFile())
                .readme(communityHealthFile())
                .issueTemplate(communityHealthFile())
                .pullRequestTemplate(communityHealthFile())
                .build();
    }

    public static GitHubContentTraffic contentTraffic() {
        return GitHubContentTrafficBuilder.builder()
                .path("/github/hubot")
                .title("github/hubot: A customizable life embetterment robot.")
                .count(1)
                .uniques(1)
                .build();
    }

    public static GitHubContributorActivity contributorActivity() {
        return GitHubContributorActivityBuilder.builder()
                .author(CommonCatalogFixtures.simpleUser())
                .total(1)
                .weeks(List.of(contributorActivityWeek()))
                .build();
    }

    public static GitHubContributorActivityWeek contributorActivityWeek() {
        return GitHubContributorActivityWeekBuilder.builder()
                .w(3_000_000_000L)
                .a(1)
                .d(1)
                .c(1)
                .build();
    }

    public static GitHubGetClonesFilter getClonesFilter() {
        return GitHubGetClonesFilterBuilder.builder().per(GitHubTrafficPer.DAY).build();
    }

    public static GitHubParticipationStats participationStats() {
        return GitHubParticipationStatsBuilder.builder()
                .all(List.of(1))
                .owner(List.of(1))
                .build();
    }

    public static GitHubReferrerTraffic referrerTraffic() {
        return GitHubReferrerTrafficBuilder.builder()
                .referrer("Google")
                .count(1)
                .uniques(1)
                .build();
    }

    public static GitHubTraffic traffic() {
        return GitHubTrafficBuilder.builder()
                .timestamp(Instant.parse("2026-01-01T00:00:00Z"))
                .uniques(1)
                .count(1)
                .build();
    }

    public static GitHubViewTraffic viewTraffic() {
        return GitHubViewTrafficBuilder.builder()
                .count(1)
                .uniques(1)
                .views(List.of(traffic()))
                .build();
    }
}
