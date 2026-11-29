package io.github.piotr_janczukowicz.github.api.announcementbanners;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubAnnouncement;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubAnnouncementBannersEnterprisesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubAnnouncementBannersEnterprisesApi api() {
        return new GitHubAnnouncementBannersEnterprisesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubAnnouncementBannersEnterprisesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getAnnouncementBannerForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAnnouncementBannersEnterprisesApi otherFlavor =
                new GitHubAnnouncementBannersEnterprisesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAnnouncementBannerForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getAnnouncementBannerForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAnnouncementBannersEnterprisesApi otherFlavor =
                new GitHubAnnouncementBannersEnterprisesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAnnouncementBannerForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getAnnouncementBannerForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubAnnouncementBanner.class, "announcement-banner.json")));

        final GitHubAnnouncementBanner result = api().getAnnouncementBannerForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(AnnouncementBannersCatalogFixtures.announcementBanner());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /enterprises/enterprise/announcement");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAnnouncementBannerForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getAnnouncementBannerForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAnnouncementBannerForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAnnouncementBannersEnterprisesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAnnouncementBannerForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setAnnouncementBannerForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAnnouncementBannersEnterprisesApi otherFlavor =
                new GitHubAnnouncementBannersEnterprisesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.setAnnouncementBannerForEnterprise("enterprise", CommonCatalogFixtures.announcement()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setAnnouncementBannerForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAnnouncementBannersEnterprisesApi otherFlavor =
                new GitHubAnnouncementBannersEnterprisesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.setAnnouncementBannerForEnterprise("enterprise", CommonCatalogFixtures.announcement()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setAnnouncementBannerForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubAnnouncementBanner.class, "announcement-banner.json")));

        final GitHubAnnouncementBanner result =
                api().setAnnouncementBannerForEnterprise("enterprise", CommonCatalogFixtures.announcement());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(AnnouncementBannersCatalogFixtures.announcementBanner());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /enterprises/enterprise/announcement");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"announcement\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setAnnouncementBannerForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().setAnnouncementBannerForEnterprise("enterprise", CommonCatalogFixtures.announcement()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setAnnouncementBannerForEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubAnnouncementBannersEnterprisesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setAnnouncementBannerForEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setAnnouncementBannerForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAnnouncementBannersEnterprisesApi api = api();
        final GitHubAnnouncement payload = CommonCatalogFixtures.announcement();

        final Throwable thrown = catchThrowable(() -> api.setAnnouncementBannerForEnterprise(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeAnnouncementBannerForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAnnouncementBannersEnterprisesApi otherFlavor =
                new GitHubAnnouncementBannersEnterprisesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.removeAnnouncementBannerForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void removeAnnouncementBannerForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAnnouncementBannersEnterprisesApi otherFlavor =
                new GitHubAnnouncementBannersEnterprisesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.removeAnnouncementBannerForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void removeAnnouncementBannerForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removeAnnouncementBannerForEnterprise("enterprise");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/announcement");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeAnnouncementBannerForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().removeAnnouncementBannerForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeAnnouncementBannerForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubAnnouncementBannersEnterprisesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.removeAnnouncementBannerForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
