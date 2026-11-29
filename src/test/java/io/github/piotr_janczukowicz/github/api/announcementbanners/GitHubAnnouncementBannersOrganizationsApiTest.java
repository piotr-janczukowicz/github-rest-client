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
class GitHubAnnouncementBannersOrganizationsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubAnnouncementBannersOrganizationsApi api() {
        return new GitHubAnnouncementBannersOrganizationsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubAnnouncementBannersOrganizationsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getAnnouncementBannerForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAnnouncementBannersOrganizationsApi otherFlavor = new GitHubAnnouncementBannersOrganizationsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAnnouncementBannerForOrg("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getAnnouncementBannerForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAnnouncementBannersOrganizationsApi otherFlavor = new GitHubAnnouncementBannersOrganizationsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAnnouncementBannerForOrg("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getAnnouncementBannerForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubAnnouncementBanner.class, "announcement-banner.json")));

        final GitHubAnnouncementBanner result = api().getAnnouncementBannerForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(AnnouncementBannersCatalogFixtures.announcementBanner());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/announcement");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAnnouncementBannerForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getAnnouncementBannerForOrg("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAnnouncementBannerForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAnnouncementBannersOrganizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAnnouncementBannerForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setAnnouncementBannerForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAnnouncementBannersOrganizationsApi otherFlavor = new GitHubAnnouncementBannersOrganizationsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.setAnnouncementBannerForOrg("org", CommonCatalogFixtures.announcement()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setAnnouncementBannerForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAnnouncementBannersOrganizationsApi otherFlavor = new GitHubAnnouncementBannersOrganizationsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.setAnnouncementBannerForOrg("org", CommonCatalogFixtures.announcement()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setAnnouncementBannerForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubAnnouncementBanner.class, "announcement-banner.json")));

        final GitHubAnnouncementBanner result =
                api().setAnnouncementBannerForOrg("org", CommonCatalogFixtures.announcement());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(AnnouncementBannersCatalogFixtures.announcementBanner());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /orgs/org/announcement");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"announcement\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setAnnouncementBannerForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().setAnnouncementBannerForOrg("org", CommonCatalogFixtures.announcement()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setAnnouncementBannerForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubAnnouncementBannersOrganizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setAnnouncementBannerForOrg("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setAnnouncementBannerForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAnnouncementBannersOrganizationsApi api = api();
        final GitHubAnnouncement payload = CommonCatalogFixtures.announcement();

        final Throwable thrown = catchThrowable(() -> api.setAnnouncementBannerForOrg(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeAnnouncementBannerForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAnnouncementBannersOrganizationsApi otherFlavor = new GitHubAnnouncementBannersOrganizationsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.removeAnnouncementBannerForOrg("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void removeAnnouncementBannerForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAnnouncementBannersOrganizationsApi otherFlavor = new GitHubAnnouncementBannersOrganizationsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.removeAnnouncementBannerForOrg("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void removeAnnouncementBannerForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removeAnnouncementBannerForOrg("org");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /orgs/org/announcement");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeAnnouncementBannerForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().removeAnnouncementBannerForOrg("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeAnnouncementBannerForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAnnouncementBannersOrganizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.removeAnnouncementBannerForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
