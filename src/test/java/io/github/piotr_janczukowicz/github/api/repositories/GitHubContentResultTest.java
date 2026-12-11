package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubContentResultTest {

    @Test
    void of_shouldGiveItems() {
        final GitHubContentResult value =
                GitHubContentResult.of(List.of(RepositoriesCatalogFixtures.contentDirectoryEntry()));

        assertThat(value)
                .isEqualTo(new GitHubContentResult.Items(List.of(RepositoriesCatalogFixtures.contentDirectoryEntry())));
    }

    @Test
    void constructor_shouldRefuseNull_whenItemsItemsIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubContentResult.Items(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("items");
    }

    @Test
    void constructor_shouldRefuse_whenAItemsItemIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubContentResult.Items(
                Arrays.asList(RepositoriesCatalogFixtures.contentDirectoryEntry(), null)));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("must not contain null elements");
    }

    @Test
    void constructor_shouldCopyItems_whenSourceChanges() {
        final List<GitHubContentDirectoryEntry> source = new ArrayList<>(List.of(
                RepositoriesCatalogFixtures.contentDirectoryEntry(),
                RepositoriesCatalogFixtures.contentDirectoryEntry()));
        final GitHubContentResult.Items value = new GitHubContentResult.Items(source);

        source.clear();

        assertThat(value.items())
                .isEqualTo(List.of(
                        RepositoriesCatalogFixtures.contentDirectoryEntry(),
                        RepositoriesCatalogFixtures.contentDirectoryEntry()));
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubContentResultUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubContentResultUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubContentResultUnknownIsGivenOne() {
        final GitHubContentResultUnknown value = new GitHubContentResultUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubContentResultUnknownHoldsAMap() {
        final GitHubContentResultUnknown unknown = new GitHubContentResultUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubContentResultUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubContentResultUnknownHoldsAList() {
        final GitHubContentResultUnknown unknown = new GitHubContentResultUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubContentResultUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubContentResultUnknownHoldsAFlag() {
        final GitHubContentResultUnknown unknown = new GitHubContentResultUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitHubContentResultUnknown[type=Boolean]");
    }
}
