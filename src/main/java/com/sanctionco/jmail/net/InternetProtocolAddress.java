package com.sanctionco.jmail.net;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

/**
 * Provides validation methods for internet protocol (IP) addresses,
 * both IPv4 and IPv6.
 *
 * <p>Note: IP addresses with prefixes are not currently supported.
 */
public final class InternetProtocolAddress {

    /**
     * Private constructor to prevent instantiation.
     */
    private InternetProtocolAddress() {
    }

    // Set of allowed characters in a HEX number
    private static final Set<Character> ALLOWED_HEX_CHARACTERS = new HashSet<>(Arrays.asList('A', 'B', 'C', 'D', 'E', 'F', 'a', 'b', 'c', 'd', 'e', 'f', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9'));

    /**
     * Determines if the given string is a valid IP address.
     *
     * @param ip the IP address to validate
     * @return true if the string is a valid IP address, false otherwise
     */
    public static boolean isValid(String ip) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Require that the given IP address is valid, throwing {@link InvalidAddressException}
     * if the IP is invalid. See {@link #validate(String)} for details on IP validation.
     *
     * @param ip the IP address to validate
     * @throws InvalidAddressException if the validation fails
     */
    public static void enforceValid(String ip) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Determines if the given string is a valid IP address (either IPv4 or IPv6), returning an
     * {@link Optional} that contains the string if valid.
     *
     * @param ip the IP address to validate
     * @return an {@link Optional} containing the string if valid, or an empty {@link Optional}
     *         otherwise
     */
    public static Optional<String> validate(String ip) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Determines if the given string is a valid IPv4 address, returning an {@link Optional}
     * that contains the string if valid.
     *
     * @param ip the IP address to validate
     * @return an {@link Optional} containing the string if valid, or an empty {@link Optional}
     *         otherwise
     */
    public static Optional<String> validateIpv4(String ip) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Determines if the given string is a valid IPv6 address, returning an {@link Optional}
     * that contains the string if valid.
     *
     * @param ip the IP address to validate
     * @return an {@link Optional} containing the string if valid, or an empty {@link Optional}
     *         otherwise
     */
    public static Optional<String> validateIpv6(String ip) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isInvalidIpv4Part(String part) {
        // IPv4 can only have 3 digits in a single part
        if (part.length() > 3)
            return true;
        try {
            // The int cannot be less than zero since we check isDigit earlier on
            if (Integer.parseInt(part) > 255)
                return true;
        } catch (NumberFormatException e) {
            return true;
        }
        return false;
    }

    private static boolean isInvalidIpv6Part(String part) {
        return part.length() > 4;
    }
}
