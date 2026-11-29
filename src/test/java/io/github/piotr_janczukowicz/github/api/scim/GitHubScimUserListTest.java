package io.github.piotr_janczukowicz.github.api.scim;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubScimUserListTest {

    @Test
    void constructor_shouldRefuseNull_whenSchemasIsNull() {
        final GitHubScimUserListBuilder builder = GitHubScimUserListBuilder.builder(ScimCatalogFixtures.scimUserList())
                .schemas(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("schemas");
    }

    @Test
    void constructor_shouldRefuse_whenSchemasHasTooFewItems() {
        final GitHubScimUserListBuilder builder = GitHubScimUserListBuilder.builder(ScimCatalogFixtures.scimUserList())
                .schemas(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuseNull_whenResourcesIsNull() {
        final GitHubScimUserListBuilder builder = GitHubScimUserListBuilder.builder(ScimCatalogFixtures.scimUserList())
                .resources(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("resources");
    }
}
