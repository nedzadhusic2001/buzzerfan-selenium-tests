package svvt.config;

import java.net.URI;

public class TestConfig {
    public static final String LANDING_URL = "https://buzzerfan.com";
    public static final String WEBAPP_URL  = "https://app.buzzerfan.com/home/reels/";
    public static final String SIGNIN_URL_PART = "/signin";

    public static final String LOGIN_EMAIL = "nedzad.husic@stu.ibu.edu.ba";
    public static final String LOGIN_PASSWORD = "jebiga230119";

    // ✅ Add this:
    public static String webappBase() {
        URI uri = URI.create(WEBAPP_URL);
        return uri.getScheme() + "://" + uri.getHost(); // https://app.buzzerfan.com
    }

    public static String signinUrl() {
        return webappBase() + SIGNIN_URL_PART; // https://app.buzzerfan.com/signin
    }
}
