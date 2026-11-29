package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueFieldValue;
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
class GitHubIssuesIssueFieldValuesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubIssuesIssueFieldValuesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubIssuesIssueFieldValuesApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubIssuesIssueFieldValuesApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubIssuesIssueFieldValuesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listIssueFieldValuesForIssue_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/issues/3000000000/issue-field-values",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubIssueFieldValue.class, "issue-field-value.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/repos/owner/repo/issues/3000000000/issue-field-values?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubIssueFieldValue.class, "issue-field-value.json") + "]"));

        final List<GitHubIssueFieldValue> items =
                call(api -> api.listIssueFieldValuesForIssue("owner", "repo", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.issueFieldValue(), CommonCatalogFixtures.issueFieldValue());
        HTTP.verifyRequested(GET, "/repos/owner/repo/issues/3000000000/issue-field-values", 2);
    }

    @Test
    void addIssueFieldValues_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/issues/3000000000/issue-field-values",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubIssueFieldValue.class, "issue-field-value.json") + "]"));

        final List<GitHubIssueFieldValue> result = call(api -> api.addIssueFieldValues(
                "owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.addIssueFieldValuesPayload()));

        assertThat(result).containsExactly(CommonCatalogFixtures.issueFieldValue());
        HTTP.verifyRequested(POST, "/repos/owner/repo/issues/3000000000/issue-field-values");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/issues/3000000000/issue-field-values",
                GitHubApiStubSupport.json(IssuesCatalogFixtures.addIssueFieldValuesPayload()));
        HTTP.verifyHeader(
                POST, "/repos/owner/repo/issues/3000000000/issue-field-values", "Content-Type", "application/json");
    }

    @Test
    void setIssueFieldValues_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/issues/3000000000/issue-field-values",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubIssueFieldValue.class, "issue-field-value.json") + "]"));

        final List<GitHubIssueFieldValue> result = call(api -> api.setIssueFieldValues(
                "owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.setIssueFieldValuesPayload()));

        assertThat(result).containsExactly(CommonCatalogFixtures.issueFieldValue());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/issues/3000000000/issue-field-values");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/issues/3000000000/issue-field-values",
                GitHubApiStubSupport.json(IssuesCatalogFixtures.setIssueFieldValuesPayload()));
        HTTP.verifyHeader(
                PUT, "/repos/owner/repo/issues/3000000000/issue-field-values", "Content-Type", "application/json");
    }

    @Test
    void deleteIssueFieldValue_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/issues/3000000000/issue-field-values/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.deleteIssueFieldValue("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/issues/3000000000/issue-field-values/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/issues/3000000000/issue-field-values/3000000000");
    }

    @Test
    void deleteIssueFieldValue_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/issues/3000000000/issue-field-values/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubIssuesIssueFieldValuesApi> request =
                api -> api.deleteIssueFieldValue("owner", "repo", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/issues/3000000000/issue-field-values/3000000000");
    }
}
