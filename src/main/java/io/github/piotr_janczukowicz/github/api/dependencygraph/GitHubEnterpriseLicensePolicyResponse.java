package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubEnterpriseLicensePolicyResponse(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant createdAt,
        GitHubEnterpriseLicensePolicyItemLicenses licenses,
        List<GitHubEnterpriseLicensePolicyItemPackage> packages) {
    public GitHubEnterpriseLicensePolicyResponse {
        requireNonNull(licenses, "licenses");
        requireNonNull(packages, "packages");
    }
}
