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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubActionsOidcApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubActionsOidcApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubActionsOidcApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubActionsOidcApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubActionsOidcApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listOidcCustomPropertyInclusionsForEnterprise_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/oidc/customization/properties/repo",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubOidcCustomPropertyInclusion.class, "oidc-custom-property-inclusion.json")
                        + "]"));

        final List<GitHubOidcCustomPropertyInclusion> result =
                call(api -> api.listOidcCustomPropertyInclusionsForEnterprise("enterprise"));

        assertThat(result).containsExactly(ActionsCatalogFixtures.oidcCustomPropertyInclusion());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/oidc/customization/properties/repo");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/actions/oidc/customization/properties/repo");
    }

    @Test
    void createOidcCustomPropertyInclusionForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/actions/oidc/customization/properties/repo",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubOidcCustomPropertyInclusion.class, "oidc-custom-property-inclusion.json")));

        final GitHubOidcCustomPropertyInclusion result = call(api -> api.createOidcCustomPropertyInclusionForEnterprise(
                "enterprise", ActionsCatalogFixtures.oidcCustomPropertyInclusionInput()));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.oidcCustomPropertyInclusion());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/actions/oidc/customization/properties/repo");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/actions/oidc/customization/properties/repo",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.oidcCustomPropertyInclusionInput()));
        HTTP.verifyHeader(
                POST,
                "/enterprises/enterprise/actions/oidc/customization/properties/repo",
                "Content-Type",
                "application/json");
    }

    @Test
    void createOidcCustomPropertyInclusionForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/actions/oidc/customization/properties/repo",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsOidcApi, Object> request =
                api -> api.createOidcCustomPropertyInclusionForEnterprise(
                        "enterprise", ActionsCatalogFixtures.oidcCustomPropertyInclusionInput());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/actions/oidc/customization/properties/repo");
    }

    @Test
    void deleteOidcCustomPropertyInclusionForEnterprise_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/actions/oidc/customization/properties/repo/custom_property_name",
                GitHubApiStubSupport.noContent());

        run(api -> api.deleteOidcCustomPropertyInclusionForEnterprise("enterprise", "custom_property_name"));

        HTTP.verifyRequested(
                DELETE, "/enterprises/enterprise/actions/oidc/customization/properties/repo/custom_property_name");
        HTTP.verifyAbsentBody(
                DELETE, "/enterprises/enterprise/actions/oidc/customization/properties/repo/custom_property_name");
    }

    @Test
    void deleteOidcCustomPropertyInclusionForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/actions/oidc/customization/properties/repo/custom_property_name",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsOidcApi> request =
                api -> api.deleteOidcCustomPropertyInclusionForEnterprise("enterprise", "custom_property_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/enterprises/enterprise/actions/oidc/customization/properties/repo/custom_property_name");
    }

    @Test
    void listOidcCustomPropertyInclusionsForOrg_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/oidc/customization/properties/repo",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubOidcCustomPropertyInclusion.class, "oidc-custom-property-inclusion.json")
                        + "]"));

        final List<GitHubOidcCustomPropertyInclusion> result =
                call(api -> api.listOidcCustomPropertyInclusionsForOrg("org"));

        assertThat(result).containsExactly(ActionsCatalogFixtures.oidcCustomPropertyInclusion());
        HTTP.verifyRequested(GET, "/orgs/org/actions/oidc/customization/properties/repo");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/oidc/customization/properties/repo");
    }

    @Test
    void createOidcCustomPropertyInclusionForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/actions/oidc/customization/properties/repo",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubOidcCustomPropertyInclusion.class, "oidc-custom-property-inclusion.json")));

        final GitHubOidcCustomPropertyInclusion result = call(api -> api.createOidcCustomPropertyInclusionForOrg(
                "org", ActionsCatalogFixtures.oidcCustomPropertyInclusionInput()));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.oidcCustomPropertyInclusion());
        HTTP.verifyRequested(POST, "/orgs/org/actions/oidc/customization/properties/repo");
        HTTP.verifyBody(
                POST,
                "/orgs/org/actions/oidc/customization/properties/repo",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.oidcCustomPropertyInclusionInput()));
        HTTP.verifyHeader(
                POST, "/orgs/org/actions/oidc/customization/properties/repo", "Content-Type", "application/json");
    }

    @Test
    void createOidcCustomPropertyInclusionForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/actions/oidc/customization/properties/repo", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsOidcApi, Object> request = api -> api.createOidcCustomPropertyInclusionForOrg(
                "org", ActionsCatalogFixtures.oidcCustomPropertyInclusionInput());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/actions/oidc/customization/properties/repo");
    }

    @Test
    void deleteOidcCustomPropertyInclusionForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/orgs/org/actions/oidc/customization/properties/repo/custom_property_name",
                GitHubApiStubSupport.noContent());

        run(api -> api.deleteOidcCustomPropertyInclusionForOrg("org", "custom_property_name"));

        HTTP.verifyRequested(DELETE, "/orgs/org/actions/oidc/customization/properties/repo/custom_property_name");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/actions/oidc/customization/properties/repo/custom_property_name");
    }

    @Test
    void deleteOidcCustomPropertyInclusionForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/orgs/org/actions/oidc/customization/properties/repo/custom_property_name",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsOidcApi> request =
                api -> api.deleteOidcCustomPropertyInclusionForOrg("org", "custom_property_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/actions/oidc/customization/properties/repo/custom_property_name");
    }

    @Test
    void getOidcCustomSubTemplateForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/oidc/customization/sub",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubOidcCustomSub.class, "oidc-custom-sub.json")));

        final GitHubOidcCustomSub result = call(api -> api.getOidcCustomSubTemplateForOrg("org"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.oidcCustomSub());
        HTTP.verifyRequested(GET, "/orgs/org/actions/oidc/customization/sub");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/oidc/customization/sub");
    }

    @Test
    void getOidcCustomSubTemplateForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/actions/oidc/customization/sub", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsOidcApi, Object> request = api -> api.getOidcCustomSubTemplateForOrg("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/actions/oidc/customization/sub");
    }

    @Test
    void updateOidcCustomSubTemplateForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/actions/oidc/customization/sub", GitHubApiStubSupport.noContent());

        run(api -> api.updateOidcCustomSubTemplateForOrg(
                "org", ActionsCatalogFixtures.updateOidcCustomSubTemplateForOrgPayload()));

        HTTP.verifyRequested(PUT, "/orgs/org/actions/oidc/customization/sub");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/actions/oidc/customization/sub",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.updateOidcCustomSubTemplateForOrgPayload()));
        HTTP.verifyHeader(PUT, "/orgs/org/actions/oidc/customization/sub", "Content-Type", "application/json");
    }

    @Test
    void updateOidcCustomSubTemplateForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/actions/oidc/customization/sub", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsOidcApi> request = api -> api.updateOidcCustomSubTemplateForOrg(
                "org", ActionsCatalogFixtures.updateOidcCustomSubTemplateForOrgPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/actions/oidc/customization/sub");
    }

    @Test
    void getCustomOidcSubClaimForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/oidc/customization/sub",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubOidcCustomSubRepo.class, "oidc-custom-sub-repo.json")));

        final GitHubOidcCustomSubRepo result = call(api -> api.getCustomOidcSubClaimForRepo("owner", "repo"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.oidcCustomSubRepo());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/oidc/customization/sub");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/oidc/customization/sub");
    }

    @Test
    void getCustomOidcSubClaimForRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/actions/oidc/customization/sub", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsOidcApi, Object> request =
                api -> api.getCustomOidcSubClaimForRepo("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/oidc/customization/sub");
    }

    @Test
    void setCustomOidcSubClaimForRepo_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/repos/owner/repo/actions/oidc/customization/sub", GitHubApiStubSupport.noContent());

        run(api -> api.setCustomOidcSubClaimForRepo(
                "owner", "repo", ActionsCatalogFixtures.setCustomOidcSubClaimForRepoPayload()));

        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/oidc/customization/sub");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/actions/oidc/customization/sub",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.setCustomOidcSubClaimForRepoPayload()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/actions/oidc/customization/sub", "Content-Type", "application/json");
    }

    @Test
    void setCustomOidcSubClaimForRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/actions/oidc/customization/sub", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsOidcApi> request = api -> api.setCustomOidcSubClaimForRepo(
                "owner", "repo", ActionsCatalogFixtures.setCustomOidcSubClaimForRepoPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/oidc/customization/sub");
    }

    @Test
    void setActionsOidcCustomIssuerPolicyForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/enterprises/enterprise/actions/oidc/customization/issuer", GitHubApiStubSupport.noContent());

        run(api -> api.setActionsOidcCustomIssuerPolicyForEnterprise(
                "enterprise", ActionsCatalogFixtures.actionsOidcCustomIssuerPolicyForEnterprise()));

        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/oidc/customization/issuer");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/actions/oidc/customization/issuer",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.actionsOidcCustomIssuerPolicyForEnterprise()));
        HTTP.verifyHeader(
                PUT, "/enterprises/enterprise/actions/oidc/customization/issuer", "Content-Type", "application/json");
    }

    @Test
    void setActionsOidcCustomIssuerPolicyForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/enterprises/enterprise/actions/oidc/customization/issuer", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsOidcApi> request = api -> api.setActionsOidcCustomIssuerPolicyForEnterprise(
                "enterprise", ActionsCatalogFixtures.actionsOidcCustomIssuerPolicyForEnterprise());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/oidc/customization/issuer");
    }
}
