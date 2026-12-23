package com.codeguard.mini;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Exposes the review and history endpoints used by the single-page frontend. */
@RestController
@RequestMapping("/api")
public class ReviewController {
    private final RuleChecker ruleChecker;
    private final List<HistoryItem> history = new ArrayList<>();
    private long nextId = 1;

    /** Receives the checker and prepares an in-memory list for this app run. */
    public ReviewController(RuleChecker ruleChecker) {
        this.ruleChecker = ruleChecker;
    }

    /** Checks one submitted snippet, records its result, and returns a short summary. */
    @PostMapping("/review")
    public ReviewResponse review(@RequestBody(required = false) ReviewRequest request) {
        String code = request == null ? null : request.code();
        List<String> warnings = ruleChecker.check(code);
        String summary = warnings.isEmpty()
                ? "No basic warnings found."
                : warnings.size() + (warnings.size() == 1 ? " warning found." : " warnings found.");
        Instant checkedAt = Instant.now();

        synchronized (history) {
            long id = nextId++;
            ReviewResponse response = new ReviewResponse(id, checkedAt, summary, warnings);
            history.add(0, new HistoryItem(id, checkedAt, preview(code), summary, warnings));
            return response;
        }
    }

    /** Returns past results with the newest check first. */
    @GetMapping("/history")
    public List<HistoryItem> getHistory() {
        synchronized (history) {
            return List.copyOf(history);
        }
    }

    /** Creates a compact, single-line snippet preview for the history list. */
    private String preview(String code) {
        if (code == null || code.isBlank()) {
            return "(empty input)";
        }

        String oneLine = code.replaceAll("\\s+", " ").trim();
        return oneLine.length() <= 100 ? oneLine : oneLine.substring(0, 97) + "...";
    }

    /** JSON shape accepted from the browser. */
    public record ReviewRequest(String code) {}

    /** JSON shape returned after checking one snippet. */
    public record ReviewResponse(long id, Instant checkedAt, String summary, List<String> warnings) {}

    /** Small history record returned to the browser. */
    public record HistoryItem(long id, Instant checkedAt, String codePreview, String summary, List<String> warnings) {}
}
