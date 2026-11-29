package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateAuditLogStreamPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenStreamTypeIsNull() {
        final GitHubCreateAuditLogStreamPayloadBuilder builder = GitHubCreateAuditLogStreamPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.createAuditLogStreamPayload())
                .streamType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("streamType");
    }

    @Test
    void constructor_shouldRefuseNull_whenVendorSpecificIsNull() {
        final GitHubCreateAuditLogStreamPayloadBuilder builder = GitHubCreateAuditLogStreamPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.createAuditLogStreamPayload())
                .vendorSpecific(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("vendorSpecific");
    }
}
