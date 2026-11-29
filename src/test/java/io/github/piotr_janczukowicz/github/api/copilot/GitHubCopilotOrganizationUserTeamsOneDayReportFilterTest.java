package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCopilotOrganizationUserTeamsOneDayReportFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenDayIsNull() {
        final GitHubCopilotOrganizationUserTeamsOneDayReportFilterBuilder builder =
                GitHubCopilotOrganizationUserTeamsOneDayReportFilterBuilder.builder(
                                GitHubCopilotOrganizationUserTeamsOneDayReportFilterBuilder.builder()
                                        .day(LocalDate.parse("2026-01-01"))
                                        .build())
                        .day(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("day");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubCopilotOrganizationUserTeamsOneDayReportFilter filter =
                GitHubCopilotOrganizationUserTeamsOneDayReportFilterBuilder.builder()
                        .day(LocalDate.parse("2026-01-01"))
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("day", "2026-01-01"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitHubCopilotOrganizationUserTeamsOneDayReportFilter filter =
                GitHubCopilotOrganizationUserTeamsOneDayReportFilter.of(LocalDate.parse("2026-01-01"));

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("day", "2026-01-01"));
    }
}
