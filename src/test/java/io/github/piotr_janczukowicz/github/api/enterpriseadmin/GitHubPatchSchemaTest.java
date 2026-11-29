package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPatchSchemaTest {

    @Test
    void constructor_shouldRefuseNull_whenOperationsIsNull() {
        final GitHubPatchSchemaBuilder builder = GitHubPatchSchemaBuilder.builder(
                        EnterpriseAdminCatalogFixtures.patchSchema())
                .operations(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("operations");
    }

    @Test
    void constructor_shouldCopyOperations_whenSourceChanges() {
        final List<GitHubPatchSchemaOperation> source =
                new ArrayList<>(List.of(EnterpriseAdminCatalogFixtures.patchSchemaOperation()));
        final GitHubPatchSchema value = GitHubPatchSchemaBuilder.builder(EnterpriseAdminCatalogFixtures.patchSchema())
                .operations(source)
                .build();

        source.clear();

        assertThat(value.operations()).isEqualTo(List.of(EnterpriseAdminCatalogFixtures.patchSchemaOperation()));
    }

    @Test
    void constructor_shouldRefuseNull_whenSchemasIsNull() {
        final GitHubPatchSchemaBuilder builder = GitHubPatchSchemaBuilder.builder(
                        EnterpriseAdminCatalogFixtures.patchSchema())
                .schemas(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("schemas");
    }

    @Test
    void constructor_shouldCopySchemas_whenSourceChanges() {
        final List<GitHubPatchOpSchemaUrn> source = new ArrayList<>(List.of(GitHubPatchOpSchemaUrn.PATCH_OP));
        final GitHubPatchSchema value = GitHubPatchSchemaBuilder.builder(EnterpriseAdminCatalogFixtures.patchSchema())
                .schemas(source)
                .build();

        source.clear();

        assertThat(value.schemas()).isEqualTo(List.of(GitHubPatchOpSchemaUrn.PATCH_OP));
    }
}
