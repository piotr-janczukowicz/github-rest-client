package io.github.piotr_janczukowicz.github.api;

import java.util.regex.Pattern;

/**
 * Shared string patterns of the OpenAPI description, generated: every regex a record guard uses and every regex the
 * project pins. The regex text is copied from the description, with a bare {@code [0-9]} written as {@code \d}, which
 * matches the same characters, and with Java string escaping added.
 */
public final class GitHubSchemaPatterns {

    /** Used by hand-written code only. */
    public static final Pattern ARTIFACT_CLUSTER = Pattern.compile("^[a-zA-Z0-9._-]+$");

    /**
     * Used by:
     *
     * <ul>
     *   <li>{@code organizations.GitHubClusterDeploymentRecordItem.digest}
     *   <li>{@code organizations.GitHubCreateArtifactDeploymentRecordPayload.digest}
     *   <li>{@code organizations.GitHubCreateArtifactStorageRecordPayload.digest}
     * </ul>
     */
    public static final Pattern ARTIFACT_DIGEST = Pattern.compile("^sha256:[a-f0-9]{64}$");

    /**
     * Used by:
     *
     * <ul>
     *   <li>{@code organizations.GitHubClusterDeploymentRecordItem.github_repository}
     *   <li>{@code organizations.GitHubCreateArtifactDeploymentRecordPayload.github_repository}
     *   <li>{@code organizations.GitHubCreateArtifactStorageRecordPayload.github_repository}
     * </ul>
     */
    public static final Pattern ARTIFACT_GITHUB_REPOSITORY = Pattern.compile("^[A-Za-z0-9.\\-_]+$");

    /**
     * Used by:
     *
     * <ul>
     *   <li>{@code codescanning.GitHubUploadSarifPayload.ref}
     * </ul>
     */
    public static final Pattern CODE_SCANNING_REF = Pattern.compile("^refs/(heads|tags|pull)/.*$");

    /**
     * Used by:
     *
     * <ul>
     *   <li>{@code pullrequests.GitHubCreateOrUpdatePullRequestArtifactPayload.commit_oid}
     *   <li>{@code pullrequests.GitHubUpdatePullRequestArtifactPayload.commit_oid}
     * </ul>
     */
    public static final Pattern COMMIT_OID = Pattern.compile("^([0-9a-f]{40}(?:[0-9a-f]{24})?)$");

    /**
     * Used by:
     *
     * <ul>
     *   <li>{@code codescanning.GitHubCodeScanningAnalysis.commit_sha}
     *   <li>{@code codescanning.GitHubUploadSarifPayload.commit_sha}
     * </ul>
     */
    public static final Pattern COMMIT_SHA = Pattern.compile("^([0-9a-fA-F]{40}(?:[0-9a-fA-F]{24})?)$");

    /** Used by hand-written code only. */
    public static final Pattern CUSTOM_IMAGE_VERSION = Pattern.compile("^\\d+\\.\\d+\\.\\d+$");

    /**
     * Used by:
     *
     * <ul>
     *   <li>{@code actions.GitHubCreateOrUpdateEnvironmentSecretPayload.encrypted_value}
     *   <li>{@code actions.GitHubCreateOrUpdateOrgSecretPayload.encrypted_value}
     *   <li>{@code actions.GitHubCreateOrUpdateRepoSecretPayload.encrypted_value}
     *   <li>{@code agents.GitHubCreateOrUpdateOrgSecretPayload.encrypted_value}
     *   <li>{@code agents.GitHubCreateOrUpdateRepoSecretPayload.encrypted_value}
     *   <li>{@code codespaces.GitHubCreateOrUpdateOrgSecretPayload.encrypted_value}
     *   <li>{@code codespaces.GitHubCreateOrUpdateRepoSecretPayload.encrypted_value}
     *   <li>{@code codespaces.GitHubCreateOrUpdateSecretForAuthenticatedUserPayload.encrypted_value}
     *   <li>{@code dependabot.GitHubCreateOrUpdateOrgSecretPayload.encrypted_value}
     *   <li>{@code dependabot.GitHubCreateOrUpdateRepoSecretPayload.encrypted_value}
     *   <li>{@code privateregistries.GitHubCreateOrgPrivateRegistryPayload.encrypted_value}
     *   <li>{@code privateregistries.GitHubUpdateOrgPrivateRegistryPayload.encrypted_value}
     * </ul>
     */
    public static final Pattern ENCRYPTED_VALUE =
            Pattern.compile("^(?:[A-Za-z0-9+/]{4})*(?:[A-Za-z0-9+/]{2}==|[A-Za-z0-9+/]{3}=|[A-Za-z0-9+/]{4})$");

    /**
     * Used by:
     *
     * <ul>
     *   <li>{@code organizations.GitHubExternalPropertiesRegisterInstallationPayload.display_name}
     * </ul>
     */
    public static final Pattern EXTERNAL_PROPERTIES_DISPLAY_NAME = Pattern.compile("^[a-zA-Z0-9]+$");

    /**
     * Used by:
     *
     * <ul>
     *   <li>{@code enterpriseadmin.GitHubManageVersionVersion.build_id}
     * </ul>
     */
    public static final Pattern GHES_BUILD_ID = Pattern.compile("[0-9a-f]{8}");

    /**
     * Used by:
     *
     * <ul>
     *   <li>{@code enterpriseadmin.GitHubManageVersionVersion.version}
     * </ul>
     */
    public static final Pattern GHES_VERSION = Pattern.compile("\\d\\.\\d{2}\\.\\d");

    /**
     * Used by:
     *
     * <ul>
     *   <li>{@code dependencygraph.GitHubCreateRepositorySnapshotPayload.ref}
     * </ul>
     */
    public static final Pattern GIT_REF = Pattern.compile("^refs/");

    /**
     * Used by:
     *
     * <ul>
     *   <li>{@code organizations.GitHubCreateArtifactStorageRecordPayload.artifact_url}
     *   <li>{@code organizations.GitHubCreateArtifactStorageRecordPayload.registry_url}
     * </ul>
     */
    public static final Pattern HTTPS_URL = Pattern.compile("^https://");

    /**
     * Used by:
     *
     * <ul>
     *   <li>{@code dependencygraph.GitHubDependency.package_url}
     * </ul>
     */
    public static final Pattern PACKAGE_URL = Pattern.compile("^pkg");

    /**
     * Used by:
     *
     * <ul>
     *   <li>{@code pullrequests.GitHubListPullRequestArtifactsFilter.commit_oid}
     * </ul>
     */
    public static final Pattern PULL_REQUEST_ARTIFACT_COMMIT =
            Pattern.compile("^(current|all|[0-9a-f]{40}(?:[0-9a-f]{24})?)$");

    /**
     * Used by:
     *
     * <ul>
     *   <li>{@code users.GitHubCreatePublicSshKeyPayload.key}
     * </ul>
     */
    public static final Pattern SSH_PUBLIC_KEY =
            Pattern.compile("^ssh-(rsa|dss|ed25519) |^ecdsa-sha2-nistp(256|384|521) ");

    /**
     * Used by:
     *
     * <ul>
     *   <li>{@code users.GitHubCreateSshSigningKeyPayload.key}
     * </ul>
     */
    public static final Pattern SSH_SIGNING_KEY = Pattern.compile(
            "^ssh-(rsa|dss|ed25519) |^ecdsa-sha2-nistp(256|384|521) |^(sk-ssh-ed25519|sk-ecdsa-sha2-nistp256)@openssh.com ");

    private GitHubSchemaPatterns() {
        throw new UnsupportedOperationException("Utility class");
    }
}
