package com.contentstack.sdk.marketplace.apps;

import com.contentstack.sdk.marketplace.Marketplace;
import okhttp3.ResponseBody;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import retrofit2.Response;

import java.io.IOException;

/** Calls the real Contentstack API. Needs the internet, no account. */
@Tag("integration")
class AppIntegrationTest {

    @Test
    void theRealApiRefusesAWrongLogin() throws IOException {
        App app = new Marketplace.Builder("not_an_organization").host("developerhub-api.contentstack.com").build().app();
        Response<ResponseBody> response = app.addHeader("authtoken", "not_a_login").findApps().execute();
        Assertions.assertEquals(401, response.code());
    }
}
