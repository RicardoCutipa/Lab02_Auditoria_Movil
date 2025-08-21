package io.intercom.android.sdk.push;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import androidx.annotation.VisibleForTesting;
import com.intercom.twig.Twig;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.logger.LumberMill;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import o.f75;
import o.i65;
/* loaded from: classes5.dex */
public class SystemNotificationManager {
    static final String ACTIONS_CHANNEL = "intercom_actions_channel";
    static final String CHAT_REPLIES_CHANNEL = "intercom_chat_replies_channel";
    static final String NEW_CHATS_CHANNEL = "intercom_new_chats_channel";
    private static final int NOTIFICATION_ID = 9999997;
    private final NotificationManager androidNotificationManager;
    @VisibleForTesting
    final List<PushPayload> receivedPayloads;
    private final SystemNotificationFactory systemNotificationFactory;
    private final Twig twig;

    public SystemNotificationManager(NotificationManager notificationManager) {
        this(notificationManager, new SystemNotificationFactory());
    }

    @TargetApi(26)
    private void setUpNotificationChannels(Context context) {
        f75.a();
        NotificationChannel a = i65.a(CHAT_REPLIES_CHANNEL, context.getString(R.string.intercom_notification_channel_chat_replies_title), 4);
        a.setDescription(context.getString(R.string.intercom_notification_channel_chat_replies_description));
        f75.a();
        NotificationChannel a2 = i65.a(NEW_CHATS_CHANNEL, context.getString(R.string.intercom_notification_channel_new_chats_title), 4);
        a2.setDescription(context.getString(R.string.intercom_notification_channel_new_chats_description));
        f75.a();
        NotificationChannel a3 = i65.a(ACTIONS_CHANNEL, context.getString(R.string.intercom_notification_channel_actions_title), 4);
        a3.setDescription(context.getString(R.string.intercom_notification_channel_actions_description));
        this.androidNotificationManager.createNotificationChannels(Arrays.asList(a, a2, a3));
    }

    public void clear() {
        if (!this.receivedPayloads.isEmpty()) {
            this.twig.i("Removing Intercom push notifications.", new Object[0]);
        }
        this.androidNotificationManager.cancel(NOTIFICATION_ID);
        this.receivedPayloads.clear();
    }

    public void createNotification(PushPayload pushPayload, Context context, AppConfig appConfig) {
        Notification createGroupedNotification;
        if (this.receivedPayloads.contains(pushPayload)) {
            return;
        }
        this.receivedPayloads.add(pushPayload);
        if (this.receivedPayloads.size() == 1) {
            createGroupedNotification = this.systemNotificationFactory.createSingleNotification(pushPayload, context, appConfig);
        } else {
            createGroupedNotification = this.systemNotificationFactory.createGroupedNotification(this.receivedPayloads, context, appConfig);
        }
        this.androidNotificationManager.notify(NOTIFICATION_ID, createGroupedNotification);
    }

    public void createPushOnlyNotification(PushPayload pushPayload, Context context, AppConfig appConfig) {
        Notification createPushOnlyNotification = this.systemNotificationFactory.createPushOnlyNotification(pushPayload, context, appConfig);
        String pushOnlyConversationId = pushPayload.getPushOnlyConversationId();
        this.androidNotificationManager.notify(pushOnlyConversationId, pushOnlyConversationId.hashCode(), createPushOnlyNotification);
    }

    public void deleteNotificationChannels() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.androidNotificationManager.deleteNotificationChannel(CHAT_REPLIES_CHANNEL);
            this.androidNotificationManager.deleteNotificationChannel(NEW_CHATS_CHANNEL);
            this.androidNotificationManager.deleteNotificationChannel(ACTIONS_CHANNEL);
        }
    }

    public void setUpNotificationChannelsIfSupported(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            setUpNotificationChannels(context);
        }
    }

    @VisibleForTesting
    public SystemNotificationManager(NotificationManager notificationManager, SystemNotificationFactory systemNotificationFactory) {
        this.receivedPayloads = Collections.synchronizedList(new ArrayList());
        this.twig = LumberMill.getLogger();
        this.androidNotificationManager = notificationManager;
        this.systemNotificationFactory = systemNotificationFactory;
    }
}
