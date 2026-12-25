package com.infobip.rtc.calls.showcase.model;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Builder
public class WebrtcEndpoint extends Endpoint {
    private String identity;

    public WebrtcEndpoint(String identity) {
        super("WEBRTC");
        this.identity = identity;
    }
}
