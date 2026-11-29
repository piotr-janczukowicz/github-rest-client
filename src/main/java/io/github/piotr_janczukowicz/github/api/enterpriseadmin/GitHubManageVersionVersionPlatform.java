package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHES)
public enum GitHubManageVersionVersionPlatform {
    AMI("ami"),
    AZURE("azure"),
    ESX("esx"),
    GCE("gce"),
    HYPERV("hyperv"),
    KVM("kvm"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubManageVersionVersionPlatform> VALUE_INDEX =
            EnumUtils.index(GitHubManageVersionVersionPlatform.class, GitHubManageVersionVersionPlatform::value);

    private final String value;

    GitHubManageVersionVersionPlatform(final String value) {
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
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    @JsonCreator
    public static GitHubManageVersionVersionPlatform of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
