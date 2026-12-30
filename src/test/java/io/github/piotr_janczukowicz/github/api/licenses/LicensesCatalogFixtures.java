package io.github.piotr_janczukowicz.github.api.licenses;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import java.util.List;

public final class LicensesCatalogFixtures {

    private LicensesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubGetAllCommonlyUsedFilter getAllCommonlyUsedFilter() {
        return GitHubGetAllCommonlyUsedFilterBuilder.builder().featured(true).build();
    }

    public static GitHubGetLicenseForRepoFilter getLicenseForRepoFilter() {
        return GitHubGetLicenseForRepoFilterBuilder.builder().ref("ref").build();
    }

    public static GitHubLicense license() {
        return GitHubLicenseBuilder.builder()
                .key("mit")
                .name("MIT License")
                .spdxId("MIT")
                .url("https://api.github.com/licenses/mit")
                .nodeId("MDc6TGljZW5zZW1pdA==")
                .htmlUrl("https://choosealicense.com/licenses/mit/")
                .description(
                        "A permissive license that is short and to the point. It lets people do anything with your code with proper attribution and without warranty.")
                .implementation(
                        "Create a text file (typically named LICENSE or LICENSE.txt) in the root of your source code and copy the text of the license into the file. Replace [year] with the current year and [fullname] with the name (or names) of the copyright holders.")
                .permissions(List.of("permission"))
                .conditions(List.of("condition"))
                .limitations(List.of("limitation"))
                .body(
                        "\n\nThe MIT License (MIT)\n\nCopyright (c) [year] [fullname]\n\nPermission is hereby granted, free of charge, to any person obtaining a copy\nof this software and associated documentation files (the \"Software\"), to deal\nin the Software without restriction, including without limitation the rights\nto use, copy, modify, merge, publish, distribute, sublicense, and/or sell\ncopies of the Software, and to permit persons to whom the Software is\nfurnished to do so, subject to the following conditions:\n\nThe above copyright notice and this permission notice shall be included in all\ncopies or substantial portions of the Software.\n\nTHE SOFTWARE IS PROVIDED \"AS IS\", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR\nIMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,\nFITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE\nAUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER\nLIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,\nOUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE\nSOFTWARE.\n")
                .featured(true)
                .build();
    }

    public static GitHubLicenseContent licenseContent() {
        return GitHubLicenseContentBuilder.builder()
                .name("name")
                .path("path")
                .sha("sha")
                .size(3_000_000_000L)
                .url("url")
                .htmlUrl("html_url")
                .gitUrl("git_url")
                .downloadUrl("download_url")
                .type("type")
                .content("content")
                .encoding("encoding")
                .links(licenseContentLinks())
                .license(CommonCatalogFixtures.licenseSimple())
                .build();
    }

    public static GitHubLicenseContentLinks licenseContentLinks() {
        return GitHubLicenseContentLinksBuilder.builder()
                .git("git")
                .html("html")
                .self("self")
                .build();
    }
}
