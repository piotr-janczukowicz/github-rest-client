package io.github.piotr_janczukowicz.github.api.codespaces;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateCodespaceForAuthenticatedUserPayloadTest {

    @Test
    void constructor_shouldCopyRecentFolders_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateCodespaceForAuthenticatedUserPayload value =
                GitHubUpdateCodespaceForAuthenticatedUserPayloadBuilder.builder(
                                CodespacesCatalogFixtures.updateCodespaceForAuthenticatedUserPayload())
                        .recentFolders(source)
                        .build();

        source.clear();

        assertThat(value.recentFolders()).isEqualTo(List.of("item-0"));
    }
}
