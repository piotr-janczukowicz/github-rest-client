package io.github.piotr_janczukowicz.github.api.agentautomations;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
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
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubAgentAutomationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubAgentAutomationsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubAgentAutomationsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubAgentAutomationsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubAgentAutomationsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listAutomations_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/agents/automations",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubListAutomationsItem.class, "list-automations-item.json")
                                + "]")
                        .header("Link", "<" + base + "/agents/automations?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubListAutomationsItem.class, "list-automations-item.json") + "]"));

        final List<GitHubListAutomationsItem> items =
                call(api -> api.listAutomations().all());

        assertThat(items)
                .containsExactly(
                        AgentAutomationsCatalogFixtures.listAutomationsItem(),
                        AgentAutomationsCatalogFixtures.listAutomationsItem());
        HTTP.verifyRequested(GET, "/agents/automations", 2);
    }

    @Test
    void listRepoAutomationTags_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/agents/repos/owner/repo/automation-tags",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubListRepoAutomationTagsResponse.class, "list-repo-automation-tags-response.json"))
                        .header("Link", "<" + base + "/agents/repos/owner/repo/automation-tags?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubListRepoAutomationTagsResponse.class, "list-repo-automation-tags-response.json")));

        final List<GitHubAutomationTag> items =
                call(api -> api.listRepoAutomationTags("owner", "repo").all());

        final List<GitHubAutomationTag> once =
                AgentAutomationsCatalogFixtures.listRepoAutomationTagsResponse().tags();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/agents/repos/owner/repo/automation-tags", 2);
    }

    @Test
    void createRepoAutomationTag_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/agents/repos/owner/repo/automation-tags",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubAutomationTag.class, "automation-tag.json")));

        final GitHubAutomationTag result = call(api -> api.createRepoAutomationTag(
                "owner", "repo", AgentAutomationsCatalogFixtures.createRepoAutomationTagPayload()));

        assertThat(result).isEqualTo(AgentAutomationsCatalogFixtures.automationTag());
        HTTP.verifyRequested(POST, "/agents/repos/owner/repo/automation-tags");
        HTTP.verifyBody(
                POST,
                "/agents/repos/owner/repo/automation-tags",
                GitHubApiStubSupport.json(AgentAutomationsCatalogFixtures.createRepoAutomationTagPayload()));
        HTTP.verifyHeader(POST, "/agents/repos/owner/repo/automation-tags", "Content-Type", "application/json");
    }

    @Test
    void createRepoAutomationTag_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/agents/repos/owner/repo/automation-tags", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubAgentAutomationsApi, Object> request = api -> api.createRepoAutomationTag(
                "owner", "repo", AgentAutomationsCatalogFixtures.createRepoAutomationTagPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/agents/repos/owner/repo/automation-tags");
    }

    @Test
    void getRepoAutomationTag_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/agents/repos/owner/repo/automation-tags/tag_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubAutomationTag.class, "automation-tag.json")));

        final Optional<GitHubAutomationTag> result = call(api -> api.getRepoAutomationTag("owner", "repo", "tag_id"));

        assertThat(result).contains(AgentAutomationsCatalogFixtures.automationTag());
        HTTP.verifyRequested(GET, "/agents/repos/owner/repo/automation-tags/tag_id");
        HTTP.verifyAbsentBody(GET, "/agents/repos/owner/repo/automation-tags/tag_id");
    }

    @Test
    void getRepoAutomationTag_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/agents/repos/owner/repo/automation-tags/tag_id", GitHubApiStubSupport.notFound());

        final Optional<GitHubAutomationTag> result = call(api -> api.getRepoAutomationTag("owner", "repo", "tag_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/agents/repos/owner/repo/automation-tags/tag_id");
    }

    @Test
    void updateRepoAutomationTag_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/agents/repos/owner/repo/automation-tags/tag_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubAutomationTag.class, "automation-tag.json")));

        final GitHubAutomationTag result = call(api -> api.updateRepoAutomationTag(
                "owner", "repo", "tag_id", AgentAutomationsCatalogFixtures.updateRepoAutomationTagPayload()));

        assertThat(result).isEqualTo(AgentAutomationsCatalogFixtures.automationTag());
        HTTP.verifyRequested(PATCH, "/agents/repos/owner/repo/automation-tags/tag_id");
        HTTP.verifyBody(
                PATCH,
                "/agents/repos/owner/repo/automation-tags/tag_id",
                GitHubApiStubSupport.json(AgentAutomationsCatalogFixtures.updateRepoAutomationTagPayload()));
        HTTP.verifyHeader(PATCH, "/agents/repos/owner/repo/automation-tags/tag_id", "Content-Type", "application/json");
    }

    @Test
    void updateRepoAutomationTag_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/agents/repos/owner/repo/automation-tags/tag_id", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubAgentAutomationsApi, Object> request = api -> api.updateRepoAutomationTag(
                "owner", "repo", "tag_id", AgentAutomationsCatalogFixtures.updateRepoAutomationTagPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/agents/repos/owner/repo/automation-tags/tag_id");
    }

    @Test
    void deleteRepoAutomationTag_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/agents/repos/owner/repo/automation-tags/tag_id", GitHubApiStubSupport.noContent());

        run(api -> api.deleteRepoAutomationTag(
                "owner", "repo", "tag_id", GitHubDeleteRepoAutomationTagFilter.of("expected_tag_version")));

        HTTP.verifyRequested(DELETE, "/agents/repos/owner/repo/automation-tags/tag_id");
        HTTP.verifyQueryParam(
                DELETE,
                "/agents/repos/owner/repo/automation-tags/tag_id",
                "expected_tag_version",
                "expected_tag_version");
        HTTP.verifyAbsentBody(DELETE, "/agents/repos/owner/repo/automation-tags/tag_id");
    }

    @Test
    void deleteRepoAutomationTag_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/agents/repos/owner/repo/automation-tags/tag_id", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubAgentAutomationsApi> request = api -> api.deleteRepoAutomationTag(
                "owner", "repo", "tag_id", GitHubDeleteRepoAutomationTagFilter.of("expected_tag_version"));

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/agents/repos/owner/repo/automation-tags/tag_id");
    }

    @Test
    void listRepoAutomations_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/agents/repos/owner/repo/automations",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubListRepoAutomationsResponse.class, "list-repo-automations-response.json"))
                        .header("Link", "<" + base + "/agents/repos/owner/repo/automations?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubListRepoAutomationsResponse.class, "list-repo-automations-response.json")));

        final List<GitHubListRepoAutomationsAutomation> items =
                call(api -> api.listRepoAutomations("owner", "repo").all());

        final List<GitHubListRepoAutomationsAutomation> once =
                AgentAutomationsCatalogFixtures.listRepoAutomationsResponse().automations();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/agents/repos/owner/repo/automations", 2);
    }

    @Test
    void createRepoAutomation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/agents/repos/owner/repo/automations",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCreateRepoAutomationResponse.class, "create-repo-automation-response.json")));

        final GitHubCreateRepoAutomationResponse result = call(api -> api.createRepoAutomation(
                "owner", "repo", AgentAutomationsCatalogFixtures.createRepoAutomationPayload()));

        assertThat(result).isEqualTo(AgentAutomationsCatalogFixtures.createRepoAutomationResponse());
        HTTP.verifyRequested(POST, "/agents/repos/owner/repo/automations");
        HTTP.verifyBody(
                POST,
                "/agents/repos/owner/repo/automations",
                GitHubApiStubSupport.json(AgentAutomationsCatalogFixtures.createRepoAutomationPayload()));
        HTTP.verifyHeader(POST, "/agents/repos/owner/repo/automations", "Content-Type", "application/json");
    }

    @Test
    void createRepoAutomation_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/agents/repos/owner/repo/automations", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubAgentAutomationsApi, Object> request = api -> api.createRepoAutomation(
                "owner", "repo", AgentAutomationsCatalogFixtures.createRepoAutomationPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/agents/repos/owner/repo/automations");
    }

    @Test
    void listAvailableRepoAutomationTools_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/agents/repos/owner/repo/automations/available-tools",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubListAvailableRepoAutomationToolsResponse.class,
                        "list-available-repo-automation-tools-response.json")));

        final GitHubListAvailableRepoAutomationToolsResponse result =
                call(api -> api.listAvailableRepoAutomationTools("owner", "repo"));

        assertThat(result).isEqualTo(AgentAutomationsCatalogFixtures.listAvailableRepoAutomationToolsResponse());
        HTTP.verifyRequested(GET, "/agents/repos/owner/repo/automations/available-tools");
        HTTP.verifyAbsentBody(GET, "/agents/repos/owner/repo/automations/available-tools");
    }

    @Test
    void listAvailableRepoAutomationTools_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/agents/repos/owner/repo/automations/available-tools", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubAgentAutomationsApi, Object> request =
                api -> api.listAvailableRepoAutomationTools("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/agents/repos/owner/repo/automations/available-tools");
    }

    @Test
    void listAvailableRepoAutomationTriggers_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/agents/repos/owner/repo/automations/available-triggers",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubListAvailableRepoAutomationTriggersItem.class,
                                "list-available-repo-automation-triggers-item.json")
                        + "]"));

        final List<GitHubListAvailableRepoAutomationTriggersItem> result =
                call(api -> api.listAvailableRepoAutomationTriggers("owner", "repo"));

        assertThat(result).containsExactly(AgentAutomationsCatalogFixtures.listAvailableRepoAutomationTriggersItem());
        HTTP.verifyRequested(GET, "/agents/repos/owner/repo/automations/available-triggers");
        HTTP.verifyAbsentBody(GET, "/agents/repos/owner/repo/automations/available-triggers");
    }

    @Test
    void getRepoAutomationConfiguration_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/agents/repos/owner/repo/automations/configuration",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubAutomationConfiguration.class, "automation-configuration.json")));

        final GitHubAutomationConfiguration result = call(api -> api.getRepoAutomationConfiguration("owner", "repo"));

        assertThat(result).isEqualTo(AgentAutomationsCatalogFixtures.automationConfiguration());
        HTTP.verifyRequested(GET, "/agents/repos/owner/repo/automations/configuration");
        HTTP.verifyAbsentBody(GET, "/agents/repos/owner/repo/automations/configuration");
    }

    @Test
    void getRepoAutomationConfiguration_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/agents/repos/owner/repo/automations/configuration", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubAgentAutomationsApi, Object> request =
                api -> api.getRepoAutomationConfiguration("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/agents/repos/owner/repo/automations/configuration");
    }

    @Test
    void getRepoAutomation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/agents/repos/owner/repo/automations/automation_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubGetRepoAutomationResponse.class, "get-repo-automation-response.json")));

        final Optional<GitHubGetRepoAutomationResponse> result =
                call(api -> api.getRepoAutomation("owner", "repo", "automation_id"));

        assertThat(result).contains(AgentAutomationsCatalogFixtures.getRepoAutomationResponse());
        HTTP.verifyRequested(GET, "/agents/repos/owner/repo/automations/automation_id");
        HTTP.verifyNoQueryParam(
                GET, "/agents/repos/owner/repo/automations/automation_id", "is_tag_membership_included");
        HTTP.verifyAbsentBody(GET, "/agents/repos/owner/repo/automations/automation_id");
    }

    @Test
    void getRepoAutomation_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/agents/repos/owner/repo/automations/automation_id", GitHubApiStubSupport.notFound());

        final Optional<GitHubGetRepoAutomationResponse> result =
                call(api -> api.getRepoAutomation("owner", "repo", "automation_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/agents/repos/owner/repo/automations/automation_id");
    }

    @Test
    void editRepoAutomation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/agents/repos/owner/repo/automations/automation_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubEditRepoAutomationResponse.class, "edit-repo-automation-response.json")));

        final GitHubEditRepoAutomationResponse result = call(api -> api.editRepoAutomation(
                "owner", "repo", "automation_id", AgentAutomationsCatalogFixtures.editRepoAutomationPayload()));

        assertThat(result).isEqualTo(AgentAutomationsCatalogFixtures.editRepoAutomationResponse());
        HTTP.verifyRequested(PATCH, "/agents/repos/owner/repo/automations/automation_id");
        HTTP.verifyBody(
                PATCH,
                "/agents/repos/owner/repo/automations/automation_id",
                GitHubApiStubSupport.json(AgentAutomationsCatalogFixtures.editRepoAutomationPayload()));
        HTTP.verifyHeader(
                PATCH, "/agents/repos/owner/repo/automations/automation_id", "Content-Type", "application/json");
    }

    @Test
    void editRepoAutomation_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/agents/repos/owner/repo/automations/automation_id", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubAgentAutomationsApi, Object> request = api -> api.editRepoAutomation(
                "owner", "repo", "automation_id", AgentAutomationsCatalogFixtures.editRepoAutomationPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/agents/repos/owner/repo/automations/automation_id");
    }

    @Test
    void deleteRepoAutomation_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/agents/repos/owner/repo/automations/automation_id", GitHubApiStubSupport.noContent());

        run(api -> api.deleteRepoAutomation("owner", "repo", "automation_id"));

        HTTP.verifyRequested(DELETE, "/agents/repos/owner/repo/automations/automation_id");
        HTTP.verifyAbsentBody(DELETE, "/agents/repos/owner/repo/automations/automation_id");
    }

    @Test
    void deleteRepoAutomation_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/agents/repos/owner/repo/automations/automation_id", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubAgentAutomationsApi> request =
                api -> api.deleteRepoAutomation("owner", "repo", "automation_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/agents/repos/owner/repo/automations/automation_id");
    }

    @Test
    void listAutomationRevisions_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/agents/repos/owner/repo/automations/automation_id/revisions",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubListAutomationRevisionsResponse.class, "list-automation-revisions-response.json"))
                        .header(
                                "Link",
                                "<" + base
                                        + "/agents/repos/owner/repo/automations/automation_id/revisions?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubListAutomationRevisionsResponse.class, "list-automation-revisions-response.json")));

        final List<GitHubListAutomationRevisionsRevision> items = call(api ->
                api.listAutomationRevisions("owner", "repo", "automation_id").all());

        final List<GitHubListAutomationRevisionsRevision> once =
                AgentAutomationsCatalogFixtures.listAutomationRevisionsResponse()
                        .revisions();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/agents/repos/owner/repo/automations/automation_id/revisions", 2);
    }

    @Test
    void getAutomationRevision_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/agents/repos/owner/repo/automations/automation_id/revisions/revision_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubGetAutomationRevisionResponse.class, "get-automation-revision-response.json")));

        final Optional<GitHubGetAutomationRevisionResponse> result =
                call(api -> api.getAutomationRevision("owner", "repo", "automation_id", "revision_id"));

        assertThat(result).contains(AgentAutomationsCatalogFixtures.getAutomationRevisionResponse());
        HTTP.verifyRequested(GET, "/agents/repos/owner/repo/automations/automation_id/revisions/revision_id");
        HTTP.verifyAbsentBody(GET, "/agents/repos/owner/repo/automations/automation_id/revisions/revision_id");
    }

    @Test
    void getAutomationRevision_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/agents/repos/owner/repo/automations/automation_id/revisions/revision_id",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubGetAutomationRevisionResponse> result =
                call(api -> api.getAutomationRevision("owner", "repo", "automation_id", "revision_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/agents/repos/owner/repo/automations/automation_id/revisions/revision_id");
    }

    @Test
    void attachAutomationTag_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/agents/repos/owner/repo/automations/automation_id/tags/tag_id",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubAutomationTagMembership.class, "automation-tag-membership.json")));

        final GitHubAutomationTagMembership result = call(api -> api.attachAutomationTag(
                "owner",
                "repo",
                "automation_id",
                "tag_id",
                AgentAutomationsCatalogFixtures.attachAutomationTagPayload()));

        assertThat(result).isEqualTo(AgentAutomationsCatalogFixtures.automationTagMembership());
        HTTP.verifyRequested(PUT, "/agents/repos/owner/repo/automations/automation_id/tags/tag_id");
        HTTP.verifyBody(
                PUT,
                "/agents/repos/owner/repo/automations/automation_id/tags/tag_id",
                GitHubApiStubSupport.json(AgentAutomationsCatalogFixtures.attachAutomationTagPayload()));
        HTTP.verifyHeader(
                PUT,
                "/agents/repos/owner/repo/automations/automation_id/tags/tag_id",
                "Content-Type",
                "application/json");
    }

    @Test
    void attachAutomationTag_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/agents/repos/owner/repo/automations/automation_id/tags/tag_id", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubAgentAutomationsApi, Object> request = api -> api.attachAutomationTag(
                "owner",
                "repo",
                "automation_id",
                "tag_id",
                AgentAutomationsCatalogFixtures.attachAutomationTagPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/agents/repos/owner/repo/automations/automation_id/tags/tag_id");
    }

    @Test
    void detachAutomationTag_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/agents/repos/owner/repo/automations/automation_id/tags/tag_id",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubAutomationTagMembership.class, "automation-tag-membership.json")));

        final GitHubAutomationTagMembership result = call(api -> api.detachAutomationTag(
                "owner",
                "repo",
                "automation_id",
                "tag_id",
                GitHubDetachAutomationTagFilter.of("expected_tag_membership_version")));

        assertThat(result).isEqualTo(AgentAutomationsCatalogFixtures.automationTagMembership());
        HTTP.verifyRequested(DELETE, "/agents/repos/owner/repo/automations/automation_id/tags/tag_id");
        HTTP.verifyQueryParam(
                DELETE,
                "/agents/repos/owner/repo/automations/automation_id/tags/tag_id",
                "expected_tag_membership_version",
                "expected_tag_membership_version");
        HTTP.verifyAbsentBody(DELETE, "/agents/repos/owner/repo/automations/automation_id/tags/tag_id");
    }

    @Test
    void detachAutomationTag_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/agents/repos/owner/repo/automations/automation_id/tags/tag_id",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubAgentAutomationsApi, Object> request = api -> api.detachAutomationTag(
                "owner",
                "repo",
                "automation_id",
                "tag_id",
                GitHubDetachAutomationTagFilter.of("expected_tag_membership_version"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/agents/repos/owner/repo/automations/automation_id/tags/tag_id");
    }

    @Test
    void listRepoAutomationTasks_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/agents/repos/owner/repo/automations/automation_id/tasks",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubListRepoAutomationTasksResponse.class,
                                "list-repo-automation-tasks-response.json"))
                        .header(
                                "Link",
                                "<" + base
                                        + "/agents/repos/owner/repo/automations/automation_id/tasks?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubListRepoAutomationTasksResponse.class, "list-repo-automation-tasks-response.json")));

        final List<GitHubListRepoAutomationTasksTask> items = call(api ->
                api.listRepoAutomationTasks("owner", "repo", "automation_id").all());

        final List<GitHubListRepoAutomationTasksTask> once =
                AgentAutomationsCatalogFixtures.listRepoAutomationTasksResponse()
                        .tasks();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/agents/repos/owner/repo/automations/automation_id/tasks", 2);
    }

    @Test
    void createRepoAutomationTask_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/agents/repos/owner/repo/automations/automation_id/tasks",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCreateRepoAutomationTaskResponse.class, "create-repo-automation-task-response.json")));

        final GitHubCreateRepoAutomationTaskResponse result = call(api -> api.createRepoAutomationTask(
                "owner", "repo", "automation_id", AgentAutomationsCatalogFixtures.createRepoAutomationTaskPayload()));

        assertThat(result).isEqualTo(AgentAutomationsCatalogFixtures.createRepoAutomationTaskResponse());
        HTTP.verifyRequested(POST, "/agents/repos/owner/repo/automations/automation_id/tasks");
        HTTP.verifyBody(
                POST,
                "/agents/repos/owner/repo/automations/automation_id/tasks",
                GitHubApiStubSupport.json(AgentAutomationsCatalogFixtures.createRepoAutomationTaskPayload()));
        HTTP.verifyHeader(
                POST, "/agents/repos/owner/repo/automations/automation_id/tasks", "Content-Type", "application/json");
    }

    @Test
    void createRepoAutomationTask_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/agents/repos/owner/repo/automations/automation_id/tasks", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubAgentAutomationsApi, Object> request = api -> api.createRepoAutomationTask(
                "owner", "repo", "automation_id", AgentAutomationsCatalogFixtures.createRepoAutomationTaskPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/agents/repos/owner/repo/automations/automation_id/tasks");
    }
}
