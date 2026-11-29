package io.github.piotr_janczukowicz.github.api.apps;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegrationInstallationRequestAccount;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubIntegrationInstallationRequest(
        long id,
        @Nullable String nodeId,
        GitHubIntegrationInstallationRequestAccount account,
        GitHubSimpleUser requester,
        Instant createdAt) {
    public GitHubIntegrationInstallationRequest {
        requireNonNull(account, "account");
        requireNonNull(requester, "requester");
        requireNonNull(createdAt, "createdAt");
    }
}
