package com.snaptube.premium.notification;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.snaptube.ui.library.R$color;
import com.wandoujia.base.R$drawable;
import com.wandoujia.base.config.GlobalConfig;
import kotlin.Metadata;
import o.cr3;
import o.fa5;
import o.nf1;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\u0001\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lcom/snaptube/premium/notification/STNotification;", "", "", "", "channelId", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Landroidx/core/app/NotificationCompat$e;", "builderWithIcon", "()Landroidx/core/app/NotificationCompat$e;", "", "isChannelEnabled", "()Z", "Ljava/lang/String;", "getChannelId", "()Ljava/lang/String;", "Companion", "a", "DOWNLOAD_AND_PLAY", "TOOLS_BAR", "CHATS", "USER_INTERACTION", "CLEANER", "PUSH", "base_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public enum STNotification {
    DOWNLOAD_AND_PLAY("channel_id_a_download_play"),
    TOOLS_BAR("channel_id_b_tools_bar"),
    CHATS("channel_id_c_chats_comments"),
    USER_INTERACTION("channel_id_d_user_interaction"),
    CLEANER("channel_id_e_cleaner"),
    PUSH("channel_id_f_push");
    
    @NotNull
    public static final a Companion = new a(null);
    @NotNull
    private final String channelId;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final STNotification a(String str) {
            STNotification[] values;
            cr3.f(str, "channelId");
            for (STNotification sTNotification : STNotification.values()) {
                if (TextUtils.equals(str, sTNotification.getChannelId())) {
                    return sTNotification;
                }
            }
            return null;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    STNotification(String str) {
        this.channelId = str;
    }

    @NotNull
    public NotificationCompat.e builderWithIcon() {
        Context appContext = GlobalConfig.getAppContext();
        com.snaptube.premium.notification.a aVar = com.snaptube.premium.notification.a.a;
        cr3.e(appContext, "context");
        aVar.b(appContext, this.channelId);
        NotificationCompat.e k = new NotificationCompat.e(appContext, this.channelId).F(R$drawable.ic_stat_snaptube).k(ContextCompat.getColor(GlobalConfig.getAppContext(), R$color.lib_orange70));
        cr3.e(k, "Builder(context, channel…ry.R.color.lib_orange70))");
        return k;
    }

    @NotNull
    public final String getChannelId() {
        return this.channelId;
    }

    public boolean isChannelEnabled() {
        fa5.a aVar = fa5.a;
        Context appContext = GlobalConfig.getAppContext();
        cr3.e(appContext, "getAppContext()");
        return aVar.c(appContext, this);
    }
}
