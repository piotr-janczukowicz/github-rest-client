package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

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
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubActionsPoliciesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubActionsPoliciesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubActionsPoliciesApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubActionsPoliciesApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubActionsPoliciesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getOrgActionsPolicies_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/actions/policies",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubActionsPolicies.class, "actions-policies.json"))
                        .header("Link", "<" + base + "/orgs/org/actions/policies?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubActionsPolicies.class, "actions-policies.json")));

        final List<GitHubActionsPolicy> items =
                call(api -> api.getOrgActionsPolicies("org").all());

        final List<GitHubActionsPolicy> once =
                ActionsCatalogFixtures.actionsPolicies().policies();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/actions/policies", 2);
    }

    @Test
    void createOrgActionsPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/actions/policies",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubActionsPolicy.class, "actions-policy.json")));

        final GitHubActionsPolicy result =
                call(api -> api.createOrgActionsPolicy("org", ActionsCatalogFixtures.createOrgActionsPolicyPayload()));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsPolicy());
        HTTP.verifyRequested(POST, "/orgs/org/actions/policies");
        HTTP.verifyBody(
                POST,
                "/orgs/org/actions/policies",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.createOrgActionsPolicyPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/actions/policies", "Content-Type", "application/json");
    }

    @Test
    void createOrgActionsPolicy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/actions/policies", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsPoliciesApi, Object> request =
                api -> api.createOrgActionsPolicy("org", ActionsCatalogFixtures.createOrgActionsPolicyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/actions/policies");
    }

    @Test
    void getOrgActionsPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/policies/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubActionsPolicy.class, "actions-policy.json")));

        final Optional<GitHubActionsPolicy> result = call(api -> api.getOrgActionsPolicy("org", 3_000_000_000L));

        assertThat(result).contains(ActionsCatalogFixtures.actionsPolicy());
        HTTP.verifyRequested(GET, "/orgs/org/actions/policies/3000000000");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/policies/3000000000");
    }

    @Test
    void getOrgActionsPolicy_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/actions/policies/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubActionsPolicy> result = call(api -> api.getOrgActionsPolicy("org", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/actions/policies/3000000000");
    }

    @Test
    void updateOrgActionsPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/orgs/org/actions/policies/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubActionsPolicy.class, "actions-policy.json")));

        final GitHubActionsPolicy result = call(api -> api.updateOrgActionsPolicy(
                "org", 3_000_000_000L, ActionsCatalogFixtures.updateOrgActionsPolicyPayload()));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsPolicy());
        HTTP.verifyRequested(PUT, "/orgs/org/actions/policies/3000000000");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/actions/policies/3000000000",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.updateOrgActionsPolicyPayload()));
        HTTP.verifyHeader(PUT, "/orgs/org/actions/policies/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateOrgActionsPolicy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/actions/policies/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsPoliciesApi, Object> request = api -> api.updateOrgActionsPolicy(
                "org", 3_000_000_000L, ActionsCatalogFixtures.updateOrgActionsPolicyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/actions/policies/3000000000");
    }

    @Test
    void deleteOrgActionsPolicy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/actions/policies/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteOrgActionsPolicy("org", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/actions/policies/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/actions/policies/3000000000");
    }

    @Test
    void deleteOrgActionsPolicy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/actions/policies/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPoliciesApi> request = api -> api.deleteOrgActionsPolicy("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/actions/policies/3000000000");
    }

    @Test
    void getRepoActionsPolicies_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/policies",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubActionsPolicies.class, "actions-policies.json"))
                        .header("Link", "<" + base + "/repos/owner/repo/actions/policies?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubActionsPolicies.class, "actions-policies.json")));

        final List<GitHubActionsPolicy> items =
                call(api -> api.getRepoActionsPolicies("owner", "repo").all());

        final List<GitHubActionsPolicy> once =
                ActionsCatalogFixtures.actionsPolicies().policies();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/policies", 2);
    }

    @Test
    void createRepoActionsPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/actions/policies",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubActionsPolicy.class, "actions-policy.json")));

        final GitHubActionsPolicy result = call(api ->
                api.createRepoActionsPolicy("owner", "repo", ActionsCatalogFixtures.createRepoActionsPolicyPayload()));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsPolicy());
        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/policies");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/actions/policies",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.createRepoActionsPolicyPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/actions/policies", "Content-Type", "application/json");
    }

    @Test
    void createRepoActionsPolicy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/actions/policies", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsPoliciesApi, Object> request = api ->
                api.createRepoActionsPolicy("owner", "repo", ActionsCatalogFixtures.createRepoActionsPolicyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/policies");
    }

    @Test
    void getRepoActionsPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/policies/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubActionsPolicy.class, "actions-policy.json")));

        final Optional<GitHubActionsPolicy> result =
                call(api -> api.getRepoActionsPolicy("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(ActionsCatalogFixtures.actionsPolicy());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/policies/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/policies/3000000000");
    }

    @Test
    void getRepoActionsPolicy_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/actions/policies/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubActionsPolicy> result =
                call(api -> api.getRepoActionsPolicy("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/policies/3000000000");
    }

    @Test
    void updateRepoActionsPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/actions/policies/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubActionsPolicy.class, "actions-policy.json")));

        final GitHubActionsPolicy result = call(api -> api.updateRepoActionsPolicy(
                "owner", "repo", 3_000_000_000L, ActionsCatalogFixtures.updateRepoActionsPolicyPayload()));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsPolicy());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/policies/3000000000");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/actions/policies/3000000000",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.updateRepoActionsPolicyPayload()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/actions/policies/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateRepoActionsPolicy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/actions/policies/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsPoliciesApi, Object> request = api -> api.updateRepoActionsPolicy(
                "owner", "repo", 3_000_000_000L, ActionsCatalogFixtures.updateRepoActionsPolicyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/policies/3000000000");
    }

    @Test
    void deleteRepoActionsPolicy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/actions/policies/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteRepoActionsPolicy("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/actions/policies/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/actions/policies/3000000000");
    }

    @Test
    void deleteRepoActionsPolicy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/actions/policies/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPoliciesApi> request =
                api -> api.deleteRepoActionsPolicy("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/actions/policies/3000000000");
    }

    @Test
    void getEnterpriseActionsPolicies_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/policies",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubActionsPoliciesForEnterprise.class, "actions-policies-for-enterprise.json"))
                        .header("Link", "<" + base + "/enterprises/enterprise/actions/policies?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsPoliciesForEnterprise.class, "actions-policies-for-enterprise.json")));

        final List<GitHubActionsPolicy> items =
                call(api -> api.getEnterpriseActionsPolicies("enterprise").all());

        final List<GitHubActionsPolicy> once =
                ActionsCatalogFixtures.actionsPoliciesForEnterprise().policies();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/policies", 2);
    }

    @Test
    void createEnterpriseActionsPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/actions/policies",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubActionsPolicy.class, "actions-policy.json")));

        final GitHubActionsPolicy result = call(api -> api.createEnterpriseActionsPolicy(
                "enterprise", ActionsCatalogFixtures.createEnterpriseActionsPolicyPayload()));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsPolicy());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/actions/policies");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/actions/policies",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.createEnterpriseActionsPolicyPayload()));
        HTTP.verifyHeader(POST, "/enterprises/enterprise/actions/policies", "Content-Type", "application/json");
    }

    @Test
    void createEnterpriseActionsPolicy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprises/enterprise/actions/policies", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsPoliciesApi, Object> request = api -> api.createEnterpriseActionsPolicy(
                "enterprise", ActionsCatalogFixtures.createEnterpriseActionsPolicyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/actions/policies");
    }

    @Test
    void getEnterpriseActionsPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/policies/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubActionsPolicy.class, "actions-policy.json")));

        final Optional<GitHubActionsPolicy> result =
                call(api -> api.getEnterpriseActionsPolicy("enterprise", 3_000_000_000L));

        assertThat(result).contains(ActionsCatalogFixtures.actionsPolicy());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/policies/3000000000");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/actions/policies/3000000000");
    }

    @Test
    void getEnterpriseActionsPolicy_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/enterprises/enterprise/actions/policies/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubActionsPolicy> result =
                call(api -> api.getEnterpriseActionsPolicy("enterprise", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/policies/3000000000");
    }

    @Test
    void updateEnterpriseActionsPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/actions/policies/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubActionsPolicy.class, "actions-policy.json")));

        final GitHubActionsPolicy result = call(api -> api.updateEnterpriseActionsPolicy(
                "enterprise", 3_000_000_000L, ActionsCatalogFixtures.updateEnterpriseActionsPolicyPayload()));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsPolicy());
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/policies/3000000000");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/actions/policies/3000000000",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.updateEnterpriseActionsPolicyPayload()));
        HTTP.verifyHeader(
                PUT, "/enterprises/enterprise/actions/policies/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateEnterpriseActionsPolicy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/enterprises/enterprise/actions/policies/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsPoliciesApi, Object> request = api -> api.updateEnterpriseActionsPolicy(
                "enterprise", 3_000_000_000L, ActionsCatalogFixtures.updateEnterpriseActionsPolicyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/policies/3000000000");
    }

    @Test
    void deleteEnterpriseActionsPolicy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/enterprises/enterprise/actions/policies/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteEnterpriseActionsPolicy("enterprise", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/actions/policies/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/actions/policies/3000000000");
    }

    @Test
    void deleteEnterpriseActionsPolicy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/enterprises/enterprise/actions/policies/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPoliciesApi> request =
                api -> api.deleteEnterpriseActionsPolicy("enterprise", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/actions/policies/3000000000");
    }
}
