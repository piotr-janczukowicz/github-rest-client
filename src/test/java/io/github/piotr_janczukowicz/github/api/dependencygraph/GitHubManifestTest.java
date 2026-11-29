package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubManifestTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubManifestBuilder builder = GitHubManifestBuilder.builder(DependencyGraphCatalogFixtures.manifest())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuse_whenMetadataHasTooManyEntries() {
        final GitHubManifestBuilder builder = GitHubManifestBuilder.builder(DependencyGraphCatalogFixtures.manifest())
                .metadata(Map.ofEntries(
                        Map.entry("key-0", "value-0"),
                        Map.entry("key-1", "value-1"),
                        Map.entry("key-2", "value-2"),
                        Map.entry("key-3", "value-3"),
                        Map.entry("key-4", "value-4"),
                        Map.entry("key-5", "value-5"),
                        Map.entry("key-6", "value-6"),
                        Map.entry("key-7", "value-7"),
                        Map.entry("key-8", "value-8")));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveMetadataNull_whenMetadataIsNull() {
        final GitHubManifest value = GitHubManifestBuilder.builder(DependencyGraphCatalogFixtures.manifest())
                .metadata(null)
                .build();

        assertThat(value.metadata()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenMetadataHasOne() {
        final Map<String, @Nullable String> values = new HashMap<>();
        values.put("k", null);

        final GitHubManifest value = GitHubManifestBuilder.builder(DependencyGraphCatalogFixtures.manifest())
                .metadata(values)
                .build();

        assertThat(value.metadata()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyMetadata_whenSourceChanges() {
        final Map<String, @Nullable String> source = new HashMap<>(Map.of("key", "item"));
        final GitHubManifest value = GitHubManifestBuilder.builder(DependencyGraphCatalogFixtures.manifest())
                .metadata(source)
                .build();

        source.clear();

        assertThat(value.metadata()).isEqualTo(Map.of("key", "item"));
    }

    @Test
    void constructor_shouldCopyResolved_whenSourceChanges() {
        final Map<String, GitHubDependency> source =
                new HashMap<>(Map.of("key", DependencyGraphCatalogFixtures.dependency()));
        final GitHubManifest value = GitHubManifestBuilder.builder(DependencyGraphCatalogFixtures.manifest())
                .resolved(source)
                .build();

        source.clear();

        assertThat(value.resolved()).isEqualTo(Map.of("key", DependencyGraphCatalogFixtures.dependency()));
    }
}
