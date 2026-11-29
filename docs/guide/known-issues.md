# Known issues

Places where the published API description is wrong or ambiguous, and what this library does about each. Every item names the Java types it affects. A response that does not decode, or a value that surprises you and is not listed here, is worth an issue.

## `common`

- **Where:** `GitHubRuleSuite` (`rule_evaluations[].metadata`)
  - **The API description:** The `metadata` of a rule evaluation is one of two shapes, but both accept any object, so the properties alone do not say which shape arrived.
  - **This library:** `GitHubRuleSuiteMetadata` is told apart by the `type` next to it (`pull_request` or `required_status_checks`); any other `type` reads as an `Unknown` branch.
  - **You see:** Check the `type` of the evaluation before you read its metadata; a value this library does not know arrives as `Unknown`.

## `enterpriseadmin`

- **Where:** `GitHubCreateAuditLogStreamPayload` (`vendor_specific`), `GitHubUpdateAuditLogStreamPayload` (`vendor_specific`)
  - **The API description:** `vendor_specific` is one of several vendor settings, and the settings of one vendor can also match another's (the HTTPS Event Collector settings match the Splunk ones).
  - **This library:** `vendor_specific` has one record per vendor, chosen by `stream_type`.
  - **You see:** Set `stream_type` to the vendor you mean and give the settings of that vendor.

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

## `issues`

- **Where:** `GitHubIssueEventForIssue`
  - **The API description:** `GitHubIssueEventForIssue` is one of several object shapes, and nothing in the data says which one arrived.
  - **This library:** One record with the properties of every shape; a property is required only where every shape requires it.
  - **You see:** The properties of the other shapes are `null`, and the record does not say which shape arrived.

- **Where:** `GitHubTimelineEvent`
  - **The API description:** `GitHubTimelineEvent` is one of several object shapes, and nothing in the data says which one arrived.
  - **This library:** One record with the properties of every shape; a property is required only where every shape requires it.
  - **You see:** The properties of the other shapes are `null`, and the record does not say which shape arrived.
