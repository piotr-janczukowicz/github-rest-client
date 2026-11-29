package io.github.piotr_janczukowicz.github.api.codesecurity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDetachConfigurationPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenSelectedRepositoryIdsIsNull() {
        final GitHubDetachConfigurationPayloadBuilder builder = GitHubDetachConfigurationPayloadBuilder.builder(
                        CodeSecurityCatalogFixtures.detachConfigurationPayload())
                .selectedRepositoryIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("selectedRepositoryIds");
    }

    @Test
    void constructor_shouldRefuse_whenSelectedRepositoryIdsHasTooFewItems() {
        final GitHubDetachConfigurationPayloadBuilder builder = GitHubDetachConfigurationPayloadBuilder.builder(
                        CodeSecurityCatalogFixtures.detachConfigurationPayload())
                .selectedRepositoryIds(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenSelectedRepositoryIdsHasTooManyItems() {
        final GitHubDetachConfigurationPayloadBuilder builder = GitHubDetachConfigurationPayloadBuilder.builder(
                        CodeSecurityCatalogFixtures.detachConfigurationPayload())
                .selectedRepositoryIds(
                        IntStream.rangeClosed(0, 250).mapToObj(i -> i + 1L).toList());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopySelectedRepositoryIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubDetachConfigurationPayload value = GitHubDetachConfigurationPayloadBuilder.builder(
                        CodeSecurityCatalogFixtures.detachConfigurationPayload())
                .selectedRepositoryIds(source)
                .build();

        source.clear();

        assertThat(value.selectedRepositoryIds()).isEqualTo(List.of(1L));
    }
}
