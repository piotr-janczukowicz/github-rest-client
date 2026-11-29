package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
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
class GitHubOrganizationsArtifactMetadataApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubOrganizationsArtifactMetadataApi api() {
        return new GitHubOrganizationsArtifactMetadataApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubOrganizationsArtifactMetadataApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void createArtifactDeploymentRecord_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsArtifactMetadataApi otherFlavor =
                new GitHubOrganizationsArtifactMetadataApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createArtifactDeploymentRecord(
                "org", OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createArtifactDeploymentRecord_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsArtifactMetadataApi otherFlavor =
                new GitHubOrganizationsArtifactMetadataApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createArtifactDeploymentRecord(
                "org", OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createArtifactDeploymentRecord_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubArtifactCreatedDeploymentRecords.class,
                                "artifact-created-deployment-records.json")));

        final GitHubArtifactCreatedDeploymentRecords result = api().createArtifactDeploymentRecord(
                        "org", OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OrganizationsCatalogFixtures.artifactCreatedDeploymentRecords());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/artifacts/metadata/deployment-record");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createArtifactDeploymentRecord_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createArtifactDeploymentRecord(
                        "org", OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createArtifactDeploymentRecord_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOrganizationsArtifactMetadataApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createArtifactDeploymentRecord("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createArtifactDeploymentRecord_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsArtifactMetadataApi api = api();
        final GitHubCreateArtifactDeploymentRecordPayload payload =
                OrganizationsCatalogFixtures.createArtifactDeploymentRecordPayload();

        final Throwable thrown = catchThrowable(() -> api.createArtifactDeploymentRecord(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setClusterDeploymentRecords_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsArtifactMetadataApi otherFlavor =
                new GitHubOrganizationsArtifactMetadataApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setClusterDeploymentRecords(
                "org", "cluster", OrganizationsCatalogFixtures.setClusterDeploymentRecordsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setClusterDeploymentRecords_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsArtifactMetadataApi otherFlavor =
                new GitHubOrganizationsArtifactMetadataApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setClusterDeploymentRecords(
                "org", "cluster", OrganizationsCatalogFixtures.setClusterDeploymentRecordsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setClusterDeploymentRecords_shouldReturnOk_whenTheStatusIs200() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubArtifactCreatedDeploymentRecords.class,
                                "artifact-created-deployment-records.json")));

        final GitHubSetClusterDeploymentRecordsResult result = api().setClusterDeploymentRecords(
                        "org", "cluster", OrganizationsCatalogFixtures.setClusterDeploymentRecordsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(new GitHubSetClusterDeploymentRecordsResult.Ok(
                            OrganizationsCatalogFixtures.artifactCreatedDeploymentRecords()));
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/artifacts/metadata/deployment-record/cluster/cluster");
        });
    }

    @Test
    void setClusterDeploymentRecords_shouldReturnMultiStatus_whenTheStatusIs207() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        207,
                        FileUtils.readString(
                                GitHubArtifactDeploymentRecordsPage.class, "artifact-deployment-records-page.json")));

        final GitHubSetClusterDeploymentRecordsResult result = api().setClusterDeploymentRecords(
                        "org", "cluster", OrganizationsCatalogFixtures.setClusterDeploymentRecordsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(new GitHubSetClusterDeploymentRecordsResult.MultiStatus(
                            OrganizationsCatalogFixtures.artifactDeploymentRecordsPage()));
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/artifacts/metadata/deployment-record/cluster/cluster");
        });
    }

    @Test
    void setClusterDeploymentRecords_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setClusterDeploymentRecords(
                        "org", "cluster", OrganizationsCatalogFixtures.setClusterDeploymentRecordsPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setClusterDeploymentRecords_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOrganizationsArtifactMetadataApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setClusterDeploymentRecords("org", "cluster", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setClusterDeploymentRecords_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsArtifactMetadataApi api = api();
        final GitHubSetClusterDeploymentRecordsPayload payload =
                OrganizationsCatalogFixtures.setClusterDeploymentRecordsPayload();

        final Throwable thrown = catchThrowable(() -> api.setClusterDeploymentRecords(value, "cluster", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createClusterDeploymentRecordsJob_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsArtifactMetadataApi otherFlavor =
                new GitHubOrganizationsArtifactMetadataApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createClusterDeploymentRecordsJob(
                "org", "cluster", OrganizationsCatalogFixtures.createClusterDeploymentRecordsJobPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createClusterDeploymentRecordsJob_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsArtifactMetadataApi otherFlavor =
                new GitHubOrganizationsArtifactMetadataApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createClusterDeploymentRecordsJob(
                "org", "cluster", OrganizationsCatalogFixtures.createClusterDeploymentRecordsJobPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createClusterDeploymentRecordsJob_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubArtifactClusterDeploymentRecordsJob.class,
                                "artifact-cluster-deployment-records-job.json")));

        final GitHubArtifactClusterDeploymentRecordsJob result = api().createClusterDeploymentRecordsJob(
                        "org", "cluster", OrganizationsCatalogFixtures.createClusterDeploymentRecordsJobPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OrganizationsCatalogFixtures.artifactClusterDeploymentRecordsJob());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/artifacts/metadata/deployment-record/cluster/cluster/jobs");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"logical_environment\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createClusterDeploymentRecordsJob_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createClusterDeploymentRecordsJob(
                        "org", "cluster", OrganizationsCatalogFixtures.createClusterDeploymentRecordsJobPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createClusterDeploymentRecordsJob_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOrganizationsArtifactMetadataApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createClusterDeploymentRecordsJob("org", "cluster", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createClusterDeploymentRecordsJob_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsArtifactMetadataApi api = api();
        final GitHubCreateClusterDeploymentRecordsJobPayload payload =
                OrganizationsCatalogFixtures.createClusterDeploymentRecordsJobPayload();

        final Throwable thrown = catchThrowable(() -> api.createClusterDeploymentRecordsJob(value, "cluster", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getClusterDeploymentRecordsJob_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsArtifactMetadataApi otherFlavor =
                new GitHubOrganizationsArtifactMetadataApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getClusterDeploymentRecordsJob("org", "cluster", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getClusterDeploymentRecordsJob_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsArtifactMetadataApi otherFlavor =
                new GitHubOrganizationsArtifactMetadataApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getClusterDeploymentRecordsJob("org", "cluster", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getClusterDeploymentRecordsJob_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubArtifactClusterDeploymentRecordsJobStatus.class,
                                "artifact-cluster-deployment-records-job-status.json")));

        final Optional<GitHubArtifactClusterDeploymentRecordsJobStatus> result =
                api().getClusterDeploymentRecordsJob("org", "cluster", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .contains(OrganizationsCatalogFixtures.artifactClusterDeploymentRecordsJobStatus());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/artifacts/metadata/deployment-record/cluster/cluster/jobs/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getClusterDeploymentRecordsJob_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubArtifactClusterDeploymentRecordsJobStatus> result =
                api().getClusterDeploymentRecordsJob("org", "cluster", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getClusterDeploymentRecordsJob_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsArtifactMetadataApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getClusterDeploymentRecordsJob(value, "cluster", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createArtifactStorageRecord_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsArtifactMetadataApi otherFlavor =
                new GitHubOrganizationsArtifactMetadataApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createArtifactStorageRecord(
                "org", OrganizationsCatalogFixtures.createArtifactStorageRecordPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createArtifactStorageRecord_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsArtifactMetadataApi otherFlavor =
                new GitHubOrganizationsArtifactMetadataApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createArtifactStorageRecord(
                "org", OrganizationsCatalogFixtures.createArtifactStorageRecordPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createArtifactStorageRecord_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubArtifactStorageRecordsPage.class, "artifact-storage-records-page.json")));

        final GitHubArtifactStorageRecordsPage result = api().createArtifactStorageRecord(
                        "org", OrganizationsCatalogFixtures.createArtifactStorageRecordPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OrganizationsCatalogFixtures.artifactStorageRecordsPage());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/artifacts/metadata/storage-record");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createArtifactStorageRecord_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createArtifactStorageRecord(
                        "org", OrganizationsCatalogFixtures.createArtifactStorageRecordPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createArtifactStorageRecord_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOrganizationsArtifactMetadataApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createArtifactStorageRecord("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createArtifactStorageRecord_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsArtifactMetadataApi api = api();
        final GitHubCreateArtifactStorageRecordPayload payload =
                OrganizationsCatalogFixtures.createArtifactStorageRecordPayload();

        final Throwable thrown = catchThrowable(() -> api.createArtifactStorageRecord(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listArtifactDeploymentRecords_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsArtifactMetadataApi otherFlavor =
                new GitHubOrganizationsArtifactMetadataApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listArtifactDeploymentRecords("org", "subject_digest"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listArtifactDeploymentRecords_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsArtifactMetadataApi otherFlavor =
                new GitHubOrganizationsArtifactMetadataApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listArtifactDeploymentRecords("org", "subject_digest"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listArtifactDeploymentRecords_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubArtifactListedDeploymentRecords.class,
                                "artifact-listed-deployment-records.json")));

        final GitHubArtifactListedDeploymentRecords result =
                api().listArtifactDeploymentRecords("org", "subject_digest");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OrganizationsCatalogFixtures.artifactListedDeploymentRecords());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/artifacts/subject_digest/metadata/deployment-records");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listArtifactDeploymentRecords_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().listArtifactDeploymentRecords("org", "subject_digest"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listArtifactDeploymentRecords_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsArtifactMetadataApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listArtifactDeploymentRecords(value, "subject_digest"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listArtifactStorageRecords_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsArtifactMetadataApi otherFlavor =
                new GitHubOrganizationsArtifactMetadataApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listArtifactStorageRecords("org", "subject_digest"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listArtifactStorageRecords_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsArtifactMetadataApi otherFlavor =
                new GitHubOrganizationsArtifactMetadataApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listArtifactStorageRecords("org", "subject_digest"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listArtifactStorageRecords_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubArtifactListedStorageRecords.class, "artifact-listed-storage-records.json")));

        final GitHubArtifactListedStorageRecords result = api().listArtifactStorageRecords("org", "subject_digest");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OrganizationsCatalogFixtures.artifactListedStorageRecords());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/artifacts/subject_digest/metadata/storage-records");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listArtifactStorageRecords_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().listArtifactStorageRecords("org", "subject_digest"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listArtifactStorageRecords_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsArtifactMetadataApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listArtifactStorageRecords(value, "subject_digest"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
