package io.github.piotr_janczukowicz.github.api.announcementbanners;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubAnnouncementBannersOrganizationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubAnnouncementBannersOrganizationsApi, R> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubAnnouncementBannersOrganizationsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubAnnouncementBannersOrganizationsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubAnnouncementBannersOrganizationsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getAnnouncementBannerForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/announcement",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubAnnouncementBanner.class, "announcement-banner.json")));

        final GitHubAnnouncementBanner result = call(api -> api.getAnnouncementBannerForOrg("org"));

        assertThat(result).isEqualTo(AnnouncementBannersCatalogFixtures.announcementBanner());
        HTTP.verifyRequested(GET, "/orgs/org/announcement");
        HTTP.verifyAbsentBody(GET, "/orgs/org/announcement");
    }

    @Test
    void getAnnouncementBannerForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/announcement", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubAnnouncementBannersOrganizationsApi, Object> request =
                api -> api.getAnnouncementBannerForOrg("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/announcement");
    }

    @Test
    void setAnnouncementBannerForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/announcement",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubAnnouncementBanner.class, "announcement-banner.json")));

        final GitHubAnnouncementBanner result =
                call(api -> api.setAnnouncementBannerForOrg("org", CommonCatalogFixtures.announcement()));

        assertThat(result).isEqualTo(AnnouncementBannersCatalogFixtures.announcementBanner());
        HTTP.verifyRequested(PATCH, "/orgs/org/announcement");
        HTTP.verifyBody(
                PATCH, "/orgs/org/announcement", GitHubApiStubSupport.json(CommonCatalogFixtures.announcement()));
        HTTP.verifyHeader(PATCH, "/orgs/org/announcement", "Content-Type", "application/json");
    }

    @Test
    void setAnnouncementBannerForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/announcement", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubAnnouncementBannersOrganizationsApi, Object> request =
                api -> api.setAnnouncementBannerForOrg("org", CommonCatalogFixtures.announcement());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/announcement");
    }

    @Test
    void removeAnnouncementBannerForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/announcement", GitHubApiStubSupport.noContent());

        run(api -> api.removeAnnouncementBannerForOrg("org"));

        HTTP.verifyRequested(DELETE, "/orgs/org/announcement");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/announcement");
    }

    @Test
    void removeAnnouncementBannerForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/announcement", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubAnnouncementBannersOrganizationsApi> request =
                api -> api.removeAnnouncementBannerForOrg("org");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/announcement");
    }
}
