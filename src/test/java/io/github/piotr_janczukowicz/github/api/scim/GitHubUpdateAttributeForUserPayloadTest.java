package io.github.piotr_janczukowicz.github.api.scim;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateAttributeForUserPayloadTest {

    @Test
    void constructor_shouldCopySchemas_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateAttributeForUserPayload value = GitHubUpdateAttributeForUserPayloadBuilder.builder(
                        ScimCatalogFixtures.updateAttributeForUserPayload())
                .schemas(source)
                .build();

        source.clear();

        assertThat(value.schemas()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuseNull_whenOperationsIsNull() {
        final GitHubUpdateAttributeForUserPayloadBuilder builder = GitHubUpdateAttributeForUserPayloadBuilder.builder(
                        ScimCatalogFixtures.updateAttributeForUserPayload())
                .operations(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("operations");
    }

    @Test
    void constructor_shouldRefuse_whenOperationsHasTooFewItems() {
        final GitHubUpdateAttributeForUserPayloadBuilder builder = GitHubUpdateAttributeForUserPayloadBuilder.builder(
                        ScimCatalogFixtures.updateAttributeForUserPayload())
                .operations(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyOperations_whenSourceChanges() {
        final List<GitHubUpdateAttributeForUserOperation> source =
                new ArrayList<>(List.of(ScimCatalogFixtures.updateAttributeForUserOperation()));
        final GitHubUpdateAttributeForUserPayload value = GitHubUpdateAttributeForUserPayloadBuilder.builder(
                        ScimCatalogFixtures.updateAttributeForUserPayload())
                .operations(source)
                .build();

        source.clear();

        assertThat(value.operations()).isEqualTo(List.of(ScimCatalogFixtures.updateAttributeForUserOperation()));
    }
}
