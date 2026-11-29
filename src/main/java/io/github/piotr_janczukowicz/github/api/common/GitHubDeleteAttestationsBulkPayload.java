package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubDeleteAttestationsBulkPayload(
        @Nullable List<String> subjectDigests, @Nullable List<Long> attestationIds) {
    public GitHubDeleteAttestationsBulkPayload {
        subjectDigests = ListUtils.copy(requireSizeBetween(subjectDigests, 1, 1024, "subjectDigests"));
        attestationIds = ListUtils.copy(requireSizeBetween(attestationIds, 1, 1024, "attestationIds"));
        if ((subjectDigests == null && attestationIds == null) || (subjectDigests != null && attestationIds != null)) {
            throw new IllegalArgumentException("exactly one of subjectDigests or attestationIds is required");
        }
    }
}
