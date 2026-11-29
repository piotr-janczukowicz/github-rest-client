package io.github.piotr_janczukowicz.github.api.privateregistries;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCreateOrgPrivateRegistryPayloadTest {

    private static GitHubCreateOrgPrivateRegistryPayloadBuilder valid() {
        return GitHubCreateOrgPrivateRegistryPayloadBuilder.builder(
                PrivateRegistriesCatalogFixtures.createOrgPrivateRegistryPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("registryType", valid().registryType(null)),
                Arguments.of("url", valid().url(null)),
                Arguments.of("visibility", valid().visibility(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCreateOrgPrivateRegistryPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenEncryptedValueDoesNotMatchThePattern() {
        final GitHubCreateOrgPrivateRegistryPayloadBuilder builder =
                GitHubCreateOrgPrivateRegistryPayloadBuilder.builder(
                                PrivateRegistriesCatalogFixtures.createOrgPrivateRegistryPayload())
                        .encryptedValue("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("encryptedValue");
    }

    @Test
    void constructor_shouldCopySelectedRepositoryIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubCreateOrgPrivateRegistryPayload value = GitHubCreateOrgPrivateRegistryPayloadBuilder.builder(
                        PrivateRegistriesCatalogFixtures.createOrgPrivateRegistryPayload())
                .selectedRepositoryIds(source)
                .build();

        source.clear();

        assertThat(value.selectedRepositoryIds()).isEqualTo(List.of(1L));
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "aws region is missing and auth type is oidc aws",
                        valid().authType(GitHubPrivateRegistryAuthType.OIDC_AWS)
                                .awsRegion(null)
                                .accountId("item")
                                .roleName("item")
                                .domain("item")
                                .domainOwner("item"),
                        "awsRegion, accountId, roleName, domain and domainOwner are required when authType is oidc_aws"),
                Arguments.of(
                        "account id is missing and auth type is oidc aws",
                        valid().authType(GitHubPrivateRegistryAuthType.OIDC_AWS)
                                .awsRegion("item")
                                .accountId(null)
                                .roleName("item")
                                .domain("item")
                                .domainOwner("item"),
                        "awsRegion, accountId, roleName, domain and domainOwner are required when authType is oidc_aws"),
                Arguments.of(
                        "role name is missing and auth type is oidc aws",
                        valid().authType(GitHubPrivateRegistryAuthType.OIDC_AWS)
                                .awsRegion("item")
                                .accountId("item")
                                .roleName(null)
                                .domain("item")
                                .domainOwner("item"),
                        "awsRegion, accountId, roleName, domain and domainOwner are required when authType is oidc_aws"),
                Arguments.of(
                        "domain is missing and auth type is oidc aws",
                        valid().authType(GitHubPrivateRegistryAuthType.OIDC_AWS)
                                .awsRegion("item")
                                .accountId("item")
                                .roleName("item")
                                .domain(null)
                                .domainOwner("item"),
                        "awsRegion, accountId, roleName, domain and domainOwner are required when authType is oidc_aws"),
                Arguments.of(
                        "domain owner is missing and auth type is oidc aws",
                        valid().authType(GitHubPrivateRegistryAuthType.OIDC_AWS)
                                .awsRegion("item")
                                .accountId("item")
                                .roleName("item")
                                .domain("item")
                                .domainOwner(null),
                        "awsRegion, accountId, roleName, domain and domainOwner are required when authType is oidc_aws"),
                Arguments.of(
                        "tenant id is missing and auth type is oidc azure",
                        valid().authType(GitHubPrivateRegistryAuthType.OIDC_AZURE)
                                .tenantId(null)
                                .clientId("item"),
                        "tenantId and clientId are required when authType is oidc_azure"),
                Arguments.of(
                        "client id is missing and auth type is oidc azure",
                        valid().authType(GitHubPrivateRegistryAuthType.OIDC_AZURE)
                                .tenantId("item")
                                .clientId(null),
                        "tenantId and clientId are required when authType is oidc_azure"),
                Arguments.of(
                        "namespace is missing and auth type is oidc cloudsmith",
                        valid().authType(GitHubPrivateRegistryAuthType.OIDC_CLOUDSMITH)
                                .namespace(null)
                                .serviceSlug("item"),
                        "namespace and serviceSlug are required when authType is oidc_cloudsmith"),
                Arguments.of(
                        "service slug is missing and auth type is oidc cloudsmith",
                        valid().authType(GitHubPrivateRegistryAuthType.OIDC_CLOUDSMITH)
                                .namespace("item")
                                .serviceSlug(null),
                        "namespace and serviceSlug are required when authType is oidc_cloudsmith"),
                Arguments.of(
                        "workload identity provider is missing and auth type is oidc gcp",
                        valid().authType(GitHubPrivateRegistryAuthType.OIDC_GCP).workloadIdentityProvider(null),
                        "workloadIdentityProvider is required when authType is oidc_gcp"),
                Arguments.of(
                        "jfrog oidc provider name is missing and auth type is oidc jfrog",
                        valid().authType(GitHubPrivateRegistryAuthType.OIDC_JFROG)
                                .jfrogOidcProviderName(null),
                        "jfrogOidcProviderName is required when authType is oidc_jfrog"),
                Arguments.of(
                        "encrypted value is missing and auth type is token",
                        valid().authType(GitHubPrivateRegistryAuthType.TOKEN)
                                .encryptedValue(null)
                                .keyId("item"),
                        "encryptedValue and keyId are required when authType is token or username_password"),
                Arguments.of(
                        "key id is missing and auth type is token",
                        valid().authType(GitHubPrivateRegistryAuthType.TOKEN)
                                .encryptedValue("item")
                                .keyId(null),
                        "encryptedValue and keyId are required when authType is token or username_password"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitHubCreateOrgPrivateRegistryPayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "aws region and account id and role name and domain and domain owner are given and auth type is oidc aws",
                        valid().authType(GitHubPrivateRegistryAuthType.OIDC_AWS)
                                .awsRegion("item")
                                .accountId("item")
                                .roleName("item")
                                .domain("item")
                                .domainOwner("item")),
                Arguments.of(
                        "aws region and account id and role name and domain and domain owner are missing and auth type is another value",
                        valid().authType(GitHubPrivateRegistryAuthType.TOKEN)
                                .awsRegion(null)
                                .accountId(null)
                                .roleName(null)
                                .domain(null)
                                .domainOwner(null)),
                Arguments.of(
                        "aws region and account id and role name and domain and domain owner are missing and auth type is null",
                        valid().authType(null)
                                .awsRegion(null)
                                .accountId(null)
                                .roleName(null)
                                .domain(null)
                                .domainOwner(null)),
                Arguments.of(
                        "tenant id and client id are given and auth type is oidc azure",
                        valid().authType(GitHubPrivateRegistryAuthType.OIDC_AZURE)
                                .tenantId("item")
                                .clientId("item")),
                Arguments.of(
                        "tenant id and client id are missing and auth type is another value",
                        valid().authType(GitHubPrivateRegistryAuthType.TOKEN)
                                .tenantId(null)
                                .clientId(null)),
                Arguments.of(
                        "tenant id and client id are missing and auth type is null",
                        valid().authType(null).tenantId(null).clientId(null)),
                Arguments.of(
                        "namespace and service slug are given and auth type is oidc cloudsmith",
                        valid().authType(GitHubPrivateRegistryAuthType.OIDC_CLOUDSMITH)
                                .namespace("item")
                                .serviceSlug("item")),
                Arguments.of(
                        "namespace and service slug are missing and auth type is another value",
                        valid().authType(GitHubPrivateRegistryAuthType.TOKEN)
                                .namespace(null)
                                .serviceSlug(null)),
                Arguments.of(
                        "namespace and service slug are missing and auth type is null",
                        valid().authType(null).namespace(null).serviceSlug(null)),
                Arguments.of(
                        "workload identity provider is given and auth type is oidc gcp",
                        valid().authType(GitHubPrivateRegistryAuthType.OIDC_GCP).workloadIdentityProvider("item")),
                Arguments.of(
                        "workload identity provider is missing and auth type is another value",
                        valid().authType(GitHubPrivateRegistryAuthType.TOKEN).workloadIdentityProvider(null)),
                Arguments.of(
                        "workload identity provider is missing and auth type is null",
                        valid().authType(null).workloadIdentityProvider(null)),
                Arguments.of(
                        "jfrog oidc provider name is given and auth type is oidc jfrog",
                        valid().authType(GitHubPrivateRegistryAuthType.OIDC_JFROG)
                                .jfrogOidcProviderName("item")),
                Arguments.of(
                        "jfrog oidc provider name is missing and auth type is another value",
                        valid().authType(GitHubPrivateRegistryAuthType.TOKEN).jfrogOidcProviderName(null)),
                Arguments.of(
                        "jfrog oidc provider name is missing and auth type is null",
                        valid().authType(null).jfrogOidcProviderName(null)),
                Arguments.of(
                        "encrypted value and key id are given and auth type is token",
                        valid().authType(GitHubPrivateRegistryAuthType.TOKEN)
                                .encryptedValue("item")
                                .keyId("item")),
                Arguments.of(
                        "encrypted value and key id are given and auth type is username password",
                        valid().authType(GitHubPrivateRegistryAuthType.USERNAME_PASSWORD)
                                .encryptedValue("item")
                                .keyId("item")),
                Arguments.of(
                        "encrypted value and key id are missing and auth type is another value",
                        valid().authType(GitHubPrivateRegistryAuthType.OIDC_AZURE)
                                .encryptedValue(null)
                                .keyId(null)),
                Arguments.of(
                        "encrypted value and key id are missing and auth type is null",
                        valid().authType(null).encryptedValue(null).keyId(null)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubCreateOrgPrivateRegistryPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toString_shouldMaskTheValue_whenEncryptedValueIsACredential() {
        final GitHubCreateOrgPrivateRegistryPayload value = GitHubCreateOrgPrivateRegistryPayloadBuilder.builder(
                        PrivateRegistriesCatalogFixtures.createOrgPrivateRegistryPayload())
                .encryptedValue("s3cr3tPr0be=")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("encryptedValue=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3tPr0be=");
            softly.assertThat(value.encryptedValue()).isEqualTo("s3cr3tPr0be=");
        });
    }
}
