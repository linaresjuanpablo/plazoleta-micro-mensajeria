package com.gastropolis.mensajeria;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest
@TestPropertySource(properties = {
        "twilio.account-sid=ACtest",
        "twilio.auth-token=testtoken",
        "twilio.phone-number=+10000000000",
        "jwt.secret=Z2FzdHJvcG9saXMtc2VjcmV0LWtleS1mb3Itand0LXZlcnktbG9uZy1zdHJpbmctMjAyNg=="
})
class MensajeriaApplicationTests {

    @Test
    void contextLoads() {
    }
}
