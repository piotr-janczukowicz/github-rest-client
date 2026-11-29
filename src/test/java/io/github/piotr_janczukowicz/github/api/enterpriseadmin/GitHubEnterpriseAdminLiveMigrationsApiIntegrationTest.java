package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubEnterpriseAdminLiveMigrationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminLiveMigrationsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminLiveMigrationsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubEnterpriseAdminLiveMigrationsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubEnterpriseAdminLiveMigrationsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void liveMigrationList_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprise/live-migrations",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubLiveMigrationList.class, "live-migration-list.json")));

        final GitHubLiveMigrationList result = call(GitHubEnterpriseAdminLiveMigrationsApi::liveMigrationList);

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.liveMigrationList());
        HTTP.verifyRequested(GET, "/enterprise/live-migrations");
        HTTP.verifyNoQueryParam(GET, "/enterprise/live-migrations", "page_size");
        HTTP.verifyNoQueryParam(GET, "/enterprise/live-migrations", "after");
        HTTP.verifyNoQueryParam(GET, "/enterprise/live-migrations", "status");
        HTTP.verifyAbsentBody(GET, "/enterprise/live-migrations");
    }

    @Test
    void liveMigrationList_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprise/live-migrations", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminLiveMigrationsApi, Object> request =
                GitHubEnterpriseAdminLiveMigrationsApi::liveMigrationList;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprise/live-migrations");
    }

    @Test
    void liveMigrationCreate_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprise/live-migrations",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubLiveMigrationCreateResponse.class, "live-migration-create-response.json")));

        final GitHubLiveMigrationCreateResponse result =
                call(api -> api.liveMigrationCreate(EnterpriseAdminCatalogFixtures.liveMigrationCreatePayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.liveMigrationCreateResponse());
        HTTP.verifyRequested(POST, "/enterprise/live-migrations");
        HTTP.verifyBody(
                POST,
                "/enterprise/live-migrations",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.liveMigrationCreatePayload()));
        HTTP.verifyHeader(POST, "/enterprise/live-migrations", "Content-Type", "application/json");
    }

    @Test
    void liveMigrationCreate_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprise/live-migrations", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminLiveMigrationsApi, Object> request =
                api -> api.liveMigrationCreate(EnterpriseAdminCatalogFixtures.liveMigrationCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprise/live-migrations");
    }

    @Test
    void liveMigrationGet_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprise/live-migrations/migration_id",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubLiveMigrationDetails.class, "live-migration-details.json")));

        final Optional<GitHubLiveMigrationDetails> result = call(api -> api.liveMigrationGet("migration_id"));

        assertThat(result).contains(EnterpriseAdminCatalogFixtures.liveMigrationDetails());
        HTTP.verifyRequested(GET, "/enterprise/live-migrations/migration_id");
        HTTP.verifyAbsentBody(GET, "/enterprise/live-migrations/migration_id");
    }

    @Test
    void liveMigrationGet_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/enterprise/live-migrations/migration_id", GitHubApiStubSupport.notFound());

        final Optional<GitHubLiveMigrationDetails> result = call(api -> api.liveMigrationGet("migration_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprise/live-migrations/migration_id");
    }

    @Test
    void liveMigrationCancel_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/enterprise/live-migrations/migration_id/cancel", GitHubApiStubSupport.noContent());

        run(api -> api.liveMigrationCancel("migration_id"));

        HTTP.verifyRequested(POST, "/enterprise/live-migrations/migration_id/cancel");
        HTTP.verifyAbsentBody(POST, "/enterprise/live-migrations/migration_id/cancel");
    }

    @Test
    void liveMigrationCancel_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprise/live-migrations/migration_id/cancel", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminLiveMigrationsApi> request =
                api -> api.liveMigrationCancel("migration_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprise/live-migrations/migration_id/cancel");
    }

    @Test
    void liveMigrationCutover_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/enterprise/live-migrations/migration_id/cutover", GitHubApiStubSupport.noContent());

        run(api ->
                api.liveMigrationCutover("migration_id", EnterpriseAdminCatalogFixtures.liveMigrationCutoverPayload()));

        HTTP.verifyRequested(POST, "/enterprise/live-migrations/migration_id/cutover");
        HTTP.verifyBody(
                POST,
                "/enterprise/live-migrations/migration_id/cutover",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.liveMigrationCutoverPayload()));
        HTTP.verifyHeader(POST, "/enterprise/live-migrations/migration_id/cutover", "Content-Type", "application/json");
    }

    @Test
    void liveMigrationCutover_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprise/live-migrations/migration_id/cutover", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminLiveMigrationsApi> request = api ->
                api.liveMigrationCutover("migration_id", EnterpriseAdminCatalogFixtures.liveMigrationCutoverPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprise/live-migrations/migration_id/cutover");
    }

    @Test
    void liveMigrationCutoverWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/enterprise/live-migrations/migration_id/cutover", GitHubApiStubSupport.noContent());

        run(api -> api.liveMigrationCutover("migration_id"));

        HTTP.verifyRequested(POST, "/enterprise/live-migrations/migration_id/cutover");
        HTTP.verifyAbsentBody(POST, "/enterprise/live-migrations/migration_id/cutover");
    }

    @Test
    void liveMigrationCutoverWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprise/live-migrations/migration_id/cutover", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminLiveMigrationsApi> request =
                api -> api.liveMigrationCutover("migration_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprise/live-migrations/migration_id/cutover");
    }

    @Test
    void liveMigrationPause_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/enterprise/live-migrations/migration_id/pause", GitHubApiStubSupport.noContent());

        run(api -> api.liveMigrationPause("migration_id"));

        HTTP.verifyRequested(POST, "/enterprise/live-migrations/migration_id/pause");
        HTTP.verifyAbsentBody(POST, "/enterprise/live-migrations/migration_id/pause");
    }

    @Test
    void liveMigrationPause_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprise/live-migrations/migration_id/pause", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminLiveMigrationsApi> request =
                api -> api.liveMigrationPause("migration_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprise/live-migrations/migration_id/pause");
    }

    @Test
    void liveMigrationResume_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/enterprise/live-migrations/migration_id/resume", GitHubApiStubSupport.noContent());

        run(api -> api.liveMigrationResume("migration_id"));

        HTTP.verifyRequested(POST, "/enterprise/live-migrations/migration_id/resume");
        HTTP.verifyAbsentBody(POST, "/enterprise/live-migrations/migration_id/resume");
    }

    @Test
    void liveMigrationResume_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprise/live-migrations/migration_id/resume", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminLiveMigrationsApi> request =
                api -> api.liveMigrationResume("migration_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprise/live-migrations/migration_id/resume");
    }

    @Test
    void liveMigrationRevertCutover_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprise/live-migrations/migration_id/revert-cutover",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubLiveMigrationRevertCutoverResult.class, "live-migration-revert-cutover-result.json")));

        final GitHubLiveMigrationRevertCutoverResult result =
                call(api -> api.liveMigrationRevertCutover("migration_id"));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.liveMigrationRevertCutoverResult());
        HTTP.verifyRequested(POST, "/enterprise/live-migrations/migration_id/revert-cutover");
        HTTP.verifyAbsentBody(POST, "/enterprise/live-migrations/migration_id/revert-cutover");
    }

    @Test
    void liveMigrationRevertCutover_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprise/live-migrations/migration_id/revert-cutover", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminLiveMigrationsApi, Object> request =
                api -> api.liveMigrationRevertCutover("migration_id");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprise/live-migrations/migration_id/revert-cutover");
    }

    @Test
    void liveMigrationStart_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/enterprise/live-migrations/migration_id/start", GitHubApiStubSupport.noContent());

        run(api -> api.liveMigrationStart("migration_id"));

        HTTP.verifyRequested(POST, "/enterprise/live-migrations/migration_id/start");
        HTTP.verifyAbsentBody(POST, "/enterprise/live-migrations/migration_id/start");
    }

    @Test
    void liveMigrationStart_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprise/live-migrations/migration_id/start", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminLiveMigrationsApi> request =
                api -> api.liveMigrationStart("migration_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprise/live-migrations/migration_id/start");
    }
}
