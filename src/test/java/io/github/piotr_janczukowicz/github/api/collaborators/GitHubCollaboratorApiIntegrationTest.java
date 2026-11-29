package io.github.piotr_janczukowicz.github.api.collaborators;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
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
class GitHubCollaboratorApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCollaboratorApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCollaboratorApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubCollaboratorApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubCollaboratorApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listCollaborators_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/collaborators",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubCollaborator.class, "collaborator.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/collaborators?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubCollaborator.class, "collaborator.json") + "]"));

        final List<GitHubCollaborator> items =
                call(api -> api.listCollaborators("owner", "repo").all());

        assertThat(items)
                .containsExactly(
                        CollaboratorsCatalogFixtures.collaborator(), CollaboratorsCatalogFixtures.collaborator());
        HTTP.verifyRequested(GET, "/repos/owner/repo/collaborators", 2);
    }

    @Test
    void checkCollaborator_shouldReturnTrue_whenTheResourceExists() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/collaborators/username", 200);

        final boolean exists = call(api -> api.checkCollaborator("owner", "repo", "username"));

        assertThat(exists).isTrue();
    }

    @Test
    void addCollaborator_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/collaborators/username",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRepositoryInvitation.class, "repository-invitation.json")));

        final Optional<GitHubRepositoryInvitation> result = call(api -> api.addCollaborator(
                "owner", "repo", "username", CollaboratorsCatalogFixtures.addCollaboratorPayload()));

        assertThat(result).contains(CollaboratorsCatalogFixtures.repositoryInvitation());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/collaborators/username");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/collaborators/username",
                GitHubApiStubSupport.json(CollaboratorsCatalogFixtures.addCollaboratorPayload()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/collaborators/username", "Content-Type", "application/json");
    }

    @Test
    void addCollaborator_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/collaborators/username", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCollaboratorApi, Object> request = api ->
                api.addCollaborator("owner", "repo", "username", CollaboratorsCatalogFixtures.addCollaboratorPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/collaborators/username");
    }

    @Test
    void addCollaborator_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/repos/owner/repo/collaborators/username", GitHubApiStubSupport.noContent());

        final Optional<GitHubRepositoryInvitation> result = call(api -> api.addCollaborator(
                "owner", "repo", "username", CollaboratorsCatalogFixtures.addCollaboratorPayload()));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(PUT, "/repos/owner/repo/collaborators/username");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/collaborators/username",
                GitHubApiStubSupport.json(CollaboratorsCatalogFixtures.addCollaboratorPayload()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/collaborators/username", "Content-Type", "application/json");
    }

    @Test
    void addCollaboratorWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/collaborators/username",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRepositoryInvitation.class, "repository-invitation.json")));

        final Optional<GitHubRepositoryInvitation> result =
                call(api -> api.addCollaborator("owner", "repo", "username"));

        assertThat(result).contains(CollaboratorsCatalogFixtures.repositoryInvitation());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/collaborators/username");
        HTTP.verifyAbsentBody(PUT, "/repos/owner/repo/collaborators/username");
    }

    @Test
    void addCollaboratorWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/collaborators/username", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCollaboratorApi, Object> request =
                api -> api.addCollaborator("owner", "repo", "username");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/collaborators/username");
    }

    @Test
    void addCollaboratorWithoutBody_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/repos/owner/repo/collaborators/username", GitHubApiStubSupport.noContent());

        final Optional<GitHubRepositoryInvitation> result =
                call(api -> api.addCollaborator("owner", "repo", "username"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(PUT, "/repos/owner/repo/collaborators/username");
        HTTP.verifyAbsentBody(PUT, "/repos/owner/repo/collaborators/username");
    }

    @Test
    void removeCollaborator_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/collaborators/username", GitHubApiStubSupport.noContent());

        run(api -> api.removeCollaborator("owner", "repo", "username"));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/collaborators/username");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/collaborators/username");
    }

    @Test
    void removeCollaborator_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/collaborators/username", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCollaboratorApi> request = api -> api.removeCollaborator("owner", "repo", "username");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/collaborators/username");
    }

    @Test
    void getCollaboratorPermissionLevel_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/collaborators/username/permission",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRepositoryCollaboratorPermission.class, "repository-collaborator-permission.json")));

        final Optional<GitHubRepositoryCollaboratorPermission> result =
                call(api -> api.getCollaboratorPermissionLevel("owner", "repo", "username"));

        assertThat(result).contains(CollaboratorsCatalogFixtures.repositoryCollaboratorPermission());
        HTTP.verifyRequested(GET, "/repos/owner/repo/collaborators/username/permission");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/collaborators/username/permission");
    }

    @Test
    void getCollaboratorPermissionLevel_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/collaborators/username/permission", GitHubApiStubSupport.notFound());

        final Optional<GitHubRepositoryCollaboratorPermission> result =
                call(api -> api.getCollaboratorPermissionLevel("owner", "repo", "username"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/collaborators/username/permission");
    }
}
