package io.github.piotr_janczukowicz.github.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListProjectItemsFilterTest {

    @Test
    void constructor_shouldRefuse_whenFieldsHasTooManyItems() {
        final GitHubListProjectItemsFilterBuilder builder = GitHubListProjectItemsFilterBuilder.builder(
                        GitHubListProjectItemsFilterBuilder.builder()
                                .q("q")
                                .fields(List.of("text"))
                                .build())
                .fields(List.of(
                        "item-0", "item-1", "item-2", "item-3", "item-4", "item-5", "item-6", "item-7", "item-8",
                        "item-9", "item-10", "item-11", "item-12", "item-13", "item-14", "item-15", "item-16",
                        "item-17", "item-18", "item-19", "item-20", "item-21", "item-22", "item-23", "item-24",
                        "item-25", "item-26", "item-27", "item-28", "item-29", "item-30", "item-31", "item-32",
                        "item-33", "item-34", "item-35", "item-36", "item-37", "item-38", "item-39", "item-40",
                        "item-41", "item-42", "item-43", "item-44", "item-45", "item-46", "item-47", "item-48",
                        "item-49", "item-50"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveFieldsNull_whenFieldsIsNull() {
        final GitHubListProjectItemsFilter value = GitHubListProjectItemsFilterBuilder.builder(
                        GitHubListProjectItemsFilterBuilder.builder()
                                .q("q")
                                .fields(List.of("text"))
                                .build())
                .fields(null)
                .build();

        assertThat(value.fields()).isNull();
    }

    @Test
    void constructor_shouldCopyFields_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubListProjectItemsFilter value = GitHubListProjectItemsFilterBuilder.builder(
                        GitHubListProjectItemsFilterBuilder.builder()
                                .q("q")
                                .fields(List.of("text"))
                                .build())
                .fields(source)
                .build();

        source.clear();

        assertThat(value.fields()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListProjectItemsFilter filter = GitHubListProjectItemsFilterBuilder.builder()
                .q("q")
                .fields(List.of("text"))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("q", "q"), Map.entry("fields", "text"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListProjectItemsFilter filter =
                GitHubListProjectItemsFilterBuilder.builder().q("q").build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("q", "q"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListProjectItemsFilter filter = GitHubListProjectItemsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryParameters_shouldJoinTheValues_whenFieldsHasTwo() {
        final GitHubListProjectItemsFilter filter = GitHubListProjectItemsFilterBuilder.builder(
                        GitHubListProjectItemsFilter.empty())
                .fields(List.of("a", "b"))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsEntry("fields", "a,b");
    }
}
