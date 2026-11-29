package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubProjectsDraftsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubProjectsDraftsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubProjectsDraftsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void createDraftItemForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/projectsV2/3000000000/drafts",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubProjectItemSimple.class, "project-item-simple.json")));

        final GitHubProjectItemSimple result = call(api ->
                api.createDraftItemForOrg("org", 3_000_000_000L, ProjectsCatalogFixtures.createDraftItemPayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectItemSimple());
        HTTP.verifyRequested(POST, "/orgs/org/projectsV2/3000000000/drafts");
        HTTP.verifyBody(
                POST,
                "/orgs/org/projectsV2/3000000000/drafts",
                GitHubApiStubSupport.json(ProjectsCatalogFixtures.createDraftItemPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/projectsV2/3000000000/drafts", "Content-Type", "application/json");
    }

    @Test
    void createDraftItemForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/projectsV2/3000000000/drafts", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubProjectsDraftsApi, Object> request = api ->
                api.createDraftItemForOrg("org", 3_000_000_000L, ProjectsCatalogFixtures.createDraftItemPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/projectsV2/3000000000/drafts");
    }

    @Test
    void createDraftItemForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/user/user_id/projectsV2/3000000000/drafts",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubProjectItemSimple.class, "project-item-simple.json")));

        final GitHubProjectItemSimple result = call(api -> api.createDraftItemForAuthenticatedUser(
                "user_id", 3_000_000_000L, ProjectsCatalogFixtures.createDraftItemPayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectItemSimple());
        HTTP.verifyRequested(POST, "/user/user_id/projectsV2/3000000000/drafts");
        HTTP.verifyBody(
                POST,
                "/user/user_id/projectsV2/3000000000/drafts",
                GitHubApiStubSupport.json(ProjectsCatalogFixtures.createDraftItemPayload()));
        HTTP.verifyHeader(POST, "/user/user_id/projectsV2/3000000000/drafts", "Content-Type", "application/json");
    }

    @Test
    void createDraftItemForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/user/user_id/projectsV2/3000000000/drafts", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubProjectsDraftsApi, Object> request = api -> api.createDraftItemForAuthenticatedUser(
                "user_id", 3_000_000_000L, ProjectsCatalogFixtures.createDraftItemPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/user/user_id/projectsV2/3000000000/drafts");
    }
}
