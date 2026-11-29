package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueFieldValue;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubIssuesIssueFieldValuesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubIssuesIssueFieldValuesApi api() {
        return new GitHubIssuesIssueFieldValuesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubIssuesIssueFieldValuesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listIssueFieldValuesForIssue_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubIssueFieldValue.class, "issue-field-value.json") + "]"));

        final GitHubPage<GitHubIssueFieldValue> page =
                api().listIssueFieldValuesForIssue("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.issueFieldValue());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/issues/3000000000/issue-field-values");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listIssueFieldValuesForIssue_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubIssueFieldValue.class, "issue-field-value.json") + "]"));

        final GitHubPage<GitHubIssueFieldValue> page =
                api().listIssueFieldValuesForIssue("owner", "repo", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.issueFieldValue());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/issues/3000000000/issue-field-values");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listIssueFieldValuesForIssue_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubIssuesIssueFieldValuesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listIssueFieldValuesForIssue("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listIssueFieldValuesForIssue_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubIssuesIssueFieldValuesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listIssueFieldValuesForIssue("owner", "repo", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("unsupported pagination request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listIssueFieldValuesForIssue_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubIssuesIssueFieldValuesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listIssueFieldValuesForIssue(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addIssueFieldValues_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubIssuesIssueFieldValuesApi otherFlavor =
                new GitHubIssuesIssueFieldValuesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.addIssueFieldValues(
                "owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.addIssueFieldValuesPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void addIssueFieldValues_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubIssuesIssueFieldValuesApi otherFlavor =
                new GitHubIssuesIssueFieldValuesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.addIssueFieldValues(
                "owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.addIssueFieldValuesPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void addIssueFieldValues_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubIssueFieldValue.class, "issue-field-value.json") + "]"));

        final List<GitHubIssueFieldValue> result = api().addIssueFieldValues(
                        "owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.addIssueFieldValuesPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.issueFieldValue());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/issues/3000000000/issue-field-values");
        });
    }

    @Test
    void addIssueFieldValues_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubIssuesIssueFieldValuesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.addIssueFieldValues("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addIssueFieldValues_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubIssuesIssueFieldValuesApi api = api();
        final GitHubAddIssueFieldValuesPayload payload = IssuesCatalogFixtures.addIssueFieldValuesPayload();

        final Throwable thrown = catchThrowable(() -> api.addIssueFieldValues(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setIssueFieldValues_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubIssuesIssueFieldValuesApi otherFlavor =
                new GitHubIssuesIssueFieldValuesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setIssueFieldValues(
                "owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.setIssueFieldValuesPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setIssueFieldValues_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubIssuesIssueFieldValuesApi otherFlavor =
                new GitHubIssuesIssueFieldValuesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setIssueFieldValues(
                "owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.setIssueFieldValuesPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setIssueFieldValues_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubIssueFieldValue.class, "issue-field-value.json") + "]"));

        final List<GitHubIssueFieldValue> result = api().setIssueFieldValues(
                        "owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.setIssueFieldValuesPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.issueFieldValue());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/issues/3000000000/issue-field-values");
        });
    }

    @Test
    void setIssueFieldValues_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubIssuesIssueFieldValuesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setIssueFieldValues("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setIssueFieldValues_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubIssuesIssueFieldValuesApi api = api();
        final GitHubSetIssueFieldValuesPayload payload = IssuesCatalogFixtures.setIssueFieldValuesPayload();

        final Throwable thrown = catchThrowable(() -> api.setIssueFieldValues(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteIssueFieldValue_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubIssuesIssueFieldValuesApi otherFlavor =
                new GitHubIssuesIssueFieldValuesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.deleteIssueFieldValue("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteIssueFieldValue_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubIssuesIssueFieldValuesApi otherFlavor =
                new GitHubIssuesIssueFieldValuesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.deleteIssueFieldValue("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteIssueFieldValue_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteIssueFieldValue("owner", "repo", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/issues/3000000000/issue-field-values/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteIssueFieldValue_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteIssueFieldValue("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteIssueFieldValue_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubIssuesIssueFieldValuesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteIssueFieldValue(value, "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
