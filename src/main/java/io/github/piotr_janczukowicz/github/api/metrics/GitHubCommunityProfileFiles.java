package io.github.piotr_janczukowicz.github.api.metrics;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubCodeOfConductSimple;
import io.github.piotr_janczukowicz.github.api.common.GitHubLicenseSimple;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCommunityProfileFiles(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubCodeOfConductSimple codeOfConduct,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubCommunityHealthFile codeOfConductFile,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubLicenseSimple license,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubCommunityHealthFile contributing,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubCommunityHealthFile readme,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubCommunityHealthFile issueTemplate,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubCommunityHealthFile pullRequestTemplate) {}
