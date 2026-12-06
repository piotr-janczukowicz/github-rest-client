package io.github.piotr_janczukowicz.github.api.packages;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubPackagesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubPackagesApi api() {
        return new GitHubPackagesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubPackagesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listDockerMigrationConflictingPackagesForOrganization_shouldReturnTheItems_whenResponseIsOk()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubPackage.class, "package.json") + "]"));

        final List<GitHubPackage> result = api().listDockerMigrationConflictingPackagesForOrganization("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(PackagesCatalogFixtures.packageValue());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/docker/conflicts");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listDockerMigrationConflictingPackagesForOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listDockerMigrationConflictingPackagesForOrganization(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPackagesForOrganization_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubPackage.class, "package.json") + "]"));

        final GitHubPage<GitHubPackage> page =
                api().listPackagesForOrganization("org", GitHubListPackagesFilter.of(GitHubPackageType.NPM));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(PackagesCatalogFixtures.packageValue());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/packages");
            softly.assertThat(request.uri()).hasParameter("package_type", "npm");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listPackagesForOrganization_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubPackage.class, "package.json") + "]"));

        final GitHubPage<GitHubPackage> page =
                api().listPackagesForOrganization("org", PackagesCatalogFixtures.listPackagesFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(PackagesCatalogFixtures.packageValue());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/packages");
            softly.assertThat(request.uri()).hasParameter("package_type", "npm");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("visibility", "public");
        });
    }

    @Test
    void listPackagesForOrganization_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubPackage.class, "package.json") + "]"));

        final GitHubPage<GitHubPackage> page = api().listPackagesForOrganization(
                        "org", GitHubListPackagesFilter.of(GitHubPackageType.NPM), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(PackagesCatalogFixtures.packageValue());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/packages");
            softly.assertThat(request.uri()).hasParameter("package_type", "npm");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listPackagesForOrganization_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubPackage.class, "package.json") + "]"));

        final GitHubPage<GitHubPackage> page = api().listPackagesForOrganization(
                        "org", PackagesCatalogFixtures.listPackagesFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(PackagesCatalogFixtures.packageValue());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/packages");
            softly.assertThat(request.uri()).hasParameter("package_type", "npm");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("visibility", "public");
        });
    }

    @Test
    void listPackagesForOrganization_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPackagesForOrganization("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPackagesForOrganization_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubPackagesApi api = api();
        final GitHubListPackagesFilter filter = GitHubListPackagesFilter.of(GitHubPackageType.NPM);

        final Throwable thrown = catchThrowable(() -> api.listPackagesForOrganization("org", filter, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPackagesForOrganization_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubPackagesApi api = api();
        final GitHubListPackagesFilter filter = GitHubListPackagesFilter.of(GitHubPackageType.NPM);
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listPackagesForOrganization("org", filter, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listPackagesForOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPackagesApi api = api();
        final GitHubListPackagesFilter filter = GitHubListPackagesFilter.of(GitHubPackageType.NPM);

        final Throwable thrown = catchThrowable(() -> api.listPackagesForOrganization(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPackageForOrganization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubPackage.class, "package.json")));

        final Optional<GitHubPackage> result =
                api().getPackageForOrganization("org", GitHubPackageType.NPM, "package_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PackagesCatalogFixtures.packageValue());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/packages/npm/package_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPackageForOrganization_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubPackage> result =
                api().getPackageForOrganization("org", GitHubPackageType.NPM, "package_name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPackageForOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getPackageForOrganization(value, GitHubPackageType.NPM, "package_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deletePackageForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deletePackageForOrg("org", GitHubPackageType.NPM, "package_name");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/packages/npm/package_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deletePackageForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deletePackageForOrg("org", GitHubPackageType.NPM, "package_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deletePackageForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deletePackageForOrg(value, GitHubPackageType.NPM, "package_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void restorePackageForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().restorePackageForOrg("org", GitHubPackageType.NPM, "package_name");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/packages/npm/package_name/restore");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void restorePackageForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().restorePackageForOrg("org", GitHubPackageType.NPM, "package_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void restorePackageForOrg_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().restorePackageForOrg(
                        "org", GitHubPackageType.NPM, "package_name", PackagesCatalogFixtures.restorePackageFilter());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertThat(request.uri()).hasParameter("token", "token");
    }

    @Test
    void restorePackageForOrg_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.restorePackageForOrg("org", GitHubPackageType.NPM, "package_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void restorePackageForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.restorePackageForOrg(value, GitHubPackageType.NPM, "package_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAllPackageVersionsForPackageOwnedByOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubPackageVersion.class, "package-version.json") + "]"));

        final GitHubPage<GitHubPackageVersion> page =
                api().getAllPackageVersionsForPackageOwnedByOrg("org", GitHubPackageType.NPM, "package_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(PackagesCatalogFixtures.packageVersion());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/packages/npm/package_name/versions");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void getAllPackageVersionsForPackageOwnedByOrg_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubPackageVersion.class, "package-version.json") + "]"));

        final GitHubPage<GitHubPackageVersion> page = api().getAllPackageVersionsForPackageOwnedByOrg(
                        "org",
                        GitHubPackageType.NPM,
                        "package_name",
                        PackagesCatalogFixtures.listPackageVersionsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(PackagesCatalogFixtures.packageVersion());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/packages/npm/package_name/versions");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("state", "active");
        });
    }

    @Test
    void getAllPackageVersionsForPackageOwnedByOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubPackageVersion.class, "package-version.json") + "]"));

        final GitHubPage<GitHubPackageVersion> page = api().getAllPackageVersionsForPackageOwnedByOrg(
                        "org", GitHubPackageType.NPM, "package_name", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(PackagesCatalogFixtures.packageVersion());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/packages/npm/package_name/versions");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void getAllPackageVersionsForPackageOwnedByOrg_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubPackageVersion.class, "package-version.json") + "]"));

        final GitHubPage<GitHubPackageVersion> page = api().getAllPackageVersionsForPackageOwnedByOrg(
                        "org",
                        GitHubPackageType.NPM,
                        "package_name",
                        PackagesCatalogFixtures.listPackageVersionsFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(PackagesCatalogFixtures.packageVersion());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/packages/npm/package_name/versions");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("state", "active");
        });
    }

    @Test
    void getAllPackageVersionsForPackageOwnedByOrg_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAllPackageVersionsForPackageOwnedByOrg(
                "org", GitHubPackageType.NPM, "package_name", (GitHubListPackageVersionsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAllPackageVersionsForPackageOwnedByOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAllPackageVersionsForPackageOwnedByOrg(
                "org", GitHubPackageType.NPM, "package_name", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAllPackageVersionsForPackageOwnedByOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubPackagesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() ->
                api.getAllPackageVersionsForPackageOwnedByOrg("org", GitHubPackageType.NPM, "package_name", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAllPackageVersionsForPackageOwnedByOrg_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getAllPackageVersionsForPackageOwnedByOrg(value, GitHubPackageType.NPM, "package_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPackageVersionForOrganization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubPackageVersion.class, "package-version.json")));

        final Optional<GitHubPackageVersion> result =
                api().getPackageVersionForOrganization("org", GitHubPackageType.NPM, "package_name", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PackagesCatalogFixtures.packageVersion());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/packages/npm/package_name/versions/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPackageVersionForOrganization_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubPackageVersion> result =
                api().getPackageVersionForOrganization("org", GitHubPackageType.NPM, "package_name", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPackageVersionForOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.getPackageVersionForOrganization(value, GitHubPackageType.NPM, "package_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deletePackageVersionForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deletePackageVersionForOrg("org", GitHubPackageType.NPM, "package_name", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/packages/npm/package_name/versions/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deletePackageVersionForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deletePackageVersionForOrg("org", GitHubPackageType.NPM, "package_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deletePackageVersionForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.deletePackageVersionForOrg(value, GitHubPackageType.NPM, "package_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void restorePackageVersionForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().restorePackageVersionForOrg("org", GitHubPackageType.NPM, "package_name", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/packages/npm/package_name/versions/3000000000/restore");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void restorePackageVersionForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().restorePackageVersionForOrg("org", GitHubPackageType.NPM, "package_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void restorePackageVersionForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.restorePackageVersionForOrg(value, GitHubPackageType.NPM, "package_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDockerMigrationConflictingPackagesForAuthenticatedUser_shouldReturnTheItems_whenResponseIsOk()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubPackage.class, "package.json") + "]"));

        final List<GitHubPackage> result = api().listDockerMigrationConflictingPackagesForAuthenticatedUser();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(PackagesCatalogFixtures.packageValue());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/docker/conflicts");
        });
    }

    @Test
    void listPackagesForAuthenticatedUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubPackage.class, "package.json") + "]"));

        final GitHubPage<GitHubPackage> page =
                api().listPackagesForAuthenticatedUser(GitHubListPackagesFilter.of(GitHubPackageType.NPM));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(PackagesCatalogFixtures.packageValue());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/packages");
            softly.assertThat(request.uri()).hasParameter("package_type", "npm");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listPackagesForAuthenticatedUser_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubPackage.class, "package.json") + "]"));

        final GitHubPage<GitHubPackage> page =
                api().listPackagesForAuthenticatedUser(PackagesCatalogFixtures.listPackagesFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(PackagesCatalogFixtures.packageValue());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/packages");
            softly.assertThat(request.uri()).hasParameter("package_type", "npm");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("visibility", "public");
        });
    }

    @Test
    void listPackagesForAuthenticatedUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubPackage.class, "package.json") + "]"));

        final GitHubPage<GitHubPackage> page = api().listPackagesForAuthenticatedUser(
                        GitHubListPackagesFilter.of(GitHubPackageType.NPM), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(PackagesCatalogFixtures.packageValue());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/packages");
            softly.assertThat(request.uri()).hasParameter("package_type", "npm");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listPackagesForAuthenticatedUser_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubPackage.class, "package.json") + "]"));

        final GitHubPage<GitHubPackage> page = api().listPackagesForAuthenticatedUser(
                        PackagesCatalogFixtures.listPackagesFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(PackagesCatalogFixtures.packageValue());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/packages");
            softly.assertThat(request.uri()).hasParameter("package_type", "npm");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("visibility", "public");
        });
    }

    @Test
    void listPackagesForAuthenticatedUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPackagesForAuthenticatedUser(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPackagesForAuthenticatedUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubPackagesApi api = api();
        final GitHubListPackagesFilter filter = GitHubListPackagesFilter.of(GitHubPackageType.NPM);

        final Throwable thrown = catchThrowable(() -> api.listPackagesForAuthenticatedUser(filter, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPackagesForAuthenticatedUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubPackagesApi api = api();
        final GitHubListPackagesFilter filter = GitHubListPackagesFilter.of(GitHubPackageType.NPM);
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listPackagesForAuthenticatedUser(filter, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPackageForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubPackage.class, "package.json")));

        final Optional<GitHubPackage> result =
                api().getPackageForAuthenticatedUser(GitHubPackageType.NPM, "package_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PackagesCatalogFixtures.packageValue());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/packages/npm/package_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPackageForAuthenticatedUser_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubPackage> result =
                api().getPackageForAuthenticatedUser(GitHubPackageType.NPM, "package_name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPackageForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPackageForAuthenticatedUser(GitHubPackageType.NPM, value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("packageName");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deletePackageForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deletePackageForAuthenticatedUser(GitHubPackageType.NPM, "package_name");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /user/packages/npm/package_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deletePackageForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deletePackageForAuthenticatedUser(GitHubPackageType.NPM, "package_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deletePackageForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deletePackageForAuthenticatedUser(GitHubPackageType.NPM, value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("packageName");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void restorePackageForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().restorePackageForAuthenticatedUser(GitHubPackageType.NPM, "package_name");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /user/packages/npm/package_name/restore");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void restorePackageForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().restorePackageForAuthenticatedUser(GitHubPackageType.NPM, "package_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void restorePackageForAuthenticatedUser_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().restorePackageForAuthenticatedUser(
                        GitHubPackageType.NPM, "package_name", PackagesCatalogFixtures.restorePackageFilter());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertThat(request.uri()).hasParameter("token", "token");
    }

    @Test
    void restorePackageForAuthenticatedUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.restorePackageForAuthenticatedUser(GitHubPackageType.NPM, "package_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void restorePackageForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.restorePackageForAuthenticatedUser(GitHubPackageType.NPM, value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("packageName");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAllPackageVersionsForPackageOwnedByAuthenticatedUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubPackageVersion.class, "package-version.json") + "]"));

        final GitHubPage<GitHubPackageVersion> page =
                api().getAllPackageVersionsForPackageOwnedByAuthenticatedUser(GitHubPackageType.NPM, "package_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(PackagesCatalogFixtures.packageVersion());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /user/packages/npm/package_name/versions");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void getAllPackageVersionsForPackageOwnedByAuthenticatedUser_shouldReturnTheFirstPage_whenAFilterIsGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubPackageVersion.class, "package-version.json") + "]"));

        final GitHubPage<GitHubPackageVersion> page = api().getAllPackageVersionsForPackageOwnedByAuthenticatedUser(
                        GitHubPackageType.NPM, "package_name", PackagesCatalogFixtures.listPackageVersionsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(PackagesCatalogFixtures.packageVersion());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /user/packages/npm/package_name/versions");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("state", "active");
        });
    }

    @Test
    void getAllPackageVersionsForPackageOwnedByAuthenticatedUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubPackageVersion.class, "package-version.json") + "]"));

        final GitHubPage<GitHubPackageVersion> page = api().getAllPackageVersionsForPackageOwnedByAuthenticatedUser(
                        GitHubPackageType.NPM, "package_name", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(PackagesCatalogFixtures.packageVersion());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /user/packages/npm/package_name/versions");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void
            getAllPackageVersionsForPackageOwnedByAuthenticatedUser_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
                    throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubPackageVersion.class, "package-version.json") + "]"));

        final GitHubPage<GitHubPackageVersion> page = api().getAllPackageVersionsForPackageOwnedByAuthenticatedUser(
                        GitHubPackageType.NPM,
                        "package_name",
                        PackagesCatalogFixtures.listPackageVersionsFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(PackagesCatalogFixtures.packageVersion());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /user/packages/npm/package_name/versions");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("state", "active");
        });
    }

    @Test
    void getAllPackageVersionsForPackageOwnedByAuthenticatedUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAllPackageVersionsForPackageOwnedByAuthenticatedUser(
                GitHubPackageType.NPM, "package_name", (GitHubListPackageVersionsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAllPackageVersionsForPackageOwnedByAuthenticatedUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAllPackageVersionsForPackageOwnedByAuthenticatedUser(
                GitHubPackageType.NPM, "package_name", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAllPackageVersionsForPackageOwnedByAuthenticatedUser_shouldRefuse_whenThePageRequestKindIsUnsupported()
            throws Exception {
        final GitHubPackagesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.getAllPackageVersionsForPackageOwnedByAuthenticatedUser(
                GitHubPackageType.NPM, "package_name", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAllPackageVersionsForPackageOwnedByAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getAllPackageVersionsForPackageOwnedByAuthenticatedUser(GitHubPackageType.NPM, value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("packageName");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPackageVersionForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubPackageVersion.class, "package-version.json")));

        final Optional<GitHubPackageVersion> result =
                api().getPackageVersionForAuthenticatedUser(GitHubPackageType.NPM, "package_name", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PackagesCatalogFixtures.packageVersion());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /user/packages/npm/package_name/versions/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPackageVersionForAuthenticatedUser_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubPackageVersion> result =
                api().getPackageVersionForAuthenticatedUser(GitHubPackageType.NPM, "package_name", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPackageVersionForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getPackageVersionForAuthenticatedUser(GitHubPackageType.NPM, value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("packageName");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deletePackageVersionForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deletePackageVersionForAuthenticatedUser(GitHubPackageType.NPM, "package_name", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /user/packages/npm/package_name/versions/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deletePackageVersionForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().deletePackageVersionForAuthenticatedUser(GitHubPackageType.NPM, "package_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deletePackageVersionForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.deletePackageVersionForAuthenticatedUser(GitHubPackageType.NPM, value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("packageName");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void restorePackageVersionForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().restorePackageVersionForAuthenticatedUser(GitHubPackageType.NPM, "package_name", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /user/packages/npm/package_name/versions/3000000000/restore");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void restorePackageVersionForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().restorePackageVersionForAuthenticatedUser(GitHubPackageType.NPM, "package_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void restorePackageVersionForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.restorePackageVersionForAuthenticatedUser(GitHubPackageType.NPM, value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("packageName");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDockerMigrationConflictingPackagesForUser_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubPackage.class, "package.json") + "]"));

        final List<GitHubPackage> result = api().listDockerMigrationConflictingPackagesForUser("username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(PackagesCatalogFixtures.packageValue());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/docker/conflicts");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listDockerMigrationConflictingPackagesForUser_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listDockerMigrationConflictingPackagesForUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPackagesForUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubPackage.class, "package.json") + "]"));

        final GitHubPage<GitHubPackage> page =
                api().listPackagesForUser("username", GitHubListPackagesFilter.of(GitHubPackageType.NPM));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(PackagesCatalogFixtures.packageValue());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/packages");
            softly.assertThat(request.uri()).hasParameter("package_type", "npm");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listPackagesForUser_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubPackage.class, "package.json") + "]"));

        final GitHubPage<GitHubPackage> page =
                api().listPackagesForUser("username", PackagesCatalogFixtures.listPackagesFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(PackagesCatalogFixtures.packageValue());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/packages");
            softly.assertThat(request.uri()).hasParameter("package_type", "npm");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("visibility", "public");
        });
    }

    @Test
    void listPackagesForUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubPackage.class, "package.json") + "]"));

        final GitHubPage<GitHubPackage> page = api().listPackagesForUser(
                        "username", GitHubListPackagesFilter.of(GitHubPackageType.NPM), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(PackagesCatalogFixtures.packageValue());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/packages");
            softly.assertThat(request.uri()).hasParameter("package_type", "npm");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listPackagesForUser_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubPackage.class, "package.json") + "]"));

        final GitHubPage<GitHubPackage> page = api().listPackagesForUser(
                        "username", PackagesCatalogFixtures.listPackagesFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(PackagesCatalogFixtures.packageValue());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/packages");
            softly.assertThat(request.uri()).hasParameter("package_type", "npm");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("visibility", "public");
        });
    }

    @Test
    void listPackagesForUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPackagesForUser("username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPackagesForUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubPackagesApi api = api();
        final GitHubListPackagesFilter filter = GitHubListPackagesFilter.of(GitHubPackageType.NPM);

        final Throwable thrown = catchThrowable(() -> api.listPackagesForUser("username", filter, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPackagesForUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubPackagesApi api = api();
        final GitHubListPackagesFilter filter = GitHubListPackagesFilter.of(GitHubPackageType.NPM);
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listPackagesForUser("username", filter, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listPackagesForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPackagesApi api = api();
        final GitHubListPackagesFilter filter = GitHubListPackagesFilter.of(GitHubPackageType.NPM);

        final Throwable thrown = catchThrowable(() -> api.listPackagesForUser(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPackageForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubPackage.class, "package.json")));

        final Optional<GitHubPackage> result =
                api().getPackageForUser("username", GitHubPackageType.NPM, "package_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PackagesCatalogFixtures.packageValue());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/packages/npm/package_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPackageForUser_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubPackage> result =
                api().getPackageForUser("username", GitHubPackageType.NPM, "package_name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPackageForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getPackageForUser(value, GitHubPackageType.NPM, "package_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deletePackageForUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deletePackageForUser("username", GitHubPackageType.NPM, "package_name");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /users/username/packages/npm/package_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deletePackageForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deletePackageForUser("username", GitHubPackageType.NPM, "package_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deletePackageForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deletePackageForUser(value, GitHubPackageType.NPM, "package_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void restorePackageForUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().restorePackageForUser("username", GitHubPackageType.NPM, "package_name");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /users/username/packages/npm/package_name/restore");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void restorePackageForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().restorePackageForUser("username", GitHubPackageType.NPM, "package_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void restorePackageForUser_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().restorePackageForUser(
                        "username",
                        GitHubPackageType.NPM,
                        "package_name",
                        PackagesCatalogFixtures.restorePackageFilter());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertThat(request.uri()).hasParameter("token", "token");
    }

    @Test
    void restorePackageForUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.restorePackageForUser("username", GitHubPackageType.NPM, "package_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void restorePackageForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.restorePackageForUser(value, GitHubPackageType.NPM, "package_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAllPackageVersionsForPackageOwnedByUser_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubPackageVersion.class, "package-version.json") + "]"));

        final List<GitHubPackageVersion> result =
                api().getAllPackageVersionsForPackageOwnedByUser("username", GitHubPackageType.NPM, "package_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(PackagesCatalogFixtures.packageVersion());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/packages/npm/package_name/versions");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAllPackageVersionsForPackageOwnedByUser_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getAllPackageVersionsForPackageOwnedByUser(value, GitHubPackageType.NPM, "package_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPackageVersionForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubPackageVersion.class, "package-version.json")));

        final Optional<GitHubPackageVersion> result =
                api().getPackageVersionForUser("username", GitHubPackageType.NPM, "package_name", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PackagesCatalogFixtures.packageVersion());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/packages/npm/package_name/versions/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPackageVersionForUser_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubPackageVersion> result =
                api().getPackageVersionForUser("username", GitHubPackageType.NPM, "package_name", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPackageVersionForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getPackageVersionForUser(value, GitHubPackageType.NPM, "package_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deletePackageVersionForUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deletePackageVersionForUser("username", GitHubPackageType.NPM, "package_name", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /users/username/packages/npm/package_name/versions/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deletePackageVersionForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().deletePackageVersionForUser("username", GitHubPackageType.NPM, "package_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deletePackageVersionForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.deletePackageVersionForUser(value, GitHubPackageType.NPM, "package_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void restorePackageVersionForUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().restorePackageVersionForUser("username", GitHubPackageType.NPM, "package_name", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /users/username/packages/npm/package_name/versions/3000000000/restore");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void restorePackageVersionForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().restorePackageVersionForUser("username", GitHubPackageType.NPM, "package_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void restorePackageVersionForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPackagesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.restorePackageVersionForUser(value, GitHubPackageType.NPM, "package_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
