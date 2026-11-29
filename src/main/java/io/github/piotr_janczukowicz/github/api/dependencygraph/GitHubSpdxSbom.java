package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSpdxSbom(
        @JsonProperty("SPDXID") String spdxId,
        @JsonProperty("spdxVersion") String spdxVersion,
        @Nullable String comment,
        @JsonProperty("creationInfo") GitHubSpdxSbomCreationInfo creationInfo,
        String name,
        @JsonProperty("dataLicense") String dataLicense,
        @JsonProperty("documentNamespace") String documentNamespace,
        List<GitHubSpdxSbomPackage> packages,
        @Nullable List<GitHubSpdxSbomRelationship> relationships) {
    public GitHubSpdxSbom {
        requireNonNull(spdxId, "spdxId");
        requireNonNull(spdxVersion, "spdxVersion");
        requireNonNull(creationInfo, "creationInfo");
        requireNonNull(name, "name");
        requireNonNull(dataLicense, "dataLicense");
        requireNonNull(documentNamespace, "documentNamespace");
        requireNonNull(packages, "packages");
    }
}
