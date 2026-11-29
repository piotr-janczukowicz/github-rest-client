package io.github.piotr_janczukowicz.github.api.copilotspaces;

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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubCopilotSpacesResourcesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCopilotSpacesResourcesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCopilotSpacesResourcesApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubCopilotSpacesResourcesApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubCopilotSpacesResourcesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listResourcesForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/copilot-spaces/3000000000/resources",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCopilotSpaceResourcesPage.class, "copilot-space-resources-page.json")));

        final GitHubCopilotSpaceResourcesPage result = call(api -> api.listResourcesForOrg("org", 3_000_000_000L));

        assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpaceResourcesPage());
        HTTP.verifyRequested(GET, "/orgs/org/copilot-spaces/3000000000/resources");
        HTTP.verifyAbsentBody(GET, "/orgs/org/copilot-spaces/3000000000/resources");
    }

    @Test
    void listResourcesForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/copilot-spaces/3000000000/resources", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotSpacesResourcesApi, Object> request =
                api -> api.listResourcesForOrg("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/copilot-spaces/3000000000/resources");
    }

    @Test
    void createResourceForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/copilot-spaces/3000000000/resources",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCopilotSpaceResource.class, "copilot-space-resource.json")));

        final GitHubCopilotSpaceResource result = call(api ->
                api.createResourceForOrg("org", 3_000_000_000L, CopilotSpacesCatalogFixtures.createResourcePayload()));

        assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpaceResource());
        HTTP.verifyRequested(POST, "/orgs/org/copilot-spaces/3000000000/resources");
        HTTP.verifyBody(
                POST,
                "/orgs/org/copilot-spaces/3000000000/resources",
                GitHubApiStubSupport.json(CopilotSpacesCatalogFixtures.createResourcePayload()));
        HTTP.verifyHeader(POST, "/orgs/org/copilot-spaces/3000000000/resources", "Content-Type", "application/json");
    }

    @Test
    void createResourceForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/copilot-spaces/3000000000/resources", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotSpacesResourcesApi, Object> request = api ->
                api.createResourceForOrg("org", 3_000_000_000L, CopilotSpacesCatalogFixtures.createResourcePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/copilot-spaces/3000000000/resources");
    }

    @Test
    void getResourceForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/copilot-spaces/3000000000/resources/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCopilotSpaceResource.class, "copilot-space-resource.json")));

        final Optional<GitHubCopilotSpaceResource> result =
                call(api -> api.getResourceForOrg("org", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CopilotSpacesCatalogFixtures.copilotSpaceResource());
        HTTP.verifyRequested(GET, "/orgs/org/copilot-spaces/3000000000/resources/3000000000");
        HTTP.verifyAbsentBody(GET, "/orgs/org/copilot-spaces/3000000000/resources/3000000000");
    }

    @Test
    void getResourceForOrg_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/copilot-spaces/3000000000/resources/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubCopilotSpaceResource> result =
                call(api -> api.getResourceForOrg("org", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/copilot-spaces/3000000000/resources/3000000000");
    }

    @Test
    void updateResourceForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/orgs/org/copilot-spaces/3000000000/resources/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCopilotSpaceResource.class, "copilot-space-resource.json")));

        final GitHubCopilotSpaceResource result = call(api -> api.updateResourceForOrg(
                "org", 3_000_000_000L, 3_000_000_000L, CopilotSpacesCatalogFixtures.updateResourcePayload()));

        assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpaceResource());
        HTTP.verifyRequested(PUT, "/orgs/org/copilot-spaces/3000000000/resources/3000000000");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/copilot-spaces/3000000000/resources/3000000000",
                GitHubApiStubSupport.json(CopilotSpacesCatalogFixtures.updateResourcePayload()));
        HTTP.verifyHeader(
                PUT, "/orgs/org/copilot-spaces/3000000000/resources/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateResourceForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/copilot-spaces/3000000000/resources/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotSpacesResourcesApi, Object> request = api -> api.updateResourceForOrg(
                "org", 3_000_000_000L, 3_000_000_000L, CopilotSpacesCatalogFixtures.updateResourcePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/copilot-spaces/3000000000/resources/3000000000");
    }

    @Test
    void deleteResourceForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/copilot-spaces/3000000000/resources/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteResourceForOrg("org", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/copilot-spaces/3000000000/resources/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/copilot-spaces/3000000000/resources/3000000000");
    }

    @Test
    void deleteResourceForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/copilot-spaces/3000000000/resources/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCopilotSpacesResourcesApi> request =
                api -> api.deleteResourceForOrg("org", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/copilot-spaces/3000000000/resources/3000000000");
    }

    @Test
    void listResourcesForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/users/username/copilot-spaces/3000000000/resources",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCopilotSpaceResourcesPage.class, "copilot-space-resources-page.json")));

        final GitHubCopilotSpaceResourcesPage result =
                call(api -> api.listResourcesForUser("username", 3_000_000_000L));

        assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpaceResourcesPage());
        HTTP.verifyRequested(GET, "/users/username/copilot-spaces/3000000000/resources");
        HTTP.verifyAbsentBody(GET, "/users/username/copilot-spaces/3000000000/resources");
    }

    @Test
    void listResourcesForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/users/username/copilot-spaces/3000000000/resources", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotSpacesResourcesApi, Object> request =
                api -> api.listResourcesForUser("username", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/users/username/copilot-spaces/3000000000/resources");
    }

    @Test
    void createResourceForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/users/username/copilot-spaces/3000000000/resources",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCopilotSpaceResource.class, "copilot-space-resource.json")));

        final GitHubCopilotSpaceResource result = call(api -> api.createResourceForUser(
                "username", 3_000_000_000L, CopilotSpacesCatalogFixtures.createResourcePayload()));

        assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpaceResource());
        HTTP.verifyRequested(POST, "/users/username/copilot-spaces/3000000000/resources");
        HTTP.verifyBody(
                POST,
                "/users/username/copilot-spaces/3000000000/resources",
                GitHubApiStubSupport.json(CopilotSpacesCatalogFixtures.createResourcePayload()));
        HTTP.verifyHeader(
                POST, "/users/username/copilot-spaces/3000000000/resources", "Content-Type", "application/json");
    }

    @Test
    void createResourceForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/users/username/copilot-spaces/3000000000/resources", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotSpacesResourcesApi, Object> request = api -> api.createResourceForUser(
                "username", 3_000_000_000L, CopilotSpacesCatalogFixtures.createResourcePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/users/username/copilot-spaces/3000000000/resources");
    }

    @Test
    void getResourceForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/users/username/copilot-spaces/3000000000/resources/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCopilotSpaceResource.class, "copilot-space-resource.json")));

        final Optional<GitHubCopilotSpaceResource> result =
                call(api -> api.getResourceForUser("username", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CopilotSpacesCatalogFixtures.copilotSpaceResource());
        HTTP.verifyRequested(GET, "/users/username/copilot-spaces/3000000000/resources/3000000000");
        HTTP.verifyAbsentBody(GET, "/users/username/copilot-spaces/3000000000/resources/3000000000");
    }

    @Test
    void getResourceForUser_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET, "/users/username/copilot-spaces/3000000000/resources/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubCopilotSpaceResource> result =
                call(api -> api.getResourceForUser("username", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/users/username/copilot-spaces/3000000000/resources/3000000000");
    }

    @Test
    void updateResourceForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/users/username/copilot-spaces/3000000000/resources/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCopilotSpaceResource.class, "copilot-space-resource.json")));

        final GitHubCopilotSpaceResource result = call(api -> api.updateResourceForUser(
                "username", 3_000_000_000L, 3_000_000_000L, CopilotSpacesCatalogFixtures.updateResourcePayload()));

        assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpaceResource());
        HTTP.verifyRequested(PUT, "/users/username/copilot-spaces/3000000000/resources/3000000000");
        HTTP.verifyBody(
                PUT,
                "/users/username/copilot-spaces/3000000000/resources/3000000000",
                GitHubApiStubSupport.json(CopilotSpacesCatalogFixtures.updateResourcePayload()));
        HTTP.verifyHeader(
                PUT,
                "/users/username/copilot-spaces/3000000000/resources/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateResourceForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/users/username/copilot-spaces/3000000000/resources/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotSpacesResourcesApi, Object> request = api -> api.updateResourceForUser(
                "username", 3_000_000_000L, 3_000_000_000L, CopilotSpacesCatalogFixtures.updateResourcePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/users/username/copilot-spaces/3000000000/resources/3000000000");
    }

    @Test
    void deleteResourceForUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/users/username/copilot-spaces/3000000000/resources/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.deleteResourceForUser("username", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/users/username/copilot-spaces/3000000000/resources/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/users/username/copilot-spaces/3000000000/resources/3000000000");
    }

    @Test
    void deleteResourceForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/users/username/copilot-spaces/3000000000/resources/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCopilotSpacesResourcesApi> request =
                api -> api.deleteResourceForUser("username", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/users/username/copilot-spaces/3000000000/resources/3000000000");
    }
}
