package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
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
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubActionsCacheApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubActionsCacheApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubActionsCacheApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubActionsCacheApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubActionsCacheApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getActionsCacheRetentionLimitForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/cache/retention-limit",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsCacheRetentionLimitForEnterprise.class,
                        "actions-cache-retention-limit-for-enterprise.json")));

        final GitHubActionsCacheRetentionLimitForEnterprise result =
                call(api -> api.getActionsCacheRetentionLimitForEnterprise("enterprise"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCacheRetentionLimitForEnterprise());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/cache/retention-limit");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/actions/cache/retention-limit");
    }

    @Test
    void getActionsCacheRetentionLimitForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/actions/cache/retention-limit", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsCacheApi, Object> request =
                api -> api.getActionsCacheRetentionLimitForEnterprise("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/cache/retention-limit");
    }

    @Test
    void setActionsCacheRetentionLimitForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/enterprises/enterprise/actions/cache/retention-limit", GitHubApiStubSupport.noContent());

        run(api -> api.setActionsCacheRetentionLimitForEnterprise(
                "enterprise", ActionsCatalogFixtures.actionsCacheRetentionLimitForEnterprise()));

        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/cache/retention-limit");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/actions/cache/retention-limit",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.actionsCacheRetentionLimitForEnterprise()));
        HTTP.verifyHeader(
                PUT, "/enterprises/enterprise/actions/cache/retention-limit", "Content-Type", "application/json");
    }

    @Test
    void setActionsCacheRetentionLimitForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/enterprises/enterprise/actions/cache/retention-limit", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsCacheApi> request = api -> api.setActionsCacheRetentionLimitForEnterprise(
                "enterprise", ActionsCatalogFixtures.actionsCacheRetentionLimitForEnterprise());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/cache/retention-limit");
    }

    @Test
    void getActionsCacheStorageLimitForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/cache/storage-limit",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsCacheStorageLimitForEnterprise.class,
                        "actions-cache-storage-limit-for-enterprise.json")));

        final GitHubActionsCacheStorageLimitForEnterprise result =
                call(api -> api.getActionsCacheStorageLimitForEnterprise("enterprise"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCacheStorageLimitForEnterprise());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/cache/storage-limit");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/actions/cache/storage-limit");
    }

    @Test
    void getActionsCacheStorageLimitForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/actions/cache/storage-limit", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsCacheApi, Object> request =
                api -> api.getActionsCacheStorageLimitForEnterprise("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/cache/storage-limit");
    }

    @Test
    void setActionsCacheStorageLimitForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/enterprises/enterprise/actions/cache/storage-limit", GitHubApiStubSupport.noContent());

        run(api -> api.setActionsCacheStorageLimitForEnterprise(
                "enterprise", ActionsCatalogFixtures.actionsCacheStorageLimitForEnterprise()));

        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/cache/storage-limit");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/actions/cache/storage-limit",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.actionsCacheStorageLimitForEnterprise()));
        HTTP.verifyHeader(
                PUT, "/enterprises/enterprise/actions/cache/storage-limit", "Content-Type", "application/json");
    }

    @Test
    void setActionsCacheStorageLimitForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/enterprises/enterprise/actions/cache/storage-limit", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsCacheApi> request = api -> api.setActionsCacheStorageLimitForEnterprise(
                "enterprise", ActionsCatalogFixtures.actionsCacheStorageLimitForEnterprise());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/cache/storage-limit");
    }

    @Test
    void getActionsCacheRetentionLimitForOrganization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/organizations/org/actions/cache/retention-limit",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsCacheRetentionLimitForOrganization.class,
                        "actions-cache-retention-limit-for-organization.json")));

        final GitHubActionsCacheRetentionLimitForOrganization result =
                call(api -> api.getActionsCacheRetentionLimitForOrganization("org"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCacheRetentionLimitForOrganization());
        HTTP.verifyRequested(GET, "/organizations/org/actions/cache/retention-limit");
        HTTP.verifyAbsentBody(GET, "/organizations/org/actions/cache/retention-limit");
    }

    @Test
    void getActionsCacheRetentionLimitForOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/organizations/org/actions/cache/retention-limit", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsCacheApi, Object> request =
                api -> api.getActionsCacheRetentionLimitForOrganization("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/organizations/org/actions/cache/retention-limit");
    }

    @Test
    void setActionsCacheRetentionLimitForOrganization_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/organizations/org/actions/cache/retention-limit", GitHubApiStubSupport.noContent());

        run(api -> api.setActionsCacheRetentionLimitForOrganization(
                "org", ActionsCatalogFixtures.actionsCacheRetentionLimitForOrganization()));

        HTTP.verifyRequested(PUT, "/organizations/org/actions/cache/retention-limit");
        HTTP.verifyBody(
                PUT,
                "/organizations/org/actions/cache/retention-limit",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.actionsCacheRetentionLimitForOrganization()));
        HTTP.verifyHeader(PUT, "/organizations/org/actions/cache/retention-limit", "Content-Type", "application/json");
    }

    @Test
    void setActionsCacheRetentionLimitForOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/organizations/org/actions/cache/retention-limit", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsCacheApi> request = api -> api.setActionsCacheRetentionLimitForOrganization(
                "org", ActionsCatalogFixtures.actionsCacheRetentionLimitForOrganization());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/organizations/org/actions/cache/retention-limit");
    }

    @Test
    void getActionsCacheStorageLimitForOrganization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/organizations/org/actions/cache/storage-limit",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsCacheStorageLimitForOrganization.class,
                        "actions-cache-storage-limit-for-organization.json")));

        final GitHubActionsCacheStorageLimitForOrganization result =
                call(api -> api.getActionsCacheStorageLimitForOrganization("org"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCacheStorageLimitForOrganization());
        HTTP.verifyRequested(GET, "/organizations/org/actions/cache/storage-limit");
        HTTP.verifyAbsentBody(GET, "/organizations/org/actions/cache/storage-limit");
    }

    @Test
    void getActionsCacheStorageLimitForOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/organizations/org/actions/cache/storage-limit", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsCacheApi, Object> request =
                api -> api.getActionsCacheStorageLimitForOrganization("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/organizations/org/actions/cache/storage-limit");
    }

    @Test
    void setActionsCacheStorageLimitForOrganization_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/organizations/org/actions/cache/storage-limit", GitHubApiStubSupport.noContent());

        run(api -> api.setActionsCacheStorageLimitForOrganization(
                "org", ActionsCatalogFixtures.actionsCacheStorageLimitForOrganization()));

        HTTP.verifyRequested(PUT, "/organizations/org/actions/cache/storage-limit");
        HTTP.verifyBody(
                PUT,
                "/organizations/org/actions/cache/storage-limit",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.actionsCacheStorageLimitForOrganization()));
        HTTP.verifyHeader(PUT, "/organizations/org/actions/cache/storage-limit", "Content-Type", "application/json");
    }

    @Test
    void setActionsCacheStorageLimitForOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/organizations/org/actions/cache/storage-limit", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsCacheApi> request = api -> api.setActionsCacheStorageLimitForOrganization(
                "org", ActionsCatalogFixtures.actionsCacheStorageLimitForOrganization());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/organizations/org/actions/cache/storage-limit");
    }

    @Test
    void getActionsCacheUsageForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/cache/usage",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsCacheUsageOrgEnterprise.class, "actions-cache-usage-org-enterprise.json")));

        final GitHubActionsCacheUsageOrgEnterprise result = call(api -> api.getActionsCacheUsageForOrg("org"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCacheUsageOrgEnterprise());
        HTTP.verifyRequested(GET, "/orgs/org/actions/cache/usage");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/cache/usage");
    }

    @Test
    void getActionsCacheUsageForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/actions/cache/usage", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsCacheApi, Object> request = api -> api.getActionsCacheUsageForOrg("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/actions/cache/usage");
    }

    @Test
    void getActionsCacheUsageByRepoForOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/actions/cache/usage-by-repository",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubActionsCacheUsages.class, "actions-cache-usages.json"))
                        .header(
                                "Link",
                                "<" + base + "/orgs/org/actions/cache/usage-by-repository?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubActionsCacheUsages.class, "actions-cache-usages.json")));

        final List<GitHubActionsCacheUsageByRepository> items =
                call(api -> api.getActionsCacheUsageByRepoForOrg("org").all());

        final List<GitHubActionsCacheUsageByRepository> once =
                ActionsCatalogFixtures.actionsCacheUsages().repositoryCacheUsages();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/actions/cache/usage-by-repository", 2);
    }

    @Test
    void getActionsCacheRetentionLimitForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/cache/retention-limit",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsCacheRetentionLimitForRepository.class,
                        "actions-cache-retention-limit-for-repository.json")));

        final GitHubActionsCacheRetentionLimitForRepository result =
                call(api -> api.getActionsCacheRetentionLimitForRepository("owner", "repo"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCacheRetentionLimitForRepository());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/cache/retention-limit");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/cache/retention-limit");
    }

    @Test
    void getActionsCacheRetentionLimitForRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/actions/cache/retention-limit", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsCacheApi, Object> request =
                api -> api.getActionsCacheRetentionLimitForRepository("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/cache/retention-limit");
    }

    @Test
    void setActionsCacheRetentionLimitForRepository_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/repos/owner/repo/actions/cache/retention-limit", GitHubApiStubSupport.noContent());

        run(api -> api.setActionsCacheRetentionLimitForRepository(
                "owner", "repo", ActionsCatalogFixtures.actionsCacheRetentionLimitForRepository()));

        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/cache/retention-limit");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/actions/cache/retention-limit",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.actionsCacheRetentionLimitForRepository()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/actions/cache/retention-limit", "Content-Type", "application/json");
    }

    @Test
    void setActionsCacheRetentionLimitForRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/actions/cache/retention-limit", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsCacheApi> request = api -> api.setActionsCacheRetentionLimitForRepository(
                "owner", "repo", ActionsCatalogFixtures.actionsCacheRetentionLimitForRepository());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/cache/retention-limit");
    }

    @Test
    void getActionsCacheStorageLimitForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/cache/storage-limit",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsCacheStorageLimitForRepository.class,
                        "actions-cache-storage-limit-for-repository.json")));

        final GitHubActionsCacheStorageLimitForRepository result =
                call(api -> api.getActionsCacheStorageLimitForRepository("owner", "repo"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCacheStorageLimitForRepository());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/cache/storage-limit");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/cache/storage-limit");
    }

    @Test
    void getActionsCacheStorageLimitForRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/actions/cache/storage-limit", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsCacheApi, Object> request =
                api -> api.getActionsCacheStorageLimitForRepository("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/cache/storage-limit");
    }

    @Test
    void setActionsCacheStorageLimitForRepository_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/repos/owner/repo/actions/cache/storage-limit", GitHubApiStubSupport.noContent());

        run(api -> api.setActionsCacheStorageLimitForRepository(
                "owner", "repo", ActionsCatalogFixtures.actionsCacheStorageLimitForRepository()));

        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/cache/storage-limit");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/actions/cache/storage-limit",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.actionsCacheStorageLimitForRepository()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/actions/cache/storage-limit", "Content-Type", "application/json");
    }

    @Test
    void setActionsCacheStorageLimitForRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/actions/cache/storage-limit", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsCacheApi> request = api -> api.setActionsCacheStorageLimitForRepository(
                "owner", "repo", ActionsCatalogFixtures.actionsCacheStorageLimitForRepository());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/cache/storage-limit");
    }

    @Test
    void getActionsCacheUsage_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/cache/usage",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsCacheUsageByRepository.class, "actions-cache-usage-by-repository.json")));

        final GitHubActionsCacheUsageByRepository result = call(api -> api.getActionsCacheUsage("owner", "repo"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCacheUsageByRepository());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/cache/usage");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/cache/usage");
    }

    @Test
    void getActionsCacheUsage_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/actions/cache/usage", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsCacheApi, Object> request = api -> api.getActionsCacheUsage("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/cache/usage");
    }

    @Test
    void getActionsCacheList_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/caches",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubActionsCacheList.class, "actions-cache-list.json"))
                        .header("Link", "<" + base + "/repos/owner/repo/actions/caches?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubActionsCacheList.class, "actions-cache-list.json")));

        final List<GitHubActionsCache> items =
                call(api -> api.getActionsCacheList("owner", "repo").all());

        final List<GitHubActionsCache> once =
                ActionsCatalogFixtures.actionsCacheList().actionsCaches();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/caches", 2);
    }

    @Test
    void deleteActionsCacheByKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/actions/caches",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubActionsCacheList.class, "actions-cache-list.json")));

        final GitHubActionsCacheList result = call(
                api -> api.deleteActionsCacheByKey("owner", "repo", GitHubDeleteActionsCacheByKeyFilter.of("key")));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCacheList());
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/actions/caches");
        HTTP.verifyQueryParam(DELETE, "/repos/owner/repo/actions/caches", "key", "key");
        HTTP.verifyNoQueryParam(DELETE, "/repos/owner/repo/actions/caches", "ref");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/actions/caches");
    }

    @Test
    void deleteActionsCacheByKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/actions/caches", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsCacheApi, Object> request =
                api -> api.deleteActionsCacheByKey("owner", "repo", GitHubDeleteActionsCacheByKeyFilter.of("key"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/actions/caches");
    }

    @Test
    void deleteActionsCacheById_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/actions/caches/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteActionsCacheById("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/actions/caches/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/actions/caches/3000000000");
    }

    @Test
    void deleteActionsCacheById_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/actions/caches/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsCacheApi> request =
                api -> api.deleteActionsCacheById("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/actions/caches/3000000000");
    }

    @Test
    void getActionsCacheUsageForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/cache/usage",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsCacheUsageOrgEnterprise.class, "actions-cache-usage-org-enterprise.json")));

        final GitHubActionsCacheUsageOrgEnterprise result =
                call(api -> api.getActionsCacheUsageForEnterprise("enterprise"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCacheUsageOrgEnterprise());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/cache/usage");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/actions/cache/usage");
    }

    @Test
    void getActionsCacheUsageForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/actions/cache/usage", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsCacheApi, Object> request =
                api -> api.getActionsCacheUsageForEnterprise("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/cache/usage");
    }

    @Test
    void getActionsCacheUsagePolicyForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/cache/usage-policy",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsCacheUsagePolicyEnterprise.class, "actions-cache-usage-policy-enterprise.json")));

        final GitHubActionsCacheUsagePolicyEnterprise result =
                call(api -> api.getActionsCacheUsagePolicyForEnterprise("enterprise"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCacheUsagePolicyEnterprise());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/cache/usage-policy");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/actions/cache/usage-policy");
    }

    @Test
    void getActionsCacheUsagePolicyForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/actions/cache/usage-policy", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsCacheApi, Object> request =
                api -> api.getActionsCacheUsagePolicyForEnterprise("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/cache/usage-policy");
    }

    @Test
    void setActionsCacheUsagePolicyForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PATCH, "/enterprises/enterprise/actions/cache/usage-policy", GitHubApiStubSupport.noContent());

        run(api -> api.setActionsCacheUsagePolicyForEnterprise(
                "enterprise", ActionsCatalogFixtures.actionsCacheUsagePolicyEnterprise()));

        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/actions/cache/usage-policy");
        HTTP.verifyBody(
                PATCH,
                "/enterprises/enterprise/actions/cache/usage-policy",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.actionsCacheUsagePolicyEnterprise()));
        HTTP.verifyHeader(
                PATCH, "/enterprises/enterprise/actions/cache/usage-policy", "Content-Type", "application/json");
    }

    @Test
    void setActionsCacheUsagePolicyForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/enterprises/enterprise/actions/cache/usage-policy", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsCacheApi> request = api -> api.setActionsCacheUsagePolicyForEnterprise(
                "enterprise", ActionsCatalogFixtures.actionsCacheUsagePolicyEnterprise());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/actions/cache/usage-policy");
    }

    @Test
    void getActionsCacheUsagePolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/cache/usage-policy",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsCacheUsagePolicyForRepository.class,
                        "actions-cache-usage-policy-for-repository.json")));

        final GitHubActionsCacheUsagePolicyForRepository result =
                call(api -> api.getActionsCacheUsagePolicy("owner", "repo"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCacheUsagePolicyForRepository());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/cache/usage-policy");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/cache/usage-policy");
    }

    @Test
    void getActionsCacheUsagePolicy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/actions/cache/usage-policy", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsCacheApi, Object> request =
                api -> api.getActionsCacheUsagePolicy("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/cache/usage-policy");
    }

    @Test
    void setActionsCacheUsagePolicy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PATCH, "/repos/owner/repo/actions/cache/usage-policy", GitHubApiStubSupport.noContent());

        run(api -> api.setActionsCacheUsagePolicy(
                "owner", "repo", ActionsCatalogFixtures.actionsCacheUsagePolicyForRepository()));

        HTTP.verifyRequested(PATCH, "/repos/owner/repo/actions/cache/usage-policy");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/actions/cache/usage-policy",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.actionsCacheUsagePolicyForRepository()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/actions/cache/usage-policy", "Content-Type", "application/json");
    }

    @Test
    void setActionsCacheUsagePolicy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/actions/cache/usage-policy", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsCacheApi> request = api -> api.setActionsCacheUsagePolicy(
                "owner", "repo", ActionsCatalogFixtures.actionsCacheUsagePolicyForRepository());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/actions/cache/usage-policy");
    }
}
