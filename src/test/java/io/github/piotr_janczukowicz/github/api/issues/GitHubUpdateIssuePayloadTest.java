package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateIssuePayloadTest {

    @Test
    void constructor_shouldCopyLabels_whenSourceChanges() {
        final List<GitHubUpdateIssueLabel> source = new ArrayList<>(List.of(GitHubUpdateIssueLabel.of("text")));
        final GitHubUpdateIssuePayload value = GitHubUpdateIssuePayloadBuilder.builder(
                        IssuesCatalogFixtures.updateIssuePayload())
                .labels(source)
                .build();

        source.clear();

        assertThat(value.labels()).isEqualTo(List.of(GitHubUpdateIssueLabel.of("text")));
    }

    @Test
    void constructor_shouldCopyAssignees_whenSourceChanges() {
        final List<GitHubUpdateIssueAssignee> source = new ArrayList<>(List.of(GitHubUpdateIssueAssignee.of("text")));
        final GitHubUpdateIssuePayload value = GitHubUpdateIssuePayloadBuilder.builder(
                        IssuesCatalogFixtures.updateIssuePayload())
                .assignees(source)
                .build();

        source.clear();

        assertThat(value.assignees()).isEqualTo(List.of(GitHubUpdateIssueAssignee.of("text")));
    }

    @Test
    void constructor_shouldCopyIssueFieldValues_whenSourceChanges() {
        final List<GitHubUpdateIssueFieldValue> source =
                new ArrayList<>(List.of(IssuesCatalogFixtures.updateIssueFieldValue()));
        final GitHubUpdateIssuePayload value = GitHubUpdateIssuePayloadBuilder.builder(
                        IssuesCatalogFixtures.updateIssuePayload())
                .issueFieldValues(source)
                .build();

        source.clear();

        assertThat(value.issueFieldValues()).isEqualTo(List.of(IssuesCatalogFixtures.updateIssueFieldValue()));
    }
}
