package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;

public final class CodespacesCatalogFixtures {

    private CodespacesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubCheckPermissionsForDevcontainerFilter checkPermissionsForDevcontainerFilter() {
        return GitHubCheckPermissionsForDevcontainerFilterBuilder.builder()
                .ref("master")
                .devcontainerPath(".devcontainer/example/devcontainer.json")
                .build();
    }

    public static GitHubCodespace codespace() {
        return GitHubCodespaceBuilder.builder()
                .id(3_000_000_000L)
                .name("monalisa-octocat-hello-world-g4wpq6h95q")
                .displayName("bookish space pancake")
                .environmentId("26a7c758-7299-4a73-b978-5a92a7ae98a0")
                .owner(CommonCatalogFixtures.simpleUser())
                .billableOwner(CommonCatalogFixtures.simpleUser())
                .repository(CommonCatalogFixtures.minimalRepository())
                .machine(codespaceMachine())
                .devcontainerPath(".devcontainer/example/devcontainer.json")
                .prebuild(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .state(GitHubCodespaceState.UNKNOWN)
                .url("url")
                .gitStatus(codespaceGitStatus())
                .location(GitHubCodespaceLocation.EAST_US)
                .idleTimeoutMinutes(1)
                .webUrl("web_url")
                .machinesUrl("machines_url")
                .startUrl("start_url")
                .stopUrl("stop_url")
                .publishUrl("publish_url")
                .pullsUrl("pulls_url")
                .recentFolders(List.of("recent_folder"))
                .runtimeConstraints(codespaceRuntimeConstraints())
                .pendingOperation(true)
                .pendingOperationDisabledReason("pending_operation_disabled_reason")
                .idleTimeoutNotice("idle_timeout_notice")
                .retentionPeriodMinutes(1)
                .retentionExpiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastKnownStopNotice("you've used 100% of your spending limit for Codespaces")
                .build();
    }

    public static GitHubCodespaceDefaults codespaceDefaults() {
        return GitHubCodespaceDefaultsBuilder.builder()
                .location("location")
                .devcontainerPath("devcontainer_path")
                .build();
    }

    public static GitHubCodespaceExportDetails codespaceExportDetails() {
        return GitHubCodespaceExportDetailsBuilder.builder()
                .state("succeeded | failed | in_progress")
                .completedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .branch("codespace-monalisa-octocat-hello-world-g4wpq6h95q")
                .sha("fd95a81ca01e48ede9f39c799ecbcef817b8a3b2")
                .id("latest")
                .exportUrl("https://api.github.com/user/codespaces/:name/exports/latest")
                .htmlUrl("https://github.com/octocat/hello-world/tree/:branch")
                .build();
    }

    public static GitHubCodespaceGitStatus codespaceGitStatus() {
        return GitHubCodespaceGitStatusBuilder.builder()
                .ahead(1)
                .behind(1)
                .hasUnpushedChanges(true)
                .hasUncommittedChanges(true)
                .ref("main")
                .build();
    }

    public static GitHubCodespaceMachine codespaceMachine() {
        return GitHubCodespaceMachineBuilder.builder()
                .name("standardLinux")
                .displayName("4 cores, 16 GB RAM, 64 GB storage")
                .operatingSystem("linux")
                .storageInBytes(3_000_000_000L)
                .memoryInBytes(3_000_000_000L)
                .cpus(1)
                .prebuildAvailability(GitHubCodespaceMachinePrebuildAvailability.NONE)
                .build();
    }

    public static GitHubCodespaceMachinesPage codespaceMachinesPage() {
        return GitHubCodespaceMachinesPageBuilder.builder()
                .totalCount(1)
                .machines(List.of(codespaceMachine()))
                .build();
    }

    public static GitHubCodespacePullRequest codespacePullRequest() {
        return GitHubCodespacePullRequestBuilder.builder()
                .pullRequestNumber(1)
                .repositoryId(3_000_000_000L)
                .build();
    }

    public static GitHubCodespaceRuntimeConstraints codespaceRuntimeConstraints() {
        return GitHubCodespaceRuntimeConstraintsBuilder.builder()
                .allowedPortPrivacySettings(List.of("allowed_port_privacy_setting"))
                .build();
    }

    public static GitHubCodespaceWithFullRepository codespaceWithFullRepository() {
        return GitHubCodespaceWithFullRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .name("monalisa-octocat-hello-world-g4wpq6h95q")
                .displayName("bookish space pancake")
                .environmentId("26a7c758-7299-4a73-b978-5a92a7ae98a0")
                .owner(CommonCatalogFixtures.simpleUser())
                .billableOwner(CommonCatalogFixtures.simpleUser())
                .repository(CommonCatalogFixtures.fullRepository())
                .machine(codespaceMachine())
                .devcontainerPath(".devcontainer/example/devcontainer.json")
                .prebuild(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .state(GitHubCodespaceState.UNKNOWN)
                .url("url")
                .gitStatus(codespaceGitStatus())
                .location(GitHubCodespaceLocation.EAST_US)
                .idleTimeoutMinutes(1)
                .webUrl("web_url")
                .machinesUrl("machines_url")
                .startUrl("start_url")
                .stopUrl("stop_url")
                .publishUrl("publish_url")
                .pullsUrl("pulls_url")
                .recentFolders(List.of("recent_folder"))
                .runtimeConstraints(codespaceRuntimeConstraints())
                .pendingOperation(true)
                .pendingOperationDisabledReason("pending_operation_disabled_reason")
                .idleTimeoutNotice("idle_timeout_notice")
                .retentionPeriodMinutes(1)
                .retentionExpiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubCodespacesOrgSecret codespacesOrgSecret() {
        return GitHubCodespacesOrgSecretBuilder.builder()
                .name("SECRET_NAME")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .visibility(GitHubCodespacesSecretVisibility.ALL)
                .selectedRepositoriesUrl(
                        "https://api.github.com/orgs/ORGANIZATION/codespaces/secrets/SECRET_NAME/repositories")
                .build();
    }

    public static GitHubCodespacesPage codespacesPage() {
        return GitHubCodespacesPageBuilder.builder()
                .totalCount(1)
                .codespaces(List.of(codespace()))
                .build();
    }

    public static GitHubCodespacesPermissionsCheckForDevcontainer codespacesPermissionsCheckForDevcontainer() {
        return GitHubCodespacesPermissionsCheckForDevcontainerBuilder.builder()
                .accepted(true)
                .build();
    }

    public static GitHubCodespacesPublicKey codespacesPublicKey() {
        return GitHubCodespacesPublicKeyBuilder.builder()
                .keyId("1234567")
                .key("hBT5WZEj8ZoOv6TYJsfWq7MxTEQopZO5/IT3ZCVQPzs=")
                .id(3_000_000_000L)
                .url("https://api.github.com/user/keys/2")
                .title("ssh-rsa AAAAB3NzaC1yc2EAAA")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubCodespacesSecret codespacesSecret() {
        return GitHubCodespacesSecretBuilder.builder()
                .name("SECRET_NAME")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .visibility(GitHubCodespacesSecretVisibility.ALL)
                .selectedRepositoriesUrl("https://api.github.com/user/secrets/SECRET_NAME/repositories")
                .build();
    }

    public static GitHubCodespacesSecretsPage codespacesSecretsPage() {
        return GitHubCodespacesSecretsPageBuilder.builder()
                .totalCount(1)
                .secrets(List.of(codespacesSecret()))
                .build();
    }

    public static GitHubCodespacesSelectedRepositoriesPage codespacesSelectedRepositoriesPage() {
        return GitHubCodespacesSelectedRepositoriesPageBuilder.builder()
                .totalCount(1)
                .repositories(List.of(CommonCatalogFixtures.minimalRepository()))
                .build();
    }

    public static GitHubCodespacesUserPublicKey codespacesUserPublicKey() {
        return GitHubCodespacesUserPublicKeyBuilder.builder()
                .keyId("1234567")
                .key("hBT5WZEj8ZoOv6TYJsfWq7MxTEQopZO5/IT3ZCVQPzs=")
                .build();
    }

    public static GitHubCreateCodespaceForAuthenticatedUserPullRequestPayload
            createCodespaceForAuthenticatedUserPullRequestPayload() {
        return GitHubCreateCodespaceForAuthenticatedUserPullRequestPayloadBuilder.builder()
                .pullRequest(codespacePullRequest())
                .location("location")
                .geo(GitHubCodespaceGeo.EUROPE_WEST)
                .machine("machine")
                .devcontainerPath("devcontainer_path")
                .workingDirectory("working_directory")
                .idleTimeoutMinutes(1)
                .build();
    }

    public static GitHubCreateCodespaceForAuthenticatedUserRepositoryPayload
            createCodespaceForAuthenticatedUserRepositoryPayload() {
        return GitHubCreateCodespaceForAuthenticatedUserRepositoryPayloadBuilder.builder()
                .repositoryId(3_000_000_000L)
                .ref("ref")
                .location("location")
                .geo(GitHubCodespaceGeo.EUROPE_WEST)
                .clientIp("client_ip")
                .machine("machine")
                .devcontainerPath("devcontainer_path")
                .multiRepoPermissionsOptOut(true)
                .workingDirectory("working_directory")
                .idleTimeoutMinutes(1)
                .displayName("display_name")
                .retentionPeriodMinutes(1)
                .build();
    }

    public static GitHubCreateCodespaceWithPrForAuthenticatedUserPayload
            createCodespaceWithPrForAuthenticatedUserPayload() {
        return GitHubCreateCodespaceWithPrForAuthenticatedUserPayloadBuilder.builder()
                .location("location")
                .geo(GitHubCodespaceGeo.EUROPE_WEST)
                .clientIp("client_ip")
                .machine("machine")
                .devcontainerPath("devcontainer_path")
                .multiRepoPermissionsOptOut(true)
                .workingDirectory("working_directory")
                .idleTimeoutMinutes(1)
                .displayName("display_name")
                .retentionPeriodMinutes(1)
                .build();
    }

    public static GitHubCreateCodespaceWithRepoForAuthenticatedUserPayload
            createCodespaceWithRepoForAuthenticatedUserPayload() {
        return GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadBuilder.builder()
                .ref("ref")
                .location("location")
                .geo(GitHubCodespaceGeo.EUROPE_WEST)
                .clientIp("client_ip")
                .machine("machine")
                .devcontainerPath("devcontainer_path")
                .multiRepoPermissionsOptOut(true)
                .workingDirectory("working_directory")
                .idleTimeoutMinutes(1)
                .displayName("display_name")
                .retentionPeriodMinutes(1)
                .build();
    }

    public static GitHubCreateOrUpdateOrgSecretPayload createOrUpdateOrgSecretPayload() {
        return GitHubCreateOrUpdateOrgSecretPayloadBuilder.builder()
                .encryptedValue("AA==")
                .keyId("key_id")
                .visibility(GitHubCodespacesSecretVisibility.ALL)
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubCreateOrUpdateRepoSecretPayload createOrUpdateRepoSecretPayload() {
        return GitHubCreateOrUpdateRepoSecretPayloadBuilder.builder()
                .encryptedValue("AA==")
                .keyId("key_id")
                .build();
    }

    public static GitHubCreateOrUpdateSecretForAuthenticatedUserPayload
            createOrUpdateSecretForAuthenticatedUserPayload() {
        return GitHubCreateOrUpdateSecretForAuthenticatedUserPayloadBuilder.builder()
                .encryptedValue("AA==")
                .keyId("key_id")
                .selectedRepositoryIds(List.of("text"))
                .build();
    }

    public static GitHubDeleteCodespacesAccessUsersPayload deleteCodespacesAccessUsersPayload() {
        return GitHubDeleteCodespacesAccessUsersPayloadBuilder.builder()
                .selectedUsernames(List.of("selected_username"))
                .build();
    }

    public static GitHubDevcontainer devcontainer() {
        return GitHubDevcontainerBuilder.builder()
                .path("path")
                .name("name")
                .displayName("display_name")
                .build();
    }

    public static GitHubDevcontainersPage devcontainersPage() {
        return GitHubDevcontainersPageBuilder.builder()
                .totalCount(1)
                .devcontainers(List.of(devcontainer()))
                .build();
    }

    public static GitHubListCodespacesForAuthenticatedUserFilter listCodespacesForAuthenticatedUserFilter() {
        return GitHubListCodespacesForAuthenticatedUserFilterBuilder.builder()
                .repositoryId(3_000_000_000L)
                .build();
    }

    public static GitHubOrgCodespacesSecretsPage orgCodespacesSecretsPage() {
        return GitHubOrgCodespacesSecretsPageBuilder.builder()
                .totalCount(1)
                .secrets(List.of(codespacesOrgSecret()))
                .build();
    }

    public static GitHubPreFlightWithRepoForAuthenticatedUserFilter preFlightWithRepoForAuthenticatedUserFilter() {
        return GitHubPreFlightWithRepoForAuthenticatedUserFilterBuilder.builder()
                .ref("main")
                .clientIp("1.2.3.4")
                .build();
    }

    public static GitHubPreFlightWithRepoForAuthenticatedUserResponse preFlightWithRepoForAuthenticatedUserResponse() {
        return GitHubPreFlightWithRepoForAuthenticatedUserResponseBuilder.builder()
                .billableOwner(CommonCatalogFixtures.simpleUser())
                .defaults(codespaceDefaults())
                .build();
    }

    public static GitHubPublishCodespaceForAuthenticatedUserPayload publishCodespaceForAuthenticatedUserPayload() {
        return GitHubPublishCodespaceForAuthenticatedUserPayloadBuilder.builder()
                .name("name")
                .isPrivate(true)
                .build();
    }

    public static GitHubRepoCodespacesSecret repoCodespacesSecret() {
        return GitHubRepoCodespacesSecretBuilder.builder()
                .name("SECRET_TOKEN")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubRepoCodespacesSecretsPage repoCodespacesSecretsPage() {
        return GitHubRepoCodespacesSecretsPageBuilder.builder()
                .totalCount(1)
                .secrets(List.of(repoCodespacesSecret()))
                .build();
    }

    public static GitHubRepoMachinesForAuthenticatedUserFilter repoMachinesForAuthenticatedUserFilter() {
        return GitHubRepoMachinesForAuthenticatedUserFilterBuilder.builder()
                .location("WestUs2")
                .clientIp("client_ip")
                .ref("main")
                .build();
    }

    public static GitHubSetCodespacesAccessPayload setCodespacesAccessPayload() {
        return GitHubSetCodespacesAccessPayloadBuilder.builder()
                .visibility(GitHubCodespacesAccessVisibility.DISABLED)
                .selectedUsernames(List.of("selected_username"))
                .build();
    }

    public static GitHubSetCodespacesAccessUsersPayload setCodespacesAccessUsersPayload() {
        return GitHubSetCodespacesAccessUsersPayloadBuilder.builder()
                .selectedUsernames(List.of("selected_username"))
                .build();
    }

    public static GitHubSetRepositoriesForSecretForAuthenticatedUserPayload
            setRepositoriesForSecretForAuthenticatedUserPayload() {
        return GitHubSetRepositoriesForSecretForAuthenticatedUserPayloadBuilder.builder()
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubSetSelectedReposForOrgSecretPayload setSelectedReposForOrgSecretPayload() {
        return GitHubSetSelectedReposForOrgSecretPayloadBuilder.builder()
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubUpdateCodespaceForAuthenticatedUserPayload updateCodespaceForAuthenticatedUserPayload() {
        return GitHubUpdateCodespaceForAuthenticatedUserPayloadBuilder.builder()
                .machine("machine")
                .displayName("display_name")
                .recentFolders(List.of("recent_folder"))
                .build();
    }
}
