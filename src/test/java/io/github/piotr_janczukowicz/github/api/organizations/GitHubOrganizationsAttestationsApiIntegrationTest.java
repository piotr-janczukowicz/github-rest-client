package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubAttestation;
import io.github.piotr_janczukowicz.github.api.common.GitHubAttestations;
import io.github.piotr_janczukowicz.github.api.common.GitHubAttestationsBulk;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubOrganizationsAttestationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubOrganizationsAttestationsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubOrganizationsAttestationsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubOrganizationsAttestationsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubOrganizationsAttestationsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listAttestationsBulk_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/attestations/bulk-list",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubAttestationsBulk.class, "attestations-bulk.json")));

        final GitHubAttestationsBulk result =
                call(api -> api.listAttestationsBulk("org", CommonCatalogFixtures.listAttestationsBulkPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.attestationsBulk());
        HTTP.verifyRequested(POST, "/orgs/org/attestations/bulk-list");
        HTTP.verifyNoQueryParam(POST, "/orgs/org/attestations/bulk-list", "per_page");
        HTTP.verifyNoQueryParam(POST, "/orgs/org/attestations/bulk-list", "before");
        HTTP.verifyNoQueryParam(POST, "/orgs/org/attestations/bulk-list", "after");
        HTTP.verifyBody(
                POST,
                "/orgs/org/attestations/bulk-list",
                GitHubApiStubSupport.json(CommonCatalogFixtures.listAttestationsBulkPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/attestations/bulk-list", "Content-Type", "application/json");
    }

    @Test
    void listAttestationsBulk_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/attestations/bulk-list", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsAttestationsApi, Object> request =
                api -> api.listAttestationsBulk("org", CommonCatalogFixtures.listAttestationsBulkPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/attestations/bulk-list");
    }

    @Test
    void deleteAttestationsBulk_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/orgs/org/attestations/delete-request", GitHubApiStubSupport.noContent());

        run(api -> api.deleteAttestationsBulk("org", CommonCatalogFixtures.deleteAttestationsBulkPayload()));

        HTTP.verifyRequested(POST, "/orgs/org/attestations/delete-request");
        HTTP.verifyBody(
                POST,
                "/orgs/org/attestations/delete-request",
                GitHubApiStubSupport.json(CommonCatalogFixtures.deleteAttestationsBulkPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/attestations/delete-request", "Content-Type", "application/json");
    }

    @Test
    void deleteAttestationsBulk_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/attestations/delete-request", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsAttestationsApi> request =
                api -> api.deleteAttestationsBulk("org", CommonCatalogFixtures.deleteAttestationsBulkPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/attestations/delete-request");
    }

    @Test
    void deleteAttestationsBySubjectDigest_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/attestations/digest/subject_digest", GitHubApiStubSupport.noContent());

        run(api -> api.deleteAttestationsBySubjectDigest("org", "subject_digest"));

        HTTP.verifyRequested(DELETE, "/orgs/org/attestations/digest/subject_digest");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/attestations/digest/subject_digest");
    }

    @Test
    void deleteAttestationsBySubjectDigest_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/attestations/digest/subject_digest", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsAttestationsApi> request =
                api -> api.deleteAttestationsBySubjectDigest("org", "subject_digest");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/attestations/digest/subject_digest");
    }

    @Test
    void listAttestationRepositories_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/attestations/repositories",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubAttestationRepository.class, "attestation-repository.json")
                                + "]")
                        .header("Link", "<" + base + "/orgs/org/attestations/repositories?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubAttestationRepository.class, "attestation-repository.json")
                                + "]"));

        final List<GitHubAttestationRepository> items =
                call(api -> api.listAttestationRepositories("org").all());

        assertThat(items)
                .containsExactly(
                        OrganizationsCatalogFixtures.attestationRepository(),
                        OrganizationsCatalogFixtures.attestationRepository());
        HTTP.verifyRequested(GET, "/orgs/org/attestations/repositories", 2);
    }

    @Test
    void deleteAttestationsById_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/attestations/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteAttestationsById("org", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/attestations/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/attestations/3000000000");
    }

    @Test
    void deleteAttestationsById_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/attestations/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsAttestationsApi> request =
                api -> api.deleteAttestationsById("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/attestations/3000000000");
    }

    @Test
    void listAttestations_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/attestations/subject_digest",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubAttestations.class, "attestations.json"))
                        .header("Link", "<" + base + "/orgs/org/attestations/subject_digest?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubAttestations.class, "attestations.json")));

        final List<GitHubAttestation> items =
                call(api -> api.listAttestations("org", "subject_digest").all());

        final List<GitHubAttestation> once =
                CommonCatalogFixtures.attestations().attestations();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/attestations/subject_digest", 2);
    }
}
