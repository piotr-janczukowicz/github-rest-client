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
class GitHubAnnouncementBannersEnterprisesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubAnnouncementBannersEnterprisesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubAnnouncementBannersEnterprisesApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubAnnouncementBannersEnterprisesApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubAnnouncementBannersEnterprisesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getAnnouncementBannerForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/announcement",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubAnnouncementBanner.class, "announcement-banner.json")));

        final GitHubAnnouncementBanner result = call(api -> api.getAnnouncementBannerForEnterprise("enterprise"));

        assertThat(result).isEqualTo(AnnouncementBannersCatalogFixtures.announcementBanner());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/announcement");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/announcement");
    }

    @Test
    void getAnnouncementBannerForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/announcement", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubAnnouncementBannersEnterprisesApi, Object> request =
                api -> api.getAnnouncementBannerForEnterprise("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/announcement");
    }

    @Test
    void setAnnouncementBannerForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/announcement",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubAnnouncementBanner.class, "announcement-banner.json")));

        final GitHubAnnouncementBanner result =
                call(api -> api.setAnnouncementBannerForEnterprise("enterprise", CommonCatalogFixtures.announcement()));

        assertThat(result).isEqualTo(AnnouncementBannersCatalogFixtures.announcementBanner());
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/announcement");
        HTTP.verifyBody(
                PATCH,
                "/enterprises/enterprise/announcement",
                GitHubApiStubSupport.json(CommonCatalogFixtures.announcement()));
        HTTP.verifyHeader(PATCH, "/enterprises/enterprise/announcement", "Content-Type", "application/json");
    }

    @Test
    void setAnnouncementBannerForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/enterprises/enterprise/announcement", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubAnnouncementBannersEnterprisesApi, Object> request =
                api -> api.setAnnouncementBannerForEnterprise("enterprise", CommonCatalogFixtures.announcement());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/announcement");
    }

    @Test
    void removeAnnouncementBannerForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/enterprises/enterprise/announcement", GitHubApiStubSupport.noContent());

        run(api -> api.removeAnnouncementBannerForEnterprise("enterprise"));

        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/announcement");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/announcement");
    }

    @Test
    void removeAnnouncementBannerForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/enterprises/enterprise/announcement", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubAnnouncementBannersEnterprisesApi> request =
                api -> api.removeAnnouncementBannerForEnterprise("enterprise");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/announcement");
    }
}
