package com.karim.service;

import com.karim.dto.request.WhatsappTwilioRequest;

public interface TwilioService {
    void sendMessage(WhatsappTwilioRequest request);
}
