package myapp.inviteFriends.Business;

import java.io.IOException;
import java.util.UUID;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.kubemq.sdk.pubsub.EventMessage;
import io.kubemq.sdk.pubsub.PubSubClient;

@Component
public class Messaging {

    @Value("${KUBEMQ_ADDRESS}")
    private String address;

    @Value("${KUBEMQ_CLIENT_ID}")
    private String clientId;

    private PubSubClient client;
    private final String channelName = "invite_event_channel";

    @PostConstruct
    public void init() {
        System.out.println("Initializing KubeMQ client with address: " + address + ", clientId: " + clientId);
        this.client = PubSubClient.builder()
                .address(address)
                .clientId(clientId)
                .build();
        System.out.println("KubeMQ client initialized successfully");
    }

    public void sendmessage(String message) throws IOException {
        EventMessage eventMessage = new EventMessage();
        eventMessage.setChannel(channelName);
        eventMessage.setBody(message.getBytes());
        eventMessage.setId(UUID.randomUUID().toString());

        try {
            client.sendEventsMessage(eventMessage);
            System.out.println("Message sent to channel: " + channelName);
        } catch (Exception e) {
            System.err.printf("Error while sending message: %s%n", e.getMessage());
            e.printStackTrace();
            throw new IOException("Failed to send message to KubeMQ", e);
        }
    }
}
