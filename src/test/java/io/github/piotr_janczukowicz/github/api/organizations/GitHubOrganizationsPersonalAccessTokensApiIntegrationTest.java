package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubOrganizationsPersonalAccessTokensApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubOrganizationsPersonalAccessTokensApi, R> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubOrganizationsPersonalAccessTokensApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubOrganizationsPersonalAccessTokensApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubOrganizationsPersonalAccessTokensApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listPatGrantRequests_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/personal-access-token-requests",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubOrganizationPatGrantRequest.class, "organization-pat-grant-request.json")
                                + "]")
                        .header("Link", "<" + base + "/orgs/org/personal-access-token-requests?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubOrganizationPatGrantRequest.class, "organization-pat-grant-request.json")
                        + "]"));

        final List<GitHubOrganizationPatGrantRequest> items =
                call(api -> api.listPatGrantRequests("org").all());

        assertThat(items)
                .containsExactly(
                        OrganizationsCatalogFixtures.organizationPatGrantRequest(),
                        OrganizationsCatalogFixtures.organizationPatGrantRequest());
        HTTP.verifyRequested(GET, "/orgs/org/personal-access-token-requests", 2);
    }

    @Test
    void reviewPatGrantRequestsInBulk_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/orgs/org/personal-access-token-requests", GitHubApiStubSupport.noContent());

        run(api -> api.reviewPatGrantRequestsInBulk(
                "org", OrganizationsCatalogFixtures.reviewPatGrantRequestsInBulkPayload()));

        HTTP.verifyRequested(POST, "/orgs/org/personal-access-token-requests");
        HTTP.verifyBody(
                POST,
                "/orgs/org/personal-access-token-requests",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.reviewPatGrantRequestsInBulkPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/personal-access-token-requests", "Content-Type", "application/json");
    }

    @Test
    void reviewPatGrantRequestsInBulk_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/personal-access-token-requests", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsPersonalAccessTokensApi> request = api -> api.reviewPatGrantRequestsInBulk(
                "org", OrganizationsCatalogFixtures.reviewPatGrantRequestsInBulkPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/personal-access-token-requests");
    }

    @Test
    void reviewPatGrantRequest_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/orgs/org/personal-access-token-requests/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.reviewPatGrantRequest(
                "org", 3_000_000_000L, OrganizationsCatalogFixtures.reviewPatGrantRequestPayload()));

        HTTP.verifyRequested(POST, "/orgs/org/personal-access-token-requests/3000000000");
        HTTP.verifyBody(
                POST,
                "/orgs/org/personal-access-token-requests/3000000000",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.reviewPatGrantRequestPayload()));
        HTTP.verifyHeader(
                POST, "/orgs/org/personal-access-token-requests/3000000000", "Content-Type", "application/json");
    }

    @Test
    void reviewPatGrantRequest_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/personal-access-token-requests/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsPersonalAccessTokensApi> request = api -> api.reviewPatGrantRequest(
                "org", 3_000_000_000L, OrganizationsCatalogFixtures.reviewPatGrantRequestPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/personal-access-token-requests/3000000000");
    }

    @Test
    void listPatGrantRequestRepositories_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/personal-access-token-requests/3000000000/repositories",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/orgs/org/personal-access-token-requests/3000000000/repositories?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final List<GitHubMinimalRepository> items = call(api ->
                api.listPatGrantRequestRepositories("org", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.minimalRepository(), CommonCatalogFixtures.minimalRepository());
        HTTP.verifyRequested(GET, "/orgs/org/personal-access-token-requests/3000000000/repositories", 2);
    }

    @Test
    void listPatGrants_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/personal-access-tokens",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubOrganizationPatGrant.class, "organization-pat-grant.json")
                                + "]")
                        .header("Link", "<" + base + "/orgs/org/personal-access-tokens?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubOrganizationPatGrant.class, "organization-pat-grant.json") + "]"));

        final List<GitHubOrganizationPatGrant> items =
                call(api -> api.listPatGrants("org").all());

        assertThat(items)
                .containsExactly(
                        OrganizationsCatalogFixtures.organizationPatGrant(),
                        OrganizationsCatalogFixtures.organizationPatGrant());
        HTTP.verifyRequested(GET, "/orgs/org/personal-access-tokens", 2);
    }

    @Test
    void updatePatAccesses_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/orgs/org/personal-access-tokens", GitHubApiStubSupport.noContent());

        run(api -> api.updatePatAccesses("org", OrganizationsCatalogFixtures.updatePatAccessesPayload()));

        HTTP.verifyRequested(POST, "/orgs/org/personal-access-tokens");
        HTTP.verifyBody(
                POST,
                "/orgs/org/personal-access-tokens",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.updatePatAccessesPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/personal-access-tokens", "Content-Type", "application/json");
    }

    @Test
    void updatePatAccesses_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/personal-access-tokens", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsPersonalAccessTokensApi> request =
                api -> api.updatePatAccesses("org", OrganizationsCatalogFixtures.updatePatAccessesPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/personal-access-tokens");
    }

    @Test
    void updatePatAccess_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/orgs/org/personal-access-tokens/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.updatePatAccess("org", 3_000_000_000L, OrganizationsCatalogFixtures.updatePatAccessPayload()));

        HTTP.verifyRequested(POST, "/orgs/org/personal-access-tokens/3000000000");
        HTTP.verifyBody(
                POST,
                "/orgs/org/personal-access-tokens/3000000000",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.updatePatAccessPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/personal-access-tokens/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updatePatAccess_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/personal-access-tokens/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsPersonalAccessTokensApi> request = api ->
                api.updatePatAccess("org", 3_000_000_000L, OrganizationsCatalogFixtures.updatePatAccessPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/personal-access-tokens/3000000000");
    }

    @Test
    void listPatGrantRepositories_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/personal-access-tokens/3000000000/repositories",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/orgs/org/personal-access-tokens/3000000000/repositories?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final List<GitHubMinimalRepository> items =
                call(api -> api.listPatGrantRepositories("org", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.minimalRepository(), CommonCatalogFixtures.minimalRepository());
        HTTP.verifyRequested(GET, "/orgs/org/personal-access-tokens/3000000000/repositories", 2);
    }
}
