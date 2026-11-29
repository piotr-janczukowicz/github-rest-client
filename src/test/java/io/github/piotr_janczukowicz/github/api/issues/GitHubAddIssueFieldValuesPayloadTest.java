package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAddIssueFieldValuesPayloadTest {

    @Test
    void constructor_shouldRefuse_whenIssueFieldValuesHasTooManyItems() {
        final GitHubAddIssueFieldValuesPayloadBuilder builder = GitHubAddIssueFieldValuesPayloadBuilder.builder(
                        IssuesCatalogFixtures.addIssueFieldValuesPayload())
                .issueFieldValues(List.of(
                        IssuesCatalogFixtures.createIssueFieldValue(),
                        IssuesCatalogFixtures.createIssueFieldValue(),
                        IssuesCatalogFixtures.createIssueFieldValue(),
                        IssuesCatalogFixtures.createIssueFieldValue(),
                        IssuesCatalogFixtures.createIssueFieldValue(),
                        IssuesCatalogFixtures.createIssueFieldValue(),
                        IssuesCatalogFixtures.createIssueFieldValue(),
                        IssuesCatalogFixtures.createIssueFieldValue(),
                        IssuesCatalogFixtures.createIssueFieldValue(),
                        IssuesCatalogFixtures.createIssueFieldValue(),
                        IssuesCatalogFixtures.createIssueFieldValue(),
                        IssuesCatalogFixtures.createIssueFieldValue(),
                        IssuesCatalogFixtures.createIssueFieldValue(),
                        IssuesCatalogFixtures.createIssueFieldValue(),
                        IssuesCatalogFixtures.createIssueFieldValue(),
                        IssuesCatalogFixtures.createIssueFieldValue(),
                        IssuesCatalogFixtures.createIssueFieldValue(),
                        IssuesCatalogFixtures.createIssueFieldValue(),
                        IssuesCatalogFixtures.createIssueFieldValue(),
                        IssuesCatalogFixtures.createIssueFieldValue(),
                        IssuesCatalogFixtures.createIssueFieldValue(),
                        IssuesCatalogFixtures.createIssueFieldValue(),
                        IssuesCatalogFixtures.createIssueFieldValue(),
                        IssuesCatalogFixtures.createIssueFieldValue(),
                        IssuesCatalogFixtures.createIssueFieldValue(),
                        IssuesCatalogFixtures.createIssueFieldValue()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveIssueFieldValuesNull_whenIssueFieldValuesIsNull() {
        final GitHubAddIssueFieldValuesPayload value = GitHubAddIssueFieldValuesPayloadBuilder.builder(
                        IssuesCatalogFixtures.addIssueFieldValuesPayload())
                .issueFieldValues(null)
                .build();

        assertThat(value.issueFieldValues()).isNull();
    }

    @Test
    void constructor_shouldCopyIssueFieldValues_whenSourceChanges() {
        final List<GitHubCreateIssueFieldValue> source =
                new ArrayList<>(List.of(IssuesCatalogFixtures.createIssueFieldValue()));
        final GitHubAddIssueFieldValuesPayload value = GitHubAddIssueFieldValuesPayloadBuilder.builder(
                        IssuesCatalogFixtures.addIssueFieldValuesPayload())
                .issueFieldValues(source)
                .build();

        source.clear();

        assertThat(value.issueFieldValues()).isEqualTo(List.of(IssuesCatalogFixtures.createIssueFieldValue()));
    }
}
