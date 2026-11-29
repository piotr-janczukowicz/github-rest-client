package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAddAssigneesPayloadTest {

    @Test
    void constructor_shouldCopyAssignees_whenSourceChanges() {
        final List<GitHubAddAssigneesAssignee> source = new ArrayList<>(List.of(GitHubAddAssigneesAssignee.of("text")));
        final GitHubAddAssigneesPayload value = GitHubAddAssigneesPayloadBuilder.builder(
                        IssuesCatalogFixtures.addAssigneesPayload())
                .assignees(source)
                .build();

        source.clear();

        assertThat(value.assignees()).isEqualTo(List.of(GitHubAddAssigneesAssignee.of("text")));
    }
}
