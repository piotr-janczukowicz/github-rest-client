package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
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
class GitHubOrganizationsIssueFieldsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubOrganizationsIssueFieldsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubOrganizationsIssueFieldsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubOrganizationsIssueFieldsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubOrganizationsIssueFieldsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listIssueFields_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/issue-fields",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubIssueField.class, "issue-field.json") + "]"));

        final List<GitHubIssueField> result = call(api -> api.listIssueFields("org"));

        assertThat(result).containsExactly(OrganizationsCatalogFixtures.issueField());
        HTTP.verifyRequested(GET, "/orgs/org/issue-fields");
        HTTP.verifyAbsentBody(GET, "/orgs/org/issue-fields");
    }

    @Test
    void createIssueField_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/issue-fields",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssueField.class, "issue-field.json")));

        final GitHubIssueField result =
                call(api -> api.createIssueField("org", OrganizationsCatalogFixtures.createIssueFieldPayload()));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.issueField());
        HTTP.verifyRequested(POST, "/orgs/org/issue-fields");
        HTTP.verifyBody(
                POST,
                "/orgs/org/issue-fields",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.createIssueFieldPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/issue-fields", "Content-Type", "application/json");
    }

    @Test
    void createIssueField_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/issue-fields", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsIssueFieldsApi, Object> request =
                api -> api.createIssueField("org", OrganizationsCatalogFixtures.createIssueFieldPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/issue-fields");
    }

    @Test
    void updateIssueField_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/issue-fields/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssueField.class, "issue-field.json")));

        final GitHubIssueField result = call(api ->
                api.updateIssueField("org", 3_000_000_000L, OrganizationsCatalogFixtures.updateIssueFieldPayload()));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.issueField());
        HTTP.verifyRequested(PATCH, "/orgs/org/issue-fields/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/issue-fields/3000000000",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.updateIssueFieldPayload()));
        HTTP.verifyHeader(PATCH, "/orgs/org/issue-fields/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateIssueField_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/issue-fields/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsIssueFieldsApi, Object> request = api ->
                api.updateIssueField("org", 3_000_000_000L, OrganizationsCatalogFixtures.updateIssueFieldPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/issue-fields/3000000000");
    }

    @Test
    void deleteIssueField_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/issue-fields/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteIssueField("org", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/issue-fields/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/issue-fields/3000000000");
    }

    @Test
    void deleteIssueField_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/issue-fields/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsIssueFieldsApi> request =
                api -> api.deleteIssueField("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/issue-fields/3000000000");
    }
}
