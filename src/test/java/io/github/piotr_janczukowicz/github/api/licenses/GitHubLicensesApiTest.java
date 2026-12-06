package io.github.piotr_janczukowicz.github.api.licenses;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubLicenseSimple;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubLicensesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubLicensesApi api() {
        return new GitHubLicensesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubLicensesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getAllCommonlyUsed_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubLicenseSimple.class, "license-simple.json") + "]"));

        final GitHubPage<GitHubLicenseSimple> page = api().getAllCommonlyUsed();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.licenseSimple());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /licenses");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void getAllCommonlyUsed_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubLicenseSimple.class, "license-simple.json") + "]"));

        final GitHubPage<GitHubLicenseSimple> page =
                api().getAllCommonlyUsed(LicensesCatalogFixtures.getAllCommonlyUsedFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.licenseSimple());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /licenses");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("featured", "true");
        });
    }

    @Test
    void getAllCommonlyUsed_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubLicenseSimple.class, "license-simple.json") + "]"));

        final GitHubPage<GitHubLicenseSimple> page = api().getAllCommonlyUsed(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.licenseSimple());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /licenses");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void getAllCommonlyUsed_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubLicenseSimple.class, "license-simple.json") + "]"));

        final GitHubPage<GitHubLicenseSimple> page = api().getAllCommonlyUsed(
                        LicensesCatalogFixtures.getAllCommonlyUsedFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.licenseSimple());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /licenses");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("featured", "true");
        });
    }

    @Test
    void getAllCommonlyUsed_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubLicensesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAllCommonlyUsed((GitHubGetAllCommonlyUsedFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAllCommonlyUsed_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubLicensesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAllCommonlyUsed((GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAllCommonlyUsed_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubLicensesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.getAllCommonlyUsed(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubLicense.class, "license.json")));

        final Optional<GitHubLicense> result = api().get("license");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(LicensesCatalogFixtures.license());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /licenses/license");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void get_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubLicense> result = api().get("license");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void get_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubLicensesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.get(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("license");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubLicenseContent.class, "license-content.json")));

        final Optional<GitHubLicenseContent> result = api().getForRepo("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(LicensesCatalogFixtures.licenseContent());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/license");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getForRepo_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubLicenseContent> result = api().getForRepo("owner", "repo");

        assertThat(result).isEmpty();
    }

    @Test
    void getForRepo_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubLicenseContent.class, "license-content.json")));

        api().getForRepo("owner", "repo", LicensesCatalogFixtures.getLicenseForRepoFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("ref", "ref");
    }

    @Test
    void getForRepo_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubLicensesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getForRepo("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubLicensesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getForRepo(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
