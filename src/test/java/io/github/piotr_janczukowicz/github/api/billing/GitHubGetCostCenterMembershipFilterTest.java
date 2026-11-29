package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetCostCenterMembershipFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenResourceTypeIsNull() {
        final GitHubGetCostCenterMembershipFilterBuilder builder = GitHubGetCostCenterMembershipFilterBuilder.builder(
                        GitHubGetCostCenterMembershipFilterBuilder.builder()
                                .resourceType(GitHubGetCostCenterMembershipResourceType.USER)
                                .name("name")
                                .build())
                .resourceType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("resourceType");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubGetCostCenterMembershipFilterBuilder builder = GitHubGetCostCenterMembershipFilterBuilder.builder(
                        GitHubGetCostCenterMembershipFilterBuilder.builder()
                                .resourceType(GitHubGetCostCenterMembershipResourceType.USER)
                                .name("name")
                                .build())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseBlank_whenNameIsBlank() {
        final GitHubGetCostCenterMembershipFilterBuilder builder = GitHubGetCostCenterMembershipFilterBuilder.builder(
                        GitHubGetCostCenterMembershipFilterBuilder.builder()
                                .resourceType(GitHubGetCostCenterMembershipResourceType.USER)
                                .name("name")
                                .build())
                .name(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("name");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubGetCostCenterMembershipFilter filter = GitHubGetCostCenterMembershipFilterBuilder.builder()
                .resourceType(GitHubGetCostCenterMembershipResourceType.USER)
                .name("name")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("resource_type", "user"), Map.entry("name", "name"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitHubGetCostCenterMembershipFilter filter =
                GitHubGetCostCenterMembershipFilter.of(GitHubGetCostCenterMembershipResourceType.USER, "name");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("resource_type", "user"), Map.entry("name", "name"));
    }
}
