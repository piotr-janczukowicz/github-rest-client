package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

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
class GitHubEnterpriseAdminScimApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminScimApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminScimApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubEnterpriseAdminScimApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubEnterpriseAdminScimApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listProvisionedGroupsEnterprise_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        HTTP.stub(
                GET,
                "/scim/v2/enterprises/enterprise/Groups",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubScimEnterpriseGroupList.class, "scim-enterprise-group-list.json")));

        final List<GitHubScimEnterpriseGroupResponse> items =
                call(api -> api.listProvisionedGroupsEnterprise("enterprise").all());

        assertThat(items)
                .containsExactlyElementsOf(
                        EnterpriseAdminCatalogFixtures.scimEnterpriseGroupList().resources());
        HTTP.verifyRequested(GET, "/scim/v2/enterprises/enterprise/Groups");
        HTTP.verifyQueryParam(GET, "/scim/v2/enterprises/enterprise/Groups", "startIndex", "1");
        HTTP.verifyNoQueryParam(GET, "/scim/v2/enterprises/enterprise/Groups", "filter");
        HTTP.verifyNoQueryParam(GET, "/scim/v2/enterprises/enterprise/Groups", "excludedAttributes");
        HTTP.verifyNoQueryParam(GET, "/scim/v2/enterprises/enterprise/Groups", "count");
        HTTP.verifyAbsentBody(GET, "/scim/v2/enterprises/enterprise/Groups");
        HTTP.verifyHeader(GET, "/scim/v2/enterprises/enterprise/Groups", "Accept", "application/scim+json");
    }

    @Test
    void provisionEnterpriseGroup_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/scim/v2/enterprises/enterprise/Groups",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubScimEnterpriseGroupResponse.class, "scim-enterprise-group-response.json")));

        final GitHubScimEnterpriseGroupResponse result = call(api ->
                api.provisionEnterpriseGroup("enterprise", EnterpriseAdminCatalogFixtures.scimEnterpriseGroup()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.scimEnterpriseGroupResponse());
        HTTP.verifyRequested(POST, "/scim/v2/enterprises/enterprise/Groups");
        HTTP.verifyBody(
                POST,
                "/scim/v2/enterprises/enterprise/Groups",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.scimEnterpriseGroup()));
        HTTP.verifyHeader(POST, "/scim/v2/enterprises/enterprise/Groups", "Content-Type", "application/json");
        HTTP.verifyHeader(POST, "/scim/v2/enterprises/enterprise/Groups", "Accept", "application/scim+json");
    }

    @Test
    void provisionEnterpriseGroup_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/scim/v2/enterprises/enterprise/Groups", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminScimApi, Object> request =
                api -> api.provisionEnterpriseGroup("enterprise", EnterpriseAdminCatalogFixtures.scimEnterpriseGroup());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/scim/v2/enterprises/enterprise/Groups");
    }

    @Test
    void getProvisioningInformationForEnterpriseGroup_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/scim/v2/enterprises/enterprise/Groups/scim_group_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubScimEnterpriseGroupResponse.class, "scim-enterprise-group-response.json")));

        final Optional<GitHubScimEnterpriseGroupResponse> result =
                call(api -> api.getProvisioningInformationForEnterpriseGroup("enterprise", "scim_group_id"));

        assertThat(result).contains(EnterpriseAdminCatalogFixtures.scimEnterpriseGroupResponse());
        HTTP.verifyRequested(GET, "/scim/v2/enterprises/enterprise/Groups/scim_group_id");
        HTTP.verifyNoQueryParam(GET, "/scim/v2/enterprises/enterprise/Groups/scim_group_id", "excludedAttributes");
        HTTP.verifyAbsentBody(GET, "/scim/v2/enterprises/enterprise/Groups/scim_group_id");
        HTTP.verifyHeader(
                GET, "/scim/v2/enterprises/enterprise/Groups/scim_group_id", "Accept", "application/scim+json");
    }

    @Test
    void getProvisioningInformationForEnterpriseGroup_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/scim/v2/enterprises/enterprise/Groups/scim_group_id", GitHubApiStubSupport.notFound());

        final Optional<GitHubScimEnterpriseGroupResponse> result =
                call(api -> api.getProvisioningInformationForEnterpriseGroup("enterprise", "scim_group_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/scim/v2/enterprises/enterprise/Groups/scim_group_id");
    }

    @Test
    void setInformationForProvisionedEnterpriseGroup_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/scim/v2/enterprises/enterprise/Groups/scim_group_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubScimEnterpriseGroupResponse.class, "scim-enterprise-group-response.json")));

        final GitHubScimEnterpriseGroupResponse result = call(api -> api.setInformationForProvisionedEnterpriseGroup(
                "enterprise", "scim_group_id", EnterpriseAdminCatalogFixtures.scimEnterpriseGroup()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.scimEnterpriseGroupResponse());
        HTTP.verifyRequested(PUT, "/scim/v2/enterprises/enterprise/Groups/scim_group_id");
        HTTP.verifyBody(
                PUT,
                "/scim/v2/enterprises/enterprise/Groups/scim_group_id",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.scimEnterpriseGroup()));
        HTTP.verifyHeader(
                PUT, "/scim/v2/enterprises/enterprise/Groups/scim_group_id", "Content-Type", "application/json");
        HTTP.verifyHeader(
                PUT, "/scim/v2/enterprises/enterprise/Groups/scim_group_id", "Accept", "application/scim+json");
    }

    @Test
    void setInformationForProvisionedEnterpriseGroup_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/scim/v2/enterprises/enterprise/Groups/scim_group_id", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminScimApi, Object> request =
                api -> api.setInformationForProvisionedEnterpriseGroup(
                        "enterprise", "scim_group_id", EnterpriseAdminCatalogFixtures.scimEnterpriseGroup());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/scim/v2/enterprises/enterprise/Groups/scim_group_id");
    }

    @Test
    void updateAttributeForEnterpriseGroup_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/scim/v2/enterprises/enterprise/Groups/scim_group_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubScimEnterpriseGroupResponse.class, "scim-enterprise-group-response.json")));

        final Optional<GitHubScimEnterpriseGroupResponse> result = call(api -> api.updateAttributeForEnterpriseGroup(
                "enterprise", "scim_group_id", EnterpriseAdminCatalogFixtures.patchSchema()));

        assertThat(result).contains(EnterpriseAdminCatalogFixtures.scimEnterpriseGroupResponse());
        HTTP.verifyRequested(PATCH, "/scim/v2/enterprises/enterprise/Groups/scim_group_id");
        HTTP.verifyBody(
                PATCH,
                "/scim/v2/enterprises/enterprise/Groups/scim_group_id",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.patchSchema()));
        HTTP.verifyHeader(
                PATCH, "/scim/v2/enterprises/enterprise/Groups/scim_group_id", "Content-Type", "application/json");
        HTTP.verifyHeader(
                PATCH, "/scim/v2/enterprises/enterprise/Groups/scim_group_id", "Accept", "application/scim+json");
    }

    @Test
    void updateAttributeForEnterpriseGroup_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/scim/v2/enterprises/enterprise/Groups/scim_group_id", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminScimApi, Object> request = api -> api.updateAttributeForEnterpriseGroup(
                "enterprise", "scim_group_id", EnterpriseAdminCatalogFixtures.patchSchema());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/scim/v2/enterprises/enterprise/Groups/scim_group_id");
    }

    @Test
    void updateAttributeForEnterpriseGroup_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PATCH, "/scim/v2/enterprises/enterprise/Groups/scim_group_id", GitHubApiStubSupport.noContent());

        final Optional<GitHubScimEnterpriseGroupResponse> result = call(api -> api.updateAttributeForEnterpriseGroup(
                "enterprise", "scim_group_id", EnterpriseAdminCatalogFixtures.patchSchema()));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(PATCH, "/scim/v2/enterprises/enterprise/Groups/scim_group_id");
        HTTP.verifyBody(
                PATCH,
                "/scim/v2/enterprises/enterprise/Groups/scim_group_id",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.patchSchema()));
        HTTP.verifyHeader(
                PATCH, "/scim/v2/enterprises/enterprise/Groups/scim_group_id", "Content-Type", "application/json");
        HTTP.verifyHeader(
                PATCH, "/scim/v2/enterprises/enterprise/Groups/scim_group_id", "Accept", "application/scim+json");
    }

    @Test
    void deleteScimGroupFromEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/scim/v2/enterprises/enterprise/Groups/scim_group_id", GitHubApiStubSupport.noContent());

        run(api -> api.deleteScimGroupFromEnterprise("enterprise", "scim_group_id"));

        HTTP.verifyRequested(DELETE, "/scim/v2/enterprises/enterprise/Groups/scim_group_id");
        HTTP.verifyAbsentBody(DELETE, "/scim/v2/enterprises/enterprise/Groups/scim_group_id");
        HTTP.verifyHeader(
                DELETE, "/scim/v2/enterprises/enterprise/Groups/scim_group_id", "Accept", "application/scim+json");
    }

    @Test
    void deleteScimGroupFromEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/scim/v2/enterprises/enterprise/Groups/scim_group_id", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminScimApi> request =
                api -> api.deleteScimGroupFromEnterprise("enterprise", "scim_group_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/scim/v2/enterprises/enterprise/Groups/scim_group_id");
    }

    @Test
    void listProvisionedIdentitiesEnterprise_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        HTTP.stub(
                GET,
                "/scim/v2/enterprises/enterprise/Users",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubScimEnterpriseUserList.class, "scim-enterprise-user-list.json")));

        final List<GitHubScimEnterpriseUserResponse> items = call(
                api -> api.listProvisionedIdentitiesEnterprise("enterprise").all());

        assertThat(items)
                .containsExactlyElementsOf(
                        EnterpriseAdminCatalogFixtures.scimEnterpriseUserList().resources());
        HTTP.verifyRequested(GET, "/scim/v2/enterprises/enterprise/Users");
        HTTP.verifyQueryParam(GET, "/scim/v2/enterprises/enterprise/Users", "startIndex", "1");
        HTTP.verifyNoQueryParam(GET, "/scim/v2/enterprises/enterprise/Users", "filter");
        HTTP.verifyNoQueryParam(GET, "/scim/v2/enterprises/enterprise/Users", "count");
        HTTP.verifyAbsentBody(GET, "/scim/v2/enterprises/enterprise/Users");
        HTTP.verifyHeader(GET, "/scim/v2/enterprises/enterprise/Users", "Accept", "application/scim+json");
    }

    @Test
    void provisionEnterpriseUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/scim/v2/enterprises/enterprise/Users",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubScimEnterpriseUserResponse.class, "scim-enterprise-user-response.json")));

        final GitHubScimEnterpriseUserResponse result = call(
                api -> api.provisionEnterpriseUser("enterprise", EnterpriseAdminCatalogFixtures.scimEnterpriseUser()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.scimEnterpriseUserResponse());
        HTTP.verifyRequested(POST, "/scim/v2/enterprises/enterprise/Users");
        HTTP.verifyBody(
                POST,
                "/scim/v2/enterprises/enterprise/Users",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.scimEnterpriseUser()));
        HTTP.verifyHeader(POST, "/scim/v2/enterprises/enterprise/Users", "Content-Type", "application/json");
        HTTP.verifyHeader(POST, "/scim/v2/enterprises/enterprise/Users", "Accept", "application/scim+json");
    }

    @Test
    void provisionEnterpriseUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/scim/v2/enterprises/enterprise/Users", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminScimApi, Object> request =
                api -> api.provisionEnterpriseUser("enterprise", EnterpriseAdminCatalogFixtures.scimEnterpriseUser());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/scim/v2/enterprises/enterprise/Users");
    }

    @Test
    void getProvisioningInformationForEnterpriseUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/scim/v2/enterprises/enterprise/Users/scim_user_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubScimEnterpriseUserResponse.class, "scim-enterprise-user-response.json")));

        final Optional<GitHubScimEnterpriseUserResponse> result =
                call(api -> api.getProvisioningInformationForEnterpriseUser("enterprise", "scim_user_id"));

        assertThat(result).contains(EnterpriseAdminCatalogFixtures.scimEnterpriseUserResponse());
        HTTP.verifyRequested(GET, "/scim/v2/enterprises/enterprise/Users/scim_user_id");
        HTTP.verifyAbsentBody(GET, "/scim/v2/enterprises/enterprise/Users/scim_user_id");
        HTTP.verifyHeader(GET, "/scim/v2/enterprises/enterprise/Users/scim_user_id", "Accept", "application/scim+json");
    }

    @Test
    void getProvisioningInformationForEnterpriseUser_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/scim/v2/enterprises/enterprise/Users/scim_user_id", GitHubApiStubSupport.notFound());

        final Optional<GitHubScimEnterpriseUserResponse> result =
                call(api -> api.getProvisioningInformationForEnterpriseUser("enterprise", "scim_user_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/scim/v2/enterprises/enterprise/Users/scim_user_id");
    }

    @Test
    void setInformationForProvisionedEnterpriseUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/scim/v2/enterprises/enterprise/Users/scim_user_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubScimEnterpriseUserResponse.class, "scim-enterprise-user-response.json")));

        final GitHubScimEnterpriseUserResponse result = call(api -> api.setInformationForProvisionedEnterpriseUser(
                "enterprise", "scim_user_id", EnterpriseAdminCatalogFixtures.scimEnterpriseUser()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.scimEnterpriseUserResponse());
        HTTP.verifyRequested(PUT, "/scim/v2/enterprises/enterprise/Users/scim_user_id");
        HTTP.verifyBody(
                PUT,
                "/scim/v2/enterprises/enterprise/Users/scim_user_id",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.scimEnterpriseUser()));
        HTTP.verifyHeader(
                PUT, "/scim/v2/enterprises/enterprise/Users/scim_user_id", "Content-Type", "application/json");
        HTTP.verifyHeader(PUT, "/scim/v2/enterprises/enterprise/Users/scim_user_id", "Accept", "application/scim+json");
    }

    @Test
    void setInformationForProvisionedEnterpriseUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/scim/v2/enterprises/enterprise/Users/scim_user_id", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminScimApi, Object> request =
                api -> api.setInformationForProvisionedEnterpriseUser(
                        "enterprise", "scim_user_id", EnterpriseAdminCatalogFixtures.scimEnterpriseUser());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/scim/v2/enterprises/enterprise/Users/scim_user_id");
    }

    @Test
    void updateAttributeForEnterpriseUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/scim/v2/enterprises/enterprise/Users/scim_user_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubScimEnterpriseUserResponse.class, "scim-enterprise-user-response.json")));

        final GitHubScimEnterpriseUserResponse result = call(api -> api.updateAttributeForEnterpriseUser(
                "enterprise", "scim_user_id", EnterpriseAdminCatalogFixtures.patchSchema()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.scimEnterpriseUserResponse());
        HTTP.verifyRequested(PATCH, "/scim/v2/enterprises/enterprise/Users/scim_user_id");
        HTTP.verifyBody(
                PATCH,
                "/scim/v2/enterprises/enterprise/Users/scim_user_id",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.patchSchema()));
        HTTP.verifyHeader(
                PATCH, "/scim/v2/enterprises/enterprise/Users/scim_user_id", "Content-Type", "application/json");
        HTTP.verifyHeader(
                PATCH, "/scim/v2/enterprises/enterprise/Users/scim_user_id", "Accept", "application/scim+json");
    }

    @Test
    void updateAttributeForEnterpriseUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/scim/v2/enterprises/enterprise/Users/scim_user_id", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminScimApi, Object> request = api -> api.updateAttributeForEnterpriseUser(
                "enterprise", "scim_user_id", EnterpriseAdminCatalogFixtures.patchSchema());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/scim/v2/enterprises/enterprise/Users/scim_user_id");
    }

    @Test
    void deleteUserFromEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/scim/v2/enterprises/enterprise/Users/scim_user_id", GitHubApiStubSupport.noContent());

        run(api -> api.deleteUserFromEnterprise("enterprise", "scim_user_id"));

        HTTP.verifyRequested(DELETE, "/scim/v2/enterprises/enterprise/Users/scim_user_id");
        HTTP.verifyAbsentBody(DELETE, "/scim/v2/enterprises/enterprise/Users/scim_user_id");
        HTTP.verifyHeader(
                DELETE, "/scim/v2/enterprises/enterprise/Users/scim_user_id", "Accept", "application/scim+json");
    }

    @Test
    void deleteUserFromEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/scim/v2/enterprises/enterprise/Users/scim_user_id", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminScimApi> request =
                api -> api.deleteUserFromEnterprise("enterprise", "scim_user_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/scim/v2/enterprises/enterprise/Users/scim_user_id");
    }
}
