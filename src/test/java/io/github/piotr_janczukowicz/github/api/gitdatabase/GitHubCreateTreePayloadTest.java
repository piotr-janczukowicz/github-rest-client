package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateTreePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenTreeIsNull() {
        final GitHubCreateTreePayloadBuilder builder = GitHubCreateTreePayloadBuilder.builder(
                        GitDatabaseCatalogFixtures.createTreePayload())
                .tree(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("tree");
    }

    @Test
    void constructor_shouldCopyTree_whenSourceChanges() {
        final List<GitHubCreateTreeEntry> source =
                new ArrayList<>(List.of(GitDatabaseCatalogFixtures.createTreeEntry()));
        final GitHubCreateTreePayload value = GitHubCreateTreePayloadBuilder.builder(
                        GitDatabaseCatalogFixtures.createTreePayload())
                .tree(source)
                .build();

        source.clear();

        assertThat(value.tree()).isEqualTo(List.of(GitDatabaseCatalogFixtures.createTreeEntry()));
    }
}
