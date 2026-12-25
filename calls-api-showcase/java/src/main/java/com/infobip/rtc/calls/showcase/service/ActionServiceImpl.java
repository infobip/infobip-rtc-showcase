package com.infobip.rtc.calls.showcase.service;

import com.infobip.rtc.calls.showcase.api.ActionService;
import com.infobip.rtc.calls.showcase.model.PhoneEndpoint;
import com.infobip.rtc.calls.showcase.model.PropagationOptions;
import com.infobip.rtc.calls.showcase.model.WebrtcEndpoint;
import com.infobip.rtc.calls.showcase.model.requests.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Collections;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ActionServiceImpl implements ActionService {
    private static final long MAX_DURATION = 600;
    private static final String FROM = "Customer";
    private final RestClient restClient;

    @Override
    public void answer(String callId) {
        post("/calls/1/calls/{callId}/answer", Collections.emptyMap(), callId);
    }

    @Override
    public void say(String callId, String text, String languageCode) {
        post("/calls/1/calls/{callId}/say", sayRequest(text, languageCode), callId);
    }

    @Override
    public void createDialog(String callId, String phoneNumber) {
        post("/calls/1/dialogs", createDialogRequest(callId, phoneNumber));
    }

    @Override
    public void hangupCall(String callId) {
        post("/calls/1/calls/{callId}/hangup", Collections.emptyMap(), callId);
    }

    @Override
    public void hangupConference(String conferenceId) {
        post("/calls/1/conferences/{conferenceId}/hangup", Collections.emptyMap(), conferenceId);
    }

    @Override
    public void connectWithNewCall(String callId, String identity) {
        post("/calls/1/calls/{callId}/connect", connectWithNewCallRequest(identity, callId), callId);
    }

    private void post(String path, Object body, Object... pathVariables) {
        restClient.post()
                .uri(path, pathVariables)
                .contentType(MediaType.APPLICATION_JSON)
                .body(body)
                .retrieve()
                .toBodilessEntity();
    }

    private SayRequest sayRequest(String text, String languageCode) {
        return SayRequest.builder()
                .text(text)
                .language(languageCode)
                .build();
    }

    private CreateDialogRequest createDialogRequest(String callId, String phoneNumber) {
        return CreateDialogRequest.builder()
                .parentCallId(callId)
                .childCallRequest(CallRequest.builder()
                        .endpoint(PhoneEndpoint.builder()
                                .phoneNumber(phoneNumber)
                                .build())
                        .from(FROM)
                        .build())
                .propagationOptions(PropagationOptions.builder()
                        .childCallHangup(true)
                        .childCallRinging(true)
                        .build())
                .build();
    }

    private ConnectWithNewCallRequest connectWithNewCallRequest(String identity, String callId) {
        return ConnectWithNewCallRequest.builder()
                .callRequest(CallRequest.builder()
                        .endpoint(WebrtcEndpoint.builder()
                                .identity(identity)
                                .build())
                        .from(FROM)
                        .customData(Map.of("parentCallId", callId))
                        .build())
                .connectOnEarlyMedia(true)
                .conferenceRequest(ConferenceRequest.builder()
                        .maxDuration(MAX_DURATION)
                        .build())
                .build();
    }
}
