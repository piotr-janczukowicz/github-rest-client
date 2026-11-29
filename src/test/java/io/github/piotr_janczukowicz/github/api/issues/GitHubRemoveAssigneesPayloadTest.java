package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRemoveAssigneesPayloadTest {

    @Test
    void constructor_shouldCopyAssignees_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubRemoveAssigneesPayload value = GitHubRemoveAssigneesPayloadBuilder.builder(
                        IssuesCatalogFixtures.removeAssigneesPayload())
                .assignees(source)
                .build();

        source.clear();

        assertThat(value.assignees()).isEqualTo(List.of("item-0"));
    }
}
