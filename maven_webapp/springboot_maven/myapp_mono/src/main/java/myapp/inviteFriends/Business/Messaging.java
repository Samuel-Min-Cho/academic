package myapp.inviteFriends.Business;

import java.io.IOException;
import java.util.UUID;

import io.kubemq.sdk.pubsub.EventMessage;
import io.kubemq.sdk.pubsub.PubSubClient;

public class Messaging {

    public static void sendmessage(String message) throws IOException {

        String channelName = "invite_event_channel";
        String clientID = "invite-event-subscriber";
        String kubeMQAddress = System.getenv("kubeMQAddress");

        PubSubClient client = PubSubClient.builder()
            .address(kubeMQAddress)
            .clientId(clientID)
            .build();

        EventMessage eventMessage = new EventMessage();
        eventMessage.setChannel(channelName);
        eventMessage.setBody(message.getBytes());
        eventMessage.setId(UUID.randomUUID().toString());

        try {
            client.sendEventsMessage(eventMessage);
            System.out.println("Message sent");
        } catch (Exception e){
            System.out.printf("Error while sending %s%n", e.getMessage());
            e.printStackTrace();
        }

    }
}
