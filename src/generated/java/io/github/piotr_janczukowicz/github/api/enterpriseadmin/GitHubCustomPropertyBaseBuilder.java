package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCustomPropertyBaseBuilder {

    private String propertyName;
    private String url;
    private GitHubCustomPropertyBaseSourceType sourceType;
    private GitHubCustomPropertyBaseValueType valueType;
    private Boolean required;
    private GitHubCustomPropertyBaseDefaultValue defaultValue;
    private String description;
    private List<String> allowedValues;

    private GitHubCustomPropertyBaseBuilder() {}

    public static GitHubCustomPropertyBaseBuilder builder() {
        return new GitHubCustomPropertyBaseBuilder();
    }

    public static GitHubCustomPropertyBaseBuilder builder(final GitHubCustomPropertyBase from) {
        return new GitHubCustomPropertyBaseBuilder()
                .propertyName(from.propertyName())
                .url(from.url())
                .sourceType(from.sourceType())
                .valueType(from.valueType())
                .required(from.required())
                .defaultValue(from.defaultValue())
                .description(from.description())
                .allowedValues(from.allowedValues());
    }

    public GitHubCustomPropertyBaseBuilder propertyName(final String propertyName) {
        this.propertyName = propertyName;
        return this;
    }

    public GitHubCustomPropertyBaseBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCustomPropertyBaseBuilder sourceType(final GitHubCustomPropertyBaseSourceType sourceType) {
        this.sourceType = sourceType;
        return this;
    }

    public GitHubCustomPropertyBaseBuilder valueType(final GitHubCustomPropertyBaseValueType valueType) {
        this.valueType = valueType;
        return this;
    }

    public GitHubCustomPropertyBaseBuilder required(final Boolean required) {
        this.required = required;
        return this;
    }

    public GitHubCustomPropertyBaseBuilder defaultValue(final GitHubCustomPropertyBaseDefaultValue defaultValue) {
        this.defaultValue = defaultValue;
        return this;
    }

    public GitHubCustomPropertyBaseBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCustomPropertyBaseBuilder allowedValues(final List<String> allowedValues) {
        this.allowedValues = allowedValues;
        return this;
    }

    public GitHubCustomPropertyBase build() {
        return new GitHubCustomPropertyBase(propertyName, url, sourceType, valueType, required, defaultValue, description, allowedValues);
    }
}
