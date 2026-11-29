package io.github.piotr_janczukowicz.github.api.scim;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubScimApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubScimApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubScimApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubScimApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubScimApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listProvisionedIdentities_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        HTTP.stub(
                GET,
                "/scim/v2/organizations/org/Users",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubScimUserList.class, "scim-user-list.json")));

        final List<GitHubScimUser> items =
                call(api -> api.listProvisionedIdentities("org").all());

        assertThat(items)
                .containsExactlyElementsOf(ScimCatalogFixtures.scimUserList().resources());
        HTTP.verifyRequested(GET, "/scim/v2/organizations/org/Users");
        HTTP.verifyQueryParam(GET, "/scim/v2/organizations/org/Users", "startIndex", "1");
        HTTP.verifyNoQueryParam(GET, "/scim/v2/organizations/org/Users", "count");
        HTTP.verifyNoQueryParam(GET, "/scim/v2/organizations/org/Users", "filter");
        HTTP.verifyAbsentBody(GET, "/scim/v2/organizations/org/Users");
        HTTP.verifyHeader(GET, "/scim/v2/organizations/org/Users", "Accept", "application/scim+json");
    }

    @Test
    void provisionAndInviteUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/scim/v2/organizations/org/Users",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubScimUser.class, "scim-user.json")));

        final GitHubScimUser result =
                call(api -> api.provisionAndInviteUser("org", ScimCatalogFixtures.provisionAndInviteUserPayload()));

        assertThat(result).isEqualTo(ScimCatalogFixtures.scimUser());
        HTTP.verifyRequested(POST, "/scim/v2/organizations/org/Users");
        HTTP.verifyBody(
                POST,
                "/scim/v2/organizations/org/Users",
                GitHubApiStubSupport.json(ScimCatalogFixtures.provisionAndInviteUserPayload()));
        HTTP.verifyHeader(POST, "/scim/v2/organizations/org/Users", "Content-Type", "application/json");
        HTTP.verifyHeader(POST, "/scim/v2/organizations/org/Users", "Accept", "application/scim+json");
    }

    @Test
    void provisionAndInviteUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/scim/v2/organizations/org/Users", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubScimApi, Object> request =
                api -> api.provisionAndInviteUser("org", ScimCatalogFixtures.provisionAndInviteUserPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/scim/v2/organizations/org/Users");
    }

    @Test
    void getProvisioningInformationForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/scim/v2/organizations/org/Users/scim_user_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubScimUser.class, "scim-user.json")));

        final Optional<GitHubScimUser> result =
                call(api -> api.getProvisioningInformationForUser("org", "scim_user_id"));

        assertThat(result).contains(ScimCatalogFixtures.scimUser());
        HTTP.verifyRequested(GET, "/scim/v2/organizations/org/Users/scim_user_id");
        HTTP.verifyAbsentBody(GET, "/scim/v2/organizations/org/Users/scim_user_id");
        HTTP.verifyHeader(GET, "/scim/v2/organizations/org/Users/scim_user_id", "Accept", "application/scim+json");
    }

    @Test
    void getProvisioningInformationForUser_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/scim/v2/organizations/org/Users/scim_user_id", GitHubApiStubSupport.notFound());

        final Optional<GitHubScimUser> result =
                call(api -> api.getProvisioningInformationForUser("org", "scim_user_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/scim/v2/organizations/org/Users/scim_user_id");
    }

    @Test
    void setInformationForProvisionedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/scim/v2/organizations/org/Users/scim_user_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubScimUser.class, "scim-user.json")));

        final GitHubScimUser result = call(api -> api.setInformationForProvisionedUser(
                "org", "scim_user_id", ScimCatalogFixtures.setInformationForProvisionedUserPayload()));

        assertThat(result).isEqualTo(ScimCatalogFixtures.scimUser());
        HTTP.verifyRequested(PUT, "/scim/v2/organizations/org/Users/scim_user_id");
        HTTP.verifyBody(
                PUT,
                "/scim/v2/organizations/org/Users/scim_user_id",
                GitHubApiStubSupport.json(ScimCatalogFixtures.setInformationForProvisionedUserPayload()));
        HTTP.verifyHeader(PUT, "/scim/v2/organizations/org/Users/scim_user_id", "Content-Type", "application/json");
        HTTP.verifyHeader(PUT, "/scim/v2/organizations/org/Users/scim_user_id", "Accept", "application/scim+json");
    }

    @Test
    void setInformationForProvisionedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/scim/v2/organizations/org/Users/scim_user_id", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubScimApi, Object> request = api -> api.setInformationForProvisionedUser(
                "org", "scim_user_id", ScimCatalogFixtures.setInformationForProvisionedUserPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/scim/v2/organizations/org/Users/scim_user_id");
    }

    @Test
    void updateAttributeForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/scim/v2/organizations/org/Users/scim_user_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubScimUser.class, "scim-user.json")));

        final GitHubScimUser result = call(api ->
                api.updateAttributeForUser("org", "scim_user_id", ScimCatalogFixtures.updateAttributeForUserPayload()));

        assertThat(result).isEqualTo(ScimCatalogFixtures.scimUser());
        HTTP.verifyRequested(PATCH, "/scim/v2/organizations/org/Users/scim_user_id");
        HTTP.verifyBody(
                PATCH,
                "/scim/v2/organizations/org/Users/scim_user_id",
                GitHubApiStubSupport.json(ScimCatalogFixtures.updateAttributeForUserPayload()));
        HTTP.verifyHeader(PATCH, "/scim/v2/organizations/org/Users/scim_user_id", "Content-Type", "application/json");
        HTTP.verifyHeader(PATCH, "/scim/v2/organizations/org/Users/scim_user_id", "Accept", "application/scim+json");
    }

    @Test
    void updateAttributeForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/scim/v2/organizations/org/Users/scim_user_id", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubScimApi, Object> request = api ->
                api.updateAttributeForUser("org", "scim_user_id", ScimCatalogFixtures.updateAttributeForUserPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/scim/v2/organizations/org/Users/scim_user_id");
    }

    @Test
    void deleteUserFromOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/scim/v2/organizations/org/Users/scim_user_id", GitHubApiStubSupport.noContent());

        run(api -> api.deleteUserFromOrg("org", "scim_user_id"));

        HTTP.verifyRequested(DELETE, "/scim/v2/organizations/org/Users/scim_user_id");
        HTTP.verifyAbsentBody(DELETE, "/scim/v2/organizations/org/Users/scim_user_id");
        HTTP.verifyHeader(DELETE, "/scim/v2/organizations/org/Users/scim_user_id", "Accept", "application/scim+json");
    }

    @Test
    void deleteUserFromOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/scim/v2/organizations/org/Users/scim_user_id", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubScimApi> request = api -> api.deleteUserFromOrg("org", "scim_user_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/scim/v2/organizations/org/Users/scim_user_id");
    }
}
