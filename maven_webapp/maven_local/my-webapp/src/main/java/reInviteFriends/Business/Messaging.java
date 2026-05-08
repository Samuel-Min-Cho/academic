/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package reInviteFriends.Business;

import reInviteFriends.Endpoint.MyAppServletContextListener;
import reInviteFriends.Persistence.Friend_Invited_CRUD;

import io.kubemq.sdk.pubsub.PubSubClient;
import io.kubemq.sdk.pubsub.EventsStoreType;
import io.kubemq.sdk.pubsub.EventsStoreSubscription;
import io.kubemq.sdk.pubsub.EventStoreMessageReceived;

import java.sql.SQLException;
import java.util.UUID;
/**
 *
 * @author student
 */
public class Messaging {

    public static void Receiving_Events_Store(String cname){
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
                            Friend_Invited_CRUD.addInvited(msgParts[1], msgParts[2], msgParts[3]);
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
