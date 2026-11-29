package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueType;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUsersIssueTypesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubUsersIssueTypesApi api() {
        return new GitHubUsersIssueTypesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubUsersIssueTypesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listIssueTypesForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubUsersIssueTypesApi otherFlavor =
                new GitHubUsersIssueTypesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::listIssueTypesForAuthenticatedUser);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listIssueTypesForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubUsersIssueTypesApi otherFlavor =
                new GitHubUsersIssueTypesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::listIssueTypesForAuthenticatedUser);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listIssueTypesForAuthenticatedUser_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubIssueType.class, "issue-type.json") + "]"));

        final List<GitHubIssueType> result = api().listIssueTypesForAuthenticatedUser();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.issueType());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/issue-types");
        });
    }

    @Test
    void createIssueTypeForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubUsersIssueTypesApi otherFlavor =
                new GitHubUsersIssueTypesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.createIssueTypeForAuthenticatedUser(CommonCatalogFixtures.issueTypeRequest()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createIssueTypeForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubUsersIssueTypesApi otherFlavor =
                new GitHubUsersIssueTypesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.createIssueTypeForAuthenticatedUser(CommonCatalogFixtures.issueTypeRequest()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createIssueTypeForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubIssueType.class, "issue-type.json")));

        final GitHubIssueType result =
                api().createIssueTypeForAuthenticatedUser(CommonCatalogFixtures.issueTypeRequest());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.issueType());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /user/issue-types");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createIssueTypeForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createIssueTypeForAuthenticatedUser(CommonCatalogFixtures.issueTypeRequest()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createIssueTypeForAuthenticatedUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubUsersIssueTypesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createIssueTypeForAuthenticatedUser(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateIssueTypeForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubUsersIssueTypesApi otherFlavor =
                new GitHubUsersIssueTypesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateIssueTypeForAuthenticatedUser(
                3_000_000_000L, CommonCatalogFixtures.issueTypeRequest()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateIssueTypeForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubUsersIssueTypesApi otherFlavor =
                new GitHubUsersIssueTypesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateIssueTypeForAuthenticatedUser(
                3_000_000_000L, CommonCatalogFixtures.issueTypeRequest()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateIssueTypeForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubIssueType.class, "issue-type.json")));

        final GitHubIssueType result =
                api().updateIssueTypeForAuthenticatedUser(3_000_000_000L, CommonCatalogFixtures.issueTypeRequest());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.issueType());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /user/issue-types/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateIssueTypeForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().updateIssueTypeForAuthenticatedUser(3_000_000_000L, CommonCatalogFixtures.issueTypeRequest()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateIssueTypeForAuthenticatedUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubUsersIssueTypesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateIssueTypeForAuthenticatedUser(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteIssueTypeForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubUsersIssueTypesApi otherFlavor =
                new GitHubUsersIssueTypesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteIssueTypeForAuthenticatedUser(3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteIssueTypeForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubUsersIssueTypesApi otherFlavor =
                new GitHubUsersIssueTypesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteIssueTypeForAuthenticatedUser(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteIssueTypeForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteIssueTypeForAuthenticatedUser(3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /user/issue-types/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteIssueTypeForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteIssueTypeForAuthenticatedUser(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }
}
