package io.github.piotr_janczukowicz.github.api.collaborators;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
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
class GitHubCollaboratorsInvitationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCollaboratorsInvitationsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCollaboratorsInvitationsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubCollaboratorsInvitationsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubCollaboratorsInvitationsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listInvitations_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/invitations",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubRepositoryInvitation.class, "repository-invitation.json")
                                + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/invitations?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubRepositoryInvitation.class, "repository-invitation.json") + "]"));

        final List<GitHubRepositoryInvitation> items =
                call(api -> api.listInvitations("owner", "repo").all());

        assertThat(items)
                .containsExactly(
                        CollaboratorsCatalogFixtures.repositoryInvitation(),
                        CollaboratorsCatalogFixtures.repositoryInvitation());
        HTTP.verifyRequested(GET, "/repos/owner/repo/invitations", 2);
    }

    @Test
    void updateInvitation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/invitations/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRepositoryInvitation.class, "repository-invitation.json")));

        final GitHubRepositoryInvitation result = call(api -> api.updateInvitation(
                "owner", "repo", 3_000_000_000L, CollaboratorsCatalogFixtures.updateRepositoryInvitationPayload()));

        assertThat(result).isEqualTo(CollaboratorsCatalogFixtures.repositoryInvitation());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/invitations/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/invitations/3000000000",
                GitHubApiStubSupport.json(CollaboratorsCatalogFixtures.updateRepositoryInvitationPayload()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/invitations/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateInvitation_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/invitations/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCollaboratorsInvitationsApi, Object> request = api -> api.updateInvitation(
                "owner", "repo", 3_000_000_000L, CollaboratorsCatalogFixtures.updateRepositoryInvitationPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/invitations/3000000000");
    }

    @Test
    void updateInvitationWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/invitations/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRepositoryInvitation.class, "repository-invitation.json")));

        final GitHubRepositoryInvitation result = call(api -> api.updateInvitation("owner", "repo", 3_000_000_000L));

        assertThat(result).isEqualTo(CollaboratorsCatalogFixtures.repositoryInvitation());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/invitations/3000000000");
        HTTP.verifyAbsentBody(PATCH, "/repos/owner/repo/invitations/3000000000");
    }

    @Test
    void updateInvitationWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/invitations/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCollaboratorsInvitationsApi, Object> request =
                api -> api.updateInvitation("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/invitations/3000000000");
    }

    @Test
    void deleteInvitation_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/invitations/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteInvitation("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/invitations/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/invitations/3000000000");
    }

    @Test
    void deleteInvitation_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/invitations/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCollaboratorsInvitationsApi> request =
                api -> api.deleteInvitation("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/invitations/3000000000");
    }

    @Test
    void listInvitationsForAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/user/repository_invitations",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubRepositoryInvitation.class, "repository-invitation.json")
                                + "]")
                        .header("Link", "<" + base + "/user/repository_invitations?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubRepositoryInvitation.class, "repository-invitation.json") + "]"));

        final List<GitHubRepositoryInvitation> items =
                call(api -> api.listInvitationsForAuthenticatedUser().all());

        assertThat(items)
                .containsExactly(
                        CollaboratorsCatalogFixtures.repositoryInvitation(),
                        CollaboratorsCatalogFixtures.repositoryInvitation());
        HTTP.verifyRequested(GET, "/user/repository_invitations", 2);
    }

    @Test
    void acceptInvitationForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PATCH, "/user/repository_invitations/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.acceptInvitationForAuthenticatedUser(3_000_000_000L));

        HTTP.verifyRequested(PATCH, "/user/repository_invitations/3000000000");
        HTTP.verifyAbsentBody(PATCH, "/user/repository_invitations/3000000000");
    }

    @Test
    void acceptInvitationForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/user/repository_invitations/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCollaboratorsInvitationsApi> request =
                api -> api.acceptInvitationForAuthenticatedUser(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/user/repository_invitations/3000000000");
    }

    @Test
    void declineInvitationForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/user/repository_invitations/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.declineInvitationForAuthenticatedUser(3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/user/repository_invitations/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/user/repository_invitations/3000000000");
    }

    @Test
    void declineInvitationForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/user/repository_invitations/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCollaboratorsInvitationsApi> request =
                api -> api.declineInvitationForAuthenticatedUser(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/user/repository_invitations/3000000000");
    }
}
