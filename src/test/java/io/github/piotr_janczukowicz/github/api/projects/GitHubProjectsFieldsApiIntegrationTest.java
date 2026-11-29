package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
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
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubProjectsFieldsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubProjectsFieldsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubProjectsFieldsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listFieldsForOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/projectsV2/3000000000/fields",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubProjectField.class, "project-field.json") + "]")
                        .header("Link", "<" + base + "/orgs/org/projectsV2/3000000000/fields?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubProjectField.class, "project-field.json") + "]"));

        final List<GitHubProjectField> items =
                call(api -> api.listFieldsForOrg("org", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(ProjectsCatalogFixtures.projectField(), ProjectsCatalogFixtures.projectField());
        HTTP.verifyRequested(GET, "/orgs/org/projectsV2/3000000000/fields", 2);
    }

    @Test
    void addFieldForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/projectsV2/3000000000/fields",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubProjectField.class, "project-field.json")));

        final GitHubProjectField result = call(
                api -> api.addFieldForOrg("org", 3_000_000_000L, ProjectsCatalogFixtures.addProjectFieldIssueField()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectField());
        HTTP.verifyRequested(POST, "/orgs/org/projectsV2/3000000000/fields");
        HTTP.verifyBody(
                POST,
                "/orgs/org/projectsV2/3000000000/fields",
                GitHubApiStubSupport.json(ProjectsCatalogFixtures.addProjectFieldIssueField()));
        HTTP.verifyHeader(POST, "/orgs/org/projectsV2/3000000000/fields", "Content-Type", "application/json");
    }

    @Test
    void addFieldForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/projectsV2/3000000000/fields", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubProjectsFieldsApi, Object> request =
                api -> api.addFieldForOrg("org", 3_000_000_000L, ProjectsCatalogFixtures.addProjectFieldIssueField());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/projectsV2/3000000000/fields");
    }

    @Test
    void getFieldForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/projectsV2/3000000000/fields/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubProjectField.class, "project-field.json")));

        final Optional<GitHubProjectField> result =
                call(api -> api.getFieldForOrg("org", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(ProjectsCatalogFixtures.projectField());
        HTTP.verifyRequested(GET, "/orgs/org/projectsV2/3000000000/fields/3000000000");
        HTTP.verifyAbsentBody(GET, "/orgs/org/projectsV2/3000000000/fields/3000000000");
    }

    @Test
    void getFieldForOrg_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/projectsV2/3000000000/fields/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubProjectField> result =
                call(api -> api.getFieldForOrg("org", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/projectsV2/3000000000/fields/3000000000");
    }

    @Test
    void listFieldsForUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/users/username/projectsV2/3000000000/fields",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubProjectField.class, "project-field.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/users/username/projectsV2/3000000000/fields?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubProjectField.class, "project-field.json") + "]"));

        final List<GitHubProjectField> items =
                call(api -> api.listFieldsForUser("username", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(ProjectsCatalogFixtures.projectField(), ProjectsCatalogFixtures.projectField());
        HTTP.verifyRequested(GET, "/users/username/projectsV2/3000000000/fields", 2);
    }

    @Test
    void addFieldForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/users/username/projectsV2/3000000000/fields",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubProjectField.class, "project-field.json")));

        final GitHubProjectField result = call(
                api -> api.addFieldForUser("username", 3_000_000_000L, ProjectsCatalogFixtures.addProjectFieldBasic()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectField());
        HTTP.verifyRequested(POST, "/users/username/projectsV2/3000000000/fields");
        HTTP.verifyBody(
                POST,
                "/users/username/projectsV2/3000000000/fields",
                GitHubApiStubSupport.json(ProjectsCatalogFixtures.addProjectFieldBasic()));
        HTTP.verifyHeader(POST, "/users/username/projectsV2/3000000000/fields", "Content-Type", "application/json");
    }

    @Test
    void addFieldForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/users/username/projectsV2/3000000000/fields", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubProjectsFieldsApi, Object> request =
                api -> api.addFieldForUser("username", 3_000_000_000L, ProjectsCatalogFixtures.addProjectFieldBasic());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/users/username/projectsV2/3000000000/fields");
    }

    @Test
    void getFieldForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/users/username/projectsV2/3000000000/fields/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubProjectField.class, "project-field.json")));

        final Optional<GitHubProjectField> result =
                call(api -> api.getFieldForUser("username", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(ProjectsCatalogFixtures.projectField());
        HTTP.verifyRequested(GET, "/users/username/projectsV2/3000000000/fields/3000000000");
        HTTP.verifyAbsentBody(GET, "/users/username/projectsV2/3000000000/fields/3000000000");
    }

    @Test
    void getFieldForUser_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/users/username/projectsV2/3000000000/fields/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubProjectField> result =
                call(api -> api.getFieldForUser("username", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/users/username/projectsV2/3000000000/fields/3000000000");
    }
}
