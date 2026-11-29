package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateImpersonationOAuthTokenPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenScopesIsNull() {
        final GitHubCreateImpersonationOAuthTokenPayloadBuilder builder =
                GitHubCreateImpersonationOAuthTokenPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.createImpersonationOAuthTokenPayload())
                        .scopes(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("scopes");
    }

    @Test
    void constructor_shouldCopyScopes_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCreateImpersonationOAuthTokenPayload value =
                GitHubCreateImpersonationOAuthTokenPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.createImpersonationOAuthTokenPayload())
                        .scopes(source)
                        .build();

        source.clear();

        assertThat(value.scopes()).isEqualTo(List.of("item-0"));
    }
}
