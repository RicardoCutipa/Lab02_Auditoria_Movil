package o;

import com.snaptube.premium.notification.STNotification;
/* loaded from: classes4.dex */
public final class pb5 {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final boolean a() {
            if (ac5.f("Channel_Id_Cleaner") && STNotification.CLEANER.isChannelEnabled()) {
                return true;
            }
            return false;
        }

        public final boolean b() {
            if (ac5.f("B_Channel_Id_Download_Completed") && STNotification.DOWNLOAD_AND_PLAY.isChannelEnabled()) {
                return true;
            }
            return false;
        }

        public final boolean c() {
            if (ac5.f("A_Channel_Id_Download_Progress") && STNotification.DOWNLOAD_AND_PLAY.isChannelEnabled()) {
                return true;
            }
            return false;
        }

        public final boolean d() {
            if (ac5.f("Channel_Id_Push") && STNotification.PUSH.isChannelEnabled()) {
                return true;
            }
            return false;
        }

        public final boolean e() {
            if (ac5.f("Channel_Id_Tools_Bar") && STNotification.TOOLS_BAR.isChannelEnabled()) {
                return true;
            }
            return false;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final boolean a() {
        return a.a();
    }

    public static final boolean b() {
        return a.b();
    }

    public static final boolean c() {
        return a.c();
    }

    public static final boolean d() {
        return a.d();
    }
}
