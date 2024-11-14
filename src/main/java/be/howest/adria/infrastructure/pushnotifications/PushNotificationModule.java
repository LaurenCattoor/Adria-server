package be.howest.adria.infrastructure.pushnotifications;

import java.security.Key;
import java.security.Security;

import be.howest.adria.infrastructure.pushnotifications.database.SubscriptionDb;
import be.howest.adria.infrastructure.pushnotifications.database.SubscriptionDbImpl;
import be.howest.adria.infrastructure.pushnotifications.server.PushServer;
import be.howest.adria.infrastructure.pushnotifications.server.VapidKeys;
import be.howest.adria.infrastructure.pushnotifications.server.VapidKeys.KeyPairJson;
import be.howest.adria.infrastructure.shared.utils.Config;
import nl.martijndwars.webpush.PushService;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public class PushNotificationModule {

    //todo: remove this has been added to test, correct one should read from file, did not work in first implementations
    static {
        Security.addProvider(new BouncyCastleProvider());
    }

    public static void init(Config config) throws Exception {
        String vapidKeysPath = config.readSetting("pushnotifications.vapidkeys.path");
        //KeyPairJson vapidKeys = VapidKeys.load(vapidKeysPath);
        //todo: remove this has been added to test
        KeyPairJson vapidKeys = new KeyPairJson("BB1IRsprrmuPzCVbsFHDApjUsOKFNFG_PTpLs_-gCNXtTAlVGr3GWF6S64srZdG9YzToFlt0nfyNyGWfk6V9AbM", "y-Lsxcw2fSpfbVRUm5_N7dnU70kkxVHPjOq6SSKu2uI");
        System.out.println(vapidKeys.publicKey);
        System.out.println(vapidKeys.privateKey);
        PushService pushService = new PushService()
                .setSubject("mailto:your-email@example.com") // Challenge: this should be a configuration value
                .setPublicKey(vapidKeys.publicKey)
                .setPrivateKey(vapidKeys.privateKey);

        SubscriptionDb subscriptionDb =
                new SubscriptionDbImpl(config.readSetting("pushnotifications.subscriptions.db.path"));

        PushServer.initialize(pushService, subscriptionDb);
    }

    private PushNotificationModule() {}
}
