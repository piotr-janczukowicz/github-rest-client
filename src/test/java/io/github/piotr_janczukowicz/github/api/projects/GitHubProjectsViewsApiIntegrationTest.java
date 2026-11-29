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
class GitHubProjectsViewsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubProjectsViewsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubProjectsViewsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void createViewForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/projectsV2/3000000000/views",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubProjectView.class, "project-view.json")));

        final GitHubProjectView result = call(
                api -> api.createViewForOrg("org", 3_000_000_000L, ProjectsCatalogFixtures.createProjectViewPayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectView());
        HTTP.verifyRequested(POST, "/orgs/org/projectsV2/3000000000/views");
        HTTP.verifyBody(
                POST,
                "/orgs/org/projectsV2/3000000000/views",
                GitHubApiStubSupport.json(ProjectsCatalogFixtures.createProjectViewPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/projectsV2/3000000000/views", "Content-Type", "application/json");
    }

    @Test
    void createViewForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/projectsV2/3000000000/views", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubProjectsViewsApi, Object> request =
                api -> api.createViewForOrg("org", 3_000_000_000L, ProjectsCatalogFixtures.createProjectViewPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/projectsV2/3000000000/views");
    }

    @Test
    void createViewForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/users/user_id/projectsV2/3000000000/views",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubProjectView.class, "project-view.json")));

        final GitHubProjectView result = call(api ->
                api.createViewForUser("user_id", 3_000_000_000L, ProjectsCatalogFixtures.createProjectViewPayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectView());
        HTTP.verifyRequested(POST, "/users/user_id/projectsV2/3000000000/views");
        HTTP.verifyBody(
                POST,
                "/users/user_id/projectsV2/3000000000/views",
                GitHubApiStubSupport.json(ProjectsCatalogFixtures.createProjectViewPayload()));
        HTTP.verifyHeader(POST, "/users/user_id/projectsV2/3000000000/views", "Content-Type", "application/json");
    }

    @Test
    void createViewForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/users/user_id/projectsV2/3000000000/views", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubProjectsViewsApi, Object> request = api ->
                api.createViewForUser("user_id", 3_000_000_000L, ProjectsCatalogFixtures.createProjectViewPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/users/user_id/projectsV2/3000000000/views");
    }
}
