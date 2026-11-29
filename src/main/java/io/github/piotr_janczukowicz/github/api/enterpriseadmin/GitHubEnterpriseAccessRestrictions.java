package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubEnterpriseAccessRestrictions(String message, String headerName, String headerValue) {
    public GitHubEnterpriseAccessRestrictions {
        requireNonNull(message, "message");
        requireNonNull(headerName, "headerName");
        requireNonNull(headerValue, "headerValue");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code headerValue} redacted
     */
    @Override
    public String toString() {
        return "GitHubEnterpriseAccessRestrictions[message=" + message + ", headerName=" + headerName
                + ", headerValue=<redacted>]";
    }
}
