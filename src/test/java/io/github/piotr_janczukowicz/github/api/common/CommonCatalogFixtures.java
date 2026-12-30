package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public final class CommonCatalogFixtures {

    private CommonCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubActionsPublicKey actionsPublicKey() {
        return GitHubActionsPublicKeyBuilder.builder()
                .keyId("1234567")
                .key("hBT5WZEj8ZoOv6TYJsfWq7MxTEQopZO5/IT3ZCVQPzs=")
                .id(3_000_000_000L)
                .url("https://api.github.com/user/keys/2")
                .title("ssh-rsa AAAAB3NzaC1yc2EAAA")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubActionsSecret actionsSecret() {
        return GitHubActionsSecretBuilder.builder()
                .name("SECRET_TOKEN")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubActionsVariable actionsVariable() {
        return GitHubActionsVariableBuilder.builder()
                .name("USERNAME")
                .value("octocat")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubAdvancedSecurityActiveCommitters advancedSecurityActiveCommitters() {
        return GitHubAdvancedSecurityActiveCommittersBuilder.builder()
                .totalAdvancedSecurityCommitters(1)
                .totalCount(1)
                .maximumAdvancedSecurityCommitters(1)
                .purchasedAdvancedSecurityCommitters(1)
                .repositories(List.of(advancedSecurityActiveCommittersRepository()))
                .build();
    }

    public static GitHubAdvancedSecurityActiveCommittersRepository advancedSecurityActiveCommittersRepository() {
        return GitHubAdvancedSecurityActiveCommittersRepositoryBuilder.builder()
                .name("octocat/Hello-World")
                .advancedSecurityCommitters(1)
                .advancedSecurityCommittersBreakdown(List.of(advancedSecurityActiveCommittersUser()))
                .build();
    }

    public static GitHubAdvancedSecurityActiveCommittersUser advancedSecurityActiveCommittersUser() {
        return GitHubAdvancedSecurityActiveCommittersUserBuilder.builder()
                .userLogin("user_login")
                .lastPushedDate(LocalDate.parse("2026-01-01"))
                .lastPushedEmail("monalisa@github.com")
                .build();
    }

    public static GitHubAnnouncement announcement() {
        return GitHubAnnouncementBuilder.builder()
                .announcement("Very **important** announcement about _something_.")
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .userDismissible(true)
                .build();
    }

    public static GitHubAppPermissions appPermissions() {
        return GitHubAppPermissionsBuilder.builder()
                .actions(GitHubAppPermissionReadWrite.READ)
                .administration(GitHubAppPermissionReadWrite.READ)
                .artifactMetadata(GitHubAppPermissionReadWrite.READ)
                .attestations(GitHubAppPermissionReadWrite.READ)
                .checks(GitHubAppPermissionReadWrite.READ)
                .codeQuality(GitHubAppPermissionReadWrite.READ)
                .codespaces(GitHubAppPermissionReadWrite.READ)
                .contents(GitHubAppPermissionReadWrite.READ)
                .dependabotSecrets(GitHubAppPermissionReadWrite.READ)
                .deployments(GitHubAppPermissionReadWrite.READ)
                .discussions(GitHubAppPermissionReadWrite.READ)
                .environments(GitHubAppPermissionReadWrite.READ)
                .issues(GitHubAppPermissionReadWrite.READ)
                .mergeQueues(GitHubAppPermissionReadWrite.READ)
                .metadata(GitHubAppPermissionReadWrite.READ)
                .packages(GitHubAppPermissionReadWrite.READ)
                .pages(GitHubAppPermissionReadWrite.READ)
                .pullRequests(GitHubAppPermissionReadWrite.READ)
                .repositoryCustomProperties(GitHubAppPermissionReadWrite.READ)
                .repositoryHooks(GitHubAppPermissionReadWrite.READ)
                .repositoryProjects(GitHubAppPermissionReadWriteAdmin.READ)
                .secretScanningAlerts(GitHubAppPermissionReadWrite.READ)
                .secrets(GitHubAppPermissionReadWrite.READ)
                .securityEvents(GitHubAppPermissionReadWrite.READ)
                .singleFile(GitHubAppPermissionReadWrite.READ)
                .statuses(GitHubAppPermissionReadWrite.READ)
                .vulnerabilityAlerts(GitHubAppPermissionReadWrite.READ)
                .workflows(GitHubAppPermissionWrite.WRITE)
                .customPropertiesForOrganizations(GitHubAppPermissionReadWrite.READ)
                .members(GitHubAppPermissionReadWrite.READ)
                .organizationAdministration(GitHubAppPermissionReadWrite.READ)
                .organizationCustomRoles(GitHubAppPermissionReadWrite.READ)
                .organizationCustomOrgRoles(GitHubAppPermissionReadWrite.READ)
                .organizationCustomProperties(GitHubAppPermissionReadWriteAdmin.READ)
                .organizationCopilotSeatManagement(GitHubAppPermissionReadWrite.READ)
                .organizationCopilotAgentSettings(GitHubAppPermissionReadWrite.READ)
                .organizationCopilotRequests(GitHubAppPermissionRead.READ)
                .organizationExternalPropertiesForRepos(GitHubAppPermissionReadWriteAdmin.READ)
                .organizationAnnouncementBanners(GitHubAppPermissionReadWrite.READ)
                .organizationEvents(GitHubAppPermissionRead.READ)
                .organizationHooks(GitHubAppPermissionReadWrite.READ)
                .organizationPersonalAccessTokens(GitHubAppPermissionReadWrite.READ)
                .organizationPersonalAccessTokenRequests(GitHubAppPermissionReadWrite.READ)
                .organizationPlan(GitHubAppPermissionRead.READ)
                .organizationProjects(GitHubAppPermissionReadWriteAdmin.READ)
                .organizationPackages(GitHubAppPermissionReadWrite.READ)
                .organizationSecrets(GitHubAppPermissionReadWrite.READ)
                .organizationSelfHostedRunners(GitHubAppPermissionReadWrite.READ)
                .organizationUserBlocking(GitHubAppPermissionReadWrite.READ)
                .emailAddresses(GitHubAppPermissionReadWrite.READ)
                .followers(GitHubAppPermissionReadWrite.READ)
                .gitSshKeys(GitHubAppPermissionReadWrite.READ)
                .gpgKeys(GitHubAppPermissionReadWrite.READ)
                .interactionLimits(GitHubAppPermissionReadWrite.READ)
                .profile(GitHubAppPermissionWrite.WRITE)
                .starring(GitHubAppPermissionReadWrite.READ)
                .enterpriseCustomPropertiesForOrganizations(GitHubAppPermissionReadWriteAdmin.READ)
                .enterpriseAdministration(GitHubAppPermissionReadWrite.READ)
                .enterpriseOrganizationInstallations(GitHubAppPermissionReadWrite.READ)
                .enterpriseOrganizationInstallationRepositories(GitHubAppPermissionReadWrite.READ)
                .enterpriseCustomProperties(GitHubAppPermissionReadWrite.READ)
                .build();
    }

    public static GitHubAttestation attestation() {
        return GitHubAttestationBuilder.builder()
                .repositoryId(3_000_000_000L)
                .bundleUrl("bundle_url")
                .initiator("initiator")
                .build();
    }

    public static GitHubAttestationDigestItem attestationDigestItem() {
        return GitHubAttestationDigestItemBuilder.builder()
                .repositoryId(3_000_000_000L)
                .bundleUrl("bundle_url")
                .build();
    }

    public static GitHubAttestations attestations() {
        return GitHubAttestationsBuilder.builder()
                .attestations(List.of(attestation()))
                .build();
    }

    public static GitHubAttestationsBulk attestationsBulk() {
        return GitHubAttestationsBulkBuilder.builder()
                .attestationsSubjectDigests(Map.of("key", List.of(attestationDigestItem())))
                .pageInfo(attestationsPageInfo())
                .build();
    }

    public static GitHubAttestationsPageInfo attestationsPageInfo() {
        return GitHubAttestationsPageInfoBuilder.builder()
                .hasNext(true)
                .hasPrevious(true)
                .next("next")
                .previous("previous")
                .build();
    }

    public static GitHubAuditLogEvent auditLogEvent() {
        return GitHubAuditLogEventBuilder.builder()
                .timestamp(Instant.ofEpochMilli(1767225600000L))
                .action("action")
                .active(true)
                .activeWas(true)
                .actor("actor")
                .actorId(3_000_000_000L)
                .actorLocation(auditLogEventActorLocation())
                .data(Map.of("key", "value"))
                .orgId(3_000_000_000L)
                .userId(3_000_000_000L)
                .businessId(3_000_000_000L)
                .blockedUser("blocked_user")
                .business("business")
                .config(List.of(Map.of("key", "value")))
                .configWas(List.of(Map.of("key", "value")))
                .contentType("content_type")
                .operationType("operation_type")
                .createdAt(3_000_000_000L)
                .deployKeyFingerprint("deploy_key_fingerprint")
                .documentId("_document_id")
                .emoji("emoji")
                .events(List.of(Map.of("key", "value")))
                .eventsWere(List.of(Map.of("key", "value")))
                .explanation("explanation")
                .fingerprint("fingerprint")
                .hookId(3_000_000_000L)
                .limitedAvailability(true)
                .message("message")
                .name("name")
                .oldUser("old_user")
                .opensshPublicKey("openssh_public_key")
                .org("org")
                .previousVisibility("previous_visibility")
                .readOnly(true)
                .repo("repo")
                .repository("repository")
                .repositoryPublic(true)
                .targetLogin("target_login")
                .team("team")
                .transportProtocol(1)
                .transportProtocolName("transport_protocol_name")
                .user("user")
                .visibility("visibility")
                .build();
    }

    public static GitHubAuditLogEventActorLocation auditLogEventActorLocation() {
        return GitHubAuditLogEventActorLocationBuilder.builder()
                .countryName("country_name")
                .build();
    }

    public static GitHubAuthorization authorization() {
        return GitHubAuthorizationBuilder.builder()
                .id(3_000_000_000L)
                .url("url")
                .scopes(List.of("scope"))
                .token("token")
                .tokenLastEight("token_last_eight")
                .hashedToken("hashed_token")
                .app(authorizationApp())
                .note("note")
                .noteUrl("note_url")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .fingerprint("fingerprint")
                .user(simpleUser())
                .installation(scopedInstallation())
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubAuthorizationApp authorizationApp() {
        return GitHubAuthorizationAppBuilder.builder()
                .clientId("client_id")
                .name("name")
                .url("url")
                .build();
    }

    public static GitHubAutoMerge autoMerge() {
        return GitHubAutoMergeBuilder.builder()
                .enabledBy(simpleUser())
                .mergeMethod(GitHubAutoMergeMethod.MERGE)
                .commitTitle("commit_title")
                .commitMessage("commit_message")
                .build();
    }

    public static GitHubBaseGist baseGist() {
        return GitHubBaseGistBuilder.builder()
                .url("url")
                .forksUrl("forks_url")
                .commitsUrl("commits_url")
                .id("id")
                .nodeId("node_id")
                .gitPullUrl("git_pull_url")
                .gitPushUrl("git_push_url")
                .htmlUrl("html_url")
                .files(Map.of("key", baseGistFile()))
                .isPublic(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("description")
                .comments(1)
                .commentsEnabled(true)
                .commentsUrl("comments_url")
                .owner(simpleUser())
                .truncated(true)
                .build();
    }

    public static GitHubBaseGistFile baseGistFile() {
        return GitHubBaseGistFileBuilder.builder()
                .filename("filename")
                .type("type")
                .language("language")
                .rawUrl("raw_url")
                .size(3_000_000_000L)
                .encoding("encoding")
                .build();
    }

    public static GitHubBypassResponse bypassResponse() {
        return GitHubBypassResponseBuilder.builder()
                .id(3_000_000_000L)
                .reviewer(bypassResponseReviewer())
                .status(GitHubBypassResponseStatus.APPROVED)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubBypassResponseReviewer bypassResponseReviewer() {
        return GitHubBypassResponseReviewerBuilder.builder()
                .actorId(3_000_000_000L)
                .actorName("actor_name")
                .build();
    }

    public static GitHubCodeOfConduct codeOfConduct() {
        return GitHubCodeOfConductBuilder.builder()
                .key("contributor_covenant")
                .name("Contributor Covenant")
                .url("https://api.github.com/codes_of_conduct/contributor_covenant")
                .body(
                        "# Contributor Covenant Code of Conduct\n\n## Our Pledge\n\nIn the interest of fostering an open and welcoming environment, we as contributors and maintainers pledge to making participation in our project and our community a harassment-free experience for everyone, regardless of age, body size, disability, ethnicity, gender identity and expression, level of experience, nationality, personal appearance, race, religion, or sexual identity and orientation.\n\n## Our Standards\n\nExamples of behavior that contributes to creating a positive environment include:\n\n* Using welcoming and inclusive language\n* Being respectful of differing viewpoints and experiences\n* Gracefully accepting constructive criticism\n* Focusing on what is best for the community\n* Showing empathy towards other community members\n\nExamples of unacceptable behavior by participants include:\n\n* The use of sexualized language or imagery and unwelcome sexual attention or advances\n* Trolling, insulting/derogatory comments, and personal or political attacks\n* Public or private harassment\n* Publishing others' private information, such as a physical or electronic address, without explicit permission\n* Other conduct which could reasonably be considered inappropriate in a professional setting\n\n## Our Responsibilities\n\nProject maintainers are responsible for clarifying the standards of acceptable behavior and are expected to take appropriate and fair corrective action in response\n                  to any instances of unacceptable behavior.\n\nProject maintainers have the right and responsibility to remove, edit, or reject comments, commits, code, wiki edits, issues, and other contributions that are not aligned to this Code of Conduct, or to ban temporarily or permanently any contributor for other behaviors that they deem inappropriate, threatening, offensive, or harmful.\n\n## Scope\n\nThis Code of Conduct applies both within project spaces and in public spaces when an individual is representing the project or its community. Examples of representing a project or community include using an official project e-mail address,\n                  posting via an official social media account, or acting as an appointed representative at an online or offline event. Representation of a project may be further defined and clarified by project maintainers.\n\n## Enforcement\n\nInstances of abusive, harassing, or otherwise unacceptable behavior may be reported by contacting the project team at [EMAIL]. The project team will review and investigate all complaints, and will respond in a way that it deems appropriate to the circumstances. The project team is obligated to maintain confidentiality with regard to the reporter of an incident. Further details of specific enforcement policies may be posted separately.\n\nProject maintainers who do not follow or enforce the Code of Conduct in good faith may face temporary or permanent repercussions as determined by other members of the project's leadership.\n\n## Attribution\n\nThis Code of Conduct is adapted from the [Contributor Covenant](http://contributor-covenant.org), version 1.4, available at [http://contributor-covenant.org/version/1/4](http://contributor-covenant.org/version/1/4/).\n")
                .htmlUrl("html_url")
                .build();
    }

    public static GitHubCodeOfConductSimple codeOfConductSimple() {
        return GitHubCodeOfConductSimpleBuilder.builder()
                .url("https://api.github.com/repos/github/docs/community/code_of_conduct")
                .key("citizen_code_of_conduct")
                .name("Citizen Code of Conduct")
                .htmlUrl("https://github.com/github/docs/blob/main/CODE_OF_CONDUCT.md")
                .build();
    }

    public static GitHubCodeSearchIndexStatus codeSearchIndexStatus() {
        return GitHubCodeSearchIndexStatusBuilder.builder()
                .lexicalSearchOk(true)
                .lexicalCommitSha("lexical_commit_sha")
                .build();
    }

    public static GitHubCommit commit() {
        return GitHubCommitBuilder.builder()
                .url(
                        "https://api.github.com/repos/octocat/Hello-World/commits/6dcb09b5b57875f334f61aebed695e2e4193db5e")
                .sha("6dcb09b5b57875f334f61aebed695e2e4193db5e")
                .nodeId("MDY6Q29tbWl0NmRjYjA5YjViNTc4NzVmMzM0ZjYxYWViZWQ2OTVlMmU0MTkzZGI1ZQ==")
                .htmlUrl("https://github.com/octocat/Hello-World/commit/6dcb09b5b57875f334f61aebed695e2e4193db5e")
                .commentsUrl(
                        "https://api.github.com/repos/octocat/Hello-World/commits/6dcb09b5b57875f334f61aebed695e2e4193db5e/comments")
                .commit(commitDetail())
                .author(simpleUser())
                .committer(simpleUser())
                .parents(List.of(commitParent()))
                .stats(commitStats())
                .files(List.of(diffEntry()))
                .build();
    }

    public static GitHubCommitComment commitComment() {
        return GitHubCommitCommentBuilder.builder()
                .htmlUrl("html_url")
                .url("url")
                .id(3_000_000_000L)
                .nodeId("node_id")
                .body("body")
                .path("path")
                .position(1)
                .line(1)
                .commitId("commit_id")
                .user(simpleUser())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .authorAssociation(GitHubAuthorAssociation.COLLABORATOR)
                .reactions(reactionRollup())
                .build();
    }

    public static GitHubCommitDetail commitDetail() {
        return GitHubCommitDetailBuilder.builder()
                .url(
                        "https://api.github.com/repos/octocat/Hello-World/commits/6dcb09b5b57875f334f61aebed695e2e4193db5e")
                .author(gitUser())
                .committer(gitUser())
                .message("Fix all the bugs")
                .commentCount(1)
                .tree(commitTree())
                .verification(verification())
                .build();
    }

    public static GitHubCommitParent commitParent() {
        return GitHubCommitParentBuilder.builder()
                .sha("7638417db6d59f3c431d3e1f261cc637155684cd")
                .url(
                        "https://api.github.com/repos/octocat/Hello-World/commits/7638417db6d59f3c431d3e1f261cc637155684cd")
                .htmlUrl("https://github.com/octocat/Hello-World/commit/7638417db6d59f3c431d3e1f261cc637155684cd")
                .build();
    }

    public static GitHubCommitStats commitStats() {
        return GitHubCommitStatsBuilder.builder()
                .additions(1)
                .deletions(1)
                .total(1)
                .build();
    }

    public static GitHubCommitTree commitTree() {
        return GitHubCommitTreeBuilder.builder()
                .sha("827efc6d56897b048c772eb4087f854f46256132")
                .url("https://api.github.com/repos/octocat/Hello-World/tree/827efc6d56897b048c772eb4087f854f46256132")
                .build();
    }

    public static GitHubCustomProperty customProperty() {
        return GitHubCustomPropertyBuilder.builder()
                .propertyName("property_name")
                .url("url")
                .sourceType(GitHubCustomPropertySourceType.ORGANIZATION)
                .valueType(GitHubCustomPropertyValueType.STRING)
                .required(true)
                .defaultValue(GitHubCustomPropertyDefaultValue.of("text"))
                .description("description")
                .allowedValues(List.of("allowed_value"))
                .valuesEditableBy(GitHubCustomPropertyValuesEditableBy.ORG_ACTORS)
                .regex("^[a-z0-9-]+$")
                .requireExplicitValues(true)
                .build();
    }

    public static GitHubCustomPropertyBatchItemPayload customPropertyBatchItemPayload() {
        return GitHubCustomPropertyBatchItemPayloadBuilder.builder()
                .propertyName("property_name")
                .valueType(GitHubCustomPropertyValueType.STRING)
                .required(true)
                .defaultValue(OptionalNull.of(GitHubCustomPropertyDefaultValue.of("text")))
                .description(OptionalNull.of("description"))
                .allowedValues(OptionalNull.of(List.of("allowed_value")))
                .valuesEditableBy(OptionalNull.of(GitHubCustomPropertyValuesEditableBy.ORG_ACTORS))
                .regex(OptionalNull.of("^[a-z0-9-]+$"))
                .requireExplicitValues(true)
                .build();
    }

    public static GitHubCustomPropertySetPayload customPropertySetPayload() {
        return GitHubCustomPropertySetPayloadBuilder.builder()
                .valueType(GitHubCustomPropertyValueType.STRING)
                .required(true)
                .defaultValue(OptionalNull.of(GitHubCustomPropertyDefaultValue.of("text")))
                .description(OptionalNull.of("description"))
                .allowedValues(OptionalNull.of(List.of("allowed_value")))
                .valuesEditableBy(OptionalNull.of(GitHubCustomPropertyValuesEditableBy.ORG_ACTORS))
                .regex(OptionalNull.of("^[a-z0-9-]+$"))
                .requireExplicitValues(true)
                .build();
    }

    public static GitHubCustomPropertyValue customPropertyValue() {
        return GitHubCustomPropertyValueBuilder.builder()
                .propertyName("property_name")
                .value(OptionalNull.of(GitHubCustomPropertyValueValue.of("text")))
                .build();
    }

    public static GitHubCvssScore cvssScore() {
        return GitHubCvssScoreBuilder.builder()
                .vectorString("vector_string")
                .score(1.5)
                .build();
    }

    public static GitHubCvssSeverities cvssSeverities() {
        return GitHubCvssSeveritiesBuilder.builder()
                .cvssV3(cvssScore())
                .cvssV4(cvssScore())
                .build();
    }

    public static GitHubDeleteAttestationsBulkPayload deleteAttestationsBulkPayload() {
        return GitHubDeleteAttestationsBulkPayloadBuilder.builder()
                .subjectDigests(List.of("subject_digest"))
                .build();
    }

    public static GitHubDeployment deployment() {
        return GitHubDeploymentBuilder.builder()
                .url("https://api.github.com/repos/octocat/example/deployments/1")
                .id(3_000_000_000L)
                .nodeId("MDEwOkRlcGxveW1lbnQx")
                .sha("a84d88e7554fc1fa21bcbc4efae3c782a70d2b9d")
                .ref("topic-branch")
                .task("deploy")
                .payload(GitHubDeploymentPayloadValue.of(Map.of("key", "value")))
                .originalEnvironment("staging")
                .environment("production")
                .description("Deploy request from hubot")
                .creator(simpleUser())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .statusesUrl("https://api.github.com/repos/octocat/example/deployments/1/statuses")
                .repositoryUrl("https://api.github.com/repos/octocat/example")
                .transientEnvironment(true)
                .productionEnvironment(true)
                .performedViaGithubApp(integration())
                .build();
    }

    public static GitHubDiffEntry diffEntry() {
        return GitHubDiffEntryBuilder.builder()
                .sha("bbcd538c8e72b8c175046e27cc8f907076331401")
                .filename("file1.txt")
                .status(GitHubDiffEntryStatus.ADDED)
                .additions(1)
                .deletions(1)
                .changes(1)
                .blobUrl(
                        "https://github.com/octocat/Hello-World/blob/6dcb09b5b57875f334f61aebed695e2e4193db5e/file1.txt")
                .rawUrl("https://github.com/octocat/Hello-World/raw/6dcb09b5b57875f334f61aebed695e2e4193db5e/file1.txt")
                .contentsUrl(
                        "https://api.github.com/repos/octocat/Hello-World/contents/file1.txt?ref=6dcb09b5b57875f334f61aebed695e2e4193db5e")
                .patch("@@ -132,7 +132,7 @@ module Test @@ -1000,7 +1000,7 @@ module Test")
                .previousFilename("file.txt")
                .build();
    }

    public static GitHubDismissalRequestResponse dismissalRequestResponse() {
        return GitHubDismissalRequestResponseBuilder.builder()
                .id(3_000_000_000L)
                .reviewer(dismissalRequestResponseReviewer())
                .message("message")
                .status(GitHubDismissalRequestResponseStatus.APPROVED)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubDismissalRequestResponseReviewer dismissalRequestResponseReviewer() {
        return GitHubDismissalRequestResponseReviewerBuilder.builder()
                .actorId(3_000_000_000L)
                .actorName("actor_name")
                .build();
    }

    public static GitHubEnterprise enterprise() {
        return GitHubEnterpriseBuilder.builder()
                .description("description")
                .htmlUrl("https://github.com/enterprises/octo-business")
                .websiteUrl("website_url")
                .id(3_000_000_000L)
                .nodeId("MDEwOlJlcG9zaXRvcnkxMjk2MjY5")
                .name("Octo Business")
                .slug("octo-business")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .avatarUrl("avatar_url")
                .build();
    }

    public static GitHubEnterpriseRulesetConditionsOrganizationIdTarget
            enterpriseRulesetConditionsOrganizationIdTarget() {
        return GitHubEnterpriseRulesetConditionsOrganizationIdTargetBuilder.builder()
                .organizationId(enterpriseRulesetConditionsOrganizationIdTargetOrganizationId())
                .build();
    }

    public static GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationId
            enterpriseRulesetConditionsOrganizationIdTargetOrganizationId() {
        return GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationIdBuilder.builder()
                .organizationIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubEnterpriseRulesetConditionsOrganizationNameTarget
            enterpriseRulesetConditionsOrganizationNameTarget() {
        return GitHubEnterpriseRulesetConditionsOrganizationNameTargetBuilder.builder()
                .organizationName(enterpriseRulesetConditionsOrganizationNameTargetOrganizationName())
                .build();
    }

    public static GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationName
            enterpriseRulesetConditionsOrganizationNameTargetOrganizationName() {
        return GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationNameBuilder.builder()
                .include(List.of("include"))
                .exclude(List.of("exclude"))
                .build();
    }

    public static GitHubEnterpriseRulesetConditionsOrganizationPropertySpec
            enterpriseRulesetConditionsOrganizationPropertySpec() {
        return GitHubEnterpriseRulesetConditionsOrganizationPropertySpecBuilder.builder()
                .name("name")
                .propertyValues(List.of("property_value"))
                .build();
    }

    public static GitHubEnterpriseRulesetConditionsOrganizationPropertyTarget
            enterpriseRulesetConditionsOrganizationPropertyTarget() {
        return GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetBuilder.builder()
                .organizationProperty(enterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty())
                .build();
    }

    public static GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty
            enterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty() {
        return GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationPropertyBuilder.builder()
                .include(List.of(enterpriseRulesetConditionsOrganizationPropertySpec()))
                .exclude(List.of(enterpriseRulesetConditionsOrganizationPropertySpec()))
                .build();
    }

    public static GitHubEnterpriseTeam enterpriseTeam() {
        return GitHubEnterpriseTeamBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .description("description")
                .slug("slug")
                .url("url")
                .syncToOrganizations("disabled | all")
                .organizationSelectionType("disabled | selected | all")
                .groupId("62ab9291-fae2-468e-974b-7e45096d5021")
                .groupName("Justice League")
                .htmlUrl("https://github.com/enterprises/dc/teams/justice-league")
                .membersUrl("members_url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .notificationSetting(GitHubEnterpriseTeamNotificationSetting.NOTIFICATIONS_ENABLED)
                .build();
    }

    public static GitHubFullRepository fullRepository() {
        return GitHubFullRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDEwOlJlcG9zaXRvcnkxMjk2MjY5")
                .name("Hello-World")
                .fullName("octocat/Hello-World")
                .owner(simpleUser())
                .isPrivate(true)
                .htmlUrl("https://github.com/octocat/Hello-World")
                .description("This your first repo!")
                .fork(true)
                .url("https://api.github.com/repos/octocat/Hello-World")
                .archiveUrl("http://api.github.com/repos/octocat/Hello-World/{archive_format}{/ref}")
                .assigneesUrl("http://api.github.com/repos/octocat/Hello-World/assignees{/user}")
                .blobsUrl("http://api.github.com/repos/octocat/Hello-World/git/blobs{/sha}")
                .branchesUrl("http://api.github.com/repos/octocat/Hello-World/branches{/branch}")
                .collaboratorsUrl("http://api.github.com/repos/octocat/Hello-World/collaborators{/collaborator}")
                .commentsUrl("http://api.github.com/repos/octocat/Hello-World/comments{/number}")
                .commitsUrl("http://api.github.com/repos/octocat/Hello-World/commits{/sha}")
                .compareUrl("http://api.github.com/repos/octocat/Hello-World/compare/{base}...{head}")
                .contentsUrl("http://api.github.com/repos/octocat/Hello-World/contents/{+path}")
                .contributorsUrl("http://api.github.com/repos/octocat/Hello-World/contributors")
                .deploymentsUrl("http://api.github.com/repos/octocat/Hello-World/deployments")
                .downloadsUrl("http://api.github.com/repos/octocat/Hello-World/downloads")
                .eventsUrl("http://api.github.com/repos/octocat/Hello-World/events")
                .forksUrl("http://api.github.com/repos/octocat/Hello-World/forks")
                .gitCommitsUrl("http://api.github.com/repos/octocat/Hello-World/git/commits{/sha}")
                .gitRefsUrl("http://api.github.com/repos/octocat/Hello-World/git/refs{/sha}")
                .gitTagsUrl("http://api.github.com/repos/octocat/Hello-World/git/tags{/sha}")
                .gitUrl("git:github.com/octocat/Hello-World.git")
                .issueCommentUrl("http://api.github.com/repos/octocat/Hello-World/issues/comments{/number}")
                .issueEventsUrl("http://api.github.com/repos/octocat/Hello-World/issues/events{/number}")
                .issuesUrl("http://api.github.com/repos/octocat/Hello-World/issues{/number}")
                .keysUrl("http://api.github.com/repos/octocat/Hello-World/keys{/key_id}")
                .labelsUrl("http://api.github.com/repos/octocat/Hello-World/labels{/name}")
                .languagesUrl("http://api.github.com/repos/octocat/Hello-World/languages")
                .mergesUrl("http://api.github.com/repos/octocat/Hello-World/merges")
                .milestonesUrl("http://api.github.com/repos/octocat/Hello-World/milestones{/number}")
                .notificationsUrl(
                        "http://api.github.com/repos/octocat/Hello-World/notifications{?since,all,participating}")
                .pullsUrl("http://api.github.com/repos/octocat/Hello-World/pulls{/number}")
                .releasesUrl("http://api.github.com/repos/octocat/Hello-World/releases{/id}")
                .sshUrl("git@github.com:octocat/Hello-World.git")
                .stargazersUrl("http://api.github.com/repos/octocat/Hello-World/stargazers")
                .statusesUrl("http://api.github.com/repos/octocat/Hello-World/statuses/{sha}")
                .subscribersUrl("http://api.github.com/repos/octocat/Hello-World/subscribers")
                .subscriptionUrl("http://api.github.com/repos/octocat/Hello-World/subscription")
                .tagsUrl("http://api.github.com/repos/octocat/Hello-World/tags")
                .teamsUrl("http://api.github.com/repos/octocat/Hello-World/teams")
                .treesUrl("http://api.github.com/repos/octocat/Hello-World/git/trees{/sha}")
                .cloneUrl("https://github.com/octocat/Hello-World.git")
                .mirrorUrl("git:git.example.com/octocat/Hello-World")
                .hooksUrl("http://api.github.com/repos/octocat/Hello-World/hooks")
                .svnUrl("https://svn.github.com/octocat/Hello-World")
                .homepage("https://github.com")
                .language("language")
                .forksCount(1)
                .stargazersCount(1)
                .watchersCount(1)
                .size(3_000_000_000L)
                .defaultBranch("master")
                .openIssuesCount(1)
                .isTemplate(true)
                .topics(List.of("topic"))
                .hasIssues(true)
                .hasProjects(true)
                .hasWiki(true)
                .hasPages(true)
                .hasDiscussions(true)
                .hasPullRequests(true)
                .pullRequestCreationPolicy(GitHubPullRequestCreationPolicy.ALL)
                .archived(true)
                .disabled(true)
                .visibility(GitHubRepositoryVisibility.PUBLIC)
                .pushedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .permissions(repositoryPermissions())
                .allowRebaseMerge(true)
                .templateRepository(repository())
                .tempCloneToken("temp_clone_token")
                .allowSquashMerge(true)
                .allowAutoMerge(true)
                .deleteBranchOnMerge(true)
                .allowMergeCommit(true)
                .allowUpdateBranch(true)
                .squashMergeCommitTitle(GitHubSquashMergeCommitTitle.PR_TITLE)
                .squashMergeCommitMessage(GitHubSquashMergeCommitMessage.PR_BODY)
                .mergeCommitTitle(GitHubMergeCommitTitle.PR_TITLE)
                .mergeCommitMessage(GitHubMergeCommitMessage.PR_BODY)
                .allowForking(true)
                .webCommitSignoffRequired(true)
                .subscribersCount(1)
                .networkCount(1)
                .license(licenseSimple())
                .organization(simpleUser())
                .parent(repository())
                .source(repository())
                .forks(1)
                .masterBranch("master_branch")
                .openIssues(1)
                .watchers(1)
                .anonymousAccessEnabled(true)
                .codeOfConduct(codeOfConductSimple())
                .securityAndAnalysis(securityAndAnalysis())
                .customProperties(Map.of("key", "value"))
                .build();
    }

    public static GitHubGitUser gitUser() {
        return GitHubGitUserBuilder.builder()
                .name("\"Chris Wanstrath\"")
                .email("\"chris@ozmm.org\"")
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubHookDelivery hookDelivery() {
        return GitHubHookDeliveryBuilder.builder()
                .id(3_000_000_000L)
                .guid("58474f00-b361-11eb-836d-0e4f3503ccbe")
                .deliveredAt(Instant.parse("2026-01-01T00:00:00Z"))
                .redelivery(true)
                .duration(1.5)
                .status("failed to connect")
                .statusCode(1)
                .event("issues")
                .action("opened")
                .installationId(3_000_000_000L)
                .repositoryId(3_000_000_000L)
                .throttledAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("https://www.example.com")
                .request(hookDeliveryMessage())
                .response(hookDeliveryResponseMessage())
                .build();
    }

    public static GitHubHookDeliveryItem hookDeliveryItem() {
        return GitHubHookDeliveryItemBuilder.builder()
                .id(3_000_000_000L)
                .guid("58474f00-b361-11eb-836d-0e4f3503ccbe")
                .deliveredAt(Instant.parse("2026-01-01T00:00:00Z"))
                .redelivery(true)
                .duration(1.5)
                .status("failed to connect")
                .statusCode(1)
                .event("issues")
                .action("opened")
                .installationId(3_000_000_000L)
                .repositoryId(3_000_000_000L)
                .throttledAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubHookDeliveryMessage hookDeliveryMessage() {
        return GitHubHookDeliveryMessageBuilder.builder()
                .headers(Map.of("key", "value"))
                .payload(Map.of("key", "value"))
                .build();
    }

    public static GitHubHookDeliveryResponseMessage hookDeliveryResponseMessage() {
        return GitHubHookDeliveryResponseMessageBuilder.builder()
                .headers(Map.of("key", "value"))
                .payload("payload")
                .build();
    }

    public static GitHubInstallation installation() {
        return GitHubInstallationBuilder.builder()
                .id(3_000_000_000L)
                .account(simpleUser())
                .repositorySelection(GitHubInstallationRepositorySelection.ALL)
                .accessTokensUrl("https://api.github.com/app/installations/1/access_tokens")
                .repositoriesUrl("https://api.github.com/installation/repositories")
                .htmlUrl("https://github.com/organizations/github/settings/installations/1")
                .appId(3_000_000_000L)
                .clientId("Iv1.ab1112223334445c")
                .targetId(3_000_000_000L)
                .targetType("Organization")
                .permissions(appPermissions())
                .events(List.of("event"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .singleFileName("config.yaml")
                .hasMultipleSingleFiles(true)
                .singleFilePaths(List.of("single_file_path"))
                .appSlug("github-actions")
                .suspendedBy(simpleUser())
                .suspendedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .contactEmail("\"test_13f1e99741e3e004@d7e1eb0bc0a1ba12.com\"")
                .build();
    }

    public static GitHubIntegration integration() {
        return GitHubIntegrationBuilder.builder()
                .id(3_000_000_000L)
                .slug("probot-owners")
                .nodeId("MDExOkludGVncmF0aW9uMQ==")
                .clientId("\"Iv1.25b5d1e65ffc4022\"")
                .owner(simpleUser())
                .name("Probot Owners")
                .description("The description of the app.")
                .externalUrl("https://example.com")
                .htmlUrl("https://github.com/apps/super-ci")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .permissions(integrationPermissions())
                .events(List.of("event"))
                .installationsCount(1)
                .build();
    }

    public static GitHubIntegrationPermissions integrationPermissions() {
        return GitHubIntegrationPermissionsBuilder.builder()
                .issues("issues")
                .checks("checks")
                .metadata("metadata")
                .contents("contents")
                .deployments("deployments")
                .additionalProperties(Map.of())
                .build();
    }

    public static GitHubIssue issue() {
        return GitHubIssueBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .url("https://api.github.com/repositories/42/issues/1")
                .repositoryUrl("repository_url")
                .labelsUrl("labels_url")
                .commentsUrl("comments_url")
                .eventsUrl("events_url")
                .htmlUrl("html_url")
                .number(1)
                .state(GitHubIssueState.OPEN)
                .status(issueStatus())
                .stateReason(GitHubIssueStateReason.COMPLETED)
                .title("Widget creation fails in Safari on OS X 10.8")
                .body(
                        "It looks like the new widget form is broken on Safari. When I try and create the widget, Safari crashes. This is reproducible on 10.8, but not 10.9. Maybe a browser bug?")
                .user(simpleUser())
                .labels(List.of(issueLabel()))
                .assignees(List.of(simpleUser()))
                .milestone(milestone())
                .locked(true)
                .activeLockReason("active_lock_reason")
                .comments(1)
                .pullRequest(issuePullRequest())
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .draft(true)
                .closedBy(simpleUser())
                .bodyHtml("body_html")
                .bodyText("body_text")
                .timelineUrl("timeline_url")
                .type(issueType())
                .repository(repository())
                .performedViaGithubApp(integration())
                .authorAssociation(GitHubAuthorAssociation.COLLABORATOR)
                .reactions(reactionRollup())
                .subIssuesSummary(subIssuesSummary())
                .parentIssueUrl("parent_issue_url")
                .pinnedComment(issueComment())
                .issueDependenciesSummary(issueDependenciesSummary())
                .issueFieldValues(List.of(issueFieldValue()))
                .build();
    }

    public static GitHubIssueComment issueComment() {
        return GitHubIssueCommentBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .url("https://api.github.com/repositories/42/issues/comments/1")
                .body("What version of Safari were you using when you observed this bug?")
                .bodyText("body_text")
                .bodyHtml("body_html")
                .htmlUrl("html_url")
                .user(simpleUser())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .issueUrl("issue_url")
                .authorAssociation(GitHubAuthorAssociation.COLLABORATOR)
                .performedViaGithubApp(integration())
                .reactions(reactionRollup())
                .pin(issueCommentPinnedComment())
                .minimized(issueCommentMinimized())
                .build();
    }

    public static GitHubIssueCommentMinimized issueCommentMinimized() {
        return GitHubIssueCommentMinimizedBuilder.builder()
                .reason("low-quality")
                .build();
    }

    public static GitHubIssueCommentPinnedComment issueCommentPinnedComment() {
        return GitHubIssueCommentPinnedCommentBuilder.builder()
                .pinnedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .pinnedBy(simpleUser())
                .build();
    }

    public static GitHubIssueDependenciesSummary issueDependenciesSummary() {
        return GitHubIssueDependenciesSummaryBuilder.builder()
                .blockedBy(1)
                .blocking(1)
                .totalBlockedBy(1)
                .totalBlocking(1)
                .build();
    }

    public static GitHubIssueFieldValue issueFieldValue() {
        return GitHubIssueFieldValueBuilder.builder()
                .issueFieldId(3_000_000_000L)
                .issueFieldName("Priority")
                .nodeId("IFT_GDKND")
                .dataType(GitHubIssueFieldDataType.TEXT)
                .value(GitHubIssueFieldValueValue.of("text"))
                .singleSelectOption(issueFieldValueSelectOption())
                .multiSelectOptions(List.of(issueFieldValueSelectOption()))
                .build();
    }

    public static GitHubIssueFieldValueSelectOption issueFieldValueSelectOption() {
        return GitHubIssueFieldValueSelectOptionBuilder.builder()
                .id(3_000_000_000L)
                .name("High")
                .color("red")
                .build();
    }

    public static GitHubIssueLabel issueLabel() {
        return GitHubIssueLabelBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .url("url")
                .name("name")
                .description("description")
                .color("color")
                .isDefault(true)
                .archivedBy(simpleUser())
                .build();
    }

    public static GitHubIssuePullRequest issuePullRequest() {
        return GitHubIssuePullRequestBuilder.builder()
                .mergedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .diffUrl("diff_url")
                .htmlUrl("html_url")
                .patchUrl("patch_url")
                .url("url")
                .build();
    }

    public static GitHubIssueStatus issueStatus() {
        return GitHubIssueStatusBuilder.builder()
                .id(3_000_000_000L)
                .name("In progress")
                .category("started")
                .build();
    }

    public static GitHubIssueType issueType() {
        return GitHubIssueTypeBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .name("name")
                .description("description")
                .color(GitHubIssueTypeColor.GRAY)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .isEnabled(true)
                .build();
    }

    public static GitHubIssueTypeRequest issueTypeRequest() {
        return GitHubIssueTypeRequestBuilder.builder()
                .name("name")
                .isEnabled(true)
                .description(OptionalNull.of("description"))
                .color(OptionalNull.of(GitHubIssueTypeColor.GRAY))
                .build();
    }

    public static GitHubLabel label() {
        return GitHubLabelBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDU6TGFiZWwyMDgwNDU5NDY=")
                .url("https://api.github.com/repositories/42/labels/bug")
                .name("bug")
                .description("Something isn't working")
                .color("FFFFFF")
                .isDefault(true)
                .archivedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .archivedBy(simpleUser())
                .build();
    }

    public static GitHubLicenseSimple licenseSimple() {
        return GitHubLicenseSimpleBuilder.builder()
                .key("mit")
                .name("MIT License")
                .url("https://api.github.com/licenses/mit")
                .spdxId("MIT")
                .nodeId("MDc6TGljZW5zZW1pdA==")
                .htmlUrl("html_url")
                .build();
    }

    public static GitHubLink link() {
        return GitHubLinkBuilder.builder().href("href").build();
    }

    public static GitHubListAttestationsBulkPayload listAttestationsBulkPayload() {
        return GitHubListAttestationsBulkPayloadBuilder.builder()
                .subjectDigests(List.of("subject_digest"))
                .predicateType("predicate_type")
                .build();
    }

    public static GitHubListAttestationsFilter listAttestationsFilter() {
        return GitHubListAttestationsFilterBuilder.builder()
                .predicateType("predicate_type")
                .build();
    }

    public static GitHubListWebhookDeliveriesFilter listWebhookDeliveriesFilter() {
        return GitHubListWebhookDeliveriesFilterBuilder.builder()
                .status(GitHubWebhookDeliveryStatus.SUCCESS)
                .build();
    }

    public static GitHubMilestone milestone() {
        return GitHubMilestoneBuilder.builder()
                .url("https://api.github.com/repos/octocat/Hello-World/milestones/1")
                .htmlUrl("https://github.com/octocat/Hello-World/milestones/v1.0")
                .labelsUrl("https://api.github.com/repos/octocat/Hello-World/milestones/1/labels")
                .id(3_000_000_000L)
                .nodeId("MDk6TWlsZXN0b25lMTAwMjYwNA==")
                .number(1)
                .state(GitHubMilestoneState.OPEN)
                .title("v1.0")
                .description("Tracking milestone for version 1.0")
                .creator(simpleUser())
                .openIssues(1)
                .closedIssues(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dueOn(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubMinimalRepository minimalRepository() {
        return GitHubMinimalRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDEwOlJlcG9zaXRvcnkxMjk2MjY5")
                .name("Hello-World")
                .fullName("octocat/Hello-World")
                .owner(simpleUser())
                .isPrivate(true)
                .htmlUrl("https://github.com/octocat/Hello-World")
                .description("This your first repo!")
                .fork(true)
                .url("https://api.github.com/repos/octocat/Hello-World")
                .archiveUrl("http://api.github.com/repos/octocat/Hello-World/{archive_format}{/ref}")
                .assigneesUrl("http://api.github.com/repos/octocat/Hello-World/assignees{/user}")
                .blobsUrl("http://api.github.com/repos/octocat/Hello-World/git/blobs{/sha}")
                .branchesUrl("http://api.github.com/repos/octocat/Hello-World/branches{/branch}")
                .collaboratorsUrl("http://api.github.com/repos/octocat/Hello-World/collaborators{/collaborator}")
                .commentsUrl("http://api.github.com/repos/octocat/Hello-World/comments{/number}")
                .commitsUrl("http://api.github.com/repos/octocat/Hello-World/commits{/sha}")
                .compareUrl("http://api.github.com/repos/octocat/Hello-World/compare/{base}...{head}")
                .contentsUrl("http://api.github.com/repos/octocat/Hello-World/contents/{+path}")
                .contributorsUrl("http://api.github.com/repos/octocat/Hello-World/contributors")
                .deploymentsUrl("http://api.github.com/repos/octocat/Hello-World/deployments")
                .downloadsUrl("http://api.github.com/repos/octocat/Hello-World/downloads")
                .eventsUrl("http://api.github.com/repos/octocat/Hello-World/events")
                .forksUrl("http://api.github.com/repos/octocat/Hello-World/forks")
                .gitCommitsUrl("http://api.github.com/repos/octocat/Hello-World/git/commits{/sha}")
                .gitRefsUrl("http://api.github.com/repos/octocat/Hello-World/git/refs{/sha}")
                .gitTagsUrl("http://api.github.com/repos/octocat/Hello-World/git/tags{/sha}")
                .gitUrl("git_url")
                .issueCommentUrl("http://api.github.com/repos/octocat/Hello-World/issues/comments{/number}")
                .issueEventsUrl("http://api.github.com/repos/octocat/Hello-World/issues/events{/number}")
                .issuesUrl("http://api.github.com/repos/octocat/Hello-World/issues{/number}")
                .keysUrl("http://api.github.com/repos/octocat/Hello-World/keys{/key_id}")
                .labelsUrl("http://api.github.com/repos/octocat/Hello-World/labels{/name}")
                .languagesUrl("http://api.github.com/repos/octocat/Hello-World/languages")
                .mergesUrl("http://api.github.com/repos/octocat/Hello-World/merges")
                .milestonesUrl("http://api.github.com/repos/octocat/Hello-World/milestones{/number}")
                .notificationsUrl(
                        "http://api.github.com/repos/octocat/Hello-World/notifications{?since,all,participating}")
                .pullsUrl("http://api.github.com/repos/octocat/Hello-World/pulls{/number}")
                .releasesUrl("http://api.github.com/repos/octocat/Hello-World/releases{/id}")
                .sshUrl("ssh_url")
                .stargazersUrl("http://api.github.com/repos/octocat/Hello-World/stargazers")
                .statusesUrl("http://api.github.com/repos/octocat/Hello-World/statuses/{sha}")
                .subscribersUrl("http://api.github.com/repos/octocat/Hello-World/subscribers")
                .subscriptionUrl("http://api.github.com/repos/octocat/Hello-World/subscription")
                .tagsUrl("http://api.github.com/repos/octocat/Hello-World/tags")
                .teamsUrl("http://api.github.com/repos/octocat/Hello-World/teams")
                .treesUrl("http://api.github.com/repos/octocat/Hello-World/git/trees{/sha}")
                .cloneUrl("clone_url")
                .mirrorUrl("mirror_url")
                .hooksUrl("http://api.github.com/repos/octocat/Hello-World/hooks")
                .svnUrl("svn_url")
                .homepage("homepage")
                .language("language")
                .forksCount(1)
                .stargazersCount(1)
                .watchersCount(1)
                .size(3_000_000_000L)
                .defaultBranch("default_branch")
                .openIssuesCount(1)
                .isTemplate(true)
                .topics(List.of("topic"))
                .hasIssues(true)
                .hasProjects(true)
                .hasWiki(true)
                .hasPages(true)
                .hasDiscussions(true)
                .hasPullRequests(true)
                .pullRequestCreationPolicy(GitHubPullRequestCreationPolicy.ALL)
                .archived(true)
                .disabled(true)
                .visibility(GitHubRepositoryVisibility.PUBLIC)
                .pushedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .permissions(repositoryPermissions())
                .roleName("admin")
                .tempCloneToken("temp_clone_token")
                .deleteBranchOnMerge(true)
                .subscribersCount(1)
                .networkCount(1)
                .codeOfConduct(codeOfConduct())
                .license(minimalRepositoryLicense())
                .forks(1)
                .openIssues(1)
                .watchers(1)
                .allowForking(true)
                .webCommitSignoffRequired(true)
                .securityAndAnalysis(securityAndAnalysis())
                .customProperties(Map.of("key", "value"))
                .build();
    }

    public static GitHubMinimalRepositoryLicense minimalRepositoryLicense() {
        return GitHubMinimalRepositoryLicenseBuilder.builder()
                .key("key")
                .name("name")
                .spdxId("spdx_id")
                .url("url")
                .nodeId("node_id")
                .build();
    }

    public static GitHubNetworkConfiguration networkConfiguration() {
        return GitHubNetworkConfigurationBuilder.builder()
                .id("123ABC456DEF789")
                .name("my-network-configuration")
                .computeService(GitHubNetworkConfigurationComputeService.NONE)
                .networkSettingsIds(List.of("network_settings_id"))
                .failoverNetworkSettingsIds(List.of("failover_network_settings_id"))
                .failoverNetworkEnabled(true)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubNetworkSettings networkSettings() {
        return GitHubNetworkSettingsBuilder.builder()
                .id("220F78DACB92BBFBC5E6F22DE1CCF52309D")
                .networkConfigurationId("934E208B3EE0BD60CF5F752C426BFB53562")
                .name("my-network-settings")
                .subnetId(
                        "/subscriptions/14839728-3ad9-43ab-bd2b-fa6ad0f75e2a/resourceGroups/my-rg/providers/Microsoft.Network/virtualNetworks/my-vnet/subnets/my-subnet")
                .region("eastus")
                .build();
    }

    public static GitHubOrgRulesetConditions orgRulesetConditions() {
        return GitHubOrgRulesetConditionsBuilder.builder()
                .refName(repositoryRulesetConditionsRefName())
                .repositoryName(repositoryRulesetConditionsRepositoryNameTargetRepositoryName())
                .build();
    }

    public static GitHubOrganizationActionsSecret organizationActionsSecret() {
        return GitHubOrganizationActionsSecretBuilder.builder()
                .name("SECRET_TOKEN")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .visibility(GitHubOrganizationActionsSecretVisibility.ALL)
                .selectedRepositoriesUrl("https://api.github.com/organizations/org/secrets/my_secret/repositories")
                .build();
    }

    public static GitHubOrganizationActionsVariable organizationActionsVariable() {
        return GitHubOrganizationActionsVariableBuilder.builder()
                .name("USERNAME")
                .value("octocat")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .visibility(GitHubOrganizationActionsVariableVisibility.ALL)
                .selectedRepositoriesUrl("https://api.github.com/organizations/org/variables/USERNAME/repositories")
                .build();
    }

    public static GitHubOrganizationInvitation organizationInvitation() {
        return GitHubOrganizationInvitationBuilder.builder()
                .id(3_000_000_000L)
                .login("login")
                .email("email")
                .role("role")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .failedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .failedReason("failed_reason")
                .inviter(simpleUser())
                .teamCount(1)
                .nodeId("\"MDIyOk9yZ2FuaXphdGlvbkludml0YXRpb24x\"")
                .invitationTeamsUrl("\"https://api.github.com/organizations/16/invitations/1/teams\"")
                .invitationSource("\"member\"")
                .build();
    }

    public static GitHubOrganizationSimple organizationSimple() {
        return GitHubOrganizationSimpleBuilder.builder()
                .login("github")
                .id(3_000_000_000L)
                .nodeId("MDEyOk9yZ2FuaXphdGlvbjE=")
                .url("https://api.github.com/orgs/github")
                .reposUrl("https://api.github.com/orgs/github/repos")
                .eventsUrl("https://api.github.com/orgs/github/events")
                .hooksUrl("https://api.github.com/orgs/github/hooks")
                .issuesUrl("https://api.github.com/orgs/github/issues")
                .membersUrl("https://api.github.com/orgs/github/members{/member}")
                .publicMembersUrl("https://api.github.com/orgs/github/public_members{/member}")
                .avatarUrl("https://github.com/images/error/octocat_happy.gif")
                .description("A great organization")
                .build();
    }

    public static GitHubProjectDraftIssue projectDraftIssue() {
        return GitHubProjectDraftIssueBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .title("title")
                .body("body")
                .user(simpleUser())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubPublicMonitoringAlertGistReference publicMonitoringAlertGistReference() {
        return GitHubPublicMonitoringAlertGistReferenceBuilder.builder()
                .id("id")
                .htmlUrl("html_url")
                .build();
    }

    public static GitHubPublicMonitoringRepository publicMonitoringRepository() {
        return GitHubPublicMonitoringRepositoryBuilder.builder()
                .name("name")
                .fullName("full_name")
                .isPrivate(true)
                .htmlUrl("html_url")
                .build();
    }

    public static GitHubPublicMonitoringSecretAuthor publicMonitoringSecretAuthor() {
        return GitHubPublicMonitoringSecretAuthorBuilder.builder()
                .login("login")
                .avatarUrl("avatar_url")
                .htmlUrl("html_url")
                .build();
    }

    public static GitHubPullRequestArtifactVersion pullRequestArtifactVersion() {
        return GitHubPullRequestArtifactVersionBuilder.builder()
                .version(1)
                .name("test-results")
                .body("## Results\n\nAll tests passed.")
                .commitOid("6dcb09b5b57875f334f61aebed695e2e4193db5e")
                .actor(pullRequestArtifactVersionActor())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubPullRequestArtifactVersionActor pullRequestArtifactVersionActor() {
        return GitHubPullRequestArtifactVersionActorBuilder.builder()
                .login("login")
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubPullRequestBranchRef pullRequestBranchRef() {
        return GitHubPullRequestBranchRefBuilder.builder()
                .label("label")
                .ref("ref")
                .repo(repository())
                .sha("sha")
                .user(simpleUser())
                .build();
    }

    public static GitHubPullRequestLabel pullRequestLabel() {
        return GitHubPullRequestLabelBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .url("url")
                .name("name")
                .description("description")
                .color("color")
                .isDefault(true)
                .archivedBy(simpleUser())
                .archivedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubPullRequestMinimal pullRequestMinimal() {
        return GitHubPullRequestMinimalBuilder.builder()
                .id(3_000_000_000L)
                .number(1)
                .url("url")
                .head(pullRequestMinimalRef())
                .base(pullRequestMinimalRef())
                .build();
    }

    public static GitHubPullRequestMinimalRef pullRequestMinimalRef() {
        return GitHubPullRequestMinimalRefBuilder.builder()
                .ref("ref")
                .sha("sha")
                .repo(pullRequestMinimalRepo())
                .build();
    }

    public static GitHubPullRequestMinimalRepo pullRequestMinimalRepo() {
        return GitHubPullRequestMinimalRepoBuilder.builder()
                .id(3_000_000_000L)
                .url("url")
                .name("name")
                .build();
    }

    public static GitHubPullRequestReviewComment pullRequestReviewComment() {
        return GitHubPullRequestReviewCommentBuilder.builder()
                .isCopilotCodeReview(true)
                .copilotCodeReviewSeverity(GitHubPullRequestReviewCommentCopilotCodeReviewSeverity.LOW)
                .copilotCodeReviewSources(List.of(pullRequestReviewCommentCopilotCodeReviewSource()))
                .url("https://api.github.com/repos/octocat/Hello-World/pulls/comments/1")
                .pullRequestReviewId(3_000_000_000L)
                .id(3_000_000_000L)
                .nodeId("MDI0OlB1bGxSZXF1ZXN0UmV2aWV3Q29tbWVudDEw")
                .diffHunk("@@ -16,33 +16,40 @@ public class Connection : IConnection...")
                .path("config/database.yaml")
                .position(1)
                .originalPosition(1)
                .commitId("6dcb09b5b57875f334f61aebed695e2e4193db5e")
                .originalCommitId("9c48853fa3dc5c1c3d6f1f1cd1f2743e72652840")
                .inReplyToId(3_000_000_000L)
                .user(simpleUser())
                .body("We should probably include a check for null values here.")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .htmlUrl("https://github.com/octocat/Hello-World/pull/1#discussion-diff-1")
                .pullRequestUrl("https://api.github.com/repos/octocat/Hello-World/pulls/1")
                .authorAssociation(GitHubAuthorAssociation.COLLABORATOR)
                .links(pullRequestReviewCommentLinks())
                .startLine(1)
                .originalStartLine(1)
                .startSide(GitHubPullRequestReviewCommentSide.LEFT)
                .line(1)
                .originalLine(1)
                .side(GitHubPullRequestReviewCommentSide.LEFT)
                .subjectType(GitHubPullRequestReviewCommentSubjectType.LINE)
                .reactions(reactionRollup())
                .bodyHtml("\"<p>comment body</p>\"")
                .bodyText("\"comment body\"")
                .build();
    }

    public static GitHubPullRequestReviewCommentCopilotCodeReviewSource
            pullRequestReviewCommentCopilotCodeReviewSource() {
        return GitHubPullRequestReviewCommentCopilotCodeReviewSourceBuilder.builder()
                .kind(GitHubPullRequestReviewCommentCopilotCodeReviewSourceKind.SKILL)
                .name("name")
                .path("path")
                .contributorId("contributor_id")
                .scope(GitHubPullRequestReviewCommentCopilotCodeReviewSourceScope.REPOSITORY)
                .pluginName("plugin_name")
                .build();
    }

    public static GitHubPullRequestReviewCommentLinks pullRequestReviewCommentLinks() {
        return GitHubPullRequestReviewCommentLinksBuilder.builder()
                .self(link())
                .html(link())
                .pullRequest(link())
                .build();
    }

    public static GitHubPullRequestSimple pullRequestSimple() {
        return GitHubPullRequestSimpleBuilder.builder()
                .url("https://api.github.com/repos/octocat/Hello-World/pulls/1347")
                .id(3_000_000_000L)
                .nodeId("MDExOlB1bGxSZXF1ZXN0MQ==")
                .htmlUrl("https://github.com/octocat/Hello-World/pull/1347")
                .diffUrl("https://github.com/octocat/Hello-World/pull/1347.diff")
                .patchUrl("https://github.com/octocat/Hello-World/pull/1347.patch")
                .issueUrl("https://api.github.com/repos/octocat/Hello-World/issues/1347")
                .commitsUrl("https://api.github.com/repos/octocat/Hello-World/pulls/1347/commits")
                .reviewCommentsUrl("https://api.github.com/repos/octocat/Hello-World/pulls/1347/comments")
                .reviewCommentUrl("https://api.github.com/repos/octocat/Hello-World/pulls/comments{/number}")
                .commentsUrl("https://api.github.com/repos/octocat/Hello-World/issues/1347/comments")
                .statusesUrl(
                        "https://api.github.com/repos/octocat/Hello-World/statuses/6dcb09b5b57875f334f61aebed695e2e4193db5e")
                .number(1)
                .state("open")
                .locked(true)
                .title("new-feature")
                .user(simpleUser())
                .body("Please pull these awesome changes")
                .labels(List.of(pullRequestLabel()))
                .milestone(milestone())
                .activeLockReason("too heated")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .mergedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .assignees(List.of(simpleUser()))
                .requestedReviewers(List.of(simpleUser()))
                .requestedTeams(List.of(team()))
                .head(pullRequestBranchRef())
                .base(pullRequestBranchRef())
                .links(pullRequestSimpleLinks())
                .authorAssociation(GitHubAuthorAssociation.COLLABORATOR)
                .autoMerge(autoMerge())
                .stack(pullRequestStack())
                .draft(true)
                .build();
    }

    public static GitHubPullRequestSimpleLinks pullRequestSimpleLinks() {
        return GitHubPullRequestSimpleLinksBuilder.builder()
                .comments(link())
                .commits(link())
                .statuses(link())
                .html(link())
                .issue(link())
                .reviewComments(link())
                .reviewComment(link())
                .self(link())
                .build();
    }

    public static GitHubPullRequestStack pullRequestStack() {
        return GitHubPullRequestStackBuilder.builder()
                .base(pullRequestStackBase())
                .size(3_000_000_000L)
                .position(1)
                .id(3_000_000_000L)
                .number(1)
                .build();
    }

    public static GitHubPullRequestStackBase pullRequestStackBase() {
        return GitHubPullRequestStackBaseBuilder.builder().ref("ref").sha("sha").build();
    }

    public static GitHubPushRuleBypassRequest pushRuleBypassRequest() {
        return GitHubPushRuleBypassRequestBuilder.builder()
                .id(3_000_000_000L)
                .number(1)
                .repository(pushRuleBypassRequestRepository())
                .organization(pushRuleBypassRequestOrganization())
                .requester(pushRuleBypassRequestRequester())
                .requestType("request_type")
                .data(List.of(pushRuleBypassRequestData()))
                .resourceIdentifier("827efc6d56897b048c772eb4087f854f46256132")
                .status(GitHubPushRuleBypassRequestStatus.PENDING)
                .requesterComment("requester_comment")
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .responses(List.of(bypassResponse()))
                .url("https://api.github.com/repos/octo-org/smile/bypass-requests/push-rules/1")
                .htmlUrl("https://github.com/octo-org/smile/exemptions/1")
                .build();
    }

    public static GitHubPushRuleBypassRequestData pushRuleBypassRequestData() {
        return GitHubPushRuleBypassRequestDataBuilder.builder()
                .rulesetId(3_000_000_000L)
                .rulesetName("ruleset_name")
                .totalViolations(1)
                .ruleType("rule_type")
                .build();
    }

    public static GitHubPushRuleBypassRequestOrganization pushRuleBypassRequestOrganization() {
        return GitHubPushRuleBypassRequestOrganizationBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .build();
    }

    public static GitHubPushRuleBypassRequestRepository pushRuleBypassRequestRepository() {
        return GitHubPushRuleBypassRequestRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .fullName("full_name")
                .build();
    }

    public static GitHubPushRuleBypassRequestRequester pushRuleBypassRequestRequester() {
        return GitHubPushRuleBypassRequestRequesterBuilder.builder()
                .actorId(3_000_000_000L)
                .actorName("actor_name")
                .build();
    }

    public static GitHubReactionRollup reactionRollup() {
        return GitHubReactionRollupBuilder.builder()
                .url("url")
                .totalCount(1)
                .plusOne(1)
                .minusOne(1)
                .laugh(1)
                .confused(1)
                .heart(1)
                .hooray(1)
                .eyes(1)
                .rocket(1)
                .build();
    }

    public static GitHubRelease release() {
        return GitHubReleaseBuilder.builder()
                .url("url")
                .htmlUrl("html_url")
                .assetsUrl("assets_url")
                .uploadUrl("upload_url")
                .tarballUrl("tarball_url")
                .zipballUrl("zipball_url")
                .id(3_000_000_000L)
                .nodeId("node_id")
                .tagName("v1.0.0")
                .targetCommitish("master")
                .name("name")
                .body("body")
                .draft(true)
                .prerelease(true)
                .immutable(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .publishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .author(simpleUser())
                .assets(List.of(releaseAsset()))
                .bodyHtml("body_html")
                .bodyText("body_text")
                .mentionsCount(1)
                .discussionUrl("discussion_url")
                .reactions(reactionRollup())
                .build();
    }

    public static GitHubReleaseAsset releaseAsset() {
        return GitHubReleaseAssetBuilder.builder()
                .url("url")
                .browserDownloadUrl("browser_download_url")
                .id(3_000_000_000L)
                .nodeId("node_id")
                .name("Team Environment")
                .label("label")
                .state(GitHubReleaseAssetState.UPLOADED)
                .contentType("content_type")
                .size(3_000_000_000L)
                .digest("digest")
                .downloadCount(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .uploader(simpleUser())
                .build();
    }

    public static GitHubRepository repository() {
        return GitHubRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDEwOlJlcG9zaXRvcnkxMjk2MjY5")
                .name("Team Environment")
                .fullName("octocat/Hello-World")
                .license(licenseSimple())
                .forks(1)
                .permissions(repositoryPermissions())
                .owner(simpleUser())
                .isPrivate(true)
                .htmlUrl("https://github.com/octocat/Hello-World")
                .description("This your first repo!")
                .fork(true)
                .url("https://api.github.com/repos/octocat/Hello-World")
                .archiveUrl("http://api.github.com/repos/octocat/Hello-World/{archive_format}{/ref}")
                .assigneesUrl("http://api.github.com/repos/octocat/Hello-World/assignees{/user}")
                .blobsUrl("http://api.github.com/repos/octocat/Hello-World/git/blobs{/sha}")
                .branchesUrl("http://api.github.com/repos/octocat/Hello-World/branches{/branch}")
                .collaboratorsUrl("http://api.github.com/repos/octocat/Hello-World/collaborators{/collaborator}")
                .commentsUrl("http://api.github.com/repos/octocat/Hello-World/comments{/number}")
                .commitsUrl("http://api.github.com/repos/octocat/Hello-World/commits{/sha}")
                .compareUrl("http://api.github.com/repos/octocat/Hello-World/compare/{base}...{head}")
                .contentsUrl("http://api.github.com/repos/octocat/Hello-World/contents/{+path}")
                .contributorsUrl("http://api.github.com/repos/octocat/Hello-World/contributors")
                .deploymentsUrl("http://api.github.com/repos/octocat/Hello-World/deployments")
                .downloadsUrl("http://api.github.com/repos/octocat/Hello-World/downloads")
                .eventsUrl("http://api.github.com/repos/octocat/Hello-World/events")
                .forksUrl("http://api.github.com/repos/octocat/Hello-World/forks")
                .gitCommitsUrl("http://api.github.com/repos/octocat/Hello-World/git/commits{/sha}")
                .gitRefsUrl("http://api.github.com/repos/octocat/Hello-World/git/refs{/sha}")
                .gitTagsUrl("http://api.github.com/repos/octocat/Hello-World/git/tags{/sha}")
                .gitUrl("git:github.com/octocat/Hello-World.git")
                .issueCommentUrl("http://api.github.com/repos/octocat/Hello-World/issues/comments{/number}")
                .issueEventsUrl("http://api.github.com/repos/octocat/Hello-World/issues/events{/number}")
                .issuesUrl("http://api.github.com/repos/octocat/Hello-World/issues{/number}")
                .keysUrl("http://api.github.com/repos/octocat/Hello-World/keys{/key_id}")
                .labelsUrl("http://api.github.com/repos/octocat/Hello-World/labels{/name}")
                .languagesUrl("http://api.github.com/repos/octocat/Hello-World/languages")
                .mergesUrl("http://api.github.com/repos/octocat/Hello-World/merges")
                .milestonesUrl("http://api.github.com/repos/octocat/Hello-World/milestones{/number}")
                .notificationsUrl(
                        "http://api.github.com/repos/octocat/Hello-World/notifications{?since,all,participating}")
                .pullsUrl("http://api.github.com/repos/octocat/Hello-World/pulls{/number}")
                .releasesUrl("http://api.github.com/repos/octocat/Hello-World/releases{/id}")
                .sshUrl("git@github.com:octocat/Hello-World.git")
                .stargazersUrl("http://api.github.com/repos/octocat/Hello-World/stargazers")
                .statusesUrl("http://api.github.com/repos/octocat/Hello-World/statuses/{sha}")
                .subscribersUrl("http://api.github.com/repos/octocat/Hello-World/subscribers")
                .subscriptionUrl("http://api.github.com/repos/octocat/Hello-World/subscription")
                .tagsUrl("http://api.github.com/repos/octocat/Hello-World/tags")
                .teamsUrl("http://api.github.com/repos/octocat/Hello-World/teams")
                .treesUrl("http://api.github.com/repos/octocat/Hello-World/git/trees{/sha}")
                .cloneUrl("https://github.com/octocat/Hello-World.git")
                .mirrorUrl("git:git.example.com/octocat/Hello-World")
                .hooksUrl("http://api.github.com/repos/octocat/Hello-World/hooks")
                .svnUrl("https://svn.github.com/octocat/Hello-World")
                .homepage("https://github.com")
                .language("language")
                .forksCount(1)
                .stargazersCount(1)
                .watchersCount(1)
                .size(3_000_000_000L)
                .defaultBranch("master")
                .openIssuesCount(1)
                .isTemplate(true)
                .topics(List.of("topic"))
                .hasIssues(true)
                .hasProjects(true)
                .hasWiki(true)
                .hasPages(true)
                .hasDiscussions(true)
                .hasPullRequests(true)
                .pullRequestCreationPolicy(GitHubPullRequestCreationPolicy.ALL)
                .archived(true)
                .disabled(true)
                .visibility(GitHubRepositoryVisibility.PUBLIC)
                .pushedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .allowRebaseMerge(true)
                .tempCloneToken("temp_clone_token")
                .allowSquashMerge(true)
                .allowAutoMerge(true)
                .deleteBranchOnMerge(true)
                .allowUpdateBranch(true)
                .squashMergeCommitTitle(GitHubSquashMergeCommitTitle.PR_TITLE)
                .squashMergeCommitMessage(GitHubSquashMergeCommitMessage.PR_BODY)
                .mergeCommitTitle(GitHubMergeCommitTitle.PR_TITLE)
                .mergeCommitMessage(GitHubMergeCommitMessage.PR_BODY)
                .allowMergeCommit(true)
                .allowForking(true)
                .webCommitSignoffRequired(true)
                .openIssues(1)
                .watchers(1)
                .starredAt(Instant.parse("2026-01-01T00:00:00Z"))
                .anonymousAccessEnabled(true)
                .codeSearchIndexStatus(codeSearchIndexStatus())
                .build();
    }

    public static GitHubRepositoryPermissions repositoryPermissions() {
        return GitHubRepositoryPermissionsBuilder.builder()
                .pull(true)
                .triage(true)
                .push(true)
                .maintain(true)
                .admin(true)
                .build();
    }

    public static GitHubRepositoryRuleBranchNamePattern repositoryRuleBranchNamePattern() {
        return GitHubRepositoryRuleBranchNamePatternBuilder.builder()
                .type(GitHubRepositoryRuleBranchNamePatternType.BRANCH_NAME_PATTERN)
                .parameters(repositoryRuleBranchNamePatternParameters())
                .build();
    }

    public static GitHubRepositoryRuleBranchNamePatternParameters repositoryRuleBranchNamePatternParameters() {
        return GitHubRepositoryRuleBranchNamePatternParametersBuilder.builder()
                .name("name")
                .negate(true)
                .operator(GitHubRepositoryRulePatternOperator.STARTS_WITH)
                .pattern("pattern")
                .build();
    }

    public static GitHubRepositoryRuleCodeCoverage repositoryRuleCodeCoverage() {
        return GitHubRepositoryRuleCodeCoverageBuilder.builder()
                .type(GitHubRepositoryRuleCodeCoverageType.CODE_COVERAGE)
                .parameters(repositoryRuleCodeCoverageParameters())
                .build();
    }

    public static GitHubRepositoryRuleCodeCoverageParameters repositoryRuleCodeCoverageParameters() {
        return GitHubRepositoryRuleCodeCoverageParametersBuilder.builder()
                .maxCoverageDrop(1.5)
                .minimumCoverage(1.5)
                .build();
    }

    public static GitHubRepositoryRuleCodeQuality repositoryRuleCodeQuality() {
        return GitHubRepositoryRuleCodeQualityBuilder.builder()
                .type(GitHubRepositoryRuleCodeQualityType.CODE_QUALITY)
                .parameters(repositoryRuleCodeQualityParameters())
                .build();
    }

    public static GitHubRepositoryRuleCodeQualityParameters repositoryRuleCodeQualityParameters() {
        return GitHubRepositoryRuleCodeQualityParametersBuilder.builder()
                .severity(GitHubRepositoryRuleCodeQualitySeverity.ERRORS)
                .build();
    }

    public static GitHubRepositoryRuleCodeScanning repositoryRuleCodeScanning() {
        return GitHubRepositoryRuleCodeScanningBuilder.builder()
                .type(GitHubRepositoryRuleCodeScanningType.CODE_SCANNING)
                .parameters(repositoryRuleCodeScanningParameters())
                .build();
    }

    public static GitHubRepositoryRuleCodeScanningParameters repositoryRuleCodeScanningParameters() {
        return GitHubRepositoryRuleCodeScanningParametersBuilder.builder()
                .codeScanningTools(List.of(repositoryRuleParamsCodeScanningTool()))
                .build();
    }

    public static GitHubRepositoryRuleCommitAuthorEmailPattern repositoryRuleCommitAuthorEmailPattern() {
        return GitHubRepositoryRuleCommitAuthorEmailPatternBuilder.builder()
                .type(GitHubRepositoryRuleCommitAuthorEmailPatternType.COMMIT_AUTHOR_EMAIL_PATTERN)
                .parameters(repositoryRuleCommitAuthorEmailPatternParameters())
                .build();
    }

    public static GitHubRepositoryRuleCommitAuthorEmailPatternParameters
            repositoryRuleCommitAuthorEmailPatternParameters() {
        return GitHubRepositoryRuleCommitAuthorEmailPatternParametersBuilder.builder()
                .name("name")
                .negate(true)
                .operator(GitHubRepositoryRulePatternOperator.STARTS_WITH)
                .pattern("pattern")
                .build();
    }

    public static GitHubRepositoryRuleCommitMessagePattern repositoryRuleCommitMessagePattern() {
        return GitHubRepositoryRuleCommitMessagePatternBuilder.builder()
                .type(GitHubRepositoryRuleCommitMessagePatternType.COMMIT_MESSAGE_PATTERN)
                .parameters(repositoryRuleCommitMessagePatternParameters())
                .build();
    }

    public static GitHubRepositoryRuleCommitMessagePatternParameters repositoryRuleCommitMessagePatternParameters() {
        return GitHubRepositoryRuleCommitMessagePatternParametersBuilder.builder()
                .name("name")
                .negate(true)
                .operator(GitHubRepositoryRulePatternOperator.STARTS_WITH)
                .pattern("pattern")
                .build();
    }

    public static GitHubRepositoryRuleCommitterEmailPattern repositoryRuleCommitterEmailPattern() {
        return GitHubRepositoryRuleCommitterEmailPatternBuilder.builder()
                .type(GitHubRepositoryRuleCommitterEmailPatternType.COMMITTER_EMAIL_PATTERN)
                .parameters(repositoryRuleCommitterEmailPatternParameters())
                .build();
    }

    public static GitHubRepositoryRuleCommitterEmailPatternParameters repositoryRuleCommitterEmailPatternParameters() {
        return GitHubRepositoryRuleCommitterEmailPatternParametersBuilder.builder()
                .name("name")
                .negate(true)
                .operator(GitHubRepositoryRulePatternOperator.STARTS_WITH)
                .pattern("pattern")
                .build();
    }

    public static GitHubRepositoryRuleCopilotCodeReview repositoryRuleCopilotCodeReview() {
        return GitHubRepositoryRuleCopilotCodeReviewBuilder.builder()
                .type(GitHubRepositoryRuleCopilotCodeReviewType.COPILOT_CODE_REVIEW)
                .parameters(repositoryRuleCopilotCodeReviewParameters())
                .build();
    }

    public static GitHubRepositoryRuleCopilotCodeReviewParameters repositoryRuleCopilotCodeReviewParameters() {
        return GitHubRepositoryRuleCopilotCodeReviewParametersBuilder.builder()
                .reviewDraftPullRequests(true)
                .reviewOnPush(true)
                .build();
    }

    public static GitHubRepositoryRuleCreation repositoryRuleCreation() {
        return GitHubRepositoryRuleCreationBuilder.builder()
                .type(GitHubRepositoryRuleCreationType.CREATION)
                .build();
    }

    public static GitHubRepositoryRuleDeletion repositoryRuleDeletion() {
        return GitHubRepositoryRuleDeletionBuilder.builder()
                .type(GitHubRepositoryRuleDeletionType.DELETION)
                .build();
    }

    public static GitHubRepositoryRuleFileExtensionRestriction repositoryRuleFileExtensionRestriction() {
        return GitHubRepositoryRuleFileExtensionRestrictionBuilder.builder()
                .type(GitHubRepositoryRuleFileExtensionRestrictionType.FILE_EXTENSION_RESTRICTION)
                .parameters(repositoryRuleFileExtensionRestrictionParameters())
                .build();
    }

    public static GitHubRepositoryRuleFileExtensionRestrictionParameters
            repositoryRuleFileExtensionRestrictionParameters() {
        return GitHubRepositoryRuleFileExtensionRestrictionParametersBuilder.builder()
                .restrictedFileExtensions(List.of("restricted_file_extension"))
                .build();
    }

    public static GitHubRepositoryRuleFilePathRestriction repositoryRuleFilePathRestriction() {
        return GitHubRepositoryRuleFilePathRestrictionBuilder.builder()
                .type(GitHubRepositoryRuleFilePathRestrictionType.FILE_PATH_RESTRICTION)
                .parameters(repositoryRuleFilePathRestrictionParameters())
                .build();
    }

    public static GitHubRepositoryRuleFilePathRestrictionParameters repositoryRuleFilePathRestrictionParameters() {
        return GitHubRepositoryRuleFilePathRestrictionParametersBuilder.builder()
                .ignoredFilePaths(List.of("ignored_file_path"))
                .restrictedFilePaths(List.of("restricted_file_path"))
                .build();
    }

    public static GitHubRepositoryRuleLicenseComplianceScanning repositoryRuleLicenseComplianceScanning() {
        return GitHubRepositoryRuleLicenseComplianceScanningBuilder.builder()
                .type(GitHubRepositoryRuleLicenseComplianceScanningType.LICENSE_COMPLIANCE_SCANNING)
                .build();
    }

    public static GitHubRepositoryRuleMaxFilePathLength repositoryRuleMaxFilePathLength() {
        return GitHubRepositoryRuleMaxFilePathLengthBuilder.builder()
                .type(GitHubRepositoryRuleMaxFilePathLengthType.MAX_FILE_PATH_LENGTH)
                .parameters(repositoryRuleMaxFilePathLengthParameters())
                .build();
    }

    public static GitHubRepositoryRuleMaxFilePathLengthParameters repositoryRuleMaxFilePathLengthParameters() {
        return GitHubRepositoryRuleMaxFilePathLengthParametersBuilder.builder()
                .maxFilePathLength(1)
                .build();
    }

    public static GitHubRepositoryRuleMaxFileSize repositoryRuleMaxFileSize() {
        return GitHubRepositoryRuleMaxFileSizeBuilder.builder()
                .type(GitHubRepositoryRuleMaxFileSizeType.MAX_FILE_SIZE)
                .parameters(repositoryRuleMaxFileSizeParameters())
                .build();
    }

    public static GitHubRepositoryRuleMaxFileSizeParameters repositoryRuleMaxFileSizeParameters() {
        return GitHubRepositoryRuleMaxFileSizeParametersBuilder.builder()
                .ignoredFilePaths(List.of("ignored_file_path"))
                .maxFileSize(100L)
                .build();
    }

    public static GitHubRepositoryRuleMergeQueue repositoryRuleMergeQueue() {
        return GitHubRepositoryRuleMergeQueueBuilder.builder()
                .type(GitHubRepositoryRuleMergeQueueType.MERGE_QUEUE)
                .parameters(repositoryRuleMergeQueueParameters())
                .build();
    }

    public static GitHubRepositoryRuleMergeQueueParameters repositoryRuleMergeQueueParameters() {
        return GitHubRepositoryRuleMergeQueueParametersBuilder.builder()
                .checkResponseTimeoutMinutes(1)
                .groupingStrategy(GitHubRepositoryRuleMergeQueueGroupingStrategy.ALLGREEN)
                .maxEntriesToBuild(1)
                .maxEntriesToMerge(1)
                .mergeMethod(GitHubRepositoryRuleMergeQueueMergeMethod.MERGE)
                .minEntriesToMerge(1)
                .minEntriesToMergeWaitMinutes(1)
                .build();
    }

    public static GitHubRepositoryRuleNonFastForward repositoryRuleNonFastForward() {
        return GitHubRepositoryRuleNonFastForwardBuilder.builder()
                .type(GitHubRepositoryRuleNonFastForwardType.NON_FAST_FORWARD)
                .build();
    }

    public static GitHubRepositoryRuleParamsActor repositoryRuleParamsActor() {
        return GitHubRepositoryRuleParamsActorBuilder.builder()
                .id(3_000_000_000L)
                .type(GitHubRepositoryRuleParamsActorType.USER)
                .build();
    }

    public static GitHubRepositoryRuleParamsCodeScanningTool repositoryRuleParamsCodeScanningTool() {
        return GitHubRepositoryRuleParamsCodeScanningToolBuilder.builder()
                .alertsThreshold(GitHubRepositoryRuleCodeScanningAlertsThreshold.NONE)
                .securityAlertsThreshold(GitHubRepositoryRuleCodeScanningSecurityAlertsThreshold.NONE)
                .tool("tool")
                .build();
    }

    public static GitHubRepositoryRuleParamsDismissalRestriction repositoryRuleParamsDismissalRestriction() {
        return GitHubRepositoryRuleParamsDismissalRestrictionBuilder.builder()
                .allowedActors(List.of(repositoryRuleParamsActor()))
                .enabled(true)
                .build();
    }

    public static GitHubRepositoryRuleParamsRequiredReviewerConfiguration
            repositoryRuleParamsRequiredReviewerConfiguration() {
        return GitHubRepositoryRuleParamsRequiredReviewerConfigurationBuilder.builder()
                .filePatterns(List.of("file_pattern"))
                .minimumApprovals(1)
                .reviewer(repositoryRuleParamsRequiredReviewerConfigurationReviewer())
                .build();
    }

    public static GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewer
            repositoryRuleParamsRequiredReviewerConfigurationReviewer() {
        return GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewerBuilder.builder()
                .id(3_000_000_000L)
                .type(GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewerType.TEAM)
                .build();
    }

    public static GitHubRepositoryRuleParamsReviewer repositoryRuleParamsReviewer() {
        return GitHubRepositoryRuleParamsReviewerBuilder.builder()
                .id(3_000_000_000L)
                .type(GitHubRepositoryRuleParamsReviewerType.TEAM)
                .build();
    }

    public static GitHubRepositoryRuleParamsStatusCheckConfiguration repositoryRuleParamsStatusCheckConfiguration() {
        return GitHubRepositoryRuleParamsStatusCheckConfigurationBuilder.builder()
                .context("context")
                .integrationId(3_000_000_000L)
                .build();
    }

    public static GitHubRepositoryRuleParamsWorkflowFileReference repositoryRuleParamsWorkflowFileReference() {
        return GitHubRepositoryRuleParamsWorkflowFileReferenceBuilder.builder()
                .path("path")
                .ref("ref")
                .repositoryId(3_000_000_000L)
                .sha("sha")
                .build();
    }

    public static GitHubRepositoryRulePullRequest repositoryRulePullRequest() {
        return GitHubRepositoryRulePullRequestBuilder.builder()
                .type(GitHubRepositoryRulePullRequestType.PULL_REQUEST)
                .parameters(repositoryRulePullRequestParameters())
                .build();
    }

    public static GitHubRepositoryRulePullRequestParameters repositoryRulePullRequestParameters() {
        return GitHubRepositoryRulePullRequestParametersBuilder.builder()
                .allowedMergeMethods(List.of(GitHubRepositoryRulePullRequestAllowedMergeMethod.MERGE))
                .dismissStaleReviewsOnPush(true)
                .dismissalRestriction(repositoryRuleParamsDismissalRestriction())
                .requireCodeOwnerReview(true)
                .requireExtraApprovalForUnattributedChanges(true)
                .requireLastPushApproval(true)
                .requiredApprovingReviewCount(1)
                .requiredReviewThreadResolution(true)
                .requiredReviewers(List.of(repositoryRuleParamsRequiredReviewerConfiguration()))
                .build();
    }

    public static GitHubRepositoryRuleRequiredDeployments repositoryRuleRequiredDeployments() {
        return GitHubRepositoryRuleRequiredDeploymentsBuilder.builder()
                .type(GitHubRepositoryRuleRequiredDeploymentsType.REQUIRED_DEPLOYMENTS)
                .parameters(repositoryRuleRequiredDeploymentsParameters())
                .build();
    }

    public static GitHubRepositoryRuleRequiredDeploymentsParameters repositoryRuleRequiredDeploymentsParameters() {
        return GitHubRepositoryRuleRequiredDeploymentsParametersBuilder.builder()
                .requiredDeploymentEnvironments(List.of("required_deployment_environment"))
                .build();
    }

    public static GitHubRepositoryRuleRequiredLinearHistory repositoryRuleRequiredLinearHistory() {
        return GitHubRepositoryRuleRequiredLinearHistoryBuilder.builder()
                .type(GitHubRepositoryRuleRequiredLinearHistoryType.REQUIRED_LINEAR_HISTORY)
                .build();
    }

    public static GitHubRepositoryRuleRequiredSignatures repositoryRuleRequiredSignatures() {
        return GitHubRepositoryRuleRequiredSignaturesBuilder.builder()
                .type(GitHubRepositoryRuleRequiredSignaturesType.REQUIRED_SIGNATURES)
                .build();
    }

    public static GitHubRepositoryRuleRequiredStatusChecks repositoryRuleRequiredStatusChecks() {
        return GitHubRepositoryRuleRequiredStatusChecksBuilder.builder()
                .type(GitHubRepositoryRuleRequiredStatusChecksType.REQUIRED_STATUS_CHECKS)
                .parameters(repositoryRuleRequiredStatusChecksParameters())
                .build();
    }

    public static GitHubRepositoryRuleRequiredStatusChecksParameters repositoryRuleRequiredStatusChecksParameters() {
        return GitHubRepositoryRuleRequiredStatusChecksParametersBuilder.builder()
                .doNotEnforceOnCreate(true)
                .requiredStatusChecks(List.of(repositoryRuleParamsStatusCheckConfiguration()))
                .strictRequiredStatusChecksPolicy(true)
                .build();
    }

    public static GitHubRepositoryRuleTagNamePattern repositoryRuleTagNamePattern() {
        return GitHubRepositoryRuleTagNamePatternBuilder.builder()
                .type(GitHubRepositoryRuleTagNamePatternType.TAG_NAME_PATTERN)
                .parameters(repositoryRuleTagNamePatternParameters())
                .build();
    }

    public static GitHubRepositoryRuleTagNamePatternParameters repositoryRuleTagNamePatternParameters() {
        return GitHubRepositoryRuleTagNamePatternParametersBuilder.builder()
                .name("name")
                .negate(true)
                .operator(GitHubRepositoryRulePatternOperator.STARTS_WITH)
                .pattern("pattern")
                .build();
    }

    public static GitHubRepositoryRuleUpdate repositoryRuleUpdate() {
        return GitHubRepositoryRuleUpdateBuilder.builder()
                .type(GitHubRepositoryRuleUpdateType.UPDATE)
                .parameters(repositoryRuleUpdateParameters())
                .build();
    }

    public static GitHubRepositoryRuleUpdateParameters repositoryRuleUpdateParameters() {
        return GitHubRepositoryRuleUpdateParametersBuilder.builder()
                .updateAllowsFetchAndMerge(true)
                .build();
    }

    public static GitHubRepositoryRuleWorkflows repositoryRuleWorkflows() {
        return GitHubRepositoryRuleWorkflowsBuilder.builder()
                .type(GitHubRepositoryRuleWorkflowsType.WORKFLOWS)
                .parameters(repositoryRuleWorkflowsParameters())
                .build();
    }

    public static GitHubRepositoryRuleWorkflowsParameters repositoryRuleWorkflowsParameters() {
        return GitHubRepositoryRuleWorkflowsParametersBuilder.builder()
                .doNotEnforceOnCreate(true)
                .workflows(List.of(repositoryRuleParamsWorkflowFileReference()))
                .build();
    }

    public static GitHubRepositoryRuleset repositoryRuleset() {
        return GitHubRepositoryRulesetBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .target(GitHubRepositoryRulesetTarget.BRANCH)
                .sourceType(GitHubRulesetSourceType.REPOSITORY)
                .source("source")
                .enforcement(GitHubRepositoryRuleEnforcement.DISABLED)
                .bypassActors(List.of(repositoryRulesetBypassActor()))
                .currentUserCanBypass(GitHubRepositoryRulesetCurrentUserCanBypass.ALWAYS)
                .nodeId("node_id")
                .links(repositoryRulesetLinks())
                .conditions(repositoryRulesetAnyOfConditions())
                .rules(List.of(repositoryRuleCreation()))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubRepositoryRulesetAnyOfConditions repositoryRulesetAnyOfConditions() {
        return GitHubRepositoryRulesetAnyOfConditionsBuilder.builder()
                .refName(repositoryRulesetConditionsRefName())
                .build();
    }

    public static GitHubRepositoryRulesetBypassActor repositoryRulesetBypassActor() {
        return GitHubRepositoryRulesetBypassActorBuilder.builder()
                .actorId(OptionalNull.of(3_000_000_000L))
                .actorType(GitHubRepositoryRulesetBypassActorType.INTEGRATION)
                .bypassMode(GitHubRepositoryRulesetBypassMode.ALWAYS)
                .build();
    }

    public static GitHubRepositoryRulesetConditions repositoryRulesetConditions() {
        return GitHubRepositoryRulesetConditionsBuilder.builder()
                .refName(repositoryRulesetConditionsRefName())
                .build();
    }

    public static GitHubRepositoryRulesetConditionsRefName repositoryRulesetConditionsRefName() {
        return GitHubRepositoryRulesetConditionsRefNameBuilder.builder()
                .include(List.of("include"))
                .exclude(List.of("exclude"))
                .build();
    }

    public static GitHubRepositoryRulesetConditionsRepositoryIdTarget repositoryRulesetConditionsRepositoryIdTarget() {
        return GitHubRepositoryRulesetConditionsRepositoryIdTargetBuilder.builder()
                .repositoryId(repositoryRulesetConditionsRepositoryIdTargetRepositoryId())
                .build();
    }

    public static GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryId
            repositoryRulesetConditionsRepositoryIdTargetRepositoryId() {
        return GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryIdBuilder.builder()
                .repositoryIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubRepositoryRulesetConditionsRepositoryNameTarget
            repositoryRulesetConditionsRepositoryNameTarget() {
        return GitHubRepositoryRulesetConditionsRepositoryNameTargetBuilder.builder()
                .repositoryName(repositoryRulesetConditionsRepositoryNameTargetRepositoryName())
                .build();
    }

    public static GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName
            repositoryRulesetConditionsRepositoryNameTargetRepositoryName() {
        return GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryNameBuilder.builder()
                .include(List.of("include"))
                .exclude(List.of("exclude"))
                .isProtected(true)
                .build();
    }

    public static GitHubRepositoryRulesetConditionsRepositoryPropertySpec
            repositoryRulesetConditionsRepositoryPropertySpec() {
        return GitHubRepositoryRulesetConditionsRepositoryPropertySpecBuilder.builder()
                .name("name")
                .propertyValues(List.of("property_value"))
                .source(GitHubRepositoryRulesetConditionsRepositoryPropertySource.CUSTOM)
                .build();
    }

    public static GitHubRepositoryRulesetConditionsRepositoryPropertyTarget
            repositoryRulesetConditionsRepositoryPropertyTarget() {
        return GitHubRepositoryRulesetConditionsRepositoryPropertyTargetBuilder.builder()
                .repositoryProperty(repositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty())
                .build();
    }

    public static GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty
            repositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty() {
        return GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryPropertyBuilder.builder()
                .include(List.of(repositoryRulesetConditionsRepositoryPropertySpec()))
                .exclude(List.of(repositoryRulesetConditionsRepositoryPropertySpec()))
                .build();
    }

    public static GitHubRepositoryRulesetLink repositoryRulesetLink() {
        return GitHubRepositoryRulesetLinkBuilder.builder().href("href").build();
    }

    public static GitHubRepositoryRulesetLinks repositoryRulesetLinks() {
        return GitHubRepositoryRulesetLinksBuilder.builder()
                .self(repositoryRulesetLink())
                .html(repositoryRulesetLink())
                .build();
    }

    public static GitHubRuleSuite ruleSuite() {
        return GitHubRuleSuiteBuilder.builder()
                .id(3_000_000_000L)
                .actorId(3_000_000_000L)
                .actorName("actor_name")
                .beforeSha("before_sha")
                .afterSha("after_sha")
                .ref("ref")
                .repositoryId(3_000_000_000L)
                .repositoryName("repository_name")
                .pushedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .result(GitHubRuleSuiteResult.PASS)
                .evaluationResult(GitHubRuleSuiteResult.PASS)
                .ruleEvaluations(List.of(ruleSuiteEvaluation()))
                .build();
    }

    public static GitHubRuleSuiteCheck ruleSuiteCheck() {
        return GitHubRuleSuiteCheckBuilder.builder()
                .id(3_000_000_000L)
                .context("context")
                .state("state")
                .type("type")
                .app(ruleSuiteCheckApp())
                .build();
    }

    public static GitHubRuleSuiteCheckApp ruleSuiteCheckApp() {
        return GitHubRuleSuiteCheckAppBuilder.builder()
                .id(3_000_000_000L)
                .slug("slug")
                .name("name")
                .build();
    }

    public static GitHubRuleSuiteEvaluation ruleSuiteEvaluation() {
        return GitHubRuleSuiteEvaluationBuilder.builder()
                .ruleSource(ruleSuiteRuleSource())
                .enforcement(GitHubRuleSuiteRuleEvaluationEnforcement.ACTIVE)
                .result(GitHubRuleSuiteRuleEvaluationResult.PASS)
                .ruleType("pull_request")
                .metadata(ruleSuitePullRequest())
                .details("details")
                .build();
    }

    public static GitHubRuleSuiteListItem ruleSuiteListItem() {
        return GitHubRuleSuiteListItemBuilder.builder()
                .id(3_000_000_000L)
                .actorId(3_000_000_000L)
                .actorName("actor_name")
                .beforeSha("before_sha")
                .afterSha("after_sha")
                .ref("ref")
                .repositoryId(3_000_000_000L)
                .repositoryName("repository_name")
                .pushedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .result(GitHubRuleSuiteResult.PASS)
                .evaluationResult(GitHubRuleSuiteResult.PASS)
                .build();
    }

    public static GitHubRuleSuiteProofOfPresence ruleSuiteProofOfPresence() {
        return GitHubRuleSuiteProofOfPresenceBuilder.builder()
                .state("state")
                .code("code")
                .baseSha("base_sha")
                .headSha("head_sha")
                .requiredLevel("required_level")
                .verifiedLevel("verified_level")
                .verifiedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .verifier(ruleSuiteProofOfPresenceVerifier())
                .build();
    }

    public static GitHubRuleSuiteProofOfPresenceVerifier ruleSuiteProofOfPresenceVerifier() {
        return GitHubRuleSuiteProofOfPresenceVerifierBuilder.builder()
                .id(3_000_000_000L)
                .login("login")
                .type("type")
                .build();
    }

    public static GitHubRuleSuitePullRequest ruleSuitePullRequest() {
        return GitHubRuleSuitePullRequestBuilder.builder()
                .pullRequest(ruleSuitePullRequestMetadata())
                .build();
    }

    public static GitHubRuleSuitePullRequestMetadata ruleSuitePullRequestMetadata() {
        return GitHubRuleSuitePullRequestMetadataBuilder.builder()
                .id(3_000_000_000L)
                .number(1)
                .user(ruleSuitePullRequestUser())
                .reviews(List.of(ruleSuiteReview()))
                .proofOfPresence(ruleSuiteProofOfPresence())
                .build();
    }

    public static GitHubRuleSuitePullRequestUser ruleSuitePullRequestUser() {
        return GitHubRuleSuitePullRequestUserBuilder.builder()
                .id(3_000_000_000L)
                .login("login")
                .type("type")
                .build();
    }

    public static GitHubRuleSuiteRequiredStatusChecks ruleSuiteRequiredStatusChecks() {
        return GitHubRuleSuiteRequiredStatusChecksBuilder.builder()
                .checks(List.of(ruleSuiteCheck()))
                .build();
    }

    public static GitHubRuleSuiteReview ruleSuiteReview() {
        return GitHubRuleSuiteReviewBuilder.builder()
                .id(3_000_000_000L)
                .user(ruleSuiteReviewUser())
                .state("state")
                .build();
    }

    public static GitHubRuleSuiteReviewUser ruleSuiteReviewUser() {
        return GitHubRuleSuiteReviewUserBuilder.builder()
                .id(3_000_000_000L)
                .login("login")
                .type("type")
                .build();
    }

    public static GitHubRuleSuiteRuleSource ruleSuiteRuleSource() {
        return GitHubRuleSuiteRuleSourceBuilder.builder()
                .type("type")
                .id(3_000_000_000L)
                .name("name")
                .build();
    }

    public static GitHubRulesetVersion rulesetVersion() {
        return GitHubRulesetVersionBuilder.builder()
                .versionId(3_000_000_000L)
                .actor(rulesetVersionActor())
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubRulesetVersionActor rulesetVersionActor() {
        return GitHubRulesetVersionActorBuilder.builder()
                .id(3_000_000_000L)
                .type("type")
                .build();
    }

    public static GitHubRulesetVersionWithState rulesetVersionWithState() {
        return GitHubRulesetVersionWithStateBuilder.builder()
                .versionId(3_000_000_000L)
                .actor(rulesetVersionActor())
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .state(repositoryRuleset())
                .build();
    }

    public static GitHubScopedInstallation scopedInstallation() {
        return GitHubScopedInstallationBuilder.builder()
                .permissions(appPermissions())
                .repositorySelection(GitHubScopedInstallationRepositorySelection.ALL)
                .singleFileName("config.yaml")
                .hasMultipleSingleFiles(true)
                .singleFilePaths(List.of("single_file_path"))
                .repositoriesUrl("https://api.github.com/users/octocat/repos")
                .account(simpleUser())
                .build();
    }

    public static GitHubSecretScanningDelegatedBypassOptions secretScanningDelegatedBypassOptions() {
        return GitHubSecretScanningDelegatedBypassOptionsBuilder.builder()
                .reviewers(List.of(secretScanningDelegatedBypassReviewer()))
                .build();
    }

    public static GitHubSecretScanningDelegatedBypassReviewer secretScanningDelegatedBypassReviewer() {
        return GitHubSecretScanningDelegatedBypassReviewerBuilder.builder()
                .reviewerId(3_000_000_000L)
                .reviewerType(GitHubSecretScanningBypassReviewerType.TEAM)
                .mode(GitHubSecretScanningDelegatedBypassMode.ALWAYS)
                .build();
    }

    public static GitHubSecurityAdvisoryEpss securityAdvisoryEpss() {
        return GitHubSecurityAdvisoryEpssBuilder.builder()
                .percentage(1.5)
                .percentile(1.5)
                .build();
    }

    public static GitHubSecurityAndAnalysis securityAndAnalysis() {
        return GitHubSecurityAndAnalysisBuilder.builder()
                .advancedSecurity(securityAndAnalysisStatus())
                .codeSecurity(securityAndAnalysisStatus())
                .dependabotSecurityUpdates(securityAndAnalysisStatus())
                .secretScanning(securityAndAnalysisStatus())
                .secretScanningPushProtection(securityAndAnalysisStatus())
                .secretScanningNonProviderPatterns(securityAndAnalysisStatus())
                .secretScanningAiDetection(securityAndAnalysisStatus())
                .secretScanningDelegatedAlertDismissal(securityAndAnalysisStatus())
                .secretScanningDelegatedBypass(securityAndAnalysisStatus())
                .secretScanningDelegatedBypassOptions(secretScanningDelegatedBypassOptions())
                .secretScanningValidityChecks(securityAndAnalysisStatus())
                .build();
    }

    public static GitHubSecurityAndAnalysisStatus securityAndAnalysisStatus() {
        return GitHubSecurityAndAnalysisStatusBuilder.builder()
                .status(GitHubSecurityAndAnalysisEnablement.ENABLED)
                .build();
    }

    public static GitHubSimpleCommit simpleCommit() {
        return GitHubSimpleCommitBuilder.builder()
                .id("7638417db6d59f3c431d3e1f261cc637155684cd")
                .treeId("tree_id")
                .message("Fix #42")
                .timestamp(Instant.parse("2026-01-01T00:00:00Z"))
                .author(simpleCommitPerson())
                .committer(simpleCommitPerson())
                .build();
    }

    public static GitHubSimpleCommitPerson simpleCommitPerson() {
        return GitHubSimpleCommitPersonBuilder.builder()
                .name("Monalisa Octocat")
                .email("monalisa.octocat@example.com")
                .build();
    }

    public static GitHubSimpleRepository simpleRepository() {
        return GitHubSimpleRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDEwOlJlcG9zaXRvcnkxMjk2MjY5")
                .name("Hello-World")
                .fullName("octocat/Hello-World")
                .owner(simpleUser())
                .isPrivate(true)
                .htmlUrl("https://github.com/octocat/Hello-World")
                .description("This your first repo!")
                .fork(true)
                .url("https://api.github.com/repos/octocat/Hello-World")
                .archiveUrl("https://api.github.com/repos/octocat/Hello-World/{archive_format}{/ref}")
                .assigneesUrl("https://api.github.com/repos/octocat/Hello-World/assignees{/user}")
                .blobsUrl("https://api.github.com/repos/octocat/Hello-World/git/blobs{/sha}")
                .branchesUrl("https://api.github.com/repos/octocat/Hello-World/branches{/branch}")
                .collaboratorsUrl("https://api.github.com/repos/octocat/Hello-World/collaborators{/collaborator}")
                .commentsUrl("https://api.github.com/repos/octocat/Hello-World/comments{/number}")
                .commitsUrl("https://api.github.com/repos/octocat/Hello-World/commits{/sha}")
                .compareUrl("https://api.github.com/repos/octocat/Hello-World/compare/{base}...{head}")
                .contentsUrl("https://api.github.com/repos/octocat/Hello-World/contents/{+path}")
                .contributorsUrl("https://api.github.com/repos/octocat/Hello-World/contributors")
                .deploymentsUrl("https://api.github.com/repos/octocat/Hello-World/deployments")
                .downloadsUrl("https://api.github.com/repos/octocat/Hello-World/downloads")
                .eventsUrl("https://api.github.com/repos/octocat/Hello-World/events")
                .forksUrl("https://api.github.com/repos/octocat/Hello-World/forks")
                .gitCommitsUrl("https://api.github.com/repos/octocat/Hello-World/git/commits{/sha}")
                .gitRefsUrl("https://api.github.com/repos/octocat/Hello-World/git/refs{/sha}")
                .gitTagsUrl("https://api.github.com/repos/octocat/Hello-World/git/tags{/sha}")
                .issueCommentUrl("https://api.github.com/repos/octocat/Hello-World/issues/comments{/number}")
                .issueEventsUrl("https://api.github.com/repos/octocat/Hello-World/issues/events{/number}")
                .issuesUrl("https://api.github.com/repos/octocat/Hello-World/issues{/number}")
                .keysUrl("https://api.github.com/repos/octocat/Hello-World/keys{/key_id}")
                .labelsUrl("https://api.github.com/repos/octocat/Hello-World/labels{/name}")
                .languagesUrl("https://api.github.com/repos/octocat/Hello-World/languages")
                .mergesUrl("https://api.github.com/repos/octocat/Hello-World/merges")
                .milestonesUrl("https://api.github.com/repos/octocat/Hello-World/milestones{/number}")
                .notificationsUrl(
                        "https://api.github.com/repos/octocat/Hello-World/notifications{?since,all,participating}")
                .pullsUrl("https://api.github.com/repos/octocat/Hello-World/pulls{/number}")
                .releasesUrl("https://api.github.com/repos/octocat/Hello-World/releases{/id}")
                .stargazersUrl("https://api.github.com/repos/octocat/Hello-World/stargazers")
                .statusesUrl("https://api.github.com/repos/octocat/Hello-World/statuses/{sha}")
                .subscribersUrl("https://api.github.com/repos/octocat/Hello-World/subscribers")
                .subscriptionUrl("https://api.github.com/repos/octocat/Hello-World/subscription")
                .tagsUrl("https://api.github.com/repos/octocat/Hello-World/tags")
                .teamsUrl("https://api.github.com/repos/octocat/Hello-World/teams")
                .treesUrl("https://api.github.com/repos/octocat/Hello-World/git/trees{/sha}")
                .hooksUrl("https://api.github.com/repos/octocat/Hello-World/hooks")
                .build();
    }

    public static GitHubSimpleUser simpleUser() {
        return GitHubSimpleUserBuilder.builder()
                .name("name")
                .email("email")
                .login("octocat")
                .id(3_000_000_000L)
                .nodeId("MDQ6VXNlcjE=")
                .avatarUrl("https://github.com/images/error/octocat_happy.gif")
                .gravatarId("41d064eb2195891e12d0413f63227ea7")
                .url("https://api.github.com/users/octocat")
                .htmlUrl("https://github.com/octocat")
                .followersUrl("https://api.github.com/users/octocat/followers")
                .followingUrl("https://api.github.com/users/octocat/following{/other_user}")
                .gistsUrl("https://api.github.com/users/octocat/gists{/gist_id}")
                .starredUrl("https://api.github.com/users/octocat/starred{/owner}{/repo}")
                .subscriptionsUrl("https://api.github.com/users/octocat/subscriptions")
                .organizationsUrl("https://api.github.com/users/octocat/orgs")
                .reposUrl("https://api.github.com/users/octocat/repos")
                .eventsUrl("https://api.github.com/users/octocat/events{/privacy}")
                .receivedEventsUrl("https://api.github.com/users/octocat/received_events")
                .type("User")
                .siteAdmin(true)
                .starredAt(Instant.parse("2026-01-01T00:00:00Z"))
                .userViewType(GitHubUserViewType.PUBLIC)
                .build();
    }

    public static GitHubSubIssuesSummary subIssuesSummary() {
        return GitHubSubIssuesSummaryBuilder.builder()
                .total(1)
                .completed(1)
                .percentCompleted(1)
                .build();
    }

    public static GitHubTeam team() {
        return GitHubTeamBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .name("name")
                .slug("slug")
                .description("description")
                .privacy("privacy")
                .notificationSetting("notification_setting")
                .permission("permission")
                .permissions(repositoryPermissions())
                .url("url")
                .htmlUrl("https://github.com/orgs/rails/teams/core")
                .membersUrl("members_url")
                .repositoriesUrl("repositories_url")
                .type(GitHubTeamOwnershipType.ENTERPRISE)
                .accessSource(GitHubTeamAccessSource.DIRECT)
                .organizationId(3_000_000_000L)
                .enterpriseId(3_000_000_000L)
                .parent(teamSimple())
                .build();
    }

    public static GitHubTeamOrganizationPlan teamOrganizationPlan() {
        return GitHubTeamOrganizationPlanBuilder.builder()
                .name("name")
                .space(1)
                .privateRepos(1)
                .filledSeats(1)
                .seats(1)
                .build();
    }

    public static GitHubTeamSimple teamSimple() {
        return GitHubTeamSimpleBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDQ6VGVhbTE=")
                .url("https://api.github.com/organizations/1/team/1")
                .membersUrl("https://api.github.com/organizations/1/team/1/members{/member}")
                .name("Justice League")
                .description("A great team.")
                .permission("admin")
                .privacy("closed")
                .notificationSetting("notifications_enabled")
                .htmlUrl("https://github.com/orgs/rails/teams/core")
                .repositoriesUrl("https://api.github.com/organizations/1/team/1/repos")
                .slug("justice-league")
                .ldapDn("uid=example,ou=users,dc=github,dc=com")
                .type(GitHubTeamOwnershipType.ENTERPRISE)
                .organizationId(3_000_000_000L)
                .enterpriseId(3_000_000_000L)
                .build();
    }

    public static GitHubUpdateWebhookConfigForRepoPayload updateWebhookConfigForRepoPayload() {
        return GitHubUpdateWebhookConfigForRepoPayloadBuilder.builder()
                .url("https://example.com/webhook")
                .contentType("\"json\"")
                .secret("\"********\"")
                .insecureSsl(GitHubWebhookConfigInsecureSsl.of("text"))
                .build();
    }

    public static GitHubVerification verification() {
        return GitHubVerificationBuilder.builder()
                .verified(true)
                .reason("reason")
                .payload("payload")
                .signature("signature")
                .verifiedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubWebhookConfig webhookConfig() {
        return GitHubWebhookConfigBuilder.builder()
                .url("https://example.com/webhook")
                .contentType("\"json\"")
                .secret("\"********\"")
                .insecureSsl(GitHubWebhookConfigInsecureSsl.of("text"))
                .build();
    }
}
