package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCustomPropertyBuilder {

    private String propertyName;
    private String url;
    private GitHubCustomPropertySourceType sourceType;
    private GitHubCustomPropertyValueType valueType;
    private Boolean required;
    private GitHubCustomPropertyDefaultValue defaultValue;
    private String description;
    private List<String> allowedValues;
    private GitHubCustomPropertyValuesEditableBy valuesEditableBy;
    private String regex;
    private Boolean requireExplicitValues;

    private GitHubCustomPropertyBuilder() {}

    public static GitHubCustomPropertyBuilder builder() {
        return new GitHubCustomPropertyBuilder();
    }

    public static GitHubCustomPropertyBuilder builder(final GitHubCustomProperty from) {
        return new GitHubCustomPropertyBuilder()
                .propertyName(from.propertyName())
                .url(from.url())
                .sourceType(from.sourceType())
                .valueType(from.valueType())
                .required(from.required())
                .defaultValue(from.defaultValue())
                .description(from.description())
                .allowedValues(from.allowedValues())
                .valuesEditableBy(from.valuesEditableBy())
                .regex(from.regex())
                .requireExplicitValues(from.requireExplicitValues());
    }

    public GitHubCustomPropertyBuilder propertyName(final String propertyName) {
        this.propertyName = propertyName;
        return this;
    }

    public GitHubCustomPropertyBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCustomPropertyBuilder sourceType(final GitHubCustomPropertySourceType sourceType) {
        this.sourceType = sourceType;
        return this;
    }

    public GitHubCustomPropertyBuilder valueType(final GitHubCustomPropertyValueType valueType) {
        this.valueType = valueType;
        return this;
    }

    public GitHubCustomPropertyBuilder required(final Boolean required) {
        this.required = required;
        return this;
    }

    public GitHubCustomPropertyBuilder defaultValue(final GitHubCustomPropertyDefaultValue defaultValue) {
        this.defaultValue = defaultValue;
        return this;
    }

    public GitHubCustomPropertyBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCustomPropertyBuilder allowedValues(final List<String> allowedValues) {
        this.allowedValues = allowedValues;
        return this;
    }

    public GitHubCustomPropertyBuilder valuesEditableBy(final GitHubCustomPropertyValuesEditableBy valuesEditableBy) {
        this.valuesEditableBy = valuesEditableBy;
        return this;
    }

    public GitHubCustomPropertyBuilder regex(final String regex) {
        this.regex = regex;
        return this;
    }

    public GitHubCustomPropertyBuilder requireExplicitValues(final Boolean requireExplicitValues) {
        this.requireExplicitValues = requireExplicitValues;
        return this;
    }

    public GitHubCustomProperty build() {
        return new GitHubCustomProperty(propertyName, url, sourceType, valueType, required, defaultValue, description, allowedValues, valuesEditableBy, regex, requireExplicitValues);
    }
}
