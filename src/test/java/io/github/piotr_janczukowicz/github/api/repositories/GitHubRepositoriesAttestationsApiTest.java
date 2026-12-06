package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubAttestation;
import io.github.piotr_janczukowicz.github.api.common.GitHubAttestations;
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
class GitHubRepositoriesAttestationsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubRepositoriesAttestationsApi api() {
        return new GitHubRepositoriesAttestationsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubRepositoriesAttestationsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void createAttestation_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubRepositoriesAttestationsApi otherFlavor =
                new GitHubRepositoriesAttestationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.createAttestation("owner", "repo", RepositoriesCatalogFixtures.createAttestationPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createAttestation_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubRepositoriesAttestationsApi otherFlavor =
                new GitHubRepositoriesAttestationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.createAttestation("owner", "repo", RepositoriesCatalogFixtures.createAttestationPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createAttestation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCreatedAttestation.class, "created-attestation.json")));

        final GitHubCreatedAttestation result =
                api().createAttestation("owner", "repo", RepositoriesCatalogFixtures.createAttestationPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(RepositoriesCatalogFixtures.createdAttestation());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /repos/owner/repo/attestations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"bundle\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createAttestation_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createAttestation("owner", "repo", RepositoriesCatalogFixtures.createAttestationPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createAttestation_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubRepositoriesAttestationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createAttestation("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createAttestation_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoriesAttestationsApi api = api();
        final GitHubCreateAttestationPayload payload = RepositoriesCatalogFixtures.createAttestationPayload();

        final Throwable thrown = catchThrowable(() -> api.createAttestation(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAttestations_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubRepositoriesAttestationsApi otherFlavor =
                new GitHubRepositoriesAttestationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listAttestations("owner", "repo", "subject_digest"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listAttestations_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubRepositoriesAttestationsApi otherFlavor =
                new GitHubRepositoriesAttestationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listAttestations("owner", "repo", "subject_digest"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listAttestations_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubAttestations.class, "attestations.json")));

        final GitHubPage<GitHubAttestation> page = api().listAttestations("owner", "repo", "subject_digest");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.attestations().attestations());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/attestations/subject_digest");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listAttestations_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubAttestations.class, "attestations.json")));

        final GitHubPage<GitHubAttestation> page = api().listAttestations(
                        "owner", "repo", "subject_digest", RepositoriesCatalogFixtures.listAttestationsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.attestations().attestations());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/attestations/subject_digest");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("predicate_type", "predicate_type");
        });
    }

    @Test
    void listAttestations_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubAttestations.class, "attestations.json")));

        final GitHubPage<GitHubAttestation> page =
                api().listAttestations("owner", "repo", "subject_digest", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.attestations().attestations());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/attestations/subject_digest");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listAttestations_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubAttestations.class, "attestations.json")));

        final GitHubPage<GitHubAttestation> page = api().listAttestations(
                        "owner",
                        "repo",
                        "subject_digest",
                        RepositoriesCatalogFixtures.listAttestationsFilter(),
                        GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.attestations().attestations());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/attestations/subject_digest");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("predicate_type", "predicate_type");
        });
    }

    @Test
    void listAttestations_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubRepositoriesAttestationsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listAttestations("owner", "repo", "subject_digest", (GitHubListAttestationsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAttestations_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubRepositoriesAttestationsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listAttestations("owner", "repo", "subject_digest", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAttestations_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubRepositoriesAttestationsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listAttestations("owner", "repo", "subject_digest", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listAttestations_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoriesAttestationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAttestations(value, "repo", "subject_digest"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
