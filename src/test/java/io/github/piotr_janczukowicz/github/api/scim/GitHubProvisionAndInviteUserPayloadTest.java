package io.github.piotr_janczukowicz.github.api.scim;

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
class GitHubProvisionAndInviteUserPayloadTest {

    private static GitHubProvisionAndInviteUserPayloadBuilder valid() {
        return GitHubProvisionAndInviteUserPayloadBuilder.builder(ScimCatalogFixtures.provisionAndInviteUserPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("userName", valid().userName(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("emails", valid().emails(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubProvisionAndInviteUserPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenEmailsHasTooFewItems() {
        final GitHubProvisionAndInviteUserPayloadBuilder builder = GitHubProvisionAndInviteUserPayloadBuilder.builder(
                        ScimCatalogFixtures.provisionAndInviteUserPayload())
                .emails(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyEmails_whenSourceChanges() {
        final List<GitHubProvisionAndInviteUserEmail> source =
                new ArrayList<>(List.of(ScimCatalogFixtures.provisionAndInviteUserEmail()));
        final GitHubProvisionAndInviteUserPayload value = GitHubProvisionAndInviteUserPayloadBuilder.builder(
                        ScimCatalogFixtures.provisionAndInviteUserPayload())
                .emails(source)
                .build();

        source.clear();

        assertThat(value.emails()).isEqualTo(List.of(ScimCatalogFixtures.provisionAndInviteUserEmail()));
    }

    @Test
    void constructor_shouldCopySchemas_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubProvisionAndInviteUserPayload value = GitHubProvisionAndInviteUserPayloadBuilder.builder(
                        ScimCatalogFixtures.provisionAndInviteUserPayload())
                .schemas(source)
                .build();

        source.clear();

        assertThat(value.schemas()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyGroups_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubProvisionAndInviteUserPayload value = GitHubProvisionAndInviteUserPayloadBuilder.builder(
                        ScimCatalogFixtures.provisionAndInviteUserPayload())
                .groups(source)
                .build();

        source.clear();

        assertThat(value.groups()).isEqualTo(List.of("item-0"));
    }
}
