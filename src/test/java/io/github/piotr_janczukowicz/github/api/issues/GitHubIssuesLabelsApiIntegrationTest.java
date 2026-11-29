package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubLabel;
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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubIssuesLabelsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubIssuesLabelsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubIssuesLabelsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubIssuesLabelsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubIssuesLabelsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listLabelsOnIssue_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/issues/3000000000/labels",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubLabel.class, "label.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/issues/3000000000/labels?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubLabel.class, "label.json") + "]"));

        final List<GitHubLabel> items = call(
                api -> api.listLabelsOnIssue("owner", "repo", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.label(), CommonCatalogFixtures.label());
        HTTP.verifyRequested(GET, "/repos/owner/repo/issues/3000000000/labels", 2);
    }

    @Test
    void addLabels_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/issues/3000000000/labels",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubLabel.class, "label.json") + "]"));

        final List<GitHubLabel> result =
                call(api -> api.addLabels("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.addLabelsPayload()));

        assertThat(result).containsExactly(CommonCatalogFixtures.label());
        HTTP.verifyRequested(POST, "/repos/owner/repo/issues/3000000000/labels");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/issues/3000000000/labels",
                GitHubApiStubSupport.json(IssuesCatalogFixtures.addLabelsPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/issues/3000000000/labels", "Content-Type", "application/json");
    }

    @Test
    void addLabelsWithoutBody_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/issues/3000000000/labels",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubLabel.class, "label.json") + "]"));

        final List<GitHubLabel> result = call(api -> api.addLabels("owner", "repo", 3_000_000_000L));

        assertThat(result).containsExactly(CommonCatalogFixtures.label());
        HTTP.verifyRequested(POST, "/repos/owner/repo/issues/3000000000/labels");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/issues/3000000000/labels");
    }

    @Test
    void setLabels_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/issues/3000000000/labels",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubLabel.class, "label.json") + "]"));

        final List<GitHubLabel> result =
                call(api -> api.setLabels("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.setLabelsPayload()));

        assertThat(result).containsExactly(CommonCatalogFixtures.label());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/issues/3000000000/labels");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/issues/3000000000/labels",
                GitHubApiStubSupport.json(IssuesCatalogFixtures.setLabelsPayload()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/issues/3000000000/labels", "Content-Type", "application/json");
    }

    @Test
    void setLabelsWithoutBody_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/issues/3000000000/labels",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubLabel.class, "label.json") + "]"));

        final List<GitHubLabel> result = call(api -> api.setLabels("owner", "repo", 3_000_000_000L));

        assertThat(result).containsExactly(CommonCatalogFixtures.label());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/issues/3000000000/labels");
        HTTP.verifyAbsentBody(PUT, "/repos/owner/repo/issues/3000000000/labels");
    }

    @Test
    void removeAllLabels_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/issues/3000000000/labels", GitHubApiStubSupport.noContent());

        run(api -> api.removeAllLabels("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/issues/3000000000/labels");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/issues/3000000000/labels");
    }

    @Test
    void removeAllLabels_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/issues/3000000000/labels", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubIssuesLabelsApi> request = api -> api.removeAllLabels("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/issues/3000000000/labels");
    }

    @Test
    void removeLabel_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/issues/3000000000/labels/name",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubLabel.class, "label.json") + "]"));

        final List<GitHubLabel> result = call(api -> api.removeLabel("owner", "repo", 3_000_000_000L, "name"));

        assertThat(result).containsExactly(CommonCatalogFixtures.label());
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/issues/3000000000/labels/name");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/issues/3000000000/labels/name");
    }

    @Test
    void listLabelsForRepo_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/labels",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubLabel.class, "label.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/labels?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubLabel.class, "label.json") + "]"));

        final List<GitHubLabel> items =
                call(api -> api.listLabelsForRepo("owner", "repo").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.label(), CommonCatalogFixtures.label());
        HTTP.verifyRequested(GET, "/repos/owner/repo/labels", 2);
    }

    @Test
    void createLabel_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/labels",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubLabel.class, "label.json")));

        final GitHubLabel result =
                call(api -> api.createLabel("owner", "repo", IssuesCatalogFixtures.createLabelPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.label());
        HTTP.verifyRequested(POST, "/repos/owner/repo/labels");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/labels",
                GitHubApiStubSupport.json(IssuesCatalogFixtures.createLabelPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/labels", "Content-Type", "application/json");
    }

    @Test
    void createLabel_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/labels", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubIssuesLabelsApi, Object> request =
                api -> api.createLabel("owner", "repo", IssuesCatalogFixtures.createLabelPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/labels");
    }

    @Test
    void getLabel_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/labels/name",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubLabel.class, "label.json")));

        final Optional<GitHubLabel> result = call(api -> api.getLabel("owner", "repo", "name"));

        assertThat(result).contains(CommonCatalogFixtures.label());
        HTTP.verifyRequested(GET, "/repos/owner/repo/labels/name");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/labels/name");
    }

    @Test
    void getLabel_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/labels/name", GitHubApiStubSupport.notFound());

        final Optional<GitHubLabel> result = call(api -> api.getLabel("owner", "repo", "name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/labels/name");
    }

    @Test
    void updateLabel_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/labels/name",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubLabel.class, "label.json")));

        final GitHubLabel result =
                call(api -> api.updateLabel("owner", "repo", "name", IssuesCatalogFixtures.updateLabelPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.label());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/labels/name");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/labels/name",
                GitHubApiStubSupport.json(IssuesCatalogFixtures.updateLabelPayload()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/labels/name", "Content-Type", "application/json");
    }

    @Test
    void updateLabel_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/labels/name", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubIssuesLabelsApi, Object> request =
                api -> api.updateLabel("owner", "repo", "name", IssuesCatalogFixtures.updateLabelPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/labels/name");
    }

    @Test
    void updateLabelWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/labels/name",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubLabel.class, "label.json")));

        final GitHubLabel result = call(api -> api.updateLabel("owner", "repo", "name"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.label());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/labels/name");
        HTTP.verifyAbsentBody(PATCH, "/repos/owner/repo/labels/name");
    }

    @Test
    void updateLabelWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/labels/name", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubIssuesLabelsApi, Object> request = api -> api.updateLabel("owner", "repo", "name");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/labels/name");
    }

    @Test
    void deleteLabel_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/labels/name", GitHubApiStubSupport.noContent());

        run(api -> api.deleteLabel("owner", "repo", "name"));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/labels/name");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/labels/name");
    }

    @Test
    void deleteLabel_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/labels/name", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubIssuesLabelsApi> request = api -> api.deleteLabel("owner", "repo", "name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/labels/name");
    }

    @Test
    void listLabelsForMilestone_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/milestones/3000000000/labels",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubLabel.class, "label.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/milestones/3000000000/labels?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubLabel.class, "label.json") + "]"));

        final List<GitHubLabel> items = call(api ->
                api.listLabelsForMilestone("owner", "repo", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.label(), CommonCatalogFixtures.label());
        HTTP.verifyRequested(GET, "/repos/owner/repo/milestones/3000000000/labels", 2);
    }
}
