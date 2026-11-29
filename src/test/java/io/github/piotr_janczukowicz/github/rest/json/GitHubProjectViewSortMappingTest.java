package io.github.piotr_janczukowicz.github.rest.json;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.projects.GitHubProjectViewSort;
import io.github.piotr_janczukowicz.github.api.projects.GitHubProjectViewSortDirection;
import io.github.piotr_janczukowicz.json.JsonDecodeException;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import tools.jackson.databind.DatabindException;

/** Decodes the generated {@code [field_id, direction]} tuple record: what it refuses and what it reads leniently. */
class GitHubProjectViewSortMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldMatchTuple_whenTwoElements() {
        final GitHubProjectViewSort decoded = decode("project-view-sort-asc.json", GitHubProjectViewSort.class);

        assertThat(decoded).isEqualTo(new GitHubProjectViewSort(12, GitHubProjectViewSortDirection.ASC));
    }

    @ParameterizedTest
    @ValueSource(
            strings = {
                "project-view-sort-single-element.json",
                "project-view-sort-empty-array.json",
                "project-view-sort-empty-object.json",
                "project-view-sort-null-direction.json",
                "project-view-sort-null-id.json",
                "project-view-sort-fractional-id.json"
            })
    void decode_shouldThrow_whenTupleIsNotAnIntegerAndADirection(final String resource) {
        final Throwable thrown = catchThrowable(() -> decode(resource, GitHubProjectViewSort.class));

        assertThat(thrown).isInstanceOf(JsonDecodeException.class).cause().isInstanceOf(DatabindException.class);
    }

    @Test
    void decode_shouldReturnUnknownDirection_whenDirectionIsNotKnown() {
        final GitHubProjectViewSort decoded =
                decode("project-view-sort-unknown-direction.json", GitHubProjectViewSort.class);

        assertThat(decoded).isEqualTo(new GitHubProjectViewSort(12, GitHubProjectViewSortDirection.UNRECOGNIZED));
    }

    @ParameterizedTest
    @CsvSource({
        "project-view-sort-three-elements.json,12,ASC",
        "project-view-sort-string-id.json,12,ASC",
        "project-view-sort-numeric-direction.json,12,UNRECOGNIZED"
    })
    void decode_shouldReadLeniently_whenTupleHasExtraElementOrTextualNumber(
            final String resource, final long fieldId, final GitHubProjectViewSortDirection direction) {
        final GitHubProjectViewSort decoded = decode(resource, GitHubProjectViewSort.class);

        assertThat(decoded).isEqualTo(new GitHubProjectViewSort(fieldId, direction));
    }
}
