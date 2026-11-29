package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCreateAttestationPayloadCreateAttestationBundle(
        @JsonProperty("mediaType") @Nullable String mediaType,
        @JsonProperty("verificationMaterial") @Nullable Map<String, Object> verificationMaterial,
        @JsonProperty("dsseEnvelope") @Nullable Map<String, Object> dsseEnvelope) {
    public GitHubCreateAttestationPayloadCreateAttestationBundle {
        verificationMaterial = MapUtils.copyWithNullValues(verificationMaterial);
        dsseEnvelope = MapUtils.copyWithNullValues(dsseEnvelope);
    }
}
