package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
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
class GitHubOrganizationsOutsideCollaboratorsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubOrganizationsOutsideCollaboratorsApi, R> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubOrganizationsOutsideCollaboratorsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubOrganizationsOutsideCollaboratorsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubOrganizationsOutsideCollaboratorsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listOutsideCollaborators_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/outside_collaborators",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]")
                        .header("Link", "<" + base + "/orgs/org/outside_collaborators?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final List<GitHubSimpleUser> items =
                call(api -> api.listOutsideCollaborators("org").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.simpleUser(), CommonCatalogFixtures.simpleUser());
        HTTP.verifyRequested(GET, "/orgs/org/outside_collaborators", 2);
    }

    @Test
    void convertMemberToOutsideCollaborator_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/outside_collaborators/username", GitHubApiStubSupport.noContent());

        run(api -> api.convertMemberToOutsideCollaborator(
                "org", "username", OrganizationsCatalogFixtures.convertMemberToOutsideCollaboratorPayload()));

        HTTP.verifyRequested(PUT, "/orgs/org/outside_collaborators/username");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/outside_collaborators/username",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.convertMemberToOutsideCollaboratorPayload()));
        HTTP.verifyHeader(PUT, "/orgs/org/outside_collaborators/username", "Content-Type", "application/json");
    }

    @Test
    void convertMemberToOutsideCollaborator_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/outside_collaborators/username", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsOutsideCollaboratorsApi> request =
                api -> api.convertMemberToOutsideCollaborator(
                        "org", "username", OrganizationsCatalogFixtures.convertMemberToOutsideCollaboratorPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/outside_collaborators/username");
    }

    @Test
    void convertMemberToOutsideCollaboratorWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/outside_collaborators/username", GitHubApiStubSupport.noContent());

        run(api -> api.convertMemberToOutsideCollaborator("org", "username"));

        HTTP.verifyRequested(PUT, "/orgs/org/outside_collaborators/username");
        HTTP.verifyAbsentBody(PUT, "/orgs/org/outside_collaborators/username");
    }

    @Test
    void convertMemberToOutsideCollaboratorWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/outside_collaborators/username", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsOutsideCollaboratorsApi> request =
                api -> api.convertMemberToOutsideCollaborator("org", "username");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/outside_collaborators/username");
    }

    @Test
    void removeOutsideCollaborator_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/outside_collaborators/username", GitHubApiStubSupport.noContent());

        run(api -> api.removeOutsideCollaborator("org", "username"));

        HTTP.verifyRequested(DELETE, "/orgs/org/outside_collaborators/username");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/outside_collaborators/username");
    }

    @Test
    void removeOutsideCollaborator_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/outside_collaborators/username", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsOutsideCollaboratorsApi> request =
                api -> api.removeOutsideCollaborator("org", "username");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/outside_collaborators/username");
    }
}
