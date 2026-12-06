package io.github.piotr_janczukowicz.github.api.agents;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import java.util.List;

public final class AgentsCatalogFixtures {

    private AgentsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubActionsSecretsPage actionsSecretsPage() {
        return GitHubActionsSecretsPageBuilder.builder()
                .totalCount(1)
                .secrets(List.of(CommonCatalogFixtures.actionsSecret()))
                .build();
    }

    public static GitHubActionsVariablesPage actionsVariablesPage() {
        return GitHubActionsVariablesPageBuilder.builder()
                .totalCount(1)
                .variables(List.of(CommonCatalogFixtures.actionsVariable()))
                .build();
    }

    public static GitHubCreateOrUpdateOrgSecretPayload createOrUpdateOrgSecretPayload() {
        return GitHubCreateOrUpdateOrgSecretPayloadBuilder.builder()
                .encryptedValue("AA==")
                .keyId("key_id")
                .visibility(GitHubOrgSecretVisibility.ALL)
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubCreateOrUpdateRepoSecretPayload createOrUpdateRepoSecretPayload() {
        return GitHubCreateOrUpdateRepoSecretPayloadBuilder.builder()
                .encryptedValue("AA==")
                .keyId("key_id")
                .build();
    }

    public static GitHubCreateOrgVariablePayload createOrgVariablePayload() {
        return GitHubCreateOrgVariablePayloadBuilder.builder()
                .name("name")
                .value("value")
                .visibility(GitHubOrgVariableVisibility.ALL)
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubCreateRepoVariablePayload createRepoVariablePayload() {
        return GitHubCreateRepoVariablePayloadBuilder.builder()
                .name("name")
                .value("value")
                .build();
    }

    public static GitHubOrgActionsSecretsPage orgActionsSecretsPage() {
        return GitHubOrgActionsSecretsPageBuilder.builder()
                .totalCount(1)
                .secrets(List.of(CommonCatalogFixtures.organizationActionsSecret()))
                .build();
    }

    public static GitHubOrgActionsVariablesPage orgActionsVariablesPage() {
        return GitHubOrgActionsVariablesPageBuilder.builder()
                .totalCount(1)
                .variables(List.of(CommonCatalogFixtures.organizationActionsVariable()))
                .build();
    }

    public static GitHubOrgSecretSelectedRepositoriesPage orgSecretSelectedRepositoriesPage() {
        return GitHubOrgSecretSelectedRepositoriesPageBuilder.builder()
                .totalCount(1)
                .repositories(List.of(CommonCatalogFixtures.minimalRepository()))
                .build();
    }

    public static GitHubOrgVariableSelectedRepositoriesPage orgVariableSelectedRepositoriesPage() {
        return GitHubOrgVariableSelectedRepositoriesPageBuilder.builder()
                .totalCount(1)
                .repositories(List.of(CommonCatalogFixtures.minimalRepository()))
                .build();
    }

    public static GitHubRepoOrganizationSecretsPage repoOrganizationSecretsPage() {
        return GitHubRepoOrganizationSecretsPageBuilder.builder()
                .totalCount(1)
                .secrets(List.of(CommonCatalogFixtures.actionsSecret()))
                .build();
    }

    public static GitHubRepoOrganizationVariablesPage repoOrganizationVariablesPage() {
        return GitHubRepoOrganizationVariablesPageBuilder.builder()
                .totalCount(1)
                .variables(List.of(CommonCatalogFixtures.actionsVariable()))
                .build();
    }

    public static GitHubSetSelectedReposForOrgSecretPayload setSelectedReposForOrgSecretPayload() {
        return GitHubSetSelectedReposForOrgSecretPayloadBuilder.builder()
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubSetSelectedReposForOrgVariablePayload setSelectedReposForOrgVariablePayload() {
        return GitHubSetSelectedReposForOrgVariablePayloadBuilder.builder()
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubUpdateOrgVariablePayload updateOrgVariablePayload() {
        return GitHubUpdateOrgVariablePayloadBuilder.builder()
                .name("name")
                .value("value")
                .visibility(GitHubOrgVariableVisibility.ALL)
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubUpdateRepoVariablePayload updateRepoVariablePayload() {
        return GitHubUpdateRepoVariablePayloadBuilder.builder()
                .name("name")
                .value("value")
                .build();
    }
}
