package com.karim.rest.web;

import com.karim.dto.request.WhatsappTwilioRequest;
import com.karim.service.TwilioService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/twilio")
@RequiredArgsConstructor
@Slf4j
public class TwilioResource {

    private final TwilioService twilioService;

    @PostMapping("/whatsapp")
    @ResponseStatus(HttpStatus.OK)
    public void whatsapp(@RequestBody WhatsappTwilioRequest request) {
        twilioService.sendMessage(request);
    }

}
