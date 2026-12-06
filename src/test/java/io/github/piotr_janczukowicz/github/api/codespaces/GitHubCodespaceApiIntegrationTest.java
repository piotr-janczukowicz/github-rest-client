package io.github.piotr_janczukowicz.github.api.codespaces;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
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
class GitHubCodespaceApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCodespaceApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCodespaceApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubCodespaceApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubCodespaceApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listInRepositoryForAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/codespaces",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCodespacesPage.class, "codespaces-page.json"))
                        .header("Link", "<" + base + "/repos/owner/repo/codespaces?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCodespacesPage.class, "codespaces-page.json")));

        final List<GitHubCodespace> items = call(
                api -> api.listInRepositoryForAuthenticatedUser("owner", "repo").all());

        final List<GitHubCodespace> once =
                CodespacesCatalogFixtures.codespacesPage().codespaces();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/codespaces", 2);
    }

    @Test
    void createWithRepoForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/codespaces",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCodespace.class, "codespace.json")));

        final GitHubCodespace result = call(api -> api.createWithRepoForAuthenticatedUser(
                "owner", "repo", CodespacesCatalogFixtures.createCodespaceWithRepoForAuthenticatedUserPayload()));

        assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespace());
        HTTP.verifyRequested(POST, "/repos/owner/repo/codespaces");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/codespaces",
                GitHubApiStubSupport.json(
                        CodespacesCatalogFixtures.createCodespaceWithRepoForAuthenticatedUserPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/codespaces", "Content-Type", "application/json");
    }

    @Test
    void createWithRepoForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/codespaces", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodespaceApi, Object> request = api -> api.createWithRepoForAuthenticatedUser(
                "owner", "repo", CodespacesCatalogFixtures.createCodespaceWithRepoForAuthenticatedUserPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/codespaces");
    }

    @Test
    void listDevcontainersInRepositoryForAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt()
            throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/codespaces/devcontainers",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubDevcontainersPage.class, "devcontainers-page.json"))
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/codespaces/devcontainers?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubDevcontainersPage.class, "devcontainers-page.json")));

        final List<GitHubDevcontainer> items =
                call(api -> api.listDevcontainersInRepositoryForAuthenticatedUser("owner", "repo")
                        .all());

        final List<GitHubDevcontainer> once =
                CodespacesCatalogFixtures.devcontainersPage().devcontainers();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/codespaces/devcontainers", 2);
    }

    @Test
    void preFlightWithRepoForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/codespaces/new",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubPreFlightWithRepoForAuthenticatedUserResponse.class,
                        "pre-flight-with-repo-for-authenticated-user-response.json")));

        final GitHubPreFlightWithRepoForAuthenticatedUserResponse result =
                call(api -> api.preFlightWithRepoForAuthenticatedUser("owner", "repo"));

        assertThat(result).isEqualTo(CodespacesCatalogFixtures.preFlightWithRepoForAuthenticatedUserResponse());
        HTTP.verifyRequested(GET, "/repos/owner/repo/codespaces/new");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/codespaces/new", "ref");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/codespaces/new", "client_ip");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/codespaces/new");
    }

    @Test
    void preFlightWithRepoForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/codespaces/new", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodespaceApi, Object> request =
                api -> api.preFlightWithRepoForAuthenticatedUser("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/codespaces/new");
    }

    @Test
    void checkPermissionsForDevcontainer_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/codespaces/permissions_check",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodespacesPermissionsCheckForDevcontainer.class,
                        "codespaces-permissions-check-for-devcontainer.json")));

        final GitHubCodespacesPermissionsCheckForDevcontainer result = call(api -> api.checkPermissionsForDevcontainer(
                "owner",
                "repo",
                GitHubCheckPermissionsForDevcontainerFilter.of("master", ".devcontainer/example/devcontainer.json")));

        assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespacesPermissionsCheckForDevcontainer());
        HTTP.verifyRequested(GET, "/repos/owner/repo/codespaces/permissions_check");
        HTTP.verifyQueryParam(GET, "/repos/owner/repo/codespaces/permissions_check", "ref", "master");
        HTTP.verifyQueryParam(
                GET,
                "/repos/owner/repo/codespaces/permissions_check",
                "devcontainer_path",
                ".devcontainer/example/devcontainer.json");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/codespaces/permissions_check");
    }

    @Test
    void checkPermissionsForDevcontainer_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/codespaces/permissions_check", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodespaceApi, Object> request = api -> api.checkPermissionsForDevcontainer(
                "owner",
                "repo",
                GitHubCheckPermissionsForDevcontainerFilter.of("master", ".devcontainer/example/devcontainer.json"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/codespaces/permissions_check");
    }

    @Test
    void createWithPrForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/pulls/3000000000/codespaces",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCodespace.class, "codespace.json")));

        final GitHubCodespace result = call(api -> api.createWithPrForAuthenticatedUser(
                "owner",
                "repo",
                3_000_000_000L,
                CodespacesCatalogFixtures.createCodespaceWithPrForAuthenticatedUserPayload()));

        assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespace());
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls/3000000000/codespaces");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/pulls/3000000000/codespaces",
                GitHubApiStubSupport.json(
                        CodespacesCatalogFixtures.createCodespaceWithPrForAuthenticatedUserPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/pulls/3000000000/codespaces", "Content-Type", "application/json");
    }

    @Test
    void createWithPrForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/pulls/3000000000/codespaces", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodespaceApi, Object> request = api -> api.createWithPrForAuthenticatedUser(
                "owner",
                "repo",
                3_000_000_000L,
                CodespacesCatalogFixtures.createCodespaceWithPrForAuthenticatedUserPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls/3000000000/codespaces");
    }

    @Test
    void listForAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/user/codespaces",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCodespacesPage.class, "codespaces-page.json"))
                        .header("Link", "<" + base + "/user/codespaces?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCodespacesPage.class, "codespaces-page.json")));

        final List<GitHubCodespace> items =
                call(api -> api.listForAuthenticatedUser().all());

        final List<GitHubCodespace> once =
                CodespacesCatalogFixtures.codespacesPage().codespaces();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/user/codespaces", 2);
    }

    @Test
    void createForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/user/codespaces",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCodespace.class, "codespace.json")));

        final GitHubCodespace result = call(api -> api.createForAuthenticatedUser(
                CodespacesCatalogFixtures.createCodespaceForAuthenticatedUserRepositoryPayload()));

        assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespace());
        HTTP.verifyRequested(POST, "/user/codespaces");
        HTTP.verifyBody(
                POST,
                "/user/codespaces",
                GitHubApiStubSupport.json(
                        CodespacesCatalogFixtures.createCodespaceForAuthenticatedUserRepositoryPayload()));
        HTTP.verifyHeader(POST, "/user/codespaces", "Content-Type", "application/json");
    }

    @Test
    void createForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/user/codespaces", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodespaceApi, Object> request = api -> api.createForAuthenticatedUser(
                CodespacesCatalogFixtures.createCodespaceForAuthenticatedUserRepositoryPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/user/codespaces");
    }

    @Test
    void getForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/user/codespaces/codespace_name",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCodespace.class, "codespace.json")));

        final Optional<GitHubCodespace> result = call(api -> api.getForAuthenticatedUser("codespace_name"));

        assertThat(result).contains(CodespacesCatalogFixtures.codespace());
        HTTP.verifyRequested(GET, "/user/codespaces/codespace_name");
        HTTP.verifyAbsentBody(GET, "/user/codespaces/codespace_name");
    }

    @Test
    void getForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/user/codespaces/codespace_name", GitHubApiStubSupport.notFound());

        final Optional<GitHubCodespace> result = call(api -> api.getForAuthenticatedUser("codespace_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/user/codespaces/codespace_name");
    }

    @Test
    void updateForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/user/codespaces/codespace_name",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCodespace.class, "codespace.json")));

        final GitHubCodespace result = call(api -> api.updateForAuthenticatedUser(
                "codespace_name", CodespacesCatalogFixtures.updateCodespaceForAuthenticatedUserPayload()));

        assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespace());
        HTTP.verifyRequested(PATCH, "/user/codespaces/codespace_name");
        HTTP.verifyBody(
                PATCH,
                "/user/codespaces/codespace_name",
                GitHubApiStubSupport.json(CodespacesCatalogFixtures.updateCodespaceForAuthenticatedUserPayload()));
        HTTP.verifyHeader(PATCH, "/user/codespaces/codespace_name", "Content-Type", "application/json");
    }

    @Test
    void updateForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/user/codespaces/codespace_name", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodespaceApi, Object> request = api -> api.updateForAuthenticatedUser(
                "codespace_name", CodespacesCatalogFixtures.updateCodespaceForAuthenticatedUserPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/user/codespaces/codespace_name");
    }

    @Test
    void updateForAuthenticatedUserWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/user/codespaces/codespace_name",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCodespace.class, "codespace.json")));

        final GitHubCodespace result = call(api -> api.updateForAuthenticatedUser("codespace_name"));

        assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespace());
        HTTP.verifyRequested(PATCH, "/user/codespaces/codespace_name");
        HTTP.verifyAbsentBody(PATCH, "/user/codespaces/codespace_name");
    }

    @Test
    void updateForAuthenticatedUserWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/user/codespaces/codespace_name", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodespaceApi, Object> request = api -> api.updateForAuthenticatedUser("codespace_name");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/user/codespaces/codespace_name");
    }

    @Test
    void deleteForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/user/codespaces/codespace_name", GitHubApiStubSupport.noContent());

        run(api -> api.deleteForAuthenticatedUser("codespace_name"));

        HTTP.verifyRequested(DELETE, "/user/codespaces/codespace_name");
        HTTP.verifyAbsentBody(DELETE, "/user/codespaces/codespace_name");
    }

    @Test
    void deleteForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/user/codespaces/codespace_name", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCodespaceApi> request = api -> api.deleteForAuthenticatedUser("codespace_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/user/codespaces/codespace_name");
    }

    @Test
    void exportForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/user/codespaces/codespace_name/exports",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCodespaceExportDetails.class, "codespace-export-details.json")));

        final GitHubCodespaceExportDetails result = call(api -> api.exportForAuthenticatedUser("codespace_name"));

        assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespaceExportDetails());
        HTTP.verifyRequested(POST, "/user/codespaces/codespace_name/exports");
        HTTP.verifyAbsentBody(POST, "/user/codespaces/codespace_name/exports");
    }

    @Test
    void exportForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/user/codespaces/codespace_name/exports", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodespaceApi, Object> request = api -> api.exportForAuthenticatedUser("codespace_name");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/user/codespaces/codespace_name/exports");
    }

    @Test
    void getExportDetailsForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/user/codespaces/codespace_name/exports/export_id",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCodespaceExportDetails.class, "codespace-export-details.json")));

        final Optional<GitHubCodespaceExportDetails> result =
                call(api -> api.getExportDetailsForAuthenticatedUser("codespace_name", "export_id"));

        assertThat(result).contains(CodespacesCatalogFixtures.codespaceExportDetails());
        HTTP.verifyRequested(GET, "/user/codespaces/codespace_name/exports/export_id");
        HTTP.verifyAbsentBody(GET, "/user/codespaces/codespace_name/exports/export_id");
    }

    @Test
    void getExportDetailsForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/user/codespaces/codespace_name/exports/export_id", GitHubApiStubSupport.notFound());

        final Optional<GitHubCodespaceExportDetails> result =
                call(api -> api.getExportDetailsForAuthenticatedUser("codespace_name", "export_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/user/codespaces/codespace_name/exports/export_id");
    }

    @Test
    void publishForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/user/codespaces/codespace_name/publish",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodespaceWithFullRepository.class, "codespace-with-full-repository.json")));

        final GitHubCodespaceWithFullRepository result = call(api -> api.publishForAuthenticatedUser(
                "codespace_name", CodespacesCatalogFixtures.publishCodespaceForAuthenticatedUserPayload()));

        assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespaceWithFullRepository());
        HTTP.verifyRequested(POST, "/user/codespaces/codespace_name/publish");
        HTTP.verifyBody(
                POST,
                "/user/codespaces/codespace_name/publish",
                GitHubApiStubSupport.json(CodespacesCatalogFixtures.publishCodespaceForAuthenticatedUserPayload()));
        HTTP.verifyHeader(POST, "/user/codespaces/codespace_name/publish", "Content-Type", "application/json");
    }

    @Test
    void publishForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/user/codespaces/codespace_name/publish", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodespaceApi, Object> request = api -> api.publishForAuthenticatedUser(
                "codespace_name", CodespacesCatalogFixtures.publishCodespaceForAuthenticatedUserPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/user/codespaces/codespace_name/publish");
    }

    @Test
    void startForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/user/codespaces/codespace_name/start",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCodespace.class, "codespace.json")));

        final GitHubCodespace result = call(api -> api.startForAuthenticatedUser("codespace_name"));

        assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespace());
        HTTP.verifyRequested(POST, "/user/codespaces/codespace_name/start");
        HTTP.verifyAbsentBody(POST, "/user/codespaces/codespace_name/start");
    }

    @Test
    void startForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/user/codespaces/codespace_name/start", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodespaceApi, Object> request = api -> api.startForAuthenticatedUser("codespace_name");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/user/codespaces/codespace_name/start");
    }

    @Test
    void stopForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/user/codespaces/codespace_name/stop",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCodespace.class, "codespace.json")));

        final GitHubCodespace result = call(api -> api.stopForAuthenticatedUser("codespace_name"));

        assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespace());
        HTTP.verifyRequested(POST, "/user/codespaces/codespace_name/stop");
        HTTP.verifyAbsentBody(POST, "/user/codespaces/codespace_name/stop");
    }

    @Test
    void stopForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/user/codespaces/codespace_name/stop", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodespaceApi, Object> request = api -> api.stopForAuthenticatedUser("codespace_name");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/user/codespaces/codespace_name/stop");
    }
}
