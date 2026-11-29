package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRevokeDelegatedCredentialAuthorizationsFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubRevokeDelegatedCredentialAuthorizationsFilter filter =
                GitHubRevokeDelegatedCredentialAuthorizationsFilterBuilder.builder()
                        .integrationId(3_000_000_000L)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("integration_id", "3000000000"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubRevokeDelegatedCredentialAuthorizationsFilter filter =
                GitHubRevokeDelegatedCredentialAuthorizationsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
