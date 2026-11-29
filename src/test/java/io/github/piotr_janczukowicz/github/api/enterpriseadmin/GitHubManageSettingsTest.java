package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubManageSettingsTest {

    @Test
    void toString_shouldMaskTheValue_whenAdminPasswordIsACredential() {
        final GitHubManageSettings value = GitHubManageSettingsBuilder.builder(
                        EnterpriseAdminCatalogFixtures.manageSettings())
                .adminPassword("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("adminPassword=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.adminPassword()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
