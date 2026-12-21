package io.github.worstpossibleuserlol.gridline;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public final class GameHostPolicyTest {
    @Test
    public void acceptsOfficialHost() {
        assertTrue(GameHostPolicy.isAllowedHost("librecorsa.org"));
    }

    @Test
    public void acceptsOfficialSubdomains() {
        assertTrue(GameHostPolicy.isAllowedHost("www.librecorsa.org"));
        assertTrue(GameHostPolicy.isAllowedHost("assets.librecorsa.org"));
        assertTrue(GameHostPolicy.isAllowedHost("auth.eu.librecorsa.org"));
    }

    @Test
    public void hostMatchingIsCaseInsensitive() {
        assertTrue(GameHostPolicy.isAllowedHost("PLAY.LIBRECORSA.ORG"));
    }

    @Test
    public void rejectsLookalikeAndSuffixAttacks() {
        assertFalse(GameHostPolicy.isAllowedHost("evil-librecorsa.org"));
        assertFalse(GameHostPolicy.isAllowedHost("librecorsa.org.attacker.example"));
        assertFalse(GameHostPolicy.isAllowedHost("notlibrecorsa.org"));
    }

    @Test
    public void rejectsMissingOrEmptyHost() {
        assertFalse(GameHostPolicy.isAllowedHost(null));
        assertFalse(GameHostPolicy.isAllowedHost(""));
    }
}
