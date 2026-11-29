package io.github.piotr_janczukowicz.github.api.releases;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubReleaseNotesContentTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubReleaseNotesContentBuilder builder = GitHubReleaseNotesContentBuilder.builder(
                        ReleasesCatalogFixtures.releaseNotesContent())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenBodyIsNull() {
        final GitHubReleaseNotesContentBuilder builder = GitHubReleaseNotesContentBuilder.builder(
                        ReleasesCatalogFixtures.releaseNotesContent())
                .body(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("body");
    }
}
