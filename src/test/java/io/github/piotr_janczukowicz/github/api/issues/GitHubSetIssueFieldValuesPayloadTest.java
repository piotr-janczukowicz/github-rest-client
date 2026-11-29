package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSetIssueFieldValuesPayloadTest {

    @Test
    void constructor_shouldRefuse_whenIssueFieldValuesHasTooManyItems() {
        final GitHubSetIssueFieldValuesPayloadBuilder builder = GitHubSetIssueFieldValuesPayloadBuilder.builder(
                        IssuesCatalogFixtures.setIssueFieldValuesPayload())
                .issueFieldValues(List.of(
                        IssuesCatalogFixtures.setIssueFieldValue(),
                        IssuesCatalogFixtures.setIssueFieldValue(),
                        IssuesCatalogFixtures.setIssueFieldValue(),
                        IssuesCatalogFixtures.setIssueFieldValue(),
                        IssuesCatalogFixtures.setIssueFieldValue(),
                        IssuesCatalogFixtures.setIssueFieldValue(),
                        IssuesCatalogFixtures.setIssueFieldValue(),
                        IssuesCatalogFixtures.setIssueFieldValue(),
                        IssuesCatalogFixtures.setIssueFieldValue(),
                        IssuesCatalogFixtures.setIssueFieldValue(),
                        IssuesCatalogFixtures.setIssueFieldValue(),
                        IssuesCatalogFixtures.setIssueFieldValue(),
                        IssuesCatalogFixtures.setIssueFieldValue(),
                        IssuesCatalogFixtures.setIssueFieldValue(),
                        IssuesCatalogFixtures.setIssueFieldValue(),
                        IssuesCatalogFixtures.setIssueFieldValue(),
                        IssuesCatalogFixtures.setIssueFieldValue(),
                        IssuesCatalogFixtures.setIssueFieldValue(),
                        IssuesCatalogFixtures.setIssueFieldValue(),
                        IssuesCatalogFixtures.setIssueFieldValue(),
                        IssuesCatalogFixtures.setIssueFieldValue(),
                        IssuesCatalogFixtures.setIssueFieldValue(),
                        IssuesCatalogFixtures.setIssueFieldValue(),
                        IssuesCatalogFixtures.setIssueFieldValue(),
                        IssuesCatalogFixtures.setIssueFieldValue(),
                        IssuesCatalogFixtures.setIssueFieldValue()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveIssueFieldValuesNull_whenIssueFieldValuesIsNull() {
        final GitHubSetIssueFieldValuesPayload value = GitHubSetIssueFieldValuesPayloadBuilder.builder(
                        IssuesCatalogFixtures.setIssueFieldValuesPayload())
                .issueFieldValues(null)
                .build();

        assertThat(value.issueFieldValues()).isNull();
    }

    @Test
    void constructor_shouldCopyIssueFieldValues_whenSourceChanges() {
        final List<GitHubSetIssueFieldValue> source =
                new ArrayList<>(List.of(IssuesCatalogFixtures.setIssueFieldValue()));
        final GitHubSetIssueFieldValuesPayload value = GitHubSetIssueFieldValuesPayloadBuilder.builder(
                        IssuesCatalogFixtures.setIssueFieldValuesPayload())
                .issueFieldValues(source)
                .build();

        source.clear();

        assertThat(value.issueFieldValues()).isEqualTo(List.of(IssuesCatalogFixtures.setIssueFieldValue()));
    }
}
