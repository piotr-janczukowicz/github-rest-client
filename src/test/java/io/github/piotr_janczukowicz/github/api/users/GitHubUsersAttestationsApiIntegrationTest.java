package io.github.piotr_janczukowicz.github.api.users;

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
class GitHubUsersAttestationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubUsersAttestationsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubUsersAttestationsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubUsersAttestationsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubUsersAttestationsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listAttestationsBulk_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/users/username/attestations/bulk-list",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubAttestationsBulk.class, "attestations-bulk.json")));

        final GitHubAttestationsBulk result =
                call(api -> api.listAttestationsBulk("username", CommonCatalogFixtures.listAttestationsBulkPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.attestationsBulk());
        HTTP.verifyRequested(POST, "/users/username/attestations/bulk-list");
        HTTP.verifyNoQueryParam(POST, "/users/username/attestations/bulk-list", "per_page");
        HTTP.verifyNoQueryParam(POST, "/users/username/attestations/bulk-list", "before");
        HTTP.verifyNoQueryParam(POST, "/users/username/attestations/bulk-list", "after");
        HTTP.verifyBody(
                POST,
                "/users/username/attestations/bulk-list",
                GitHubApiStubSupport.json(CommonCatalogFixtures.listAttestationsBulkPayload()));
        HTTP.verifyHeader(POST, "/users/username/attestations/bulk-list", "Content-Type", "application/json");
    }

    @Test
    void listAttestationsBulk_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/users/username/attestations/bulk-list", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubUsersAttestationsApi, Object> request =
                api -> api.listAttestationsBulk("username", CommonCatalogFixtures.listAttestationsBulkPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/users/username/attestations/bulk-list");
    }

    @Test
    void deleteAttestationsBulk_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/users/username/attestations/delete-request", GitHubApiStubSupport.noContent());

        run(api -> api.deleteAttestationsBulk("username", CommonCatalogFixtures.deleteAttestationsBulkPayload()));

        HTTP.verifyRequested(POST, "/users/username/attestations/delete-request");
        HTTP.verifyBody(
                POST,
                "/users/username/attestations/delete-request",
                GitHubApiStubSupport.json(CommonCatalogFixtures.deleteAttestationsBulkPayload()));
        HTTP.verifyHeader(POST, "/users/username/attestations/delete-request", "Content-Type", "application/json");
    }

    @Test
    void deleteAttestationsBulk_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/users/username/attestations/delete-request", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubUsersAttestationsApi> request =
                api -> api.deleteAttestationsBulk("username", CommonCatalogFixtures.deleteAttestationsBulkPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/users/username/attestations/delete-request");
    }

    @Test
    void deleteAttestationsBySubjectDigest_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/users/username/attestations/digest/subject_digest", GitHubApiStubSupport.noContent());

        run(api -> api.deleteAttestationsBySubjectDigest("username", "subject_digest"));

        HTTP.verifyRequested(DELETE, "/users/username/attestations/digest/subject_digest");
        HTTP.verifyAbsentBody(DELETE, "/users/username/attestations/digest/subject_digest");
    }

    @Test
    void deleteAttestationsBySubjectDigest_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/users/username/attestations/digest/subject_digest", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubUsersAttestationsApi> request =
                api -> api.deleteAttestationsBySubjectDigest("username", "subject_digest");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/users/username/attestations/digest/subject_digest");
    }

    @Test
    void deleteAttestationsById_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/users/username/attestations/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteAttestationsById("username", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/users/username/attestations/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/users/username/attestations/3000000000");
    }

    @Test
    void deleteAttestationsById_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/users/username/attestations/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubUsersAttestationsApi> request =
                api -> api.deleteAttestationsById("username", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/users/username/attestations/3000000000");
    }

    @Test
    void listAttestations_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/users/username/attestations/subject_digest",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubAttestations.class, "attestations.json"))
                        .header(
                                "Link",
                                "<" + base + "/users/username/attestations/subject_digest?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubAttestations.class, "attestations.json")));

        final List<GitHubAttestation> items =
                call(api -> api.listAttestations("username", "subject_digest").all());

        final List<GitHubAttestation> once =
                CommonCatalogFixtures.attestations().attestations();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/users/username/attestations/subject_digest", 2);
    }
}
