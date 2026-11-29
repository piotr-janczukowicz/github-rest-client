package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubEnterpriseLicensePolicyItemPackage(
        GitHubEnterpriseLicensePolicyItemPackageManager packageManager,
        String name,
        GitHubEnterpriseLicensePolicyItemPackageAction action,
        String reason,
        List<String> extraAllowedSpdxIds,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant addedAt) {
    public GitHubEnterpriseLicensePolicyItemPackage {
        requireNonNull(packageManager, "packageManager");
        requireNonNull(name, "name");
        requireNonNull(action, "action");
        requireNonNull(reason, "reason");
        extraAllowedSpdxIds = ListUtils.copyOf(extraAllowedSpdxIds, "extraAllowedSpdxIds");
    }
}
