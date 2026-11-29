package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCreateRepositorySnapshotPayloadTest {

    private static GitHubCreateRepositorySnapshotPayloadBuilder valid() {
        return GitHubCreateRepositorySnapshotPayloadBuilder.builder(
                DependencyGraphCatalogFixtures.createRepositorySnapshotPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("job", valid().job(null)),
                Arguments.of("sha", valid().sha(null)),
                Arguments.of("ref", valid().ref(null)),
                Arguments.of("detector", valid().detector(null)),
                Arguments.of("scanned", valid().scanned(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCreateRepositorySnapshotPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenShaIsTooShort() {
        final GitHubCreateRepositorySnapshotPayloadBuilder builder =
                GitHubCreateRepositorySnapshotPayloadBuilder.builder(
                                DependencyGraphCatalogFixtures.createRepositorySnapshotPayload())
                        .sha("x".repeat(39));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenShaHasTheMinimumLength() {
        final GitHubCreateRepositorySnapshotPayloadBuilder builder =
                GitHubCreateRepositorySnapshotPayloadBuilder.builder(
                                DependencyGraphCatalogFixtures.createRepositorySnapshotPayload())
                        .sha("x".repeat(40));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenShaIsTooLong() {
        final GitHubCreateRepositorySnapshotPayloadBuilder builder =
                GitHubCreateRepositorySnapshotPayloadBuilder.builder(
                                DependencyGraphCatalogFixtures.createRepositorySnapshotPayload())
                        .sha("x".repeat(65));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenShaHasTheMaximumLength() {
        final GitHubCreateRepositorySnapshotPayloadBuilder builder =
                GitHubCreateRepositorySnapshotPayloadBuilder.builder(
                                DependencyGraphCatalogFixtures.createRepositorySnapshotPayload())
                        .sha("x".repeat(64));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenRefDoesNotMatchThePattern() {
        final GitHubCreateRepositorySnapshotPayloadBuilder builder =
                GitHubCreateRepositorySnapshotPayloadBuilder.builder(
                                DependencyGraphCatalogFixtures.createRepositorySnapshotPayload())
                        .ref("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("ref");
    }

    @Test
    void constructor_shouldRefuse_whenMetadataHasTooManyEntries() {
        final GitHubCreateRepositorySnapshotPayloadBuilder builder =
                GitHubCreateRepositorySnapshotPayloadBuilder.builder(
                                DependencyGraphCatalogFixtures.createRepositorySnapshotPayload())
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
        final GitHubCreateRepositorySnapshotPayload value = GitHubCreateRepositorySnapshotPayloadBuilder.builder(
                        DependencyGraphCatalogFixtures.createRepositorySnapshotPayload())
                .metadata(null)
                .build();

        assertThat(value.metadata()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenMetadataHasOne() {
        final Map<String, @Nullable String> values = new HashMap<>();
        values.put("k", null);

        final GitHubCreateRepositorySnapshotPayload value = GitHubCreateRepositorySnapshotPayloadBuilder.builder(
                        DependencyGraphCatalogFixtures.createRepositorySnapshotPayload())
                .metadata(values)
                .build();

        assertThat(value.metadata()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyMetadata_whenSourceChanges() {
        final Map<String, @Nullable String> source = new HashMap<>(Map.of("key", "item"));
        final GitHubCreateRepositorySnapshotPayload value = GitHubCreateRepositorySnapshotPayloadBuilder.builder(
                        DependencyGraphCatalogFixtures.createRepositorySnapshotPayload())
                .metadata(source)
                .build();

        source.clear();

        assertThat(value.metadata()).isEqualTo(Map.of("key", "item"));
    }

    @Test
    void constructor_shouldCopyManifests_whenSourceChanges() {
        final Map<String, GitHubManifest> source =
                new HashMap<>(Map.of("key", DependencyGraphCatalogFixtures.manifest()));
        final GitHubCreateRepositorySnapshotPayload value = GitHubCreateRepositorySnapshotPayloadBuilder.builder(
                        DependencyGraphCatalogFixtures.createRepositorySnapshotPayload())
                .manifests(source)
                .build();

        source.clear();

        assertThat(value.manifests()).isEqualTo(Map.of("key", DependencyGraphCatalogFixtures.manifest()));
    }
}
