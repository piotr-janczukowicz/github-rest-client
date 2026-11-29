package io.github.piotr_janczukowicz.github.api.campaigns;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubListOrgCampaignsSort {
    CREATED("created"),
    UPDATED("updated"),
    ENDS_AT("ends_at"),
    PUBLISHED("published");

    private static final EnumUtils.ValueIndex<GitHubListOrgCampaignsSort> VALUE_INDEX =
            EnumUtils.index(GitHubListOrgCampaignsSort.class, GitHubListOrgCampaignsSort::value);

    private final String value;

    GitHubListOrgCampaignsSort(final String value) {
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
    public static GitHubListOrgCampaignsSort of(final String value) {
        return VALUE_INDEX.require(value, "list org campaigns sort");
    }
}
