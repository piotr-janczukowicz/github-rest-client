package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubCreateAuditLogStreamPayload(
        boolean enabled,
        GitHubCreateAuditLogStreamType streamType,

        @JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXTERNAL_PROPERTY, property = "stream_type")
        GitHubCreateAuditLogStreamVendorSpecific vendorSpecific) {
    public GitHubCreateAuditLogStreamPayload {
        requireNonNull(streamType, "streamType");
        requireNonNull(vendorSpecific, "vendorSpecific");
    }
}
