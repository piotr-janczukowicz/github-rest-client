package io.github.piotr_janczukowicz.github.api.collaborators;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubRepositoryInvitation(
        long id,
        GitHubMinimalRepository repository,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser invitee,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser inviter,
        GitHubRepositoryInvitationPermission permissions,
        Instant createdAt,
        @Nullable Boolean expired,
        String url,
        String htmlUrl,
        String nodeId) {
    public GitHubRepositoryInvitation {
        requireNonNull(repository, "repository");
        requireNonNull(permissions, "permissions");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(url, "url");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(nodeId, "nodeId");
    }
}
