package com.karim.dto.request;

import lombok.Data;
import lombok.NonNull;

@Data
public class WhatsappTwilioRequest {

    private String to;

    private String message;

}
