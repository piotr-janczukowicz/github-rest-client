package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubAmazonS3OidcConfigAuthenticationTypeTest
        extends AbstractClosedStringEnumTest<GitHubAmazonS3OidcConfigAuthenticationType> {

    GitHubAmazonS3OidcConfigAuthenticationTypeTest() {
        super(
                GitHubAmazonS3OidcConfigAuthenticationType.class,
                GitHubAmazonS3OidcConfigAuthenticationType::of,
                GitHubAmazonS3OidcConfigAuthenticationType::value,
                "unknown-value");
    }
}
