# Known issues

Places where the published API description is wrong or ambiguous, and what this library does about each. Every item names the Java types it affects. A response that does not decode, or a value that surprises you and is not listed here, is worth an issue.

## `actions`

- **Where:** `GitHubActionsArtifactsApi` (`downloadArtifact()`), `GitHubDownloadArtifactArchiveFormat`
  - **The API description:** The archive format of an artifact download is described as a string, and only the text says that it must be `zip`.
  - **This library:** `downloadArtifact` takes a `GitHubDownloadArtifactArchiveFormat`, an enum with the single constant `ZIP`.
  - **You see:** Pass `GitHubDownloadArtifactArchiveFormat.ZIP` instead of a string.

- **Where:** `GitHubJobStepStatus`
  - **The API description:** `status` of the steps of a job lists `queued`, `in_progress` and `completed`, but GitHub also sends `pending` for a step that has not been picked up.
  - **This library:** `GitHubJobStepStatus` has a `PENDING` constant.
  - **You see:** Handle `PENDING` wherever you switch on the status of a step.

- **Where:** `GitHubWorkflowRun` (`conclusion`, `status`)
  - **The API description:** `status` and `conclusion` of a workflow run are described as free text, while a check suite of the same description lists the values, among them `startup_failure`.
  - **This library:** They are the enums of a check suite, `GitHubCheckSuiteStatus` and `GitHubCheckSuiteConclusion`.
  - **You see:** Enums where the reference shows text; a value GitHub adds later reads as `UNRECOGNIZED`.

## `activity`

- **Where:** `GitHubActivityStarringApi` (`listReposStarredByUser()`, `listReposStarredByUserWithStarredAt()`)
  - **The API description:** Listing the repositories a user starred is described as answering either repositories or starred repositories with the time of the star, without saying which one arrives.
  - **This library:** Two methods: `listReposStarredByUser` returns repositories, `listReposStarredByUserWithStarredAt` also gives the time of each star.
  - **You see:** Call `listReposStarredByUserWithStarredAt` when you need to know when each star was given.

- **Where:** `GitHubActivityStarringApi` (`listStargazersForRepo()`, `listStargazersForRepoWithStarredAt()`)
  - **The API description:** Listing stargazers is described as answering either users or stargazers with the time of the star, without saying which one arrives.
  - **This library:** Two methods: `listStargazersForRepo` returns users, `listStargazersForRepoWithStarredAt` also gives the time of each star.
  - **You see:** Call `listStargazersForRepoWithStarredAt` when you need to know when each star was given.

- **Where:** `GitHubThreadSubject` (`latest_comment_url`, `url`)
  - **The API description:** `url` and `latest_comment_url` of a notification subject are described as always present, but GitHub sends `null` for subjects without them, such as discussions and releases.
  - **This library:** Both are optional.
  - **You see:** Either can be `null`; check it before you follow the link.

## `agentautomations`

- **Where:** `GitHubAutomationReasoningEffort`, `GitHubCreateRepoAutomationPayload` (`reasoning_effort`), `GitHubEditRepoAutomationPayload` (`reasoning_effort`)
  - **The API description:** `reasoning_effort` of the agent automation requests is described as an empty text or one of six values, so no single type fits.
  - **This library:** It is one `GitHubAutomationReasoningEffort` enum with an `EMPTY` constant for the empty text.
  - **You see:** Use `EMPTY` to send no override, or to clear the override of an automation.

## `campaigns`

- **Where:** `GitHubCreateCampaignPayload` (`code_scanning_alerts`, `secret_scanning_alerts`)
  - **The API description:** The request to create a campaign requires `secret_scanning_alerts` in one of its two forms, but the description does not declare that property.
  - **This library:** `GitHubCreateCampaignPayload` has `secretScanningAlerts` and requires exactly one of it and `codeScanningAlerts`.
  - **You see:** Set exactly one of `codeScanningAlerts` and `secretScanningAlerts`.

## `commits`

- **Where:** `GitHubCombinedCommitStatus` (`state`)
  - **The API description:** `state` of a combined commit status is described as free text, while the descriptions, the requests and the GraphQL API name the values.
  - **This library:** `state` is a `GitHubCombinedCommitStatusState`.
  - **You see:** An enum where the reference shows text; a value GitHub adds later reads as `UNRECOGNIZED`.

- **Where:** `GitHubCommitStatus` (`state`), `GitHubSimpleCommitStatus` (`state`)
  - **The API description:** `state` of a commit status is described as free text, while the descriptions, the requests and the GraphQL API name the values.
  - **This library:** `state` is a `GitHubCommitStatusState`.
  - **You see:** An enum where the reference shows text; a value GitHub adds later reads as `UNRECOGNIZED`.

## `common`

- **Where:** `GitHubAutoMerge` (`commit_message`, `commit_title`)
  - **The API description:** `commit_title` and `commit_message` of the auto-merge status of a pull request are described as always present, but GitHub sends `null` when auto-merge was enabled without a custom title or message.
  - **This library:** Both are optional.
  - **You see:** Either can be `null`; fall back to the default merge text.

- **Where:** `GitHubFullRepository` (`visibility`), `GitHubMinimalRepository` (`visibility`), `GitHubRepository` (`visibility`)
  - **The API description:** `visibility` of a repository is described as free text, while the create and update requests accept only `public`, `private` and `internal`.
  - **This library:** `visibility` is `GitHubRepositoryVisibility`, the enum the requests use.
  - **You see:** An enum where the reference shows text; a value GitHub adds later reads as `UNRECOGNIZED`.

- **Where:** `GitHubIssue` (`state`)
  - **The API description:** `state` of an issue is described as free text, while the descriptions, the requests and the GraphQL API name the values.
  - **This library:** `state` is a `GitHubIssueState`.
  - **You see:** An enum where the reference shows text; a value GitHub adds later reads as `UNRECOGNIZED`.

- **Where:** `GitHubPullRequestLabel` (`archived_at`)
  - **The API description:** The labels of a pull request are required to carry `archived_at`, but the description does not declare that property.
  - **This library:** Each label has `archivedAt`, an optional `Instant`, as a label has elsewhere.
  - **You see:** Check `archivedAt` for `null`; it is set for an archived label.

- **Where:** `GitHubRuleSuite` (`rule_evaluations[].metadata`)
  - **The API description:** The `metadata` of a rule evaluation is one of two shapes, but both accept any object, so the properties alone do not say which shape arrived.
  - **This library:** `GitHubRuleSuiteMetadata` is told apart by the `type` next to it (`pull_request` or `required_status_checks`); any other `type` reads as an `Unknown` branch.
  - **You see:** Check the `type` of the evaluation before you read its metadata; a value this library does not know arrives as `Unknown`.

- **Where:** `GitHubRulesetVersionWithState` (`state`)
  - **The API description:** `state` of a ruleset version is described as a bare object, but its own examples show a complete repository ruleset.
  - **This library:** `state` is a `GitHubRepositoryRuleset`.
  - **You see:** Read the name, enforcement and rules of the version from `state`.

- **Where:** `GitHubSecurityAndAnalysisEnablement`
  - **The API description:** `status` of each `security_and_analysis` feature in the repository update request is described as free text that reads `enabled` or `disabled`, while the response declares those two values.
  - **This library:** The request and the response share `GitHubSecurityAndAnalysisEnablement`, an enum of `ENABLED` and `DISABLED`, inside `GitHubSecurityAndAnalysisStatus`.
  - **You see:** Pass `GitHubSecurityAndAnalysisEnablement.ENABLED` or `DISABLED` instead of text.

- **Where:** `GitHubSimpleUser` (`user_view_type`)
  - **The API description:** `user_view_type` of a user is described as free text, but the documentation names two forms of a user response, `public` and `private`.
  - **This library:** `user_view_type` is `GitHubUserViewType`, an enum of `public` and `private`.
  - **You see:** An enum where the reference shows text; a value GitHub adds later reads as `UNRECOGNIZED`.

## `dependencygraph`

- **Where:** `GitHubSpdxSbomPackage` (`SPDXID`, `downloadLocation`, `filesAnalyzed`, `name`)
  - **The API description:** The packages of an SPDX SBOM are described with every property optional, but a package always has `SPDXID`, `name`, `downloadLocation` and `filesAnalyzed`.
  - **This library:** `GitHubSpdxSbomPackage` requires those properties, and `versionInfo` stays optional.
  - **You see:** Those components are never `null`; check `versionInfo` before you use it.

- **Where:** `GitHubSpdxSbomRelationship` (`relatedSpdxElement`, `relationshipType`, `spdxElementId`)
  - **The API description:** The relationships of an SPDX SBOM are described with every property optional, but a relationship always has `relationshipType`, `spdxElementId` and `relatedSpdxElement`.
  - **This library:** `GitHubSpdxSbomRelationship` requires all three.
  - **You see:** Those components are never `null`.

## `deployments`

- **Where:** `GitHubDeploymentStatusState`
  - **The API description:** The state of a deployment status lists seven values, but GitHub also sends `waiting` for a deployment that waits for a protection rule.
  - **This library:** `GitHubDeploymentStatusState` has a `WAITING` constant.
  - **You see:** Handle `WAITING` wherever you switch on the state.

## `enterpriseadmin`

- **Where:** `GitHubCreateAuditLogStreamPayload` (`vendor_specific`), `GitHubUpdateAuditLogStreamPayload` (`vendor_specific`)
  - **The API description:** `vendor_specific` is one of several vendor settings, and the settings of one vendor can also match another's (the HTTPS Event Collector settings match the Splunk ones).
  - **This library:** `vendor_specific` has one record per vendor, chosen by `stream_type`.
  - **You see:** Set `stream_type` to the vendor you mean and give the settings of that vendor.

- **Where:** `GitHubEnterpriseAdminUsersApi` (`listPublicKeys()`), `GitHubListPublicKeysFilter` (`since`)
  - **The API description:** `since` of the list of public keys on GitHub Enterprise Server is described as text, but it is a time: only keys accessed after it are shown.
  - **This library:** `GitHubListPublicKeysFilter` takes an `Instant`.
  - **You see:** Pass an `Instant`, not a string or an id.

- **Where:** `GitHubGetAuditLogStreamConfigsItem`
  - **The API description:** The list of audit log stream configurations names required properties on the list, not on its items.
  - **This library:** Every property of `GitHubGetAuditLogStreamConfigsItem` is optional.
  - **You see:** Any property can be `null`; check the ones you rely on.

- **Where:** `GitHubGetEnterpriseInnersourceVulnerabilitySyncStatusResponse`
  - **The API description:** The response is one of two shapes, and the second accepts any object, so the properties alone do not tell a sync result from an error.
  - **This library:** `GitHubGetEnterpriseInnersourceVulnerabilitySyncStatusResponse` is a `GitHubExternalVulnerabilitySyncResult` or, for anything else, a `GitHubGetEnterpriseInnersourceVulnerabilitySyncStatusResponseError`, which requires nothing.
  - **You see:** A 202 processing status reads as `UNRECOGNIZED`, and an object that matches neither shape reads as the error record.

- **Where:** `GitHubGrantCredentialAuthorizationsResponse`
  - **The API description:** The response is one of several credential shapes that differ only by `credential_type` and `fingerprint`, and a value can match more than one.
  - **This library:** `GitHubGrantCredentialAuthorizationsResponse` is told apart by `credential_type` (`ClassicPat` or `SshKey`); any other type reads as an `Unknown` branch.
  - **You see:** Check `credential_type` before you use the value; an unlisted type arrives as `Unknown`.

- **Where:** `GitHubLdapMappingTeam`
  - **The API description:** `parent` of an LDAP mapping team on GitHub Enterprise Server is described with the type `null` only, so it could never hold a value.
  - **This library:** `GitHubLdapMappingTeam` has no `parent` component.
  - **You see:** There is no `parent()` to call.

- **Where:** `GitHubManageMaintenanceStatus` (`scheduled_time`)
  - **The API description:** `scheduled_time` of the maintenance status of GitHub Enterprise Server is described as a date, but its own example is a date and time with an offset.
  - **This library:** It is read as an `Instant`.
  - **You see:** An `Instant` where the reference shows a date.

## `gists`

- **Where:** `GitHubGistSimpleForkOf`
  - **The API description:** `fork_of` of a gist is described with `forks` and `history` lists of untyped items, but GitHub does not send them for the parent of a fork.
  - **This library:** `GitHubGistSimpleForkOf` has no `forks` and no `history`.
  - **You see:** Do not look for `forks` or `history` on `forkOf`.

## `issues`

- **Where:** `GitHubIssueEventForIssue`
  - **The API description:** `GitHubIssueEventForIssue` is one of several object shapes, and nothing in the data says which one arrived.
  - **This library:** One record with the properties of every shape; a property is required only where every shape requires it.
  - **You see:** The properties of the other shapes are `null`, and the record does not say which shape arrived.

- **Where:** `GitHubTimelineEvent`
  - **The API description:** `GitHubTimelineEvent` is one of several object shapes, and nothing in the data says which one arrived.
  - **This library:** One record with the properties of every shape; a property is required only where every shape requires it.
  - **You see:** The properties of the other shapes are `null`, and the record does not say which shape arrived.

## `markdown`

- **Where:** `GitHubMarkdownApi` (`renderRaw()`)
  - **The API description:** The request body of the raw markdown rendering is described as optional, but a call without a body renders nothing.
  - **This library:** `renderRaw` always takes the text and its content type.
  - **You see:** There is no overload that sends no body.

## `migrations`

- **Where:** `GitHubImport` (`use_lfs`)
  - **The API description:** `use_lfs` of an import is described as a boolean, while the request that sets the LFS preference of the same import sends the texts `opt_in` and `opt_out`.
  - **This library:** `useLfs` is a `GitHubImportLfsPreference`, a union of a boolean and an enum of `opt_in`, `opt_out` and `undecided`.
  - **You see:** Check which kind of value you got; any other text reads as `UNRECOGNIZED`.

## `organizations`

- **Where:** `GitHubUserRoleAssignment` (`type`)
  - **The API description:** `type` of a user role assignment is described as free text, while the webhook user objects of the same description list `User`, `Organization` and `Bot`.
  - **This library:** `type` is a `GitHubUserType`, an enum of those three values.
  - **You see:** An enum where the reference shows text; a value GitHub adds later reads as `UNRECOGNIZED`.

- **Where:** `GitHubUserRoleAssignment` (`user_view_type`)
  - **The API description:** `user_view_type` of a user is described as free text, but the documentation names two forms of a user response, `public` and `private`.
  - **This library:** `user_view_type` is `GitHubUserViewType`, an enum of `public` and `private`.
  - **You see:** An enum where the reference shows text; a value GitHub adds later reads as `UNRECOGNIZED`.

## `packages`

- **Where:** `GitHubPackageDockerMetadata` (`tags[]`)
  - **The API description:** The Docker metadata of a package version declares its list as `tag`, while the same description requires `tags`.
  - **This library:** The list is `tags`, a `List<String>`.
  - **You see:** Read `GitHubPackageDockerMetadata.tags()`; there is no `tag` component.

## `projects`

- **Where:** `GitHubCreateProjectViewPayload` (`sort_by[]`), `GitHubProjectView` (`sort_by[]`), `GitHubProjectViewSort`
  - **The API description:** Each element of `sort_by` of a project view is described as an array of integer or string items, while the description says it is a field id followed by `asc` or `desc`.
  - **This library:** Each element is a `GitHubProjectViewSort` with a `fieldId` and a `GitHubProjectViewSortDirection`.
  - **You see:** Build a pair as `new GitHubProjectViewSort(fieldId, direction)`; it is sent and read as a two-item array.

## `pullrequests`

- **Where:** `GitHubPullRequestLabelItem` (`archived_at`)
  - **The API description:** The labels of a pull request are required to carry `archived_at`, but the description does not declare that property.
  - **This library:** Each label has `archivedAt`, an optional `Instant`, as a label has elsewhere.
  - **You see:** Check `archivedAt` for `null`; it is set for an archived label.

- **Where:** `GitHubPullRequestReview` (`state`)
  - **The API description:** `state` of a pull request review is described as free text, while the descriptions, the requests and the GraphQL API name the values.
  - **This library:** `state` is a `GitHubPullRequestReviewState`.
  - **You see:** An enum where the reference shows text; a value GitHub adds later reads as `UNRECOGNIZED`.

## `releases`

- **Where:** `GitHubReleasesAssetsApi` (`uploadReleaseAsset()`)
  - **The API description:** The request body of a release asset upload is described as optional, but the upload needs the file.
  - **This library:** `uploadReleaseAsset` always takes the body.
  - **You see:** There is no overload that sends no body.

## `repositories`

- **Where:** `GitHubTransferRepositoryPayload` (`custom_properties`)
  - **The API description:** A custom property value of a repository transfer is a string, `null` or a list of strings.
  - **This library:** The payload takes a map of objects, as the repositories return it.
  - **You see:** Give each custom property a text or a list of texts.

- **Where:** `GitHubUpdateRepositorySecurityAndAnalysis` (`advanced_security`, `code_security`, `secret_scanning`, `secret_scanning_ai_detection`, `secret_scanning_delegated_alert_dismissal`, `secret_scanning_delegated_bypass`, `secret_scanning_non_provider_patterns`, `secret_scanning_push_protection`, `secret_scanning_validity_checks`)
  - **The API description:** `status` of each `security_and_analysis` feature in the repository update request is described as free text that reads `enabled` or `disabled`, while the response declares those two values.
  - **This library:** The request and the response share `GitHubSecurityAndAnalysisEnablement`, an enum of `ENABLED` and `DISABLED`, inside `GitHubSecurityAndAnalysisStatus`.
  - **You see:** Pass `GitHubSecurityAndAnalysisEnablement.ENABLED` or `DISABLED` instead of text.

## `search`

- **Where:** `GitHubIssueSearchResultItem` (`state`)
  - **The API description:** `state` of an issue is described as free text, while the descriptions, the requests and the GraphQL API name the values.
  - **This library:** `state` is a `GitHubIssueState`.
  - **You see:** An enum where the reference shows text; a value GitHub adds later reads as `UNRECOGNIZED`.

- **Where:** `GitHubRepoSearchResultItem` (`has_downloads`)
  - **The API description:** `has_downloads` of a repository search result is described as always present, but the search results omit it.
  - **This library:** It is optional.
  - **You see:** Check `hasDownloads` for `null`.

- **Where:** `GitHubRepoSearchResultItem` (`visibility`)
  - **The API description:** `visibility` of a repository is described as free text, while the create and update requests accept only `public`, `private` and `internal`.
  - **This library:** `visibility` is `GitHubRepositoryVisibility`, the enum the requests use.
  - **You see:** An enum where the reference shows text; a value GitHub adds later reads as `UNRECOGNIZED`.

- **Where:** `GitHubUserSearchResultItem` (`type`)
  - **The API description:** `type` of a user search result is described as free text, while the webhook user objects of the same description list `User`, `Organization` and `Bot`.
  - **This library:** `type` is a `GitHubUserType`, an enum of those three values.
  - **You see:** An enum where the reference shows text; a value GitHub adds later reads as `UNRECOGNIZED`.

- **Where:** `GitHubUserSearchResultItem` (`user_view_type`)
  - **The API description:** `user_view_type` of a user is described as free text, but the documentation names two forms of a user response, `public` and `private`.
  - **This library:** `user_view_type` is `GitHubUserViewType`, an enum of `public` and `private`.
  - **You see:** An enum where the reference shows text; a value GitHub adds later reads as `UNRECOGNIZED`.

## `securityadvisories`

- **Where:** `GitHubSecurityAdvisoryEcosystem`
  - **The API description:** The package ecosystem of a vulnerability in a security advisory lists thirteen values, but GitHub also sends `vs code` and the empty text.
  - **This library:** `GitHubSecurityAdvisoryEcosystem` has `VS_CODE` and `EMPTY` constants.
  - **You see:** Handle both wherever you switch on the ecosystem.

## `teams`

- **Where:** `GitHubTeamMember` (`user_view_type`)
  - **The API description:** `user_view_type` of a user is described as free text, but the documentation names two forms of a user response, `public` and `private`.
  - **This library:** `user_view_type` is `GitHubUserViewType`, an enum of `public` and `private`.
  - **You see:** An enum where the reference shows text; a value GitHub adds later reads as `UNRECOGNIZED`.

- **Where:** `GitHubTeamRepository` (`visibility`)
  - **The API description:** `visibility` of a repository is described as free text, while the create and update requests accept only `public`, `private` and `internal`.
  - **This library:** `visibility` is `GitHubRepositoryVisibility`, the enum the requests use.
  - **You see:** An enum where the reference shows text; a value GitHub adds later reads as `UNRECOGNIZED`.

## `users`

- **Where:** `GitHubAuthenticatedUser` (`user_view_type`), `GitHubUser` (`user_view_type`)
  - **The API description:** `user_view_type` of a user is described as free text, but the documentation names two forms of a user response, `public` and `private`.
  - **This library:** `user_view_type` is `GitHubUserViewType`, an enum of `public` and `private`.
  - **You see:** An enum where the reference shows text; a value GitHub adds later reads as `UNRECOGNIZED`.

- **Where:** `GitHubGpgKeySubkey` (`subkeys[]`)
  - **The API description:** `subkeys` of a GPG subkey is described as an array without a type for its items.
  - **This library:** It is a `List<GitHubGpgKeySubkey>`.
  - **You see:** A nested subkey has the same properties as the subkey that holds it.

- **Where:** `GitHubUser` (`type`)
  - **The API description:** `type` of a public user is described as free text, while the webhook user objects of the same description list `User`, `Organization` and `Bot`.
  - **This library:** `type` is a `GitHubUserType`, an enum of those three values.
  - **You see:** An enum where the reference shows text; a value GitHub adds later reads as `UNRECOGNIZED`.
