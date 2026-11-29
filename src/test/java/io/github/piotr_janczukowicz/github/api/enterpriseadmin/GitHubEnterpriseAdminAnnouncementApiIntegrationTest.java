package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubAnnouncement;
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
class GitHubEnterpriseAdminAnnouncementApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminAnnouncementApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminAnnouncementApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubEnterpriseAdminAnnouncementApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubEnterpriseAdminAnnouncementApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getAnnouncement_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprise/announcement",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubAnnouncement.class, "announcement.json")));

        final GitHubAnnouncement result = call(GitHubEnterpriseAdminAnnouncementApi::getAnnouncement);

        assertThat(result).isEqualTo(CommonCatalogFixtures.announcement());
        HTTP.verifyRequested(GET, "/enterprise/announcement");
        HTTP.verifyAbsentBody(GET, "/enterprise/announcement");
    }

    @Test
    void getAnnouncement_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprise/announcement", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminAnnouncementApi, Object> request =
                GitHubEnterpriseAdminAnnouncementApi::getAnnouncement;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprise/announcement");
    }

    @Test
    void setAnnouncement_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/enterprise/announcement",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubAnnouncement.class, "announcement.json")));

        final GitHubAnnouncement result = call(api -> api.setAnnouncement(CommonCatalogFixtures.announcement()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.announcement());
        HTTP.verifyRequested(PATCH, "/enterprise/announcement");
        HTTP.verifyBody(
                PATCH, "/enterprise/announcement", GitHubApiStubSupport.json(CommonCatalogFixtures.announcement()));
        HTTP.verifyHeader(PATCH, "/enterprise/announcement", "Content-Type", "application/json");
    }

    @Test
    void setAnnouncement_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/enterprise/announcement", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminAnnouncementApi, Object> request =
                api -> api.setAnnouncement(CommonCatalogFixtures.announcement());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/enterprise/announcement");
    }

    @Test
    void removeAnnouncement_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/enterprise/announcement", GitHubApiStubSupport.noContent());

        run(GitHubEnterpriseAdminAnnouncementApi::removeAnnouncement);

        HTTP.verifyRequested(DELETE, "/enterprise/announcement");
        HTTP.verifyAbsentBody(DELETE, "/enterprise/announcement");
    }

    @Test
    void removeAnnouncement_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/enterprise/announcement", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminAnnouncementApi> request =
                GitHubEnterpriseAdminAnnouncementApi::removeAnnouncement;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprise/announcement");
    }
}
