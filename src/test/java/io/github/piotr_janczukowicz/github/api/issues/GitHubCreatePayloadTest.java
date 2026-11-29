package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenTitleIsNull() {
        final GitHubCreatePayloadBuilder builder = GitHubCreatePayloadBuilder.builder(
                        IssuesCatalogFixtures.createPayload())
                .title(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("title");
    }

    @Test
    void constructor_shouldCopyLabels_whenSourceChanges() {
        final List<GitHubCreateIssueLabel> source = new ArrayList<>(List.of(GitHubCreateIssueLabel.of("text")));
        final GitHubCreatePayload value = GitHubCreatePayloadBuilder.builder(IssuesCatalogFixtures.createPayload())
                .labels(source)
                .build();

        source.clear();

        assertThat(value.labels()).isEqualTo(List.of(GitHubCreateIssueLabel.of("text")));
    }

    @Test
    void constructor_shouldCopyAssignees_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCreatePayload value = GitHubCreatePayloadBuilder.builder(IssuesCatalogFixtures.createPayload())
                .assignees(source)
                .build();

        source.clear();

        assertThat(value.assignees()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyIssueFieldValues_whenSourceChanges() {
        final List<GitHubCreateIssueFieldValue> source =
                new ArrayList<>(List.of(IssuesCatalogFixtures.createIssueFieldValue()));
        final GitHubCreatePayload value = GitHubCreatePayloadBuilder.builder(IssuesCatalogFixtures.createPayload())
                .issueFieldValues(source)
                .build();

        source.clear();

        assertThat(value.issueFieldValues()).isEqualTo(List.of(IssuesCatalogFixtures.createIssueFieldValue()));
    }
}
