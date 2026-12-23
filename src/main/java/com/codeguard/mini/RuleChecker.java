package com.codeguard.mini;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

import org.springframework.stereotype.Component;

/** Runs a few simple text-based checks on a pasted Java snippet. */
@Component
public class RuleChecker {
    private static final Pattern HARDCODED_SECRET =
            Pattern.compile("(?i)\\b(?:password|apiKey)\\s*=\\s*(['\"])[^'\"]+\\1");
    private static final Pattern CONSOLE_PRINT =
            Pattern.compile("\\bSystem\\s*\\.\\s*out\\s*\\.\\s*println\\s*\\(");
    private static final Pattern NULL_OR_EMPTY_CHECK =
            Pattern.compile("(?i)(==\\s*null|!=\\s*null|\\.\\s*(?:isEmpty|isBlank)\\s*\\()");

    /** Returns the warnings found in the supplied code; blank input gets its own warning. */
    public List<String> check(String code) {
        List<String> warnings = new ArrayList<>();

        if (code == null || code.isBlank()) {
            warnings.add("No code was provided. Paste a Java snippet before reviewing.");
            return List.copyOf(warnings);
        }

        if (HARDCODED_SECRET.matcher(code).find()) {
            warnings.add("Possible hardcoded password or apiKey. Read secrets from a secure configuration instead.");
        }

        if (CONSOLE_PRINT.matcher(code).find()) {
            warnings.add("System.out.println is still present. Consider using a logger or removing debug output.");
        }

        if (!NULL_OR_EMPTY_CHECK.matcher(code).find()) {
            warnings.add("Reminder: check values for null or empty input where your code needs it.");
        }

        return List.copyOf(warnings);
    }
}
