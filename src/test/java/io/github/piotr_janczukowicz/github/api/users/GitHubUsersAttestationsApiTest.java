package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubAttestation;
import io.github.piotr_janczukowicz.github.api.common.GitHubAttestations;
import io.github.piotr_janczukowicz.github.api.common.GitHubAttestationsBulk;
import io.github.piotr_janczukowicz.github.api.common.GitHubDeleteAttestationsBulkPayload;
import io.github.piotr_janczukowicz.github.api.common.GitHubListAttestationsBulkPayload;
import io.github.piotr_janczukowicz.github.api.common.GitHubListAttestationsFilter;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubCursorRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubUsersAttestationsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubUsersAttestationsApi api() {
        return new GitHubUsersAttestationsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubUsersAttestationsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listAttestationsBulk_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubUsersAttestationsApi otherFlavor =
                new GitHubUsersAttestationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.listAttestationsBulk("username", CommonCatalogFixtures.listAttestationsBulkPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listAttestationsBulk_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubUsersAttestationsApi otherFlavor =
                new GitHubUsersAttestationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.listAttestationsBulk("username", CommonCatalogFixtures.listAttestationsBulkPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listAttestationsBulk_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubAttestationsBulk.class, "attestations-bulk.json")));

        final GitHubAttestationsBulk result =
                api().listAttestationsBulk("username", CommonCatalogFixtures.listAttestationsBulkPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.attestationsBulk());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /users/username/attestations/bulk-list");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"subject_digests\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void listAttestationsBulk_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().listAttestationsBulk("username", CommonCatalogFixtures.listAttestationsBulkPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void listAttestationsBulk_shouldSendThePageRequest_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubAttestationsBulk.class, "attestations-bulk.json")));

        api().listAttestationsBulk(
                        "username",
                        CommonCatalogFixtures.listAttestationsBulkPayload(),
                        GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("after", "c");
    }

    @Test
    void listAttestationsBulk_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubUsersAttestationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAttestationsBulk("username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAttestationsBulk_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubUsersAttestationsApi api = api();
        final GitHubListAttestationsBulkPayload payload = CommonCatalogFixtures.listAttestationsBulkPayload();

        final Throwable thrown = catchThrowable(() -> api.listAttestationsBulk("username", payload, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAttestationsBulk_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubUsersAttestationsApi api = api();
        final GitHubListAttestationsBulkPayload payload = CommonCatalogFixtures.listAttestationsBulkPayload();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listAttestationsBulk("username", payload, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listAttestationsBulk_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubUsersAttestationsApi api = api();
        final GitHubListAttestationsBulkPayload payload = CommonCatalogFixtures.listAttestationsBulkPayload();

        final Throwable thrown = catchThrowable(() -> api.listAttestationsBulk(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteAttestationsBulk_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubUsersAttestationsApi otherFlavor =
                new GitHubUsersAttestationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.deleteAttestationsBulk("username", CommonCatalogFixtures.deleteAttestationsBulkPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteAttestationsBulk_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubUsersAttestationsApi otherFlavor =
                new GitHubUsersAttestationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.deleteAttestationsBulk("username", CommonCatalogFixtures.deleteAttestationsBulkPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteAttestationsBulk_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteAttestationsBulk("username", CommonCatalogFixtures.deleteAttestationsBulkPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /users/username/attestations/delete-request");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"subject_digests\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void deleteAttestationsBulk_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deleteAttestationsBulk("username", CommonCatalogFixtures.deleteAttestationsBulkPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void deleteAttestationsBulk_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubUsersAttestationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteAttestationsBulk("username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteAttestationsBulk_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubUsersAttestationsApi api = api();
        final GitHubDeleteAttestationsBulkPayload payload = CommonCatalogFixtures.deleteAttestationsBulkPayload();

        final Throwable thrown = catchThrowable(() -> api.deleteAttestationsBulk(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteAttestationsBySubjectDigest_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubUsersAttestationsApi otherFlavor =
                new GitHubUsersAttestationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteAttestationsBySubjectDigest("username", "subject_digest"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteAttestationsBySubjectDigest_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubUsersAttestationsApi otherFlavor =
                new GitHubUsersAttestationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteAttestationsBySubjectDigest("username", "subject_digest"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteAttestationsBySubjectDigest_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteAttestationsBySubjectDigest("username", "subject_digest");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /users/username/attestations/digest/subject_digest");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteAttestationsBySubjectDigest_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteAttestationsBySubjectDigest("username", "subject_digest"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteAttestationsBySubjectDigest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubUsersAttestationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteAttestationsBySubjectDigest(value, "subject_digest"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteAttestationsById_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubUsersAttestationsApi otherFlavor =
                new GitHubUsersAttestationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteAttestationsById("username", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteAttestationsById_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubUsersAttestationsApi otherFlavor =
                new GitHubUsersAttestationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteAttestationsById("username", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteAttestationsById_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteAttestationsById("username", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /users/username/attestations/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteAttestationsById_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteAttestationsById("username", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteAttestationsById_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubUsersAttestationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteAttestationsById(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAttestations_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubUsersAttestationsApi otherFlavor =
                new GitHubUsersAttestationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listAttestations("username", "subject_digest"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listAttestations_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubUsersAttestationsApi otherFlavor =
                new GitHubUsersAttestationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listAttestations("username", "subject_digest"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listAttestations_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubAttestations.class, "attestations.json")));

        final GitHubPage<GitHubAttestation> page = api().listAttestations("username", "subject_digest");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.attestations().attestations());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/attestations/subject_digest");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listAttestations_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubAttestations.class, "attestations.json")));

        final GitHubPage<GitHubAttestation> page =
                api().listAttestations("username", "subject_digest", CommonCatalogFixtures.listAttestationsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.attestations().attestations());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/attestations/subject_digest");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("predicate_type", "predicate_type");
        });
    }

    @Test
    void listAttestations_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubAttestations.class, "attestations.json")));

        final GitHubPage<GitHubAttestation> page =
                api().listAttestations("username", "subject_digest", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.attestations().attestations());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/attestations/subject_digest");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listAttestations_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubAttestations.class, "attestations.json")));

        final GitHubPage<GitHubAttestation> page = api().listAttestations(
                        "username",
                        "subject_digest",
                        CommonCatalogFixtures.listAttestationsFilter(),
                        GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.attestations().attestations());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/attestations/subject_digest");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("predicate_type", "predicate_type");
        });
    }

    @Test
    void listAttestations_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubUsersAttestationsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listAttestations("username", "subject_digest", (GitHubListAttestationsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAttestations_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubUsersAttestationsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listAttestations("username", "subject_digest", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAttestations_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubUsersAttestationsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listAttestations("username", "subject_digest", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listAttestations_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubUsersAttestationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAttestations(value, "subject_digest"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
