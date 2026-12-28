package com.ramon.cobol;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/analyses")
public class AnalysisController {

    private static final int MAX_CHARACTERS = 12_000;

    private final AnalysisService service;

    public AnalysisController(AnalysisService service) {
        this.service = service;
    }

    public record AnalysisRequest(String code) {}

    public record AnalysisResponse(String analysis) {}

    @PostMapping
    public AnalysisResponse analyze(@RequestBody AnalysisRequest request) {
        String code = request.code();
        if (code == null || code.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Please provide the COBOL code.");
        }
        if (code.length() > MAX_CHARACTERS) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Snippet too large. Send a smaller part. (MAX: " + MAX_CHARACTERS + " characters).");
        }
        return new AnalysisResponse(service.analyze(code));
    }
}
