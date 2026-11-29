package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubManageSettingsSmtp(
        @Nullable Boolean enabled,
        @Nullable String address,
        @Nullable String authentication,
        @Nullable String port,
        @Nullable String domain,
        @Nullable String username,
        @Nullable String userName,
        @Nullable Boolean enableStarttlsAuto,
        @Nullable String password,

        @JsonProperty("discard-to-noreply-address") @Nullable Boolean discardToNoreplyAddress,

        @Nullable String supportAddress,
        @Nullable String supportAddressType,
        @Nullable String noreplyAddress) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code password} redacted
     */
    @Override
    public String toString() {
        return "GitHubManageSettingsSmtp[enabled=" + enabled + ", address=" + address + ", authentication="
                + authentication + ", port=" + port + ", domain=" + domain + ", username=" + username + ", userName="
                + userName + ", enableStarttlsAuto=" + enableStarttlsAuto
                + ", password=<redacted>, discardToNoreplyAddress=" + discardToNoreplyAddress + ", supportAddress="
                + supportAddress + ", supportAddressType=" + supportAddressType + ", noreplyAddress=" + noreplyAddress
                + "]";
    }
}
