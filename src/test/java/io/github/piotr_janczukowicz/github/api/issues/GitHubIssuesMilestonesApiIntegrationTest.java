package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubMilestone;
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
class GitHubIssuesMilestonesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubIssuesMilestonesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubIssuesMilestonesApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubIssuesMilestonesApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubIssuesMilestonesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listMilestones_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/milestones",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubMilestone.class, "milestone.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/milestones?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubMilestone.class, "milestone.json") + "]"));

        final List<GitHubMilestone> items =
                call(api -> api.listMilestones("owner", "repo").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.milestone(), CommonCatalogFixtures.milestone());
        HTTP.verifyRequested(GET, "/repos/owner/repo/milestones", 2);
    }

    @Test
    void createMilestone_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/milestones",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubMilestone.class, "milestone.json")));

        final GitHubMilestone result =
                call(api -> api.createMilestone("owner", "repo", IssuesCatalogFixtures.createMilestonePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.milestone());
        HTTP.verifyRequested(POST, "/repos/owner/repo/milestones");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/milestones",
                GitHubApiStubSupport.json(IssuesCatalogFixtures.createMilestonePayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/milestones", "Content-Type", "application/json");
    }

    @Test
    void createMilestone_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/milestones", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubIssuesMilestonesApi, Object> request =
                api -> api.createMilestone("owner", "repo", IssuesCatalogFixtures.createMilestonePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/milestones");
    }

    @Test
    void getMilestone_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/milestones/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubMilestone.class, "milestone.json")));

        final Optional<GitHubMilestone> result = call(api -> api.getMilestone("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.milestone());
        HTTP.verifyRequested(GET, "/repos/owner/repo/milestones/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/milestones/3000000000");
    }

    @Test
    void getMilestone_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/milestones/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubMilestone> result = call(api -> api.getMilestone("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/milestones/3000000000");
    }

    @Test
    void updateMilestone_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/milestones/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubMilestone.class, "milestone.json")));

        final GitHubMilestone result = call(api ->
                api.updateMilestone("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.updateMilestonePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.milestone());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/milestones/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/milestones/3000000000",
                GitHubApiStubSupport.json(IssuesCatalogFixtures.updateMilestonePayload()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/milestones/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateMilestone_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/milestones/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubIssuesMilestonesApi, Object> request = api ->
                api.updateMilestone("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.updateMilestonePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/milestones/3000000000");
    }

    @Test
    void updateMilestoneWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/milestones/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubMilestone.class, "milestone.json")));

        final GitHubMilestone result = call(api -> api.updateMilestone("owner", "repo", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.milestone());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/milestones/3000000000");
        HTTP.verifyAbsentBody(PATCH, "/repos/owner/repo/milestones/3000000000");
    }

    @Test
    void updateMilestoneWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/milestones/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubIssuesMilestonesApi, Object> request =
                api -> api.updateMilestone("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/milestones/3000000000");
    }

    @Test
    void deleteMilestone_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/milestones/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteMilestone("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/milestones/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/milestones/3000000000");
    }

    @Test
    void deleteMilestone_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/milestones/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubIssuesMilestonesApi> request =
                api -> api.deleteMilestone("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/milestones/3000000000");
    }
}
