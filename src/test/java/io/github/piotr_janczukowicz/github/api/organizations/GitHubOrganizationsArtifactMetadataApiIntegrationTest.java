package io.github.piotr_janczukowicz.github.api.organizations;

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
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubOrganizationsArtifactMetadataApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubOrganizationsArtifactMetadataApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubOrganizationsArtifactMetadataApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void createArtifactDeploymentRecord_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/artifacts/metadata/deployment-record",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubArtifactCreatedDeploymentRecords.class, "artifact-created-deployment-records.json")));

        final GitHubArtifactCreatedDeploymentRecords result = call(api -> api.createArtifactDeploymentRecord(
                "org", OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload()));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.artifactCreatedDeploymentRecords());
        HTTP.verifyRequested(POST, "/orgs/org/artifacts/metadata/deployment-record");
        HTTP.verifyBody(
                POST,
                "/orgs/org/artifacts/metadata/deployment-record",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/artifacts/metadata/deployment-record", "Content-Type", "application/json");
    }

    @Test
    void createArtifactDeploymentRecord_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/artifacts/metadata/deployment-record", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsArtifactMetadataApi, Object> request =
                api -> api.createArtifactDeploymentRecord(
                        "org", OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/artifacts/metadata/deployment-record");
    }

    @Test
    void setClusterDeploymentRecords_shouldReturnOk_whenTheStatusIs200() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/artifacts/metadata/deployment-record/cluster/cluster",
                StubHttpServer.status(200)
                        .header("Content-Type", "application/json")
                        .body((FileUtils.readString(
                                        GitHubArtifactCreatedDeploymentRecords.class,
                                        "artifact-created-deployment-records.json"))
                                .getBytes(StandardCharsets.UTF_8)));

        final GitHubSetClusterDeploymentRecordsResult result = call(api -> api.setClusterDeploymentRecords(
                "org", "cluster", OrganizationsCatalogFixtures.setClusterDeploymentRecordsPayload()));

        assertThat(result)
                .isEqualTo(new GitHubSetClusterDeploymentRecordsResult.Ok(
                        OrganizationsCatalogFixtures.artifactCreatedDeploymentRecords()));
        HTTP.verifyRequested(POST, "/orgs/org/artifacts/metadata/deployment-record/cluster/cluster");
        HTTP.verifyBody(
                POST,
                "/orgs/org/artifacts/metadata/deployment-record/cluster/cluster",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.setClusterDeploymentRecordsPayload()));
        HTTP.verifyHeader(
                POST,
                "/orgs/org/artifacts/metadata/deployment-record/cluster/cluster",
                "Content-Type",
                "application/json");
    }

    @Test
    void setClusterDeploymentRecords_shouldReturnMultiStatus_whenTheStatusIs207() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/artifacts/metadata/deployment-record/cluster/cluster",
                StubHttpServer.status(207)
                        .header("Content-Type", "application/json")
                        .body((FileUtils.readString(
                                        GitHubArtifactDeploymentRecordsPage.class,
                                        "artifact-deployment-records-page.json"))
                                .getBytes(StandardCharsets.UTF_8)));

        final GitHubSetClusterDeploymentRecordsResult result = call(api -> api.setClusterDeploymentRecords(
                "org", "cluster", OrganizationsCatalogFixtures.setClusterDeploymentRecordsPayload()));

        assertThat(result)
                .isEqualTo(new GitHubSetClusterDeploymentRecordsResult.MultiStatus(
                        OrganizationsCatalogFixtures.artifactDeploymentRecordsPage()));
        HTTP.verifyRequested(POST, "/orgs/org/artifacts/metadata/deployment-record/cluster/cluster");
        HTTP.verifyBody(
                POST,
                "/orgs/org/artifacts/metadata/deployment-record/cluster/cluster",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.setClusterDeploymentRecordsPayload()));
        HTTP.verifyHeader(
                POST,
                "/orgs/org/artifacts/metadata/deployment-record/cluster/cluster",
                "Content-Type",
                "application/json");
    }

    @Test
    void setClusterDeploymentRecords_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/orgs/org/artifacts/metadata/deployment-record/cluster/cluster",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsArtifactMetadataApi, Object> request =
                api -> api.setClusterDeploymentRecords(
                        "org", "cluster", OrganizationsCatalogFixtures.setClusterDeploymentRecordsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/artifacts/metadata/deployment-record/cluster/cluster");
    }

    @Test
    void createClusterDeploymentRecordsJob_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/artifacts/metadata/deployment-record/cluster/cluster/jobs",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubArtifactClusterDeploymentRecordsJob.class,
                        "artifact-cluster-deployment-records-job.json")));

        final GitHubArtifactClusterDeploymentRecordsJob result = call(api -> api.createClusterDeploymentRecordsJob(
                "org", "cluster", OrganizationsCatalogFixtures.createClusterDeploymentRecordsJobPayload()));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.artifactClusterDeploymentRecordsJob());
        HTTP.verifyRequested(POST, "/orgs/org/artifacts/metadata/deployment-record/cluster/cluster/jobs");
        HTTP.verifyBody(
                POST,
                "/orgs/org/artifacts/metadata/deployment-record/cluster/cluster/jobs",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.createClusterDeploymentRecordsJobPayload()));
        HTTP.verifyHeader(
                POST,
                "/orgs/org/artifacts/metadata/deployment-record/cluster/cluster/jobs",
                "Content-Type",
                "application/json");
    }

    @Test
    void createClusterDeploymentRecordsJob_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/orgs/org/artifacts/metadata/deployment-record/cluster/cluster/jobs",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsArtifactMetadataApi, Object> request =
                api -> api.createClusterDeploymentRecordsJob(
                        "org", "cluster", OrganizationsCatalogFixtures.createClusterDeploymentRecordsJobPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/artifacts/metadata/deployment-record/cluster/cluster/jobs");
    }

    @Test
    void getClusterDeploymentRecordsJob_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/artifacts/metadata/deployment-record/cluster/cluster/jobs/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubArtifactClusterDeploymentRecordsJobStatus.class,
                        "artifact-cluster-deployment-records-job-status.json")));

        final Optional<GitHubArtifactClusterDeploymentRecordsJobStatus> result =
                call(api -> api.getClusterDeploymentRecordsJob("org", "cluster", 3_000_000_000L));

        assertThat(result).contains(OrganizationsCatalogFixtures.artifactClusterDeploymentRecordsJobStatus());
        HTTP.verifyRequested(GET, "/orgs/org/artifacts/metadata/deployment-record/cluster/cluster/jobs/3000000000");
        HTTP.verifyAbsentBody(GET, "/orgs/org/artifacts/metadata/deployment-record/cluster/cluster/jobs/3000000000");
    }

    @Test
    void getClusterDeploymentRecordsJob_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/artifacts/metadata/deployment-record/cluster/cluster/jobs/3000000000",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubArtifactClusterDeploymentRecordsJobStatus> result =
                call(api -> api.getClusterDeploymentRecordsJob("org", "cluster", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/artifacts/metadata/deployment-record/cluster/cluster/jobs/3000000000");
    }

    @Test
    void createArtifactStorageRecord_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/artifacts/metadata/storage-record",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubArtifactStorageRecordsPage.class, "artifact-storage-records-page.json")));

        final GitHubArtifactStorageRecordsPage result = call(api -> api.createArtifactStorageRecord(
                "org", OrganizationsCatalogFixtures.createArtifactStorageRecordPayload()));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.artifactStorageRecordsPage());
        HTTP.verifyRequested(POST, "/orgs/org/artifacts/metadata/storage-record");
        HTTP.verifyBody(
                POST,
                "/orgs/org/artifacts/metadata/storage-record",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.createArtifactStorageRecordPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/artifacts/metadata/storage-record", "Content-Type", "application/json");
    }

    @Test
    void createArtifactStorageRecord_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/artifacts/metadata/storage-record", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsArtifactMetadataApi, Object> request =
                api -> api.createArtifactStorageRecord(
                        "org", OrganizationsCatalogFixtures.createArtifactStorageRecordPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/artifacts/metadata/storage-record");
    }

    @Test
    void listArtifactDeploymentRecords_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/artifacts/subject_digest/metadata/deployment-records",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubArtifactListedDeploymentRecords.class, "artifact-listed-deployment-records.json")));

        final GitHubArtifactListedDeploymentRecords result =
                call(api -> api.listArtifactDeploymentRecords("org", "subject_digest"));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.artifactListedDeploymentRecords());
        HTTP.verifyRequested(GET, "/orgs/org/artifacts/subject_digest/metadata/deployment-records");
        HTTP.verifyAbsentBody(GET, "/orgs/org/artifacts/subject_digest/metadata/deployment-records");
    }

    @Test
    void listArtifactDeploymentRecords_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET, "/orgs/org/artifacts/subject_digest/metadata/deployment-records", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsArtifactMetadataApi, Object> request =
                api -> api.listArtifactDeploymentRecords("org", "subject_digest");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/artifacts/subject_digest/metadata/deployment-records");
    }

    @Test
    void listArtifactStorageRecords_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/artifacts/subject_digest/metadata/storage-records",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubArtifactListedStorageRecords.class, "artifact-listed-storage-records.json")));

        final GitHubArtifactListedStorageRecords result =
                call(api -> api.listArtifactStorageRecords("org", "subject_digest"));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.artifactListedStorageRecords());
        HTTP.verifyRequested(GET, "/orgs/org/artifacts/subject_digest/metadata/storage-records");
        HTTP.verifyAbsentBody(GET, "/orgs/org/artifacts/subject_digest/metadata/storage-records");
    }

    @Test
    void listArtifactStorageRecords_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/artifacts/subject_digest/metadata/storage-records", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsArtifactMetadataApi, Object> request =
                api -> api.listArtifactStorageRecords("org", "subject_digest");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/artifacts/subject_digest/metadata/storage-records");
    }
}
