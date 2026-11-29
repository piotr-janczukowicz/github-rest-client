package io.github.piotr_janczukowicz.github.api.packages;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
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
class GitHubPackagesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubPackagesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubPackagesApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubPackagesApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubPackagesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listDockerMigrationConflictingPackagesForOrganization_shouldReturnTheItems_whenResponseIsOk()
            throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/docker/conflicts",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubPackage.class, "package.json") + "]"));

        final List<GitHubPackage> result =
                call(api -> api.listDockerMigrationConflictingPackagesForOrganization("org"));

        assertThat(result).containsExactly(PackagesCatalogFixtures.packageValue());
        HTTP.verifyRequested(GET, "/orgs/org/docker/conflicts");
        HTTP.verifyAbsentBody(GET, "/orgs/org/docker/conflicts");
    }

    @Test
    void listPackagesForOrganization_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/packages",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubPackage.class, "package.json") + "]")
                        .header("Link", "<" + base + "/orgs/org/packages?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubPackage.class, "package.json") + "]"));

        final List<GitHubPackage> items =
                call(api -> api.listPackagesForOrganization("org", GitHubListPackagesFilter.of(GitHubPackageType.NPM))
                        .all());

        assertThat(items)
                .containsExactly(PackagesCatalogFixtures.packageValue(), PackagesCatalogFixtures.packageValue());
        HTTP.verifyRequested(GET, "/orgs/org/packages", 2);
    }

    @Test
    void getPackageForOrganization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/packages/npm/package_name",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubPackage.class, "package.json")));

        final Optional<GitHubPackage> result =
                call(api -> api.getPackageForOrganization("org", GitHubPackageType.NPM, "package_name"));

        assertThat(result).contains(PackagesCatalogFixtures.packageValue());
        HTTP.verifyRequested(GET, "/orgs/org/packages/npm/package_name");
        HTTP.verifyAbsentBody(GET, "/orgs/org/packages/npm/package_name");
    }

    @Test
    void getPackageForOrganization_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/packages/npm/package_name", GitHubApiStubSupport.notFound());

        final Optional<GitHubPackage> result =
                call(api -> api.getPackageForOrganization("org", GitHubPackageType.NPM, "package_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/packages/npm/package_name");
    }

    @Test
    void deletePackageForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/packages/npm/package_name", GitHubApiStubSupport.noContent());

        run(api -> api.deletePackageForOrg("org", GitHubPackageType.NPM, "package_name"));

        HTTP.verifyRequested(DELETE, "/orgs/org/packages/npm/package_name");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/packages/npm/package_name");
    }

    @Test
    void deletePackageForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/packages/npm/package_name", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubPackagesApi> request =
                api -> api.deletePackageForOrg("org", GitHubPackageType.NPM, "package_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/packages/npm/package_name");
    }

    @Test
    void restorePackageForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/orgs/org/packages/npm/package_name/restore", GitHubApiStubSupport.noContent());

        run(api -> api.restorePackageForOrg("org", GitHubPackageType.NPM, "package_name"));

        HTTP.verifyRequested(POST, "/orgs/org/packages/npm/package_name/restore");
        HTTP.verifyNoQueryParam(POST, "/orgs/org/packages/npm/package_name/restore", "token");
        HTTP.verifyAbsentBody(POST, "/orgs/org/packages/npm/package_name/restore");
    }

    @Test
    void restorePackageForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/packages/npm/package_name/restore", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubPackagesApi> request =
                api -> api.restorePackageForOrg("org", GitHubPackageType.NPM, "package_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/packages/npm/package_name/restore");
    }

    @Test
    void getAllPackageVersionsForPackageOwnedByOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/packages/npm/package_name/versions",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubPackageVersion.class, "package-version.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/orgs/org/packages/npm/package_name/versions?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubPackageVersion.class, "package-version.json") + "]"));

        final List<GitHubPackageVersion> items =
                call(api -> api.getAllPackageVersionsForPackageOwnedByOrg("org", GitHubPackageType.NPM, "package_name")
                        .all());

        assertThat(items)
                .containsExactly(PackagesCatalogFixtures.packageVersion(), PackagesCatalogFixtures.packageVersion());
        HTTP.verifyRequested(GET, "/orgs/org/packages/npm/package_name/versions", 2);
    }

    @Test
    void getPackageVersionForOrganization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/packages/npm/package_name/versions/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubPackageVersion.class, "package-version.json")));

        final Optional<GitHubPackageVersion> result = call(api ->
                api.getPackageVersionForOrganization("org", GitHubPackageType.NPM, "package_name", 3_000_000_000L));

        assertThat(result).contains(PackagesCatalogFixtures.packageVersion());
        HTTP.verifyRequested(GET, "/orgs/org/packages/npm/package_name/versions/3000000000");
        HTTP.verifyAbsentBody(GET, "/orgs/org/packages/npm/package_name/versions/3000000000");
    }

    @Test
    void getPackageVersionForOrganization_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/packages/npm/package_name/versions/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubPackageVersion> result = call(api ->
                api.getPackageVersionForOrganization("org", GitHubPackageType.NPM, "package_name", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/packages/npm/package_name/versions/3000000000");
    }

    @Test
    void deletePackageVersionForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/packages/npm/package_name/versions/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deletePackageVersionForOrg("org", GitHubPackageType.NPM, "package_name", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/packages/npm/package_name/versions/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/packages/npm/package_name/versions/3000000000");
    }

    @Test
    void deletePackageVersionForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/packages/npm/package_name/versions/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubPackagesApi> request =
                api -> api.deletePackageVersionForOrg("org", GitHubPackageType.NPM, "package_name", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/packages/npm/package_name/versions/3000000000");
    }

    @Test
    void restorePackageVersionForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/packages/npm/package_name/versions/3000000000/restore",
                GitHubApiStubSupport.noContent());

        run(api -> api.restorePackageVersionForOrg("org", GitHubPackageType.NPM, "package_name", 3_000_000_000L));

        HTTP.verifyRequested(POST, "/orgs/org/packages/npm/package_name/versions/3000000000/restore");
        HTTP.verifyAbsentBody(POST, "/orgs/org/packages/npm/package_name/versions/3000000000/restore");
    }

    @Test
    void restorePackageVersionForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/orgs/org/packages/npm/package_name/versions/3000000000/restore",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubPackagesApi> request =
                api -> api.restorePackageVersionForOrg("org", GitHubPackageType.NPM, "package_name", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/packages/npm/package_name/versions/3000000000/restore");
    }

    @Test
    void listDockerMigrationConflictingPackagesForAuthenticatedUser_shouldReturnTheItems_whenResponseIsOk()
            throws Exception {
        HTTP.stub(
                GET,
                "/user/docker/conflicts",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubPackage.class, "package.json") + "]"));

        final List<GitHubPackage> result =
                call(GitHubPackagesApi::listDockerMigrationConflictingPackagesForAuthenticatedUser);

        assertThat(result).containsExactly(PackagesCatalogFixtures.packageValue());
        HTTP.verifyRequested(GET, "/user/docker/conflicts");
        HTTP.verifyAbsentBody(GET, "/user/docker/conflicts");
    }

    @Test
    void listPackagesForAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/user/packages",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubPackage.class, "package.json") + "]")
                        .header("Link", "<" + base + "/user/packages?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubPackage.class, "package.json") + "]"));

        final List<GitHubPackage> items =
                call(api -> api.listPackagesForAuthenticatedUser(GitHubListPackagesFilter.of(GitHubPackageType.NPM))
                        .all());

        assertThat(items)
                .containsExactly(PackagesCatalogFixtures.packageValue(), PackagesCatalogFixtures.packageValue());
        HTTP.verifyRequested(GET, "/user/packages", 2);
    }

    @Test
    void getPackageForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/user/packages/npm/package_name",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubPackage.class, "package.json")));

        final Optional<GitHubPackage> result =
                call(api -> api.getPackageForAuthenticatedUser(GitHubPackageType.NPM, "package_name"));

        assertThat(result).contains(PackagesCatalogFixtures.packageValue());
        HTTP.verifyRequested(GET, "/user/packages/npm/package_name");
        HTTP.verifyAbsentBody(GET, "/user/packages/npm/package_name");
    }

    @Test
    void getPackageForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/user/packages/npm/package_name", GitHubApiStubSupport.notFound());

        final Optional<GitHubPackage> result =
                call(api -> api.getPackageForAuthenticatedUser(GitHubPackageType.NPM, "package_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/user/packages/npm/package_name");
    }

    @Test
    void deletePackageForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/user/packages/npm/package_name", GitHubApiStubSupport.noContent());

        run(api -> api.deletePackageForAuthenticatedUser(GitHubPackageType.NPM, "package_name"));

        HTTP.verifyRequested(DELETE, "/user/packages/npm/package_name");
        HTTP.verifyAbsentBody(DELETE, "/user/packages/npm/package_name");
    }

    @Test
    void deletePackageForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/user/packages/npm/package_name", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubPackagesApi> request =
                api -> api.deletePackageForAuthenticatedUser(GitHubPackageType.NPM, "package_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/user/packages/npm/package_name");
    }

    @Test
    void restorePackageForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/user/packages/npm/package_name/restore", GitHubApiStubSupport.noContent());

        run(api -> api.restorePackageForAuthenticatedUser(GitHubPackageType.NPM, "package_name"));

        HTTP.verifyRequested(POST, "/user/packages/npm/package_name/restore");
        HTTP.verifyNoQueryParam(POST, "/user/packages/npm/package_name/restore", "token");
        HTTP.verifyAbsentBody(POST, "/user/packages/npm/package_name/restore");
    }

    @Test
    void restorePackageForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/user/packages/npm/package_name/restore", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubPackagesApi> request =
                api -> api.restorePackageForAuthenticatedUser(GitHubPackageType.NPM, "package_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/user/packages/npm/package_name/restore");
    }

    @Test
    void getAllPackageVersionsForPackageOwnedByAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt()
            throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/user/packages/npm/package_name/versions",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubPackageVersion.class, "package-version.json") + "]")
                        .header("Link", "<" + base + "/user/packages/npm/package_name/versions?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubPackageVersion.class, "package-version.json") + "]"));

        final List<GitHubPackageVersion> items = call(api ->
                api.getAllPackageVersionsForPackageOwnedByAuthenticatedUser(GitHubPackageType.NPM, "package_name")
                        .all());

        assertThat(items)
                .containsExactly(PackagesCatalogFixtures.packageVersion(), PackagesCatalogFixtures.packageVersion());
        HTTP.verifyRequested(GET, "/user/packages/npm/package_name/versions", 2);
    }

    @Test
    void getPackageVersionForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/user/packages/npm/package_name/versions/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubPackageVersion.class, "package-version.json")));

        final Optional<GitHubPackageVersion> result = call(api ->
                api.getPackageVersionForAuthenticatedUser(GitHubPackageType.NPM, "package_name", 3_000_000_000L));

        assertThat(result).contains(PackagesCatalogFixtures.packageVersion());
        HTTP.verifyRequested(GET, "/user/packages/npm/package_name/versions/3000000000");
        HTTP.verifyAbsentBody(GET, "/user/packages/npm/package_name/versions/3000000000");
    }

    @Test
    void getPackageVersionForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/user/packages/npm/package_name/versions/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubPackageVersion> result = call(api ->
                api.getPackageVersionForAuthenticatedUser(GitHubPackageType.NPM, "package_name", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/user/packages/npm/package_name/versions/3000000000");
    }

    @Test
    void deletePackageVersionForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/user/packages/npm/package_name/versions/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deletePackageVersionForAuthenticatedUser(GitHubPackageType.NPM, "package_name", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/user/packages/npm/package_name/versions/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/user/packages/npm/package_name/versions/3000000000");
    }

    @Test
    void deletePackageVersionForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/user/packages/npm/package_name/versions/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubPackagesApi> request = api ->
                api.deletePackageVersionForAuthenticatedUser(GitHubPackageType.NPM, "package_name", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/user/packages/npm/package_name/versions/3000000000");
    }

    @Test
    void restorePackageVersionForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST, "/user/packages/npm/package_name/versions/3000000000/restore", GitHubApiStubSupport.noContent());

        run(api ->
                api.restorePackageVersionForAuthenticatedUser(GitHubPackageType.NPM, "package_name", 3_000_000_000L));

        HTTP.verifyRequested(POST, "/user/packages/npm/package_name/versions/3000000000/restore");
        HTTP.verifyAbsentBody(POST, "/user/packages/npm/package_name/versions/3000000000/restore");
    }

    @Test
    void restorePackageVersionForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/user/packages/npm/package_name/versions/3000000000/restore", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubPackagesApi> request = api ->
                api.restorePackageVersionForAuthenticatedUser(GitHubPackageType.NPM, "package_name", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/user/packages/npm/package_name/versions/3000000000/restore");
    }

    @Test
    void listDockerMigrationConflictingPackagesForUser_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/users/username/docker/conflicts",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubPackage.class, "package.json") + "]"));

        final List<GitHubPackage> result = call(api -> api.listDockerMigrationConflictingPackagesForUser("username"));

        assertThat(result).containsExactly(PackagesCatalogFixtures.packageValue());
        HTTP.verifyRequested(GET, "/users/username/docker/conflicts");
        HTTP.verifyAbsentBody(GET, "/users/username/docker/conflicts");
    }

    @Test
    void listPackagesForUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/users/username/packages",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubPackage.class, "package.json") + "]")
                        .header("Link", "<" + base + "/users/username/packages?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubPackage.class, "package.json") + "]"));

        final List<GitHubPackage> items =
                call(api -> api.listPackagesForUser("username", GitHubListPackagesFilter.of(GitHubPackageType.NPM))
                        .all());

        assertThat(items)
                .containsExactly(PackagesCatalogFixtures.packageValue(), PackagesCatalogFixtures.packageValue());
        HTTP.verifyRequested(GET, "/users/username/packages", 2);
    }

    @Test
    void getPackageForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/users/username/packages/npm/package_name",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubPackage.class, "package.json")));

        final Optional<GitHubPackage> result =
                call(api -> api.getPackageForUser("username", GitHubPackageType.NPM, "package_name"));

        assertThat(result).contains(PackagesCatalogFixtures.packageValue());
        HTTP.verifyRequested(GET, "/users/username/packages/npm/package_name");
        HTTP.verifyAbsentBody(GET, "/users/username/packages/npm/package_name");
    }

    @Test
    void getPackageForUser_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/users/username/packages/npm/package_name", GitHubApiStubSupport.notFound());

        final Optional<GitHubPackage> result =
                call(api -> api.getPackageForUser("username", GitHubPackageType.NPM, "package_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/users/username/packages/npm/package_name");
    }

    @Test
    void deletePackageForUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/users/username/packages/npm/package_name", GitHubApiStubSupport.noContent());

        run(api -> api.deletePackageForUser("username", GitHubPackageType.NPM, "package_name"));

        HTTP.verifyRequested(DELETE, "/users/username/packages/npm/package_name");
        HTTP.verifyAbsentBody(DELETE, "/users/username/packages/npm/package_name");
    }

    @Test
    void deletePackageForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/users/username/packages/npm/package_name", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubPackagesApi> request =
                api -> api.deletePackageForUser("username", GitHubPackageType.NPM, "package_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/users/username/packages/npm/package_name");
    }

    @Test
    void restorePackageForUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/users/username/packages/npm/package_name/restore", GitHubApiStubSupport.noContent());

        run(api -> api.restorePackageForUser("username", GitHubPackageType.NPM, "package_name"));

        HTTP.verifyRequested(POST, "/users/username/packages/npm/package_name/restore");
        HTTP.verifyNoQueryParam(POST, "/users/username/packages/npm/package_name/restore", "token");
        HTTP.verifyAbsentBody(POST, "/users/username/packages/npm/package_name/restore");
    }

    @Test
    void restorePackageForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/users/username/packages/npm/package_name/restore", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubPackagesApi> request =
                api -> api.restorePackageForUser("username", GitHubPackageType.NPM, "package_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/users/username/packages/npm/package_name/restore");
    }

    @Test
    void getAllPackageVersionsForPackageOwnedByUser_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/users/username/packages/npm/package_name/versions",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubPackageVersion.class, "package-version.json") + "]"));

        final List<GitHubPackageVersion> result = call(api ->
                api.getAllPackageVersionsForPackageOwnedByUser("username", GitHubPackageType.NPM, "package_name"));

        assertThat(result).containsExactly(PackagesCatalogFixtures.packageVersion());
        HTTP.verifyRequested(GET, "/users/username/packages/npm/package_name/versions");
        HTTP.verifyAbsentBody(GET, "/users/username/packages/npm/package_name/versions");
    }

    @Test
    void getPackageVersionForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/users/username/packages/npm/package_name/versions/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubPackageVersion.class, "package-version.json")));

        final Optional<GitHubPackageVersion> result = call(
                api -> api.getPackageVersionForUser("username", GitHubPackageType.NPM, "package_name", 3_000_000_000L));

        assertThat(result).contains(PackagesCatalogFixtures.packageVersion());
        HTTP.verifyRequested(GET, "/users/username/packages/npm/package_name/versions/3000000000");
        HTTP.verifyAbsentBody(GET, "/users/username/packages/npm/package_name/versions/3000000000");
    }

    @Test
    void getPackageVersionForUser_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET, "/users/username/packages/npm/package_name/versions/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubPackageVersion> result = call(
                api -> api.getPackageVersionForUser("username", GitHubPackageType.NPM, "package_name", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/users/username/packages/npm/package_name/versions/3000000000");
    }

    @Test
    void deletePackageVersionForUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/users/username/packages/npm/package_name/versions/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.deletePackageVersionForUser("username", GitHubPackageType.NPM, "package_name", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/users/username/packages/npm/package_name/versions/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/users/username/packages/npm/package_name/versions/3000000000");
    }

    @Test
    void deletePackageVersionForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/users/username/packages/npm/package_name/versions/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubPackagesApi> request = api ->
                api.deletePackageVersionForUser("username", GitHubPackageType.NPM, "package_name", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/users/username/packages/npm/package_name/versions/3000000000");
    }

    @Test
    void restorePackageVersionForUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/users/username/packages/npm/package_name/versions/3000000000/restore",
                GitHubApiStubSupport.noContent());

        run(api -> api.restorePackageVersionForUser("username", GitHubPackageType.NPM, "package_name", 3_000_000_000L));

        HTTP.verifyRequested(POST, "/users/username/packages/npm/package_name/versions/3000000000/restore");
        HTTP.verifyAbsentBody(POST, "/users/username/packages/npm/package_name/versions/3000000000/restore");
    }

    @Test
    void restorePackageVersionForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/users/username/packages/npm/package_name/versions/3000000000/restore",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubPackagesApi> request = api ->
                api.restorePackageVersionForUser("username", GitHubPackageType.NPM, "package_name", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/users/username/packages/npm/package_name/versions/3000000000/restore");
    }
}
