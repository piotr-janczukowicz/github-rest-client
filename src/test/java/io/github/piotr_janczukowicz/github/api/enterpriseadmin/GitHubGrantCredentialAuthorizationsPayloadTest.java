package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubGrantCredentialAuthorizationsPayloadTest {

    private static GitHubGrantCredentialAuthorizationsPayloadBuilder valid() {
        return GitHubGrantCredentialAuthorizationsPayloadBuilder.builder(
                EnterpriseAdminCatalogFixtures.grantCredentialAuthorizationsPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("credentialId", valid().credentialId(null)),
                Arguments.of("credentialType", valid().credentialType(null)),
                Arguments.of("organizations", valid().organizations(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubGrantCredentialAuthorizationsPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenOrganizationsHasTooFewItems() {
        final GitHubGrantCredentialAuthorizationsPayloadBuilder builder =
                GitHubGrantCredentialAuthorizationsPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.grantCredentialAuthorizationsPayload())
                        .organizations(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenOrganizationsHasTooManyItems() {
        final GitHubGrantCredentialAuthorizationsPayloadBuilder builder =
                GitHubGrantCredentialAuthorizationsPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.grantCredentialAuthorizationsPayload())
                        .organizations(List.of(
                                "item-0", "item-1", "item-2", "item-3", "item-4", "item-5", "item-6", "item-7",
                                "item-8", "item-9", "item-10", "item-11", "item-12", "item-13", "item-14", "item-15",
                                "item-16", "item-17", "item-18", "item-19", "item-20", "item-21", "item-22", "item-23",
                                "item-24", "item-25", "item-26", "item-27", "item-28", "item-29", "item-30", "item-31",
                                "item-32", "item-33", "item-34", "item-35", "item-36", "item-37", "item-38", "item-39",
                                "item-40", "item-41", "item-42", "item-43", "item-44", "item-45", "item-46", "item-47",
                                "item-48", "item-49", "item-50"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenOrganizationsHasDuplicates() {
        final GitHubGrantCredentialAuthorizationsPayloadBuilder builder =
                GitHubGrantCredentialAuthorizationsPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.grantCredentialAuthorizationsPayload())
                        .organizations(List.of("item-0", "item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyOrganizations_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubGrantCredentialAuthorizationsPayload value =
                GitHubGrantCredentialAuthorizationsPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.grantCredentialAuthorizationsPayload())
                        .organizations(source)
                        .build();

        source.clear();

        assertThat(value.organizations()).isEqualTo(List.of("item-0"));
    }
}
