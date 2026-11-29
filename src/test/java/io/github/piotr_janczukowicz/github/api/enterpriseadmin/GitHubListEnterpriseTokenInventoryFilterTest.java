package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListEnterpriseTokenInventoryFilterTest {

    @Test
    void toString_shouldPrintTheValue_whenTokenTypesOnlyLooksLikeACredential() {
        final GitHubListEnterpriseTokenInventoryFilter value = GitHubListEnterpriseTokenInventoryFilterBuilder.builder(
                        GitHubListEnterpriseTokenInventoryFilterBuilder.builder()
                                .tokenTypes("token_types")
                                .authorizationState(
                                        GitHubListEnterpriseTokenInventoryAuthorizationState.CURRENTLY_AUTHORIZED)
                                .owner("owner")
                                .organization("organization")
                                .application("application")
                                .build())
                .tokenTypes("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("tokenTypes=s3cr3t-pr0be");
            softly.assertThat(text).doesNotContain("<redacted>");
        });
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListEnterpriseTokenInventoryFilter filter =
                GitHubListEnterpriseTokenInventoryFilterBuilder.builder()
                        .tokenTypes("token_types")
                        .authorizationState(GitHubListEnterpriseTokenInventoryAuthorizationState.CURRENTLY_AUTHORIZED)
                        .owner("owner")
                        .organization("organization")
                        .application("application")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("token_types", "token_types"),
                        Map.entry("authorization_state", "currently_authorized"),
                        Map.entry("owner", "owner"),
                        Map.entry("organization", "organization"),
                        Map.entry("application", "application"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListEnterpriseTokenInventoryFilter filter =
                GitHubListEnterpriseTokenInventoryFilterBuilder.builder()
                        .tokenTypes("token_types")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("token_types", "token_types"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListEnterpriseTokenInventoryFilter filter = GitHubListEnterpriseTokenInventoryFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
