package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHEC)
public enum GitHubCreateNetworkConfigurationForEnterpriseComputeService {
    NONE("none"),
    ACTIONS("actions");

    private static final EnumUtils.ValueIndex<GitHubCreateNetworkConfigurationForEnterpriseComputeService> VALUE_INDEX =
            EnumUtils.index(
                    GitHubCreateNetworkConfigurationForEnterpriseComputeService.class,
                    GitHubCreateNetworkConfigurationForEnterpriseComputeService::value);

    private final String value;

    GitHubCreateNetworkConfigurationForEnterpriseComputeService(final String value) {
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
    public static GitHubCreateNetworkConfigurationForEnterpriseComputeService of(final String value) {
        return VALUE_INDEX.require(value, "create network configuration for enterprise compute service");
    }
}
