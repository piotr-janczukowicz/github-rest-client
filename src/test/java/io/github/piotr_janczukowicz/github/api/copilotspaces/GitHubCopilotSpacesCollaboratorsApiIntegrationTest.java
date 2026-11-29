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
class GitHubCopilotSpacesCollaboratorsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCopilotSpacesCollaboratorsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCopilotSpacesCollaboratorsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubCopilotSpacesCollaboratorsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubCopilotSpacesCollaboratorsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listCollaboratorsForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/copilot-spaces/3000000000/collaborators",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCopilotSpaceCollaboratorsPage.class, "copilot-space-collaborators-page.json")));

        final GitHubCopilotSpaceCollaboratorsPage result =
                call(api -> api.listCollaboratorsForOrg("org", 3_000_000_000L));

        assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpaceCollaboratorsPage());
        HTTP.verifyRequested(GET, "/orgs/org/copilot-spaces/3000000000/collaborators");
        HTTP.verifyAbsentBody(GET, "/orgs/org/copilot-spaces/3000000000/collaborators");
    }

    @Test
    void listCollaboratorsForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/copilot-spaces/3000000000/collaborators", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotSpacesCollaboratorsApi, Object> request =
                api -> api.listCollaboratorsForOrg("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/copilot-spaces/3000000000/collaborators");
    }

    @Test
    void addCollaboratorForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/copilot-spaces/3000000000/collaborators",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCopilotSpaceCollaborator.class, "copilot-space-user-collaborator.json")));

        final GitHubCopilotSpaceCollaborator result = call(api -> api.addCollaboratorForOrg(
                "org", 3_000_000_000L, CopilotSpacesCatalogFixtures.addCollaboratorForOrgPayload()));

        assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpaceUserCollaborator());
        HTTP.verifyRequested(POST, "/orgs/org/copilot-spaces/3000000000/collaborators");
        HTTP.verifyBody(
                POST,
                "/orgs/org/copilot-spaces/3000000000/collaborators",
                GitHubApiStubSupport.json(CopilotSpacesCatalogFixtures.addCollaboratorForOrgPayload()));
        HTTP.verifyHeader(
                POST, "/orgs/org/copilot-spaces/3000000000/collaborators", "Content-Type", "application/json");
    }

    @Test
    void addCollaboratorForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/copilot-spaces/3000000000/collaborators", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotSpacesCollaboratorsApi, Object> request = api -> api.addCollaboratorForOrg(
                "org", 3_000_000_000L, CopilotSpacesCatalogFixtures.addCollaboratorForOrgPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/copilot-spaces/3000000000/collaborators");
    }

    @Test
    void updateCollaboratorForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/orgs/org/copilot-spaces/3000000000/collaborators/User/actor_identifier",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCopilotSpaceCollaborator.class, "copilot-space-user-collaborator.json")));

        final Optional<GitHubCopilotSpaceCollaborator> result = call(api -> api.updateCollaboratorForOrg(
                "org",
                3_000_000_000L,
                GitHubCopilotSpaceActorType.USER,
                "actor_identifier",
                CopilotSpacesCatalogFixtures.updateCollaboratorPayload()));

        assertThat(result).contains(CopilotSpacesCatalogFixtures.copilotSpaceUserCollaborator());
        HTTP.verifyRequested(PUT, "/orgs/org/copilot-spaces/3000000000/collaborators/User/actor_identifier");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/copilot-spaces/3000000000/collaborators/User/actor_identifier",
                GitHubApiStubSupport.json(CopilotSpacesCatalogFixtures.updateCollaboratorPayload()));
        HTTP.verifyHeader(
                PUT,
                "/orgs/org/copilot-spaces/3000000000/collaborators/User/actor_identifier",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateCollaboratorForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/orgs/org/copilot-spaces/3000000000/collaborators/User/actor_identifier",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotSpacesCollaboratorsApi, Object> request = api -> api.updateCollaboratorForOrg(
                "org",
                3_000_000_000L,
                GitHubCopilotSpaceActorType.USER,
                "actor_identifier",
                CopilotSpacesCatalogFixtures.updateCollaboratorPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/copilot-spaces/3000000000/collaborators/User/actor_identifier");
    }

    @Test
    void updateCollaboratorForOrg_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/orgs/org/copilot-spaces/3000000000/collaborators/User/actor_identifier",
                GitHubApiStubSupport.noContent());

        final Optional<GitHubCopilotSpaceCollaborator> result = call(api -> api.updateCollaboratorForOrg(
                "org",
                3_000_000_000L,
                GitHubCopilotSpaceActorType.USER,
                "actor_identifier",
                CopilotSpacesCatalogFixtures.updateCollaboratorPayload()));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(PUT, "/orgs/org/copilot-spaces/3000000000/collaborators/User/actor_identifier");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/copilot-spaces/3000000000/collaborators/User/actor_identifier",
                GitHubApiStubSupport.json(CopilotSpacesCatalogFixtures.updateCollaboratorPayload()));
        HTTP.verifyHeader(
                PUT,
                "/orgs/org/copilot-spaces/3000000000/collaborators/User/actor_identifier",
                "Content-Type",
                "application/json");
    }

    @Test
    void removeCollaboratorForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/orgs/org/copilot-spaces/3000000000/collaborators/User/actor_identifier",
                GitHubApiStubSupport.noContent());

        run(api -> api.removeCollaboratorForOrg(
                "org", 3_000_000_000L, GitHubCopilotSpaceActorType.USER, "actor_identifier"));

        HTTP.verifyRequested(DELETE, "/orgs/org/copilot-spaces/3000000000/collaborators/User/actor_identifier");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/copilot-spaces/3000000000/collaborators/User/actor_identifier");
    }

    @Test
    void removeCollaboratorForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/orgs/org/copilot-spaces/3000000000/collaborators/User/actor_identifier",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCopilotSpacesCollaboratorsApi> request = api -> api.removeCollaboratorForOrg(
                "org", 3_000_000_000L, GitHubCopilotSpaceActorType.USER, "actor_identifier");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/copilot-spaces/3000000000/collaborators/User/actor_identifier");
    }

    @Test
    void listCollaboratorsForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/users/username/copilot-spaces/3000000000/collaborators",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCopilotSpaceCollaboratorsPage.class, "copilot-space-collaborators-page.json")));

        final GitHubCopilotSpaceCollaboratorsPage result =
                call(api -> api.listCollaboratorsForUser("username", 3_000_000_000L));

        assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpaceCollaboratorsPage());
        HTTP.verifyRequested(GET, "/users/username/copilot-spaces/3000000000/collaborators");
        HTTP.verifyAbsentBody(GET, "/users/username/copilot-spaces/3000000000/collaborators");
    }

    @Test
    void listCollaboratorsForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/users/username/copilot-spaces/3000000000/collaborators", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotSpacesCollaboratorsApi, Object> request =
                api -> api.listCollaboratorsForUser("username", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/users/username/copilot-spaces/3000000000/collaborators");
    }

    @Test
    void addCollaboratorForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/users/username/copilot-spaces/3000000000/collaborators",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCopilotSpaceCollaborator.class, "copilot-space-user-collaborator.json")));

        final GitHubCopilotSpaceCollaborator result = call(api -> api.addCollaboratorForUser(
                "username", 3_000_000_000L, CopilotSpacesCatalogFixtures.addCollaboratorForUserPayload()));

        assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpaceUserCollaborator());
        HTTP.verifyRequested(POST, "/users/username/copilot-spaces/3000000000/collaborators");
        HTTP.verifyBody(
                POST,
                "/users/username/copilot-spaces/3000000000/collaborators",
                GitHubApiStubSupport.json(CopilotSpacesCatalogFixtures.addCollaboratorForUserPayload()));
        HTTP.verifyHeader(
                POST, "/users/username/copilot-spaces/3000000000/collaborators", "Content-Type", "application/json");
    }

    @Test
    void addCollaboratorForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/users/username/copilot-spaces/3000000000/collaborators", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotSpacesCollaboratorsApi, Object> request = api -> api.addCollaboratorForUser(
                "username", 3_000_000_000L, CopilotSpacesCatalogFixtures.addCollaboratorForUserPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/users/username/copilot-spaces/3000000000/collaborators");
    }

    @Test
    void updateCollaboratorForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/users/username/copilot-spaces/3000000000/collaborators/User/actor_identifier",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCopilotSpaceCollaborator.class, "copilot-space-user-collaborator.json")));

        final Optional<GitHubCopilotSpaceCollaborator> result = call(api -> api.updateCollaboratorForUser(
                "username",
                3_000_000_000L,
                GitHubCopilotSpaceActorType.USER,
                "actor_identifier",
                CopilotSpacesCatalogFixtures.updateCollaboratorPayload()));

        assertThat(result).contains(CopilotSpacesCatalogFixtures.copilotSpaceUserCollaborator());
        HTTP.verifyRequested(PUT, "/users/username/copilot-spaces/3000000000/collaborators/User/actor_identifier");
        HTTP.verifyBody(
                PUT,
                "/users/username/copilot-spaces/3000000000/collaborators/User/actor_identifier",
                GitHubApiStubSupport.json(CopilotSpacesCatalogFixtures.updateCollaboratorPayload()));
        HTTP.verifyHeader(
                PUT,
                "/users/username/copilot-spaces/3000000000/collaborators/User/actor_identifier",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateCollaboratorForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/users/username/copilot-spaces/3000000000/collaborators/User/actor_identifier",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotSpacesCollaboratorsApi, Object> request = api -> api.updateCollaboratorForUser(
                "username",
                3_000_000_000L,
                GitHubCopilotSpaceActorType.USER,
                "actor_identifier",
                CopilotSpacesCatalogFixtures.updateCollaboratorPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/users/username/copilot-spaces/3000000000/collaborators/User/actor_identifier");
    }

    @Test
    void updateCollaboratorForUser_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/users/username/copilot-spaces/3000000000/collaborators/User/actor_identifier",
                GitHubApiStubSupport.noContent());

        final Optional<GitHubCopilotSpaceCollaborator> result = call(api -> api.updateCollaboratorForUser(
                "username",
                3_000_000_000L,
                GitHubCopilotSpaceActorType.USER,
                "actor_identifier",
                CopilotSpacesCatalogFixtures.updateCollaboratorPayload()));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(PUT, "/users/username/copilot-spaces/3000000000/collaborators/User/actor_identifier");
        HTTP.verifyBody(
                PUT,
                "/users/username/copilot-spaces/3000000000/collaborators/User/actor_identifier",
                GitHubApiStubSupport.json(CopilotSpacesCatalogFixtures.updateCollaboratorPayload()));
        HTTP.verifyHeader(
                PUT,
                "/users/username/copilot-spaces/3000000000/collaborators/User/actor_identifier",
                "Content-Type",
                "application/json");
    }

    @Test
    void removeCollaboratorForUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/users/username/copilot-spaces/3000000000/collaborators/User/actor_identifier",
                GitHubApiStubSupport.noContent());

        run(api -> api.removeCollaboratorForUser(
                "username", 3_000_000_000L, GitHubCopilotSpaceActorType.USER, "actor_identifier"));

        HTTP.verifyRequested(DELETE, "/users/username/copilot-spaces/3000000000/collaborators/User/actor_identifier");
        HTTP.verifyAbsentBody(DELETE, "/users/username/copilot-spaces/3000000000/collaborators/User/actor_identifier");
    }

    @Test
    void removeCollaboratorForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/users/username/copilot-spaces/3000000000/collaborators/User/actor_identifier",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCopilotSpacesCollaboratorsApi> request = api -> api.removeCollaboratorForUser(
                "username", 3_000_000_000L, GitHubCopilotSpaceActorType.USER, "actor_identifier");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/users/username/copilot-spaces/3000000000/collaborators/User/actor_identifier");
    }
}
