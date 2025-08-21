package o;

import com.google.firebase.remoteconfig.RemoteConfigConstants$RequestFieldKey;
import com.snaptube.premium.log.ReportPropertyBuilder;
/* loaded from: classes3.dex */
public final class m {
    public static final m a = new m();

    public final void a(String str, String str2, String str3, String str4, String str5) {
        cr3.f(str, RemoteConfigConstants$RequestFieldKey.APP_VERSION);
        cr3.f(str2, "packageName");
        cr3.f(str3, "deleteReason");
        bo6.K().g(new ReportPropertyBuilder().setEventName("Task").setProperty("title", str4).setProperty("scenes", str5).setProperty("arg2", Long.valueOf(c(str))).setProperty("arg3", str2).setProperty("arg4", str3).setAction("delete"));
    }

    public final void b(int i, long j, String str, String str2, String str3) {
        cr3.f(str, "packageName");
        cr3.f(str2, "deleteReason");
        bo6.K().g(new ReportPropertyBuilder().setEventName("Task").setAction("delete").setProperty("title", str3).setProperty("arg2", Integer.valueOf(i)).setProperty("file_size", Long.valueOf(j)).setProperty("arg3", str).setProperty("arg4", str2));
    }

    public final long c(String str) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }
}
