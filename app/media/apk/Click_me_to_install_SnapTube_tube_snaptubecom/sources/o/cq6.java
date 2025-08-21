package o;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.content.Context;
import androidx.core.app.NotificationManagerCompat;
import com.snaptube.premium.notification.STNotification;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.R$string;
import kotlin.NoWhenBranchMatchedException;
import net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel;
import o.z75;
/* loaded from: classes4.dex */
public final class cq6 {

    /* loaded from: classes4.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[STNotification.values().length];
            try {
                iArr[STNotification.DOWNLOAD_AND_PLAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[STNotification.TOOLS_BAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[STNotification.CHATS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[STNotification.USER_INTERACTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[STNotification.CLEANER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[STNotification.PUSH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            a = iArr;
        }
    }

    public static /* synthetic */ int b(cq6 cq6Var, STNotification sTNotification, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 3;
        }
        return cq6Var.a(sTNotification, i);
    }

    public static /* synthetic */ NotificationChannel e(cq6 cq6Var, Context context, String str, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        boolean z3;
        boolean z4;
        if ((i3 & 16) != 0) {
            z3 = true;
        } else {
            z3 = z;
        }
        if ((i3 & 32) != 0) {
            z4 = true;
        } else {
            z4 = z2;
        }
        return cq6Var.d(context, str, i, i2, z3, z4);
    }

    public final int a(STNotification sTNotification, int i) {
        if (p75.a.c(sTNotification)) {
            return 0;
        }
        return i;
    }

    public final NotificationChannel c(Context context, STNotification sTNotification) {
        cr3.f(context, "context");
        cr3.f(sTNotification, "stNotification");
        switch (a.a[sTNotification.ordinal()]) {
            case 1:
                return e(this, context, "channel_id_a_download_play", R$string.download_play_notification, b(this, STNotification.DOWNLOAD_AND_PLAY, 0, 2, null), false, false, 48, null);
            case 2:
                return e(this, context, "channel_id_b_tools_bar", R$string.tools_bar_tittle, a(STNotification.TOOLS_BAR, 2), false, false, 32, null);
            case 3:
                return e(this, context, "channel_id_c_chats_comments", R$string.chat_comment_notification, a(STNotification.CHATS, 4), false, false, 16, null);
            case 4:
                return e(this, context, "channel_id_d_user_interaction", R$string.like_follower_notification, b(this, STNotification.USER_INTERACTION, 0, 2, null), false, false, 48, null);
            case 5:
                return e(this, context, "channel_id_e_cleaner", R$string.tool_notification, a(STNotification.CLEANER, 4), false, false, 48, null);
            case 6:
                return e(this, context, "channel_id_f_push", R$string.recommended_content_notification, a(STNotification.PUSH, 4), false, false, 48, null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final NotificationChannel d(Context context, String str, int i, int i2, boolean z, boolean z2) {
        boolean z3;
        f(context);
        f75.a();
        NotificationChannel a2 = i65.a(str, context.getString(i), i2);
        a2.setLockscreenVisibility(z ? 1 : 0);
        if (i2 == 4) {
            z3 = true;
        } else {
            z3 = false;
        }
        a2.enableVibration(z3);
        if (z2) {
            a2.setSound(null, null);
            a2.enableVibration(false);
        }
        a2.setGroup(SnaptubeNativeAdModel.NETWORK_NAME);
        NotificationManagerCompat.from(context).createNotificationChannel(a2);
        return a2;
    }

    public final void f(Context context) {
        if (g(context)) {
            return;
        }
        NotificationManagerCompat.from(context).createNotificationChannelGroup(new z75.a(SnaptubeNativeAdModel.NETWORK_NAME).b(context.getString(R$string.app_name)).a());
    }

    public final boolean g(Context context) {
        NotificationChannelGroup notificationChannelGroup;
        try {
            notificationChannelGroup = NotificationManagerCompat.from(context).getNotificationChannelGroup(SnaptubeNativeAdModel.NETWORK_NAME);
        } catch (NullPointerException e) {
            ProductionEnv.throwExceptForDebugging("SystemInvokeException", e);
            notificationChannelGroup = null;
        }
        if (notificationChannelGroup != null) {
            return true;
        }
        return false;
    }
}
