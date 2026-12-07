package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDetachAutomationTagFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenExpectedTagMembershipVersionIsNull() {
        final GitHubDetachAutomationTagFilterBuilder builder = GitHubDetachAutomationTagFilterBuilder.builder(
                        GitHubDetachAutomationTagFilterBuilder.builder()
                                .expectedTagMembershipVersion("expected_tag_membership_version")
                                .build())
                .expectedTagMembershipVersion(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(NullPointerException.class)
                .hasMessageContaining("expectedTagMembershipVersion");
    }

    @Test
    void constructor_shouldRefuseBlank_whenExpectedTagMembershipVersionIsBlank() {
        final GitHubDetachAutomationTagFilterBuilder builder = GitHubDetachAutomationTagFilterBuilder.builder(
                        GitHubDetachAutomationTagFilterBuilder.builder()
                                .expectedTagMembershipVersion("expected_tag_membership_version")
                                .build())
                .expectedTagMembershipVersion(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("expectedTagMembershipVersion");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubDetachAutomationTagFilter filter = GitHubDetachAutomationTagFilterBuilder.builder()
                .expectedTagMembershipVersion("expected_tag_membership_version")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(Map.entry("expected_tag_membership_version", "expected_tag_membership_version"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitHubDetachAutomationTagFilter filter =
                GitHubDetachAutomationTagFilter.of("expected_tag_membership_version");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(Map.entry("expected_tag_membership_version", "expected_tag_membership_version"));
    }
}
