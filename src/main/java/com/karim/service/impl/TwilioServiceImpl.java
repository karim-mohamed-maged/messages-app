package com.karim.service.impl;

import com.karim.dto.request.WhatsappTwilioRequest;
import com.karim.service.TwilioService;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class TwilioServiceImpl implements TwilioService {

    @Value("${twilio.PHONE_NUMBER}")
    private String twilioNumber;
    @Value("${twilio.AUTH_TOKEN}")
    private String twilioAuthToken;
    @Value("${twilio.ACCOUNT_SID}")
    private String twilioAccountSID;


    @Override
    public void sendMessage(WhatsappTwilioRequest request) {
        Twilio.init(twilioAccountSID, twilioAuthToken);
        Message message = Message.creator(new PhoneNumber("whatsapp:"+request.getTo()) , new PhoneNumber("whatsapp:"+twilioNumber) , request.getMessage()).create();
        log.info("WhatsApp message SID: {}", message.getSid());
        log.info("Message status: {}", message.getStatus());
        if (message.getErrorCode() != null) {
            log.error("Failed to send WhatsApp message. Error code: {}, Error message: {}",
                    message.getErrorCode(), message.getErrorMessage());
        } else {
            log.info("WhatsApp message sent successfully to {}", request.getTo());
        }
    }


}
