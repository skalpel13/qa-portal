package common;

public class Config {

    /**
     * select platform and browser for driver config
     */
    public static final String PLATFORM_AND_BROWSER = "win_chrome";

    /**
     * clear browser cookies after each iteration
     * if true - clear cookies and storage
     */
    public static final Boolean CLEAR_COOKIES_AND_STORAGE = true;

    /**
     * to keep the browser open after suite
     * if true - browser close
     */
    public static final Boolean HOLD_BROWSER_OPEN = true;
}
