package io.github.piotr_janczukowicz.github.api.meta;

import java.util.List;

public final class MetaCatalogFixtures {

    private MetaCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubApiOverview apiOverview() {
        return GitHubApiOverviewBuilder.builder()
                .verifiablePasswordAuthentication(true)
                .sshKeyFingerprints(sshKeyFingerprints())
                .sshKeys(List.of("ssh_key"))
                .hooks(List.of("hook"))
                .githubEnterpriseImporter(List.of("github_enterprise_importer"))
                .web(List.of("web"))
                .sharedIngress(List.of("shared_ingress"))
                .api(List.of("api"))
                .git(List.of("git"))
                .packages(List.of("package"))
                .pages(List.of("page"))
                .importer(List.of("importer"))
                .actions(List.of("action"))
                .actionsMacos(List.of("actions_maco"))
                .codespaces(List.of("codespace"))
                .dependabot(List.of("dependabot"))
                .copilot(List.of("copilot"))
                .commitSigningKeys(List.of("commit_signing_key"))
                .domains(apiOverviewDomains())
                .installedVersion("3.23.0")
                .build();
    }

    public static GitHubApiOverviewActionsInbound apiOverviewActionsInbound() {
        return GitHubApiOverviewActionsInboundBuilder.builder()
                .fullDomains(List.of("example.com"))
                .wildcardDomains(List.of("example.com"))
                .build();
    }

    public static GitHubApiOverviewArtifactAttestations apiOverviewArtifactAttestations() {
        return GitHubApiOverviewArtifactAttestationsBuilder.builder()
                .trustDomain("example")
                .services(List.of("example.com"))
                .build();
    }

    public static GitHubApiOverviewDomains apiOverviewDomains() {
        return GitHubApiOverviewDomainsBuilder.builder()
                .website(List.of("example.com"))
                .codespaces(List.of("example.com"))
                .copilot(List.of("example.com"))
                .packages(List.of("example.com"))
                .storage(List.of("example.com"))
                .actions(List.of("example.com"))
                .actionsInbound(apiOverviewActionsInbound())
                .artifactAttestations(apiOverviewArtifactAttestations())
                .build();
    }

    public static GitHubApiRoot apiRoot() {
        return GitHubApiRootBuilder.builder()
                .currentUserUrl("current_user_url")
                .currentUserAuthorizationsHtmlUrl("current_user_authorizations_html_url")
                .codeSearchUrl("code_search_url")
                .commitSearchUrl("commit_search_url")
                .emailsUrl("emails_url")
                .emojisUrl("emojis_url")
                .eventsUrl("events_url")
                .feedsUrl("feeds_url")
                .followersUrl("followers_url")
                .followingUrl("following_url")
                .gistsUrl("gists_url")
                .issueSearchUrl("issue_search_url")
                .issuesUrl("issues_url")
                .keysUrl("keys_url")
                .labelSearchUrl("label_search_url")
                .notificationsUrl("notifications_url")
                .organizationUrl("organization_url")
                .organizationRepositoriesUrl("organization_repositories_url")
                .organizationTeamsUrl("organization_teams_url")
                .publicGistsUrl("public_gists_url")
                .rateLimitUrl("rate_limit_url")
                .repositoryUrl("repository_url")
                .repositorySearchUrl("repository_search_url")
                .currentUserRepositoriesUrl("current_user_repositories_url")
                .starredUrl("starred_url")
                .starredGistsUrl("starred_gists_url")
                .topicSearchUrl("topic_search_url")
                .userUrl("user_url")
                .userOrganizationsUrl("user_organizations_url")
                .userRepositoriesUrl("user_repositories_url")
                .userSearchUrl("user_search_url")
                .build();
    }

    public static GitHubGetOctocatFilter getOctocatFilter() {
        return GitHubGetOctocatFilterBuilder.builder().s("s").build();
    }

    public static GitHubSshKeyFingerprints sshKeyFingerprints() {
        return GitHubSshKeyFingerprintsBuilder.builder()
                .sha256Rsa("SHA256_RSA")
                .sha256Dsa("SHA256_DSA")
                .sha256Ecdsa("SHA256_ECDSA")
                .sha256Ed25519("SHA256_ED25519")
                .build();
    }
}
