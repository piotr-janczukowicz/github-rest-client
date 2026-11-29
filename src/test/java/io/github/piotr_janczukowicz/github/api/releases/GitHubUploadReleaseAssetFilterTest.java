package io.github.piotr_janczukowicz.github.api.releases;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUploadReleaseAssetFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubUploadReleaseAssetFilterBuilder builder = GitHubUploadReleaseAssetFilterBuilder.builder(
                        GitHubUploadReleaseAssetFilterBuilder.builder()
                                .name("name")
                                .label("label")
                                .build())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseBlank_whenNameIsBlank() {
        final GitHubUploadReleaseAssetFilterBuilder builder = GitHubUploadReleaseAssetFilterBuilder.builder(
                        GitHubUploadReleaseAssetFilterBuilder.builder()
                                .name("name")
                                .label("label")
                                .build())
                .name(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("name");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubUploadReleaseAssetFilter filter = GitHubUploadReleaseAssetFilterBuilder.builder()
                .name("name")
                .label("label")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("name", "name"), Map.entry("label", "label"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitHubUploadReleaseAssetFilter filter = GitHubUploadReleaseAssetFilter.of("name");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("name", "name"));
    }
}
