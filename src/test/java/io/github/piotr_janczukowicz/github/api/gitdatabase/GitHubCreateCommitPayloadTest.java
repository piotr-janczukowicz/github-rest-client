package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateCommitPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenMessageIsNull() {
        final GitHubCreateCommitPayloadBuilder builder = GitHubCreateCommitPayloadBuilder.builder(
                        GitDatabaseCatalogFixtures.createCommitPayload())
                .message(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("message");
    }

    @Test
    void constructor_shouldRefuseNull_whenTreeIsNull() {
        final GitHubCreateCommitPayloadBuilder builder = GitHubCreateCommitPayloadBuilder.builder(
                        GitDatabaseCatalogFixtures.createCommitPayload())
                .tree(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("tree");
    }

    @Test
    void constructor_shouldCopyParents_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCreateCommitPayload value = GitHubCreateCommitPayloadBuilder.builder(
                        GitDatabaseCatalogFixtures.createCommitPayload())
                .parents(source)
                .build();

        source.clear();

        assertThat(value.parents()).isEqualTo(List.of("item-0"));
    }
}
