package com.notificationPortal.notificationPortal.service;

import com.twilio.Twilio;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;

@Service
public class SmsService {
    @Value("${twilio.accountSid}")
    private String accountSid;

    @Value("${twilio.authToken}")
    private String authToken;

    @Value("${twilio.phoneNumber}")
    private String fromNumber;

    @Value("${twilio.messagingServiceSid}")
    private String messagingServiceSid;

    public boolean sendSms(String to, String message) {
        try {
            System.out.println("inside send sms");
            Twilio.init(accountSid, authToken);
//            Message.creator(new PhoneNumber(to), new PhoneNumber(fromNumber), message).create();
            Message.creator(
                    new com.twilio.type.PhoneNumber(to),
                    messagingServiceSid,
                    message
            ).create();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
