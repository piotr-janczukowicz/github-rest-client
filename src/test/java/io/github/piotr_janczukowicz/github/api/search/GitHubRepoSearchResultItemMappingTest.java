package io.github.piotr_janczukowicz.github.api.search;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.BaseMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.node.ObjectNode;

class GitHubRepoSearchResultItemMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldLeaveHasDownloadsNull_whenTheSearchResultOmitsIt() {
        final ObjectNode tree = (ObjectNode) treeOf(SearchCatalogFixtures.repoSearchResultItem());
        tree.remove("has_downloads");

        final GitHubRepoSearchResultItem decoded = decodeText(tree.toString(), GitHubRepoSearchResultItem.class);

        assertThat(decoded.hasDownloads()).isNull();
        assertThat(decoded.name())
                .isEqualTo(SearchCatalogFixtures.repoSearchResultItem().name());
    }
}
