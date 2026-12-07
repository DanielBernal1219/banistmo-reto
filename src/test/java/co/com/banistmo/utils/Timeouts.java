package co.com.banistmo.utils;

import java.time.Duration;

public final class Timeouts {

    private Timeouts() {
    }

    public static Duration element() {
        return ProjectConfiguration.seconds("timeouts.element.seconds");
    }

    public static Duration newTab() {
        return ProjectConfiguration.seconds("timeouts.new.tab.seconds");
    }

    public static Duration privacyNotice() {
        return ProjectConfiguration.seconds("timeouts.privacy.notice.seconds");
    }
}
