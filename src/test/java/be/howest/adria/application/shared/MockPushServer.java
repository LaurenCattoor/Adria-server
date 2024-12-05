package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.EventNotifier;

public class MockPushServer implements EventNotifier {
    public void publish(String message){
        //This does nothing. The tests shouldn't send any actually notifications.
    }
}
