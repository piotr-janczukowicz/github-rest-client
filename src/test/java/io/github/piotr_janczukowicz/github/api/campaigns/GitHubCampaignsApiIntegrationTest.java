package io.github.piotr_janczukowicz.github.api.campaigns;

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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubCampaignsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCampaignsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCampaignsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubCampaignsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubCampaignsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listOrgCampaigns_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/campaigns",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubCampaignSummary.class, "campaign-summary.json") + "]")
                        .header("Link", "<" + base + "/orgs/org/campaigns?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubCampaignSummary.class, "campaign-summary.json") + "]"));

        final List<GitHubCampaignSummary> items =
                call(api -> api.listOrgCampaigns("org").all());

        assertThat(items)
                .containsExactly(
                        CampaignsCatalogFixtures.campaignSummary(), CampaignsCatalogFixtures.campaignSummary());
        HTTP.verifyRequested(GET, "/orgs/org/campaigns", 2);
    }

    @Test
    void createCampaign_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/campaigns",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCampaignSummary.class, "campaign-summary.json")));

        final GitHubCampaignSummary result =
                call(api -> api.createCampaign("org", CampaignsCatalogFixtures.createCampaignPayload()));

        assertThat(result).isEqualTo(CampaignsCatalogFixtures.campaignSummary());
        HTTP.verifyRequested(POST, "/orgs/org/campaigns");
        HTTP.verifyBody(
                POST,
                "/orgs/org/campaigns",
                GitHubApiStubSupport.json(CampaignsCatalogFixtures.createCampaignPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/campaigns", "Content-Type", "application/json");
    }

    @Test
    void createCampaign_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/campaigns", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCampaignsApi, Object> request =
                api -> api.createCampaign("org", CampaignsCatalogFixtures.createCampaignPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/campaigns");
    }

    @Test
    void getCampaignSummary_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/campaigns/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCampaignSummary.class, "campaign-summary.json")));

        final Optional<GitHubCampaignSummary> result = call(api -> api.getCampaignSummary("org", 3_000_000_000L));

        assertThat(result).contains(CampaignsCatalogFixtures.campaignSummary());
        HTTP.verifyRequested(GET, "/orgs/org/campaigns/3000000000");
        HTTP.verifyAbsentBody(GET, "/orgs/org/campaigns/3000000000");
    }

    @Test
    void getCampaignSummary_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/campaigns/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubCampaignSummary> result = call(api -> api.getCampaignSummary("org", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/campaigns/3000000000");
    }

    @Test
    void updateCampaign_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/campaigns/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCampaignSummary.class, "campaign-summary.json")));

        final GitHubCampaignSummary result = call(
                api -> api.updateCampaign("org", 3_000_000_000L, CampaignsCatalogFixtures.updateCampaignPayload()));

        assertThat(result).isEqualTo(CampaignsCatalogFixtures.campaignSummary());
        HTTP.verifyRequested(PATCH, "/orgs/org/campaigns/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/campaigns/3000000000",
                GitHubApiStubSupport.json(CampaignsCatalogFixtures.updateCampaignPayload()));
        HTTP.verifyHeader(PATCH, "/orgs/org/campaigns/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateCampaign_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/campaigns/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCampaignsApi, Object> request =
                api -> api.updateCampaign("org", 3_000_000_000L, CampaignsCatalogFixtures.updateCampaignPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/campaigns/3000000000");
    }

    @Test
    void deleteCampaign_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/campaigns/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteCampaign("org", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/campaigns/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/campaigns/3000000000");
    }

    @Test
    void deleteCampaign_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/campaigns/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCampaignsApi> request = api -> api.deleteCampaign("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/campaigns/3000000000");
    }
}
