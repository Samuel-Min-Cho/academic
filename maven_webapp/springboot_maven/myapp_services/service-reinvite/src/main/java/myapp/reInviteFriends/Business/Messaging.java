package myapp.reInviteFriends.Business;

import myapp.reInviteFriends.Persistence.Friend_Invited_CRUD;

import io.kubemq.sdk.pubsub.PubSubClient;
import io.kubemq.sdk.pubsub.EventsStoreType;
import io.kubemq.sdk.pubsub.EventsStoreSubscription;

import java.util.UUID;

public class Messaging {
    private Friend_Invited_CRUD invitedCRUD;

    public void Receiving_Events_Store(String cname){
        String kubeMQAddress = System.getenv("kubeMQAddress");
        String clientID = "invite-subscriber-" + UUID.randomUUID();

        try {
            PubSubClient client = PubSubClient.builder()
                .address(kubeMQAddress)
                .clientId(clientID)
                .build();

            EventsStoreSubscription subscription = EventsStoreSubscription.builder()
                .channel(cname)
                .eventsStoreType(EventsStoreType.StartAtSequence)
                .eventsStoreSequenceValue(1)
                .onReceiveEventCallback(msg -> {
                    try {
                        String val = new String (msg.getBody());
                        System.out.println("Received from Store: " + val);

                        String[] msgParts = val.split(":");
                        if (msgParts.length == 4 && "INVITE".equals(msgParts[0])){
                            invitedCRUD.addInvited(msgParts[1], msgParts[2], msgParts[3]);
                        }
                    } catch (Exception e) {
                        System.err.println("Processing Error: " + e.getMessage());
                        e.printStackTrace();
                    }
                })
            .onErrorCallback(error -> {
                System.err.println("KubeMQ Error: " + error);
            })
            .build();

            client.subscribeToEventsStore(subscription);

        } catch (Exception e) {
            System.err.println("Initialization Failed: " + e.getMessage());

        }
    }
}
