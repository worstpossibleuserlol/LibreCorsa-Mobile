package io.github.worstpossibleuserlol.gridline;

import java.util.Locale;

/** Exact-host and subdomain allowlist for pages that stay inside the game WebView. */
final class GameHostPolicy {
    private static final String GAME_HOST = "librecorsa.org";

    private GameHostPolicy() {
        // Utility class.
    }

    static boolean isAllowedHost(String host) {
        if (host == null || host.isEmpty()) {
            return false;
        }

        String normalized = host.toLowerCase(Locale.ROOT);
        return GAME_HOST.equals(normalized) || normalized.endsWith("." + GAME_HOST);
    }
}
