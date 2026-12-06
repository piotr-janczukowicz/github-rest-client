package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.http.HttpStatus;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;

public final class GitHubOrganizationsArtifactMetadataApi extends GitHubResourceApi {
    private static final String PARAM_CLUSTER = "cluster";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_PAYLOAD = "payload";
    private static final PathTemplate CREATE_ARTIFACT_DEPLOYMENT_RECORD =
            PathTemplate.of("/orgs/{org}/artifacts/metadata/deployment-record");
    private static final PathTemplate SET_CLUSTER_DEPLOYMENT_RECORDS =
            PathTemplate.of("/orgs/{org}/artifacts/metadata/deployment-record/cluster/{cluster}");
    private static final PathTemplate CREATE_CLUSTER_DEPLOYMENT_RECORDS_JOB =
            PathTemplate.of("/orgs/{org}/artifacts/metadata/deployment-record/cluster/{cluster}/jobs");
    private static final PathTemplate GET_CLUSTER_DEPLOYMENT_RECORDS_JOB =
            PathTemplate.of("/orgs/{org}/artifacts/metadata/deployment-record/cluster/{cluster}/jobs/{job_id}");
    private static final PathTemplate CREATE_ARTIFACT_STORAGE_RECORD =
            PathTemplate.of("/orgs/{org}/artifacts/metadata/storage-record");
    private static final PathTemplate LIST_ARTIFACT_DEPLOYMENT_RECORDS =
            PathTemplate.of("/orgs/{org}/artifacts/{subject_digest}/metadata/deployment-records");
    private static final PathTemplate LIST_ARTIFACT_STORAGE_RECORDS =
            PathTemplate.of("/orgs/{org}/artifacts/{+subject_digest}/metadata/storage-records");

    public GitHubOrganizationsArtifactMetadataApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Create artifact deployment record ({@code POST /orgs/{org}/artifacts/metadata/deployment-record}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubArtifactCreatedDeploymentRecords createArtifactDeploymentRecord(
            final String org, final GitHubCreateArtifactDeploymentRecordPayload payload) throws IOException {
        requireFlavor("orgs/create-artifact-deployment-record", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(CREATE_ARTIFACT_DEPLOYMENT_RECORD, org), payload),
                GitHubArtifactCreatedDeploymentRecords.class);
    }

    /**
     * Set cluster deployment records ({@code POST /orgs/{org}/artifacts/metadata/deployment-record/cluster/{cluster}}).
     *
     * @param org the org
     * @param cluster the cluster
     * @param payload the request body
     * @return the answer, one record per success status
     * @throws IllegalArgumentException if {@code org} or {@code cluster} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @SuppressWarnings("PMD.LinguisticNaming")
    public GitHubSetClusterDeploymentRecordsResult setClusterDeploymentRecords(
            final String org, final String cluster, final GitHubSetClusterDeploymentRecordsPayload payload)
            throws IOException {
        requireFlavor("orgs/set-cluster-deployment-records", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(cluster, PARAM_CLUSTER);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.<GitHubSetClusterDeploymentRecordsResult>fetchByStatus(
                caller.json(post(SET_CLUSTER_DEPLOYMENT_RECORDS, org, cluster), payload),
                answer -> new GitHubSetClusterDeploymentRecordsResult.Ok(
                        answer.as(GitHubArtifactCreatedDeploymentRecords.class)),
                Map.of(
                        HttpStatus.MULTI_STATUS,
                        answer -> new GitHubSetClusterDeploymentRecordsResult.MultiStatus(
                                answer.as(GitHubArtifactDeploymentRecordsPage.class))));
    }

    /**
     * Create cluster deployment records job ({@code POST
     * /orgs/{org}/artifacts/metadata/deployment-record/cluster/{cluster}/jobs}).
     *
     * @param org the org
     * @param cluster the cluster
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} or {@code cluster} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubArtifactClusterDeploymentRecordsJob createClusterDeploymentRecordsJob(
            final String org, final String cluster, final GitHubCreateClusterDeploymentRecordsJobPayload payload)
            throws IOException {
        requireFlavor("orgs/create-cluster-deployment-records-job", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(cluster, PARAM_CLUSTER);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(CREATE_CLUSTER_DEPLOYMENT_RECORDS_JOB, org, cluster), payload),
                GitHubArtifactClusterDeploymentRecordsJob.class);
    }

    /**
     * Get cluster deployment records job ({@code GET
     * /orgs/{org}/artifacts/metadata/deployment-record/cluster/{cluster}/jobs/{job_id}}).
     *
     * @param org the org
     * @param cluster the cluster
     * @param jobId the job id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} or {@code cluster} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubArtifactClusterDeploymentRecordsJobStatus> getClusterDeploymentRecordsJob(
            final String org, final String cluster, final long jobId) throws IOException {
        requireFlavor("orgs/get-cluster-deployment-records-job", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(cluster, PARAM_CLUSTER);
        return caller.find(
                get(GET_CLUSTER_DEPLOYMENT_RECORDS_JOB, org, cluster, jobId),
                GitHubArtifactClusterDeploymentRecordsJobStatus.class);
    }

    /**
     * Create artifact storage record ({@code POST /orgs/{org}/artifacts/metadata/storage-record}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubArtifactStorageRecordsPage createArtifactStorageRecord(
            final String org, final GitHubCreateArtifactStorageRecordPayload payload) throws IOException {
        requireFlavor("orgs/create-artifact-storage-record", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(CREATE_ARTIFACT_STORAGE_RECORD, org), payload),
                GitHubArtifactStorageRecordsPage.class);
    }

    /**
     * List artifact deployment records ({@code GET
     * /orgs/{org}/artifacts/{subject_digest}/metadata/deployment-records}).
     *
     * @param org the org
     * @param subjectDigest the subject digest
     * @return the resource
     * @throws IllegalArgumentException if {@code org} or {@code subjectDigest} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubArtifactListedDeploymentRecords listArtifactDeploymentRecords(
            final String org, final String subjectDigest) throws IOException {
        requireFlavor("orgs/list-artifact-deployment-records", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(subjectDigest, "subjectDigest");
        return caller.fetch(
                get(LIST_ARTIFACT_DEPLOYMENT_RECORDS, org, subjectDigest), GitHubArtifactListedDeploymentRecords.class);
    }

    /**
     * List artifact storage records ({@code GET /orgs/{org}/artifacts/{subject_digest}/metadata/storage-records}).
     *
     * @param org the org
     * @param subjectDigest the subject digest
     * @return the resource
     * @throws IllegalArgumentException if {@code org} or {@code subjectDigest} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubArtifactListedStorageRecords listArtifactStorageRecords(final String org, final String subjectDigest)
            throws IOException {
        requireFlavor("orgs/list-artifact-storage-records", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(subjectDigest, "subjectDigest");
        return caller.fetch(
                get(LIST_ARTIFACT_STORAGE_RECORDS, org, subjectDigest), GitHubArtifactListedStorageRecords.class);
    }
}
