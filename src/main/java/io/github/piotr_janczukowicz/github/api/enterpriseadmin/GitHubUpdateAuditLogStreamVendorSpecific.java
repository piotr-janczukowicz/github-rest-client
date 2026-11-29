package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonSubTypes({
    @JsonSubTypes.Type(value = GitHubAzureBlobConfig.class, name = "Azure Blob Storage"),
    @JsonSubTypes.Type(value = GitHubAzureHubConfig.class, name = "Azure Event Hubs"),
    @JsonSubTypes.Type(value = GitHubUpdateAuditLogStreamVendorSpecific.AmazonS3.class, name = "Amazon S3"),
    @JsonSubTypes.Type(value = GitHubSplunkConfig.class, name = "Splunk"),
    @JsonSubTypes.Type(value = GitHubHecConfig.class, name = "HTTPS Event Collector"),
    @JsonSubTypes.Type(value = GitHubGoogleCloudConfig.class, name = "Google Cloud Storage"),
    @JsonSubTypes.Type(value = GitHubDatadogConfig.class, name = "Datadog"),
    @JsonSubTypes.Type(value = GitHubUpdateAuditLogStreamEmptyVendorSpecific.class, name = "Microsoft Agent 365")
})
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
public sealed interface GitHubUpdateAuditLogStreamVendorSpecific
        permits GitHubAzureBlobConfig,
                GitHubAzureHubConfig,
                GitHubUpdateAuditLogStreamVendorSpecific.AmazonS3,
                GitHubSplunkConfig,
                GitHubHecConfig,
                GitHubGoogleCloudConfig,
                GitHubDatadogConfig,
                GitHubUpdateAuditLogStreamEmptyVendorSpecific {
    @JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
    record AmazonS3(@JsonValue GitHubAmazonS3Config value) implements GitHubUpdateAuditLogStreamVendorSpecific {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public AmazonS3 {
            requireNonNull(value, "value");
        }
    }
}
