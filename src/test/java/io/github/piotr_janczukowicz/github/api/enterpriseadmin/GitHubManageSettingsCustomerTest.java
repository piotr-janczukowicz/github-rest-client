package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubManageSettingsCustomerTest {

    @Test
    void toString_shouldMaskTheValue_whenSecretKeyDataIsACredential() {
        final GitHubManageSettingsCustomer value = GitHubManageSettingsCustomerBuilder.builder(
                        EnterpriseAdminCatalogFixtures.manageSettingsCustomer())
                .secretKeyData("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("secretKeyData=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.secretKeyData()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
