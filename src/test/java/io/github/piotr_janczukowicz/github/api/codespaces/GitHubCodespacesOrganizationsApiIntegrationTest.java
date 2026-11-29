package io.github.piotr_janczukowicz.github.api.codespaces;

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
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubCodespacesOrganizationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCodespacesOrganizationsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCodespacesOrganizationsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubCodespacesOrganizationsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubCodespacesOrganizationsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listInOrganization_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/codespaces",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCodespacesPage.class, "codespaces-page.json"))
                        .header("Link", "<" + base + "/orgs/org/codespaces?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCodespacesPage.class, "codespaces-page.json")));

        final List<GitHubCodespace> items =
                call(api -> api.listInOrganization("org").all());

        final List<GitHubCodespace> once =
                CodespacesCatalogFixtures.codespacesPage().codespaces();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/codespaces", 2);
    }

    @Test
    void setCodespacesAccess_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/codespaces/access", GitHubApiStubSupport.noContent());

        run(api -> api.setCodespacesAccess("org", CodespacesCatalogFixtures.setCodespacesAccessPayload()));

        HTTP.verifyRequested(PUT, "/orgs/org/codespaces/access");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/codespaces/access",
                GitHubApiStubSupport.json(CodespacesCatalogFixtures.setCodespacesAccessPayload()));
        HTTP.verifyHeader(PUT, "/orgs/org/codespaces/access", "Content-Type", "application/json");
    }

    @Test
    void setCodespacesAccess_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/codespaces/access", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCodespacesOrganizationsApi> request =
                api -> api.setCodespacesAccess("org", CodespacesCatalogFixtures.setCodespacesAccessPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/codespaces/access");
    }

    @Test
    void setCodespacesAccessUsers_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/orgs/org/codespaces/access/selected_users", GitHubApiStubSupport.noContent());

        run(api -> api.setCodespacesAccessUsers("org", CodespacesCatalogFixtures.setCodespacesAccessUsersPayload()));

        HTTP.verifyRequested(POST, "/orgs/org/codespaces/access/selected_users");
        HTTP.verifyBody(
                POST,
                "/orgs/org/codespaces/access/selected_users",
                GitHubApiStubSupport.json(CodespacesCatalogFixtures.setCodespacesAccessUsersPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/codespaces/access/selected_users", "Content-Type", "application/json");
    }

    @Test
    void setCodespacesAccessUsers_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/codespaces/access/selected_users", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCodespacesOrganizationsApi> request =
                api -> api.setCodespacesAccessUsers("org", CodespacesCatalogFixtures.setCodespacesAccessUsersPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/codespaces/access/selected_users");
    }

    @Test
    void deleteCodespacesAccessUsers_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/codespaces/access/selected_users", GitHubApiStubSupport.noContent());

        run(api ->
                api.deleteCodespacesAccessUsers("org", CodespacesCatalogFixtures.deleteCodespacesAccessUsersPayload()));

        HTTP.verifyRequested(DELETE, "/orgs/org/codespaces/access/selected_users");
        HTTP.verifyBody(
                DELETE,
                "/orgs/org/codespaces/access/selected_users",
                GitHubApiStubSupport.json(CodespacesCatalogFixtures.deleteCodespacesAccessUsersPayload()));
        HTTP.verifyHeader(DELETE, "/orgs/org/codespaces/access/selected_users", "Content-Type", "application/json");
    }

    @Test
    void deleteCodespacesAccessUsers_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/codespaces/access/selected_users", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCodespacesOrganizationsApi> request = api ->
                api.deleteCodespacesAccessUsers("org", CodespacesCatalogFixtures.deleteCodespacesAccessUsersPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/codespaces/access/selected_users");
    }

    @Test
    void getCodespacesForUserInOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/members/username/codespaces",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCodespacesPage.class, "codespaces-page.json"))
                        .header("Link", "<" + base + "/orgs/org/members/username/codespaces?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCodespacesPage.class, "codespaces-page.json")));

        final List<GitHubCodespace> items =
                call(api -> api.getCodespacesForUserInOrg("org", "username").all());

        final List<GitHubCodespace> once =
                CodespacesCatalogFixtures.codespacesPage().codespaces();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/members/username/codespaces", 2);
    }

    @Test
    void deleteFromOrganization_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/members/username/codespaces/codespace_name", GitHubApiStubSupport.noContent());

        run(api -> api.deleteFromOrganization("org", "username", "codespace_name"));

        HTTP.verifyRequested(DELETE, "/orgs/org/members/username/codespaces/codespace_name");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/members/username/codespaces/codespace_name");
    }

    @Test
    void deleteFromOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/members/username/codespaces/codespace_name", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCodespacesOrganizationsApi> request =
                api -> api.deleteFromOrganization("org", "username", "codespace_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/members/username/codespaces/codespace_name");
    }

    @Test
    void stopInOrganization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/members/username/codespaces/codespace_name/stop",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCodespace.class, "codespace.json")));

        final GitHubCodespace result = call(api -> api.stopInOrganization("org", "username", "codespace_name"));

        assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespace());
        HTTP.verifyRequested(POST, "/orgs/org/members/username/codespaces/codespace_name/stop");
        HTTP.verifyAbsentBody(POST, "/orgs/org/members/username/codespaces/codespace_name/stop");
    }

    @Test
    void stopInOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/members/username/codespaces/codespace_name/stop", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodespacesOrganizationsApi, Object> request =
                api -> api.stopInOrganization("org", "username", "codespace_name");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/members/username/codespaces/codespace_name/stop");
    }
}
