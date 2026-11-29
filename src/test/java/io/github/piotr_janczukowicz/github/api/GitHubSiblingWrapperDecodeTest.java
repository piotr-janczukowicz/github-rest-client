package io.github.piotr_janczukowicz.github.api;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.github.api.enterpriseadmin.EnterpriseAdminCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.enterpriseadmin.GitHubCreateAuditLogStreamPayload;
import io.github.piotr_janczukowicz.github.api.enterpriseadmin.GitHubCreateAuditLogStreamPayloadBuilder;
import io.github.piotr_janczukowicz.github.api.enterpriseadmin.GitHubCreateAuditLogStreamType;
import io.github.piotr_janczukowicz.github.api.enterpriseadmin.GitHubCreateAuditLogStreamVendorSpecific;
import io.github.piotr_janczukowicz.github.api.enterpriseadmin.GitHubUpdateAuditLogStreamPayload;
import io.github.piotr_janczukowicz.github.api.enterpriseadmin.GitHubUpdateAuditLogStreamPayloadBuilder;
import io.github.piotr_janczukowicz.github.api.enterpriseadmin.GitHubUpdateAuditLogStreamType;
import io.github.piotr_janczukowicz.github.api.enterpriseadmin.GitHubUpdateAuditLogStreamVendorSpecific;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class GitHubSiblingWrapperDecodeTest extends GitHubMappingTest {

    private static Stream<Arguments> wrapped() {
        return Stream.of(
                Arguments.of(
                        GitHubCreateAuditLogStreamPayload.class,
                        "/io/github/piotr_janczukowicz/github/api/enterpriseadmin/create-audit-log-stream-payload-as-amazon-s3.json",
                        GitHubCreateAuditLogStreamPayloadBuilder.builder(
                                        EnterpriseAdminCatalogFixtures.createAuditLogStreamPayload())
                                .streamType(GitHubCreateAuditLogStreamType.AMAZON_S3)
                                .vendorSpecific(new GitHubCreateAuditLogStreamVendorSpecific.AmazonS3(
                                        EnterpriseAdminCatalogFixtures.amazonS3OidcConfig()))
                                .build()),
                Arguments.of(
                        GitHubUpdateAuditLogStreamPayload.class,
                        "/io/github/piotr_janczukowicz/github/api/enterpriseadmin/update-audit-log-stream-payload-as-amazon-s3.json",
                        GitHubUpdateAuditLogStreamPayloadBuilder.builder(
                                        EnterpriseAdminCatalogFixtures.updateAuditLogStreamPayload())
                                .streamType(GitHubUpdateAuditLogStreamType.AMAZON_S3)
                                .vendorSpecific(new GitHubUpdateAuditLogStreamVendorSpecific.AmazonS3(
                                        EnterpriseAdminCatalogFixtures.amazonS3OidcConfig()))
                                .build()));
    }

    @MethodSource("wrapped")
    @ParameterizedTest(name = "{1}")
    void decode_shouldGiveTheWrapper_whenTheWrappedBranchFixtureIsDecoded(
            final Class<?> type, final String fixture, final Object expected) {
        final Object decoded = decode(fixture, type);

        assertSoftly(softly -> {
            softly.assertThat(decoded).isEqualTo(expected);
            softly.assertThat(treeOf(decoded)).isEqualTo(tree(fixture));
        });
    }
}
