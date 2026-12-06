package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertyValue;
import java.util.List;

@Generated
public final class GitHubCustomPropertiesForOrgsCreateOrUpdateValuesPayloadBuilder {

    private List<GitHubCustomPropertyValue> properties;

    private GitHubCustomPropertiesForOrgsCreateOrUpdateValuesPayloadBuilder() {}

    public static GitHubCustomPropertiesForOrgsCreateOrUpdateValuesPayloadBuilder builder() {
        return new GitHubCustomPropertiesForOrgsCreateOrUpdateValuesPayloadBuilder();
    }

    public static GitHubCustomPropertiesForOrgsCreateOrUpdateValuesPayloadBuilder builder(final GitHubCustomPropertiesForOrgsCreateOrUpdateValuesPayload from) {
        return new GitHubCustomPropertiesForOrgsCreateOrUpdateValuesPayloadBuilder()
                .properties(from.properties());
    }

    public GitHubCustomPropertiesForOrgsCreateOrUpdateValuesPayloadBuilder properties(final List<GitHubCustomPropertyValue> properties) {
        this.properties = properties;
        return this;
    }

    public GitHubCustomPropertiesForOrgsCreateOrUpdateValuesPayload build() {
        return new GitHubCustomPropertiesForOrgsCreateOrUpdateValuesPayload(properties);
    }
}
