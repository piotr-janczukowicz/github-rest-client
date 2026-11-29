package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAddLabelsPayloadTest {

    @Test
    void constructor_shouldRefuse_whenLabelsHasTooFewItems() {
        final GitHubAddLabelsPayloadBuilder builder = GitHubAddLabelsPayloadBuilder.builder(
                        IssuesCatalogFixtures.addLabelsPayload())
                .labels(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveLabelsNull_whenLabelsIsNull() {
        final GitHubAddLabelsPayload value = GitHubAddLabelsPayloadBuilder.builder(
                        IssuesCatalogFixtures.addLabelsPayload())
                .labels(null)
                .build();

        assertThat(value.labels()).isNull();
    }

    @Test
    void constructor_shouldCopyLabels_whenSourceChanges() {
        final List<GitHubAddLabelsLabel> source = new ArrayList<>(List.of(GitHubAddLabelsLabel.of("text")));
        final GitHubAddLabelsPayload value = GitHubAddLabelsPayloadBuilder.builder(
                        IssuesCatalogFixtures.addLabelsPayload())
                .labels(source)
                .build();

        source.clear();

        assertThat(value.labels()).isEqualTo(List.of(GitHubAddLabelsLabel.of("text")));
    }
}
