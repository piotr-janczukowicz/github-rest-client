package io.github.piotr_janczukowicz.github.api.codespaces;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPreFlightWithRepoForAuthenticatedUserFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubPreFlightWithRepoForAuthenticatedUserFilter filter =
                GitHubPreFlightWithRepoForAuthenticatedUserFilterBuilder.builder()
                        .ref("main")
                        .clientIp("1.2.3.4")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("ref", "main"), Map.entry("client_ip", "1.2.3.4"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubPreFlightWithRepoForAuthenticatedUserFilter filter =
                GitHubPreFlightWithRepoForAuthenticatedUserFilterBuilder.builder()
                        .ref("main")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("ref", "main"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubPreFlightWithRepoForAuthenticatedUserFilter filter =
                GitHubPreFlightWithRepoForAuthenticatedUserFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
