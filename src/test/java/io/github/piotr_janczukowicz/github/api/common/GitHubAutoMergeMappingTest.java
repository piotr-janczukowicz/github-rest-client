package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.BaseMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubAutoMergeMappingTest extends BaseMappingTest {

    @Test
    void roundTrip_shouldKeepNullCommitText_whenTheCommitTitleAndMessageAreNull() {
        final GitHubAutoMerge value = GitHubAutoMergeBuilder.builder(CommonCatalogFixtures.autoMerge())
                .commitTitle(null)
                .commitMessage(null)
                .build();

        final GitHubAutoMerge decoded = roundTrip(value, GitHubAutoMerge.class);

        assertThat(decoded.commitTitle()).isNull();
        assertThat(decoded.commitMessage()).isNull();
        final JsonNode tree = treeOf(value);
        assertThat(tree.path("commit_title").isNull()).isTrue();
        assertThat(tree.path("commit_message").isNull()).isTrue();
    }
}
