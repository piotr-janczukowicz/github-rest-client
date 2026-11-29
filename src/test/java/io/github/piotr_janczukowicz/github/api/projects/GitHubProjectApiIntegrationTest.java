package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubProjectApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubProjectApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubProjectApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listForOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/projectsV2",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubProject.class, "project.json") + "]")
                        .header("Link", "<" + base + "/orgs/org/projectsV2?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubProject.class, "project.json") + "]"));

        final List<GitHubProject> items = call(api -> api.listForOrg("org").all());

        assertThat(items).containsExactly(ProjectsCatalogFixtures.project(), ProjectsCatalogFixtures.project());
        HTTP.verifyRequested(GET, "/orgs/org/projectsV2", 2);
    }

    @Test
    void getForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/projectsV2/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubProject.class, "project.json")));

        final Optional<GitHubProject> result = call(api -> api.getForOrg("org", 3_000_000_000L));

        assertThat(result).contains(ProjectsCatalogFixtures.project());
        HTTP.verifyRequested(GET, "/orgs/org/projectsV2/3000000000");
        HTTP.verifyAbsentBody(GET, "/orgs/org/projectsV2/3000000000");
    }

    @Test
    void getForOrg_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/projectsV2/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubProject> result = call(api -> api.getForOrg("org", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/projectsV2/3000000000");
    }

    @Test
    void listForUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/users/username/projectsV2",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubProject.class, "project.json") + "]")
                        .header("Link", "<" + base + "/users/username/projectsV2?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubProject.class, "project.json") + "]"));

        final List<GitHubProject> items =
                call(api -> api.listForUser("username").all());

        assertThat(items).containsExactly(ProjectsCatalogFixtures.project(), ProjectsCatalogFixtures.project());
        HTTP.verifyRequested(GET, "/users/username/projectsV2", 2);
    }

    @Test
    void getForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/users/username/projectsV2/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubProject.class, "project.json")));

        final Optional<GitHubProject> result = call(api -> api.getForUser("username", 3_000_000_000L));

        assertThat(result).contains(ProjectsCatalogFixtures.project());
        HTTP.verifyRequested(GET, "/users/username/projectsV2/3000000000");
        HTTP.verifyAbsentBody(GET, "/users/username/projectsV2/3000000000");
    }

    @Test
    void getForUser_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/users/username/projectsV2/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubProject> result = call(api -> api.getForUser("username", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/users/username/projectsV2/3000000000");
    }
}
