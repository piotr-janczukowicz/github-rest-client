package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
public enum GitHubListEnterpriseBypassRequestsRequestStatus {
    COMPLETED("completed"),
    CANCELLED("cancelled"),
    APPROVED("approved"),
    EXPIRED("expired"),
    DELETED("deleted"),
    DENIED("denied"),
    OPEN("open"),
    ALL("all");

    private static final EnumUtils.ValueIndex<GitHubListEnterpriseBypassRequestsRequestStatus> VALUE_INDEX =
            EnumUtils.index(
                    GitHubListEnterpriseBypassRequestsRequestStatus.class,
                    GitHubListEnterpriseBypassRequestsRequestStatus::value);

    private final String value;

    GitHubListEnterpriseBypassRequestsRequestStatus(final String value) {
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
    public static GitHubListEnterpriseBypassRequestsRequestStatus of(final String value) {
        return VALUE_INDEX.require(value, "list enterprise bypass requests request status");
    }
}
