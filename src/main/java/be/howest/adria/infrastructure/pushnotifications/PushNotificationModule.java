package be.howest.adria.infrastructure.pushnotifications;

import be.howest.adria.infrastructure.pushnotifications.database.SubscriptionDb;
import be.howest.adria.infrastructure.pushnotifications.database.SubscriptionDbImpl;
import be.howest.adria.infrastructure.pushnotifications.server.PushServer;
import be.howest.adria.infrastructure.pushnotifications.server.VapidKeys;
import be.howest.adria.infrastructure.shared.utils.Config;
import nl.martijndwars.webpush.PushService;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Security;
import java.security.spec.InvalidKeySpecException;

public class PushNotificationModule {

    static {
        Security.addProvider(new BouncyCastleProvider());
    }

    private PushNotificationModule() {
    }

    public static void init(Config config) {
        String vapidKeysPath = config.readSetting("pushnotifications.vapidkeys.path");
        VapidKeys.KeyPairJson vapidKeys = VapidKeys.load(vapidKeysPath);
        String email = config.readSetting("email.contact");
        PushService pushService;
        try {
            pushService = new PushService()
                    .setSubject(String.format("mailto:%s", email))
                    .setPublicKey(vapidKeys.publicKey)
                    .setPrivateKey(vapidKeys.privateKey);
        } catch (NoSuchAlgorithmException | NoSuchProviderException | InvalidKeySpecException e) {
            throw new IllegalStateException("Failed to initialize PushService", e);
        }

        SubscriptionDb subscriptionDb =
                new SubscriptionDbImpl(config.readSetting("pushnotifications.subscriptions.db.path"));

        PushServer.initialize(pushService, subscriptionDb);
    }
}
