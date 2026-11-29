package io.github.piotr_janczukowicz.github.api.users;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.github.api.common.GitHubUserViewType;
import io.github.piotr_janczukowicz.json.JsonDecodeException;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * The branch is told by the shape of the body (deduction), never by {@code user_view_type}: that property is optional
 * in both branches, so it is a plain field that reports the wire value.
 */
class GitHubUserViewMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldReturnPublicUser_whenPublicFixture() {
        final GitHubUserView userView = decode("public-user-octocat.json", GitHubUserView.class);

        assertSoftly(softly -> {
            softly.assertThat(userView).isInstanceOf(GitHubUser.class);
            softly.assertThat(((GitHubUser) userView).userViewType()).isEqualTo(GitHubUserViewType.PUBLIC);
        });
    }

    @Test
    void decode_shouldReturnAuthenticatedUser_whenPrivateFixture() {
        final GitHubUserView userView = decode("private-user-octocat.json", GitHubUserView.class);

        assertSoftly(softly -> {
            softly.assertThat(userView).isInstanceOf(GitHubAuthenticatedUser.class);
            softly.assertThat(((GitHubAuthenticatedUser) userView).userViewType())
                    .isEqualTo(GitHubUserViewType.PRIVATE);
        });
    }

    @Test
    void decode_shouldReturnPublicUserWithNullViewType_whenUserViewTypeMissingOnPublicShape() {
        final GitHubUserView userView = decode("public-user-octocat-without-user-view-type.json", GitHubUserView.class);

        assertSoftly(softly -> {
            softly.assertThat(userView).isInstanceOf(GitHubUser.class);
            softly.assertThat(((GitHubUser) userView).userViewType()).isNull();
        });
    }

    @Test
    void decode_shouldReturnAuthenticatedUserWithNullViewType_whenUserViewTypeMissingOnPrivateShape() {
        final GitHubUserView userView =
                decode("private-user-octocat-without-user-view-type.json", GitHubUserView.class);

        assertSoftly(softly -> {
            softly.assertThat(userView).isInstanceOf(GitHubAuthenticatedUser.class);
            softly.assertThat(((GitHubAuthenticatedUser) userView).userViewType())
                    .isNull();
        });
    }

    @Test
    void decode_shouldReturnPublicUserWithNullViewType_whenUserViewTypeJsonNullOnPublicShape() {
        final GitHubUserView userView = decode("public-user-octocat-null-user-view-type.json", GitHubUserView.class);

        assertSoftly(softly -> {
            softly.assertThat(userView).isInstanceOf(GitHubUser.class);
            softly.assertThat(((GitHubUser) userView).userViewType()).isNull();
        });
    }

    @Test
    void decode_shouldReturnAuthenticatedUserWithUnrecognizedViewType_whenUserViewTypeBlankOnPrivateShape() {
        final GitHubUserView userView = decode("private-user-octocat-blank-user-view-type.json", GitHubUserView.class);

        assertSoftly(softly -> {
            softly.assertThat(userView).isInstanceOf(GitHubAuthenticatedUser.class);
            softly.assertThat(((GitHubAuthenticatedUser) userView).userViewType())
                    .isEqualTo(GitHubUserViewType.UNRECOGNIZED);
        });
    }

    @Test
    void decode_shouldReturnPublicUserWithUnrecognizedViewType_whenUserViewTypeUnknownOnPublicShape() {
        final GitHubUserView userView = decode("public-user-octocat-unknown-user-view-type.json", GitHubUserView.class);

        assertSoftly(softly -> {
            softly.assertThat(userView).isInstanceOf(GitHubUser.class);
            softly.assertThat(((GitHubUser) userView).userViewType()).isEqualTo(GitHubUserViewType.UNRECOGNIZED);
        });
    }

    @ParameterizedTest
    @ValueSource(
            strings = {
                "user-view-empty-object.json",
                "user-view-root-empty-array.json",
                "user-view-root-integer.json",
                "user-view-root-string.json",
                "user-view-root-boolean.json"
            })
    void decode_shouldThrowDecodeException_whenBodyIsNoUser(final String resource) {
        final Throwable thrown = catchThrowable(() -> decode(resource, GitHubUserView.class));

        assertThat(thrown).isInstanceOf(JsonDecodeException.class);
    }
}
