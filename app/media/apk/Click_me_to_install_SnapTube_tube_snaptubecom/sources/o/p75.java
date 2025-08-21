package o;

import android.app.NotificationChannel;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.core.app.NotificationManagerCompat;
import com.snaptube.premium.notification.STNotification;
import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes4.dex */
public final class p75 {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final boolean a(NotificationManagerCompat notificationManagerCompat, String... strArr) {
            for (String str : strArr) {
                if (!p75.a.b(notificationManagerCompat, str)) {
                    return false;
                }
            }
            return true;
        }

        public final boolean b(NotificationManagerCompat notificationManagerCompat, String str) {
            NotificationChannel notificationChannel;
            int importance;
            if (Build.VERSION.SDK_INT >= 26 && (notificationChannel = notificationManagerCompat.getNotificationChannel(str)) != null) {
                importance = notificationChannel.getImportance();
                if (importance != 0) {
                    return false;
                }
                return true;
            }
            return false;
        }

        public final boolean c(STNotification sTNotification) {
            cr3.f(sTNotification, "stNotification");
            return d(sTNotification.getChannelId());
        }

        public final boolean d(String str) {
            cr3.f(str, "channelId");
            SharedPreferences genericSharedPrefs = GlobalConfig.getGenericSharedPrefs();
            return !genericSharedPrefs.getBoolean("default_enabled_" + str, true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
            if (r2.equals("A_Channel_Id_Download_Progress") == false) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
            if (r2.equals("Channel_Id_Like") == false) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0059, code lost:
            if (r2.equals("B_Channel_Id_Download_Completed") == false) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0069, code lost:
            if (r2.equals("Channel_Id_Comment") == false) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:?, code lost:
            return com.snaptube.premium.notification.STNotification.DOWNLOAD_AND_PLAY.getChannelId();
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:?, code lost:
            return com.snaptube.premium.notification.STNotification.USER_INTERACTION.getChannelId();
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
            if (r2.equals("Channel_Id_Media_Bar") == false) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
            if (r2.equals("Channel_Id_Follower") == false) goto L32;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.String e(java.lang.String r2) {
            /*
                r1 = this;
                java.lang.String r0 = "oldChannelId"
                o.cr3.f(r2, r0)
                int r0 = r2.hashCode()
                switch(r0) {
                    case -1458465170: goto L73;
                    case -1364840425: goto L63;
                    case -577299649: goto L53;
                    case -549762233: goto L43;
                    case 785942751: goto L3a;
                    case 786073698: goto L2a;
                    case 1230996250: goto L21;
                    case 1543837030: goto L18;
                    case 1989133520: goto Le;
                    default: goto Lc;
                }
            Lc:
                goto L7b
            Le:
                java.lang.String r0 = "Channel_Id_Media_Bar"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L5c
                goto L7b
            L18:
                java.lang.String r0 = "Channel_Id_Follower"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L6c
                goto L7b
            L21:
                java.lang.String r0 = "A_Channel_Id_Download_Progress"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L5c
                goto L7b
            L2a:
                java.lang.String r0 = "Channel_Id_Push"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L33
                goto L7b
            L33:
                com.snaptube.premium.notification.STNotification r2 = com.snaptube.premium.notification.STNotification.PUSH
                java.lang.String r2 = r2.getChannelId()
                goto L83
            L3a:
                java.lang.String r0 = "Channel_Id_Like"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L6c
                goto L7b
            L43:
                java.lang.String r0 = "Channel_Id_Tools_Bar"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L4c
                goto L7b
            L4c:
                com.snaptube.premium.notification.STNotification r2 = com.snaptube.premium.notification.STNotification.TOOLS_BAR
                java.lang.String r2 = r2.getChannelId()
                goto L83
            L53:
                java.lang.String r0 = "B_Channel_Id_Download_Completed"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L5c
                goto L7b
            L5c:
                com.snaptube.premium.notification.STNotification r2 = com.snaptube.premium.notification.STNotification.DOWNLOAD_AND_PLAY
                java.lang.String r2 = r2.getChannelId()
                goto L83
            L63:
                java.lang.String r0 = "Channel_Id_Comment"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L6c
                goto L7b
            L6c:
                com.snaptube.premium.notification.STNotification r2 = com.snaptube.premium.notification.STNotification.USER_INTERACTION
                java.lang.String r2 = r2.getChannelId()
                goto L83
            L73:
                java.lang.String r0 = "Channel_Id_Cleaner"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L7d
            L7b:
                r2 = 0
                goto L83
            L7d:
                com.snaptube.premium.notification.STNotification r2 = com.snaptube.premium.notification.STNotification.CLEANER
                java.lang.String r2 = r2.getChannelId()
            L83:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: o.p75.a.e(java.lang.String):java.lang.String");
        }

        public final void f(SharedPreferences.Editor editor, STNotification sTNotification) {
            String channelId = sTNotification.getChannelId();
            editor.putBoolean("default_enabled_" + channelId, false);
        }

        public final void g() {
            NotificationManagerCompat from = NotificationManagerCompat.from(GlobalConfig.getAppContext());
            cr3.e(from, "from(GlobalConfig.getAppContext())");
            SharedPreferences.Editor edit = GlobalConfig.getGenericSharedPrefs().edit();
            if (a(from, "A_Channel_Id_Download_Progress", "B_Channel_Id_Download_Completed", "Channel_Id_Media_Bar", "Channel_Id_Guide_Player")) {
                cr3.e(edit, "prefEditor");
                f(edit, STNotification.DOWNLOAD_AND_PLAY);
            }
            if (a(from, "Channel_Id_Tools_Bar")) {
                cr3.e(edit, "prefEditor");
                f(edit, STNotification.TOOLS_BAR);
            }
            if (a(from, "Channel_Id_Comment", "Channel_Id_Chat")) {
                cr3.e(edit, "prefEditor");
                f(edit, STNotification.CHATS);
            }
            if (a(from, "Channel_Id_Like", "Channel_Id_Follower", "Channel_Id_Other")) {
                cr3.e(edit, "prefEditor");
                f(edit, STNotification.USER_INTERACTION);
            }
            if (a(from, "Channel_Id_Cleaner")) {
                cr3.e(edit, "prefEditor");
                f(edit, STNotification.CLEANER);
            }
            if (a(from, "Channel_Id_Push")) {
                cr3.e(edit, "prefEditor");
                f(edit, STNotification.PUSH);
            }
            edit.apply();
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final String a(String str) {
        return a.e(str);
    }
}
