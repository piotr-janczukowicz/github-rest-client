package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
public enum GitHubUpdateAuditLogStreamType {
    AZURE_BLOB_STORAGE("Azure Blob Storage"),
    AZURE_EVENT_HUBS("Azure Event Hubs"),
    AMAZON_S3("Amazon S3"),
    SPLUNK("Splunk"),
    HTTPS_EVENT_COLLECTOR("HTTPS Event Collector"),
    GOOGLE_CLOUD_STORAGE("Google Cloud Storage"),
    DATADOG("Datadog"),
    MICROSOFT_AGENT_365("Microsoft Agent 365");

    private static final EnumUtils.ValueIndex<GitHubUpdateAuditLogStreamType> VALUE_INDEX =
            EnumUtils.index(GitHubUpdateAuditLogStreamType.class, GitHubUpdateAuditLogStreamType::value);

    private final String value;

    GitHubUpdateAuditLogStreamType(final String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    @JsonCreator
    public static GitHubUpdateAuditLogStreamType of(final String value) {
        return VALUE_INDEX.require(value, "update audit log stream type");
    }
}
