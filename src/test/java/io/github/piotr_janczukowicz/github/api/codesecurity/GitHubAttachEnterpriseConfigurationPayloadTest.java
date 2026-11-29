package io.github.piotr_janczukowicz.github.api.codesecurity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAttachEnterpriseConfigurationPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenScopeIsNull() {
        final GitHubAttachEnterpriseConfigurationPayloadBuilder builder =
                GitHubAttachEnterpriseConfigurationPayloadBuilder.builder(
                                CodeSecurityCatalogFixtures.attachEnterpriseConfigurationPayload())
                        .scope(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("scope");
    }
}
