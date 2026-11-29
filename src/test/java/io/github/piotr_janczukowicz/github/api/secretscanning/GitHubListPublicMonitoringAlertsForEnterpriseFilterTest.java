package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListPublicMonitoringAlertsForEnterpriseFilterTest {

    @Test
    void toString_shouldPrintTheValue_whenSecretAuthorOnlyLooksLikeACredential() {
        final GitHubListPublicMonitoringAlertsForEnterpriseFilter value =
                GitHubListPublicMonitoringAlertsForEnterpriseFilterBuilder.builder(
                                GitHubListPublicMonitoringAlertsForEnterpriseFilterBuilder.builder()
                                        .direction(GitHubDirection.ASC)
                                        .repository("repository")
                                        .secretAuthor("secret_author")
                                        .secretType("secret_type")
                                        .attribution(
                                                GitHubListPublicMonitoringAlertsForEnterpriseAttribution
                                                        .MEMBER_ACTIVITY)
                                        .validity("validity")
                                        .build())
                        .secretAuthor("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("secretAuthor=s3cr3t-pr0be");
            softly.assertThat(text).doesNotContain("<redacted>");
        });
    }

    @Test
    void toString_shouldPrintTheValue_whenSecretTypeOnlyLooksLikeACredential() {
        final GitHubListPublicMonitoringAlertsForEnterpriseFilter value =
                GitHubListPublicMonitoringAlertsForEnterpriseFilterBuilder.builder(
                                GitHubListPublicMonitoringAlertsForEnterpriseFilterBuilder.builder()
                                        .direction(GitHubDirection.ASC)
                                        .repository("repository")
                                        .secretAuthor("secret_author")
                                        .secretType("secret_type")
                                        .attribution(
                                                GitHubListPublicMonitoringAlertsForEnterpriseAttribution
                                                        .MEMBER_ACTIVITY)
                                        .validity("validity")
                                        .build())
                        .secretType("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("secretType=s3cr3t-pr0be");
            softly.assertThat(text).doesNotContain("<redacted>");
        });
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListPublicMonitoringAlertsForEnterpriseFilter filter =
                GitHubListPublicMonitoringAlertsForEnterpriseFilterBuilder.builder()
                        .direction(GitHubDirection.ASC)
                        .repository("repository")
                        .secretAuthor("secret_author")
                        .secretType("secret_type")
                        .attribution(GitHubListPublicMonitoringAlertsForEnterpriseAttribution.MEMBER_ACTIVITY)
                        .validity("validity")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("direction", "asc"),
                        Map.entry("repository", "repository"),
                        Map.entry("secret_author", "secret_author"),
                        Map.entry("secret_type", "secret_type"),
                        Map.entry("attribution", "member_activity"),
                        Map.entry("validity", "validity"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListPublicMonitoringAlertsForEnterpriseFilter filter =
                GitHubListPublicMonitoringAlertsForEnterpriseFilterBuilder.builder()
                        .direction(GitHubDirection.ASC)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("direction", "asc"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListPublicMonitoringAlertsForEnterpriseFilter filter =
                GitHubListPublicMonitoringAlertsForEnterpriseFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
