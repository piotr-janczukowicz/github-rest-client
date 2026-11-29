package io.github.piotr_janczukowicz.github.api.codespaces;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepoMachinesForAuthenticatedUserFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubRepoMachinesForAuthenticatedUserFilter filter =
                GitHubRepoMachinesForAuthenticatedUserFilterBuilder.builder()
                        .location("WestUs2")
                        .clientIp("client_ip")
                        .ref("main")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("location", "WestUs2"),
                        Map.entry("client_ip", "client_ip"),
                        Map.entry("ref", "main"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubRepoMachinesForAuthenticatedUserFilter filter =
                GitHubRepoMachinesForAuthenticatedUserFilterBuilder.builder()
                        .location("WestUs2")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("location", "WestUs2"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubRepoMachinesForAuthenticatedUserFilter filter =
                GitHubRepoMachinesForAuthenticatedUserFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
