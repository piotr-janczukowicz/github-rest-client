package io.github.piotr_janczukowicz.github.api.dependabot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubDependabotAlertWithRepository(
        int number,
        GitHubDependabotAlertState state,
        GitHubDependabotAlertDependency dependency,
        GitHubDependabotAlertSecurityAdvisory securityAdvisory,
        GitHubDependabotAlertSecurityVulnerability securityVulnerability,
        String url,
        String htmlUrl,
        Instant createdAt,
        Instant updatedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant dismissedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser dismissedBy,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubDependabotAlertDismissedReason dismissedReason,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String dismissedComment,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant fixedAt,
        @Nullable Instant autoDismissedAt,
        @Nullable GitHubDependabotAlertDismissalRequest dismissalRequest,
        @Nullable List<GitHubSimpleUser> assignees,
        @Nullable GitHubDependabotAlertWithRepositoryReachability reachability,
        GitHubSimpleRepository repository) {
    public GitHubDependabotAlertWithRepository {
        requireNonNull(state, "state");
        requireNonNull(dependency, "dependency");
        requireNonNull(securityAdvisory, "securityAdvisory");
        requireNonNull(securityVulnerability, "securityVulnerability");
        requireNonNull(url, "url");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireMaxLength(dismissedComment, 280, "dismissedComment");
        requireNonNull(repository, "repository");
    }
}
