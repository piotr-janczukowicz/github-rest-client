package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertyDefaultValue;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubOrganizationCustomPropertyBuilder {

    private String propertyName;
    private String url;
    private GitHubCustomPropertyBaseSourceType sourceType;
    private GitHubCustomPropertyBaseValueType valueType;
    private Boolean required;
    private OptionalNull<GitHubCustomPropertyDefaultValue> defaultValue;
    private OptionalNull<String> description;
    private OptionalNull<List<String>> allowedValues;
    private OptionalNull<GitHubOrganizationCustomPropertyValuesEditableBy> valuesEditableBy;

    private GitHubOrganizationCustomPropertyBuilder() {}

    public static GitHubOrganizationCustomPropertyBuilder builder() {
        return new GitHubOrganizationCustomPropertyBuilder();
    }

    public static GitHubOrganizationCustomPropertyBuilder builder(final GitHubOrganizationCustomProperty from) {
        return new GitHubOrganizationCustomPropertyBuilder()
                .propertyName(from.propertyName())
                .url(from.url())
                .sourceType(from.sourceType())
                .valueType(from.valueType())
                .required(from.required())
                .defaultValue(from.defaultValue())
                .description(from.description())
                .allowedValues(from.allowedValues())
                .valuesEditableBy(from.valuesEditableBy());
    }

    public GitHubOrganizationCustomPropertyBuilder propertyName(final String propertyName) {
        this.propertyName = propertyName;
        return this;
    }

    public GitHubOrganizationCustomPropertyBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubOrganizationCustomPropertyBuilder sourceType(final GitHubCustomPropertyBaseSourceType sourceType) {
        this.sourceType = sourceType;
        return this;
    }

    public GitHubOrganizationCustomPropertyBuilder valueType(final GitHubCustomPropertyBaseValueType valueType) {
        this.valueType = valueType;
        return this;
    }

    public GitHubOrganizationCustomPropertyBuilder required(final Boolean required) {
        this.required = required;
        return this;
    }

    public GitHubOrganizationCustomPropertyBuilder defaultValue(final OptionalNull<GitHubCustomPropertyDefaultValue> defaultValue) {
        this.defaultValue = defaultValue;
        return this;
    }

    public GitHubOrganizationCustomPropertyBuilder description(final OptionalNull<String> description) {
        this.description = description;
        return this;
    }

    public GitHubOrganizationCustomPropertyBuilder allowedValues(final OptionalNull<List<String>> allowedValues) {
        this.allowedValues = allowedValues;
        return this;
    }

    public GitHubOrganizationCustomPropertyBuilder valuesEditableBy(final OptionalNull<GitHubOrganizationCustomPropertyValuesEditableBy> valuesEditableBy) {
        this.valuesEditableBy = valuesEditableBy;
        return this;
    }

    public GitHubOrganizationCustomProperty build() {
        return new GitHubOrganizationCustomProperty(propertyName, url, sourceType, valueType, required, defaultValue, description, allowedValues, valuesEditableBy);
    }
}
