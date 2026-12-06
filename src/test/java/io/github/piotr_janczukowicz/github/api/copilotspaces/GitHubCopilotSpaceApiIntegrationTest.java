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
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubCopilotSpaceApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCopilotSpaceApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCopilotSpaceApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubCopilotSpaceApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubCopilotSpaceApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listForOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/copilot-spaces",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubCopilotSpacesPage.class, "copilot-spaces-page.json"))
                        .header("Link", "<" + base + "/orgs/org/copilot-spaces?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCopilotSpacesPage.class, "copilot-spaces-page.json")));

        final List<GitHubCopilotSpace> items = call(api -> api.listForOrg("org").all());

        final List<GitHubCopilotSpace> once =
                CopilotSpacesCatalogFixtures.copilotSpacesPage().spaces();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/copilot-spaces", 2);
    }

    @Test
    void createForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/copilot-spaces",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCopilotSpace.class, "copilot-space.json")));

        final GitHubCopilotSpace result =
                call(api -> api.createForOrg("org", CopilotSpacesCatalogFixtures.createCopilotSpaceForOrgPayload()));

        assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpace());
        HTTP.verifyRequested(POST, "/orgs/org/copilot-spaces");
        HTTP.verifyBody(
                POST,
                "/orgs/org/copilot-spaces",
                GitHubApiStubSupport.json(CopilotSpacesCatalogFixtures.createCopilotSpaceForOrgPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/copilot-spaces", "Content-Type", "application/json");
    }

    @Test
    void createForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/copilot-spaces", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotSpaceApi, Object> request =
                api -> api.createForOrg("org", CopilotSpacesCatalogFixtures.createCopilotSpaceForOrgPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/copilot-spaces");
    }

    @Test
    void getForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/copilot-spaces/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCopilotSpace.class, "copilot-space.json")));

        final Optional<GitHubCopilotSpace> result = call(api -> api.getForOrg("org", 3_000_000_000L));

        assertThat(result).contains(CopilotSpacesCatalogFixtures.copilotSpace());
        HTTP.verifyRequested(GET, "/orgs/org/copilot-spaces/3000000000");
        HTTP.verifyAbsentBody(GET, "/orgs/org/copilot-spaces/3000000000");
    }

    @Test
    void getForOrg_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/copilot-spaces/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubCopilotSpace> result = call(api -> api.getForOrg("org", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/copilot-spaces/3000000000");
    }

    @Test
    void updateForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/orgs/org/copilot-spaces/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCopilotSpace.class, "copilot-space.json")));

        final GitHubCopilotSpace result = call(api -> api.updateForOrg(
                "org", 3_000_000_000L, CopilotSpacesCatalogFixtures.updateCopilotSpaceForOrgPayload()));

        assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpace());
        HTTP.verifyRequested(PUT, "/orgs/org/copilot-spaces/3000000000");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/copilot-spaces/3000000000",
                GitHubApiStubSupport.json(CopilotSpacesCatalogFixtures.updateCopilotSpaceForOrgPayload()));
        HTTP.verifyHeader(PUT, "/orgs/org/copilot-spaces/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/copilot-spaces/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotSpaceApi, Object> request = api ->
                api.updateForOrg("org", 3_000_000_000L, CopilotSpacesCatalogFixtures.updateCopilotSpaceForOrgPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/copilot-spaces/3000000000");
    }

    @Test
    void deleteForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/copilot-spaces/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteForOrg("org", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/copilot-spaces/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/copilot-spaces/3000000000");
    }

    @Test
    void deleteForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/copilot-spaces/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCopilotSpaceApi> request = api -> api.deleteForOrg("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/copilot-spaces/3000000000");
    }

    @Test
    void listForUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/users/username/copilot-spaces",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubCopilotSpacesPage.class, "copilot-spaces-page.json"))
                        .header("Link", "<" + base + "/users/username/copilot-spaces?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCopilotSpacesPage.class, "copilot-spaces-page.json")));

        final List<GitHubCopilotSpace> items =
                call(api -> api.listForUser("username").all());

        final List<GitHubCopilotSpace> once =
                CopilotSpacesCatalogFixtures.copilotSpacesPage().spaces();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/users/username/copilot-spaces", 2);
    }

    @Test
    void createForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/users/username/copilot-spaces",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCopilotSpace.class, "copilot-space.json")));

        final GitHubCopilotSpace result = call(
                api -> api.createForUser("username", CopilotSpacesCatalogFixtures.createCopilotSpaceForUserPayload()));

        assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpace());
        HTTP.verifyRequested(POST, "/users/username/copilot-spaces");
        HTTP.verifyBody(
                POST,
                "/users/username/copilot-spaces",
                GitHubApiStubSupport.json(CopilotSpacesCatalogFixtures.createCopilotSpaceForUserPayload()));
        HTTP.verifyHeader(POST, "/users/username/copilot-spaces", "Content-Type", "application/json");
    }

    @Test
    void createForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/users/username/copilot-spaces", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotSpaceApi, Object> request =
                api -> api.createForUser("username", CopilotSpacesCatalogFixtures.createCopilotSpaceForUserPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/users/username/copilot-spaces");
    }

    @Test
    void getForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/users/username/copilot-spaces/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCopilotSpace.class, "copilot-space.json")));

        final Optional<GitHubCopilotSpace> result = call(api -> api.getForUser("username", 3_000_000_000L));

        assertThat(result).contains(CopilotSpacesCatalogFixtures.copilotSpace());
        HTTP.verifyRequested(GET, "/users/username/copilot-spaces/3000000000");
        HTTP.verifyAbsentBody(GET, "/users/username/copilot-spaces/3000000000");
    }

    @Test
    void getForUser_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/users/username/copilot-spaces/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubCopilotSpace> result = call(api -> api.getForUser("username", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/users/username/copilot-spaces/3000000000");
    }

    @Test
    void updateForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/users/username/copilot-spaces/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCopilotSpace.class, "copilot-space.json")));

        final GitHubCopilotSpace result = call(api -> api.updateForUser(
                "username", 3_000_000_000L, CopilotSpacesCatalogFixtures.updateCopilotSpaceForUserPayload()));

        assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpace());
        HTTP.verifyRequested(PUT, "/users/username/copilot-spaces/3000000000");
        HTTP.verifyBody(
                PUT,
                "/users/username/copilot-spaces/3000000000",
                GitHubApiStubSupport.json(CopilotSpacesCatalogFixtures.updateCopilotSpaceForUserPayload()));
        HTTP.verifyHeader(PUT, "/users/username/copilot-spaces/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/users/username/copilot-spaces/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotSpaceApi, Object> request = api -> api.updateForUser(
                "username", 3_000_000_000L, CopilotSpacesCatalogFixtures.updateCopilotSpaceForUserPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/users/username/copilot-spaces/3000000000");
    }

    @Test
    void deleteForUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/users/username/copilot-spaces/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteForUser("username", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/users/username/copilot-spaces/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/users/username/copilot-spaces/3000000000");
    }

    @Test
    void deleteForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/users/username/copilot-spaces/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCopilotSpaceApi> request = api -> api.deleteForUser("username", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/users/username/copilot-spaces/3000000000");
    }
}
