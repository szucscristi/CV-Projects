package com.pixelarchive.webservice.controller;

import com.pixelarchive.webservice.service.impl.DeepLServiceImpl;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/translate")
@CrossOrigin(origins = "*")
public class TranslateController {

    private final DeepLServiceImpl deepL;

    public TranslateController(DeepLServiceImpl deepL) {
        this.deepL = deepL;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<TranslationResult> translate(@RequestBody TranslationRequest req) {
        return deepL.translate(req.getText(), req.getTarget())
                .map(TranslationResult::new);
    }

    public static class TranslationRequest {
        private String text;
        private String target;
        public String getText() { return text; }
        public void setText(String t) { text = t; }
        public String getTarget() { return target; }
        public void setTarget(String t) { target = t; }
    }

    public static class TranslationResult {
        private final String translated;
        public TranslationResult(String t) { translated = t; }
        public String getTranslated() { return translated; }
    }
}
