package io.github.piotr_janczukowicz.github.api.scim;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateAttributeForUserValueTest {

    @Test
    void of_shouldGiveItems() {
        final GitHubUpdateAttributeForUserValue value =
                GitHubUpdateAttributeForUserValue.of(List.of(ScimCatalogFixtures.updateAttributeForUserValueEmail()));

        assertThat(value)
                .isEqualTo(new GitHubUpdateAttributeForUserValue.Items(
                        List.of(ScimCatalogFixtures.updateAttributeForUserValueEmail())));
    }

    @Test
    void of_shouldGiveText() {
        final GitHubUpdateAttributeForUserValue value = GitHubUpdateAttributeForUserValue.of("text");

        assertThat(value).isEqualTo(new GitHubUpdateAttributeForUserValue.Text("text"));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubUpdateAttributeForUserValue.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenItemsItemsIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubUpdateAttributeForUserValue.Items(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("items");
    }

    @Test
    void constructor_shouldRefuse_whenAItemsItemIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubUpdateAttributeForUserValue.Items(
                Arrays.asList(ScimCatalogFixtures.updateAttributeForUserValueEmail(), null)));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("must not contain null elements");
    }

    @Test
    void constructor_shouldCopyItems_whenSourceChanges() {
        final List<GitHubUpdateAttributeForUserValueEmail> source = new ArrayList<>(List.of(
                ScimCatalogFixtures.updateAttributeForUserValueEmail(),
                ScimCatalogFixtures.updateAttributeForUserValueEmail()));
        final GitHubUpdateAttributeForUserValue.Items value = new GitHubUpdateAttributeForUserValue.Items(source);

        source.clear();

        assertThat(value.items())
                .isEqualTo(List.of(
                        ScimCatalogFixtures.updateAttributeForUserValueEmail(),
                        ScimCatalogFixtures.updateAttributeForUserValueEmail()));
    }
}
