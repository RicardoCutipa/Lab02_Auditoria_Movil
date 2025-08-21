package io.intercom.android.sdk.push;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import com.intercom.commons.utilities.DeviceUtils;
import com.intercom.commons.utilities.ScreenUtils;
import com.intercom.twig.Twig;
import io.intercom.android.sdk.IntercomPushManager;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.logger.LumberMill;
import io.intercom.android.sdk.utilities.BitmapUtilsKt;
import io.intercom.android.sdk.utilities.IntercomCoilKt;
import io.intercom.android.sdk.utilities.Phrase;
import java.util.List;
import o.dk3;
import o.qo0;
/* loaded from: classes5.dex */
class SystemNotificationFactory {
    private static final String CONVERSATION_URI = "conversation_id=%s";
    private static final String INTERCOM_SDK_PUSH = "intercom_sdk_push";
    private static final int LARGE_ICON_SIZE_DP = 48;
    private static final Twig twig = LumberMill.getLogger();

    private Bitmap generateAvatar(PushPayload pushPayload, Context context, AppConfig appConfig) {
        if (TextUtils.isEmpty(pushPayload.getImageUrl()) && !TextUtils.isEmpty(pushPayload.getAuthorName())) {
            return PushAvatarUtils.getNotificationInitialsBitmap(context, pushPayload.getAuthorName(), appConfig);
        }
        BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), PushAvatarUtils.getNotificationDefaultBitmap(context, appConfig));
        try {
            int dpToPx = ScreenUtils.dpToPx(48.0f, context);
            return BitmapUtilsKt.drawableToBitmap(IntercomCoilKt.loadIntercomImageBlocking(context, new dk3.a(context).g(bitmapDrawable).z(new qo0()).d(pushPayload.getImageUrl()).s(dpToPx, dpToPx).a()), dpToPx, dpToPx);
        } catch (Exception unused) {
            twig.d("Failed to retrieve the notification image", new Object[0]);
            return bitmapDrawable.getBitmap();
        }
    }

    private String getConversationChannelId(PushPayload pushPayload) {
        if (pushPayload.isFirstPart()) {
            return "intercom_new_chats_channel";
        }
        return "intercom_chat_replies_channel";
    }

    private CharSequence groupMessageBody(PushPayload pushPayload) {
        String message = pushPayload.getMessage();
        if (!TextUtils.isEmpty(message)) {
            return message;
        }
        return pushPayload.getAuthorName() + ": " + pushPayload.getBody();
    }

    @VisibleForTesting
    public NotificationCompat.e baseNotificationBuilder(Context context, String str, AppConfig appConfig, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
        int i;
        if (DeviceUtils.hasPermission(context, "android.permission.VIBRATE")) {
            i = 2;
        } else {
            i = 0;
        }
        int primaryColor = appConfig.getPrimaryColor();
        return new NotificationCompat.e(context, str).F(R.drawable.intercom_push_icon).i("msg").h(true).k(primaryColor).y(primaryColor, 500, 2000).n(pendingIntent).t(pendingIntent2).s(1 | i);
    }

    @VisibleForTesting
    public NotificationCompat.e createBuilder(Context context, Uri uri, @Nullable String str, @Nullable String str2, int i, String str3, AppConfig appConfig) {
        ComponentName componentName = new ComponentName(context, IntercomPushBroadcastReceiver.class);
        Intent component = new Intent("io.intercom.android.sdk.INTERCOM_PUSH_OPENED").setComponent(componentName);
        Intent component2 = new Intent("io.intercom.android.sdk.INTERCOM_PUSH_DISMISSED").setComponent(componentName);
        String packageName = context.getPackageName();
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(packageName);
        if (launchIntentForPackage == null) {
            launchIntentForPackage = new Intent();
            Twig twig2 = twig;
            twig2.e("Couldn't get launch Intent for package '" + packageName + "' - tapping on notification will do nothing", new Object[0]);
        } else {
            launchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
            launchIntentForPackage.setData(uri);
            launchIntentForPackage.putExtra(IntercomPushManager.INTERCOM_PUSH_KEY, INTERCOM_SDK_PUSH);
            if (str != null) {
                launchIntentForPackage.putExtra(IntercomPushManager.PUSH_ONLY_CONVO_ID, str);
            }
            if (str2 != null) {
                launchIntentForPackage.putExtra(IntercomPushManager.PUSH_ONLY_INSTANCE_ID, str2);
            }
        }
        component.putExtra(IntercomPushManager.HOST_APP_INTENT, launchIntentForPackage);
        component2.putExtra(IntercomPushManager.HOST_APP_INTENT, launchIntentForPackage);
        return baseNotificationBuilder(context, str3, appConfig, PendingIntent.getBroadcast(context, i, component, 134217728), PendingIntent.getBroadcast(context, i, component2, 134217728));
    }

    public Notification createGroupedNotification(List<PushPayload> list, Context context, AppConfig appConfig) {
        CharSequence format;
        Uri parse = Uri.parse("intercom_sdk/multiple_notifications");
        if (list.size() == 1) {
            format = context.getString(R.string.intercom_one_new_message);
        } else {
            format = Phrase.from(context, R.string.intercom_new_messages).put("n", list.size()).format();
        }
        NotificationCompat.f fVar = new NotificationCompat.f();
        fVar.i(context.getString(R.string.intercom_new_notifications));
        for (PushPayload pushPayload : list) {
            SpannableString spannableString = new SpannableString(groupMessageBody(pushPayload));
            spannableString.setSpan(new StyleSpan(1), 0, pushPayload.getAuthorName().length(), 33);
            fVar.h(spannableString);
        }
        return createBuilder(context, parse, null, null, -1, getConversationChannelId(list.get(list.size() - 1)), appConfig).p(context.getString(R.string.intercom_new_notifications)).o(format).D(list.get(list.size() - 1).getPriority()).I(fVar).c();
    }

    public Notification createPushOnlyNotification(PushPayload pushPayload, Context context, AppConfig appConfig) {
        int hashCode;
        String pushOnlyConversationId = pushPayload.getPushOnlyConversationId();
        String instanceId = pushPayload.getInstanceId();
        if (TextUtils.isEmpty(instanceId)) {
            hashCode = pushOnlyConversationId.hashCode();
        } else {
            hashCode = instanceId.hashCode();
        }
        return createBuilder(context, Uri.parse(pushPayload.getUri()), pushOnlyConversationId, instanceId, hashCode, "intercom_actions_channel", appConfig).p(getTitle(context, pushPayload)).o(pushPayload.messageOrBody()).D(pushPayload.getPriority()).I(new NotificationCompat.c().h(pushPayload.messageOrBody())).c();
    }

    public Notification createSingleNotification(PushPayload pushPayload, Context context, AppConfig appConfig) {
        return createBuilder(context, Uri.parse(String.format("intercom_sdk/conversation_id=%s", pushPayload.getConversationId())), null, null, -1, getConversationChannelId(pushPayload), appConfig).p(getTitle(context, pushPayload)).o(pushPayload.getBody()).D(pushPayload.getPriority()).x(generateAvatar(pushPayload, context, appConfig)).I(new NotificationCompat.c().h(pushPayload.getBody())).c();
    }

    @SuppressLint({"PrivateResource"})
    public CharSequence getTitle(Context context, PushPayload pushPayload) {
        String title = pushPayload.getTitle();
        if (!title.isEmpty()) {
            return title;
        }
        String authorName = pushPayload.getAuthorName();
        String appName = pushPayload.getAppName();
        if (!authorName.isEmpty() && !appName.isEmpty()) {
            return Phrase.from(context, R.string.intercom_teammate_from_company).put("name", authorName).put("company", appName).format();
        }
        if (authorName.isEmpty()) {
            return appName;
        }
        return authorName;
    }
}
