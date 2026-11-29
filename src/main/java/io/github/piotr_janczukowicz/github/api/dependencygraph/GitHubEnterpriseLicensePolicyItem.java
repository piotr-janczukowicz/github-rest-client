package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubEnterpriseLicensePolicyItem(
        GitHubEnterpriseLicensePolicyItemLicenses licenses, List<GitHubEnterpriseLicensePolicyItemPackage> packages) {
    public GitHubEnterpriseLicensePolicyItem {
        requireNonNull(licenses, "licenses");
        packages = ListUtils.copyOf(packages, "packages");
    }
}
