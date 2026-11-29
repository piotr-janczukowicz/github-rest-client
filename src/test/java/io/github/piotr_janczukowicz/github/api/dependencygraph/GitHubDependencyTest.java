package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDependencyTest {

    @Test
    void constructor_shouldRefuse_whenPackageUrlDoesNotMatchThePattern() {
        final GitHubDependencyBuilder builder = GitHubDependencyBuilder.builder(
                        DependencyGraphCatalogFixtures.dependency())
                .packageUrl("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("packageUrl");
    }

    @Test
    void constructor_shouldRefuse_whenMetadataHasTooManyEntries() {
        final GitHubDependencyBuilder builder = GitHubDependencyBuilder.builder(
                        DependencyGraphCatalogFixtures.dependency())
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
        final GitHubDependency value = GitHubDependencyBuilder.builder(DependencyGraphCatalogFixtures.dependency())
                .metadata(null)
                .build();

        assertThat(value.metadata()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenMetadataHasOne() {
        final Map<String, @Nullable String> values = new HashMap<>();
        values.put("k", null);

        final GitHubDependency value = GitHubDependencyBuilder.builder(DependencyGraphCatalogFixtures.dependency())
                .metadata(values)
                .build();

        assertThat(value.metadata()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyMetadata_whenSourceChanges() {
        final Map<String, @Nullable String> source = new HashMap<>(Map.of("key", "item"));
        final GitHubDependency value = GitHubDependencyBuilder.builder(DependencyGraphCatalogFixtures.dependency())
                .metadata(source)
                .build();

        source.clear();

        assertThat(value.metadata()).isEqualTo(Map.of("key", "item"));
    }

    @Test
    void constructor_shouldCopyDependencies_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubDependency value = GitHubDependencyBuilder.builder(DependencyGraphCatalogFixtures.dependency())
                .dependencies(source)
                .build();

        source.clear();

        assertThat(value.dependencies()).isEqualTo(List.of("item-0"));
    }
}
