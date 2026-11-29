package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueType;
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
class GitHubOrganizationsIssueTypesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubOrganizationsIssueTypesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubOrganizationsIssueTypesApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubOrganizationsIssueTypesApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubOrganizationsIssueTypesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listIssueTypes_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/issue-types",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubIssueType.class, "issue-type.json") + "]"));

        final List<GitHubIssueType> result = call(api -> api.listIssueTypes("org"));

        assertThat(result).containsExactly(CommonCatalogFixtures.issueType());
        HTTP.verifyRequested(GET, "/orgs/org/issue-types");
        HTTP.verifyAbsentBody(GET, "/orgs/org/issue-types");
    }

    @Test
    void createIssueType_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/issue-types",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssueType.class, "issue-type.json")));

        final GitHubIssueType result =
                call(api -> api.createIssueType("org", CommonCatalogFixtures.issueTypeRequest()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.issueType());
        HTTP.verifyRequested(POST, "/orgs/org/issue-types");
        HTTP.verifyBody(
                POST, "/orgs/org/issue-types", GitHubApiStubSupport.json(CommonCatalogFixtures.issueTypeRequest()));
        HTTP.verifyHeader(POST, "/orgs/org/issue-types", "Content-Type", "application/json");
    }

    @Test
    void createIssueType_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/issue-types", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsIssueTypesApi, Object> request =
                api -> api.createIssueType("org", CommonCatalogFixtures.issueTypeRequest());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/issue-types");
    }

    @Test
    void updateIssueType_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/orgs/org/issue-types/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssueType.class, "issue-type.json")));

        final GitHubIssueType result =
                call(api -> api.updateIssueType("org", 3_000_000_000L, CommonCatalogFixtures.issueTypeRequest()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.issueType());
        HTTP.verifyRequested(PUT, "/orgs/org/issue-types/3000000000");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/issue-types/3000000000",
                GitHubApiStubSupport.json(CommonCatalogFixtures.issueTypeRequest()));
        HTTP.verifyHeader(PUT, "/orgs/org/issue-types/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateIssueType_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/issue-types/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsIssueTypesApi, Object> request =
                api -> api.updateIssueType("org", 3_000_000_000L, CommonCatalogFixtures.issueTypeRequest());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/issue-types/3000000000");
    }

    @Test
    void deleteIssueType_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/issue-types/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteIssueType("org", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/issue-types/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/issue-types/3000000000");
    }

    @Test
    void deleteIssueType_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/issue-types/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsIssueTypesApi> request = api -> api.deleteIssueType("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/issue-types/3000000000");
    }
}
