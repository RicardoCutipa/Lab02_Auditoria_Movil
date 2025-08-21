package com.snaptube;

import android.app.NotificationChannel;
import android.content.Context;
import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.annotation.StringRes;
import androidx.core.app.NotificationManagerCompat;
import com.wandoujia.base.R$string;
import kotlin.Metadata;
import o.cr3;
import o.f75;
import o.i65;
import o.nf1;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class NotificationChannelManager {
    public static final NotificationChannelManager a = new NotificationChannelManager();

    public static final void a(Context context, String str) {
        cr3.f(context, "context");
        cr3.f(str, "channelId");
        NotificationManagerCompat.from(context).deleteNotificationChannel(str);
    }

    public final void b(Context context) {
        cr3.f(context, "context");
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        NotificationManagerCompat.from(context).deleteNotificationChannel("Channel_Id_General");
        NotificationManagerCompat.from(context).deleteNotificationChannel("Channel_Id_High_Priority");
        NotificationManagerCompat.from(context).deleteNotificationChannel("Channel_Id_Download");
        NotificationManagerCompat.from(context).deleteNotificationChannel("Channel_Id_Download_COMPLETED");
        for (Channel channel : Channel.values()) {
            a(context, channel.getChannelId());
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B3\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0017J\u000e\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000ej\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%¨\u0006&"}, d2 = {"Lcom/snaptube/NotificationChannelManager$Channel;", "", "channelId", "", "channelName", "", "importance", "visibility", "forceSilent", "", "(Ljava/lang/String;ILjava/lang/String;IIIZ)V", "getChannelId", "()Ljava/lang/String;", "getChannelName", "()I", "getForceSilent", "()Z", "getImportance", "getVisibility", "createChannel", "Landroid/app/NotificationChannel;", "context", "Landroid/content/Context;", "getOrCreateChannelId", "CHAT", "FOLLOWER_PUSH", "LIKE_PUSH", "COMMENT_PUSH", "PUSH", "UPGRADE", "COPY_LINK", "CLEANER", "TOOLS_BAR", "MEDIA_BAR", "PLAY_GUIDE", "OTHER", "NEW_DOWNLOAD_PROGRESS", "NEW_DOWNLOAD_COMPLETED", "base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public enum Channel {
        CHAT("Channel_Id_Chat", R$string.message, 3, 1, false, 16, null),
        FOLLOWER_PUSH("Channel_Id_Follower", R$string.new_followers, 3, 1, false, 16, null),
        LIKE_PUSH("Channel_Id_Like", R$string.new_likes, 3, 1, false, 16, null),
        COMMENT_PUSH("Channel_Id_Comment", R$string.new_comments, 4, 1, false, 16, null),
        PUSH("Channel_Id_Push", R$string.push_notification, 4, 1, false, 16, null),
        UPGRADE("Channel_Id_Upgrade", R$string.product_updates_notification, 3, 1, false, 16, null),
        COPY_LINK("Channel_Id_Copy_Link", R$string.copy_link_notification, 4, 1, true),
        CLEANER("Channel_Id_Cleaner", R$string.cleaner_notificaiton, 4, 1, true),
        TOOLS_BAR("Channel_Id_Tools_Bar", R$string.toolbar_notification_channel_title, 2, -1, false, 16, null),
        MEDIA_BAR("Channel_Id_Media_Bar", R$string.media_playback_notifications, 3, 1, true),
        PLAY_GUIDE("Channel_Id_Guide_Player", R$string.title_lark_player_guide, 4, 1, true),
        OTHER("Channel_Id_Other", R$string.setting_category_others, 3, 1, true),
        NEW_DOWNLOAD_PROGRESS("A_Channel_Id_Download_Progress", R$string.setting_notification_download_progress, 3, 1, true),
        NEW_DOWNLOAD_COMPLETED("B_Channel_Id_Download_Completed", R$string.setting_notification_download_completed, 4, 1, true);
        
        @NotNull
        private final String channelId;
        private final int channelName;
        private final boolean forceSilent;
        private final int importance;
        private final int visibility;

        Channel(String str, @StringRes int i, int i2, int i3, boolean z) {
            this.channelId = str;
            this.channelName = i;
            this.importance = i2;
            this.visibility = i3;
            this.forceSilent = z;
        }

        @RequiresApi(26)
        @NotNull
        public NotificationChannel createChannel(@NotNull Context context) {
            boolean z;
            cr3.f(context, "context");
            f75.a();
            NotificationChannel a = i65.a(this.channelId, context.getString(this.channelName), this.importance);
            a.setLockscreenVisibility(this.visibility);
            if (this.importance == 4) {
                z = true;
            } else {
                z = false;
            }
            a.enableVibration(z);
            if (this.forceSilent) {
                a.setSound(null, null);
                a.enableVibration(false);
            }
            NotificationManagerCompat.from(context).createNotificationChannel(a);
            return a;
        }

        @NotNull
        public final String getChannelId() {
            return this.channelId;
        }

        public final int getChannelName() {
            return this.channelName;
        }

        public final boolean getForceSilent() {
            return this.forceSilent;
        }

        public final int getImportance() {
            return this.importance;
        }

        @NotNull
        public final String getOrCreateChannelId(@NotNull Context context) {
            cr3.f(context, "context");
            if (Build.VERSION.SDK_INT < 26) {
                return this.channelId;
            }
            if (NotificationManagerCompat.from(context).getNotificationChannel(this.channelId) == null) {
                createChannel(context);
            }
            return this.channelId;
        }

        public final int getVisibility() {
            return this.visibility;
        }

        /* synthetic */ Channel(String str, int i, int i2, int i3, boolean z, int i4, nf1 nf1Var) {
            this(str, i, i2, i3, (i4 & 16) != 0 ? false : z);
        }
    }
}
