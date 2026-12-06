package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubCustomPropertyValueBuilder {

    private String propertyName;
    private OptionalNull<GitHubCustomPropertyValueValue> value;

    private GitHubCustomPropertyValueBuilder() {}

    public static GitHubCustomPropertyValueBuilder builder() {
        return new GitHubCustomPropertyValueBuilder();
    }

    public static GitHubCustomPropertyValueBuilder builder(final GitHubCustomPropertyValue from) {
        return new GitHubCustomPropertyValueBuilder()
                .propertyName(from.propertyName())
                .value(from.value());
    }

    public GitHubCustomPropertyValueBuilder propertyName(final String propertyName) {
        this.propertyName = propertyName;
        return this;
    }

    public GitHubCustomPropertyValueBuilder value(final OptionalNull<GitHubCustomPropertyValueValue> value) {
        this.value = value;
        return this;
    }

    public GitHubCustomPropertyValue build() {
        return new GitHubCustomPropertyValue(propertyName, value);
    }
}
