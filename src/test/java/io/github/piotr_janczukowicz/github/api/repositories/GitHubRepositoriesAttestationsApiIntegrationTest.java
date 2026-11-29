package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubAttestation;
import io.github.piotr_janczukowicz.github.api.common.GitHubAttestations;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubRepositoriesAttestationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubRepositoriesAttestationsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubRepositoriesAttestationsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void createAttestation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/attestations",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCreatedAttestation.class, "created-attestation.json")));

        final GitHubCreatedAttestation result = call(
                api -> api.createAttestation("owner", "repo", RepositoriesCatalogFixtures.createAttestationPayload()));

        assertThat(result).isEqualTo(RepositoriesCatalogFixtures.createdAttestation());
        HTTP.verifyRequested(POST, "/repos/owner/repo/attestations");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/attestations",
                GitHubApiStubSupport.json(RepositoriesCatalogFixtures.createAttestationPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/attestations", "Content-Type", "application/json");
    }

    @Test
    void createAttestation_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/attestations", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubRepositoriesAttestationsApi, Object> request =
                api -> api.createAttestation("owner", "repo", RepositoriesCatalogFixtures.createAttestationPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/attestations");
    }

    @Test
    void listAttestations_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/attestations/subject_digest",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubAttestations.class, "attestations.json"))
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/attestations/subject_digest?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubAttestations.class, "attestations.json")));

        final List<GitHubAttestation> items = call(
                api -> api.listAttestations("owner", "repo", "subject_digest").all());

        final List<GitHubAttestation> once =
                CommonCatalogFixtures.attestations().attestations();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/attestations/subject_digest", 2);
    }
}
