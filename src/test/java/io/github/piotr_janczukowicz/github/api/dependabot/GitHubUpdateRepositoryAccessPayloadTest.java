package io.github.piotr_janczukowicz.github.api.dependabot;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateRepositoryAccessPayloadTest {

    @Test
    void constructor_shouldCopyRepositoryIdsToAdd_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubUpdateRepositoryAccessPayload value = GitHubUpdateRepositoryAccessPayloadBuilder.builder(
                        DependabotCatalogFixtures.updateRepositoryAccessPayload())
                .repositoryIdsToAdd(source)
                .build();

        source.clear();

        assertThat(value.repositoryIdsToAdd()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyRepositoryIdsToRemove_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubUpdateRepositoryAccessPayload value = GitHubUpdateRepositoryAccessPayloadBuilder.builder(
                        DependabotCatalogFixtures.updateRepositoryAccessPayload())
                .repositoryIdsToRemove(source)
                .build();

        source.clear();

        assertThat(value.repositoryIdsToRemove()).isEqualTo(List.of(1L));
    }
}
