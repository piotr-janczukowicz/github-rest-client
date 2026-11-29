package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListSecretScanningAlertsFilterTest {

    @Test
    void toString_shouldPrintTheValue_whenSecretTypeOnlyLooksLikeACredential() {
        final GitHubListSecretScanningAlertsFilter value = GitHubListSecretScanningAlertsFilterBuilder.builder(
                        GitHubListSecretScanningAlertsFilterBuilder.builder()
                                .state(GitHubSecretScanningAlertState.OPEN)
                                .secretType("secret_type")
                                .excludeSecretTypes("exclude_secret_types")
                                .excludeProviders("exclude_providers")
                                .providers("providers")
                                .resolution("resolution")
                                .assignee("assignee")
                                .sort(GitHubSecretScanningAlertSort.CREATED)
                                .direction(GitHubDirection.ASC)
                                .validity("validity")
                                .isPubliclyLeaked(true)
                                .isMultiRepo(true)
                                .hideSecret(true)
                                .isBypassed(true)
                                .includedMetadata("included_metadata")
                                .ownerEmailHash("owner_email_hash")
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
    void toString_shouldPrintTheValue_whenExcludeSecretTypesOnlyLooksLikeACredential() {
        final GitHubListSecretScanningAlertsFilter value = GitHubListSecretScanningAlertsFilterBuilder.builder(
                        GitHubListSecretScanningAlertsFilterBuilder.builder()
                                .state(GitHubSecretScanningAlertState.OPEN)
                                .secretType("secret_type")
                                .excludeSecretTypes("exclude_secret_types")
                                .excludeProviders("exclude_providers")
                                .providers("providers")
                                .resolution("resolution")
                                .assignee("assignee")
                                .sort(GitHubSecretScanningAlertSort.CREATED)
                                .direction(GitHubDirection.ASC)
                                .validity("validity")
                                .isPubliclyLeaked(true)
                                .isMultiRepo(true)
                                .hideSecret(true)
                                .isBypassed(true)
                                .includedMetadata("included_metadata")
                                .ownerEmailHash("owner_email_hash")
                                .build())
                .excludeSecretTypes("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("excludeSecretTypes=s3cr3t-pr0be");
            softly.assertThat(text).doesNotContain("<redacted>");
        });
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListSecretScanningAlertsFilter filter = GitHubListSecretScanningAlertsFilterBuilder.builder()
                .state(GitHubSecretScanningAlertState.OPEN)
                .secretType("secret_type")
                .excludeSecretTypes("exclude_secret_types")
                .excludeProviders("exclude_providers")
                .providers("providers")
                .resolution("resolution")
                .assignee("assignee")
                .sort(GitHubSecretScanningAlertSort.CREATED)
                .direction(GitHubDirection.ASC)
                .validity("validity")
                .isPubliclyLeaked(true)
                .isMultiRepo(true)
                .hideSecret(true)
                .isBypassed(true)
                .includedMetadata("included_metadata")
                .ownerEmailHash("owner_email_hash")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("state", "open"),
                        Map.entry("secret_type", "secret_type"),
                        Map.entry("exclude_secret_types", "exclude_secret_types"),
                        Map.entry("exclude_providers", "exclude_providers"),
                        Map.entry("providers", "providers"),
                        Map.entry("resolution", "resolution"),
                        Map.entry("assignee", "assignee"),
                        Map.entry("sort", "created"),
                        Map.entry("direction", "asc"),
                        Map.entry("validity", "validity"),
                        Map.entry("is_publicly_leaked", "true"),
                        Map.entry("is_multi_repo", "true"),
                        Map.entry("hide_secret", "true"),
                        Map.entry("is_bypassed", "true"),
                        Map.entry("included_metadata", "included_metadata"),
                        Map.entry("owner_email_hash", "owner_email_hash"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListSecretScanningAlertsFilter filter = GitHubListSecretScanningAlertsFilterBuilder.builder()
                .state(GitHubSecretScanningAlertState.OPEN)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("state", "open"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListSecretScanningAlertsFilter filter = GitHubListSecretScanningAlertsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
