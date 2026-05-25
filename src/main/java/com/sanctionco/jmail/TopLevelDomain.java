package com.sanctionco.jmail;

import java.util.Objects;

/**
 * Represents a top level domain, such as {@code .com} or {@code .net}.
 *
 * <p>Common TLDs are provided as static assessors, for example {@link #DOT_COM}
 * and {@link #DOT_ORG}. You can represent any top level domain (as long as it is valid)
 * using {@link #fromString(String)}.
 */
public final class TopLevelDomain {

    // Original TLDs
    // https://en.wikipedia.org/wiki/List_of_Internet_top-level_domains#Original_top-level_domains
    public static final TopLevelDomain DOT_COM = new TopLevelDomain("com");

    public static final TopLevelDomain DOT_ORG = new TopLevelDomain("org");

    public static final TopLevelDomain DOT_NET = new TopLevelDomain("net");

    public static final TopLevelDomain DOT_INT = new TopLevelDomain("int");

    public static final TopLevelDomain DOT_EDU = new TopLevelDomain("edu");

    public static final TopLevelDomain DOT_GOV = new TopLevelDomain("gov");

    public static final TopLevelDomain DOT_MIL = new TopLevelDomain("mil");

    // To use when an email address does not have a top level domain
    public static final TopLevelDomain NONE = new TopLevelDomain("");

    private final String tld;

    private TopLevelDomain(String tld) {
        this.tld = tld;
    }

    String stringValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the {@code TopLevelDomain} that represents the given string.
     *
     * @param tld the string to turn into a {@code TopLevelDomain}
     * @return a {@code TopLevelDomain} that represents the valid input
     * @throws InvalidTopLevelDomainException if the provided string is an invalid top level domain
     */
    public static TopLevelDomain fromString(String tld) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isValidTopLevelDomain(String domain) {
        if (domain.isEmpty())
            return false;
        int size = domain.length();
        // TLD cannot be more than 63 characters
        if (size > 63)
            return false;
        // TLD cannot start or end with '-'
        if (domain.charAt(0) == '-' || domain.charAt(size - 1) == '-')
            return false;
        boolean isAllNumeric = true;
        for (int i = 0; i < size; i++) {
            char c = domain.charAt(i);
            // TLD cannot contain a dot
            if (c == '.')
                return false;
            if (!Character.isDigit(c))
                isAllNumeric = false;
        }
        // TLD cannot be all numeric
        return !isAllNumeric;
    }
}
