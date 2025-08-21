package o;

import android.app.Notification;
import android.app.NotificationChannel;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import androidx.annotation.NonNull;
/* loaded from: classes.dex */
public class o75 {
    @NonNull
    final String a;
    CharSequence b;
    int c;
    String d;
    String e;
    boolean f;
    Uri g;
    AudioAttributes h;
    boolean i;
    int j;
    boolean k;
    long[] l;
    String m;
    String n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f616o;
    private int p;
    private boolean q;
    private boolean r;

    public o75(@NonNull String str, int i) {
        this.f = true;
        this.g = Settings.System.DEFAULT_NOTIFICATION_URI;
        this.j = 0;
        this.a = (String) e26.g(str);
        this.c = i;
        this.h = Notification.AUDIO_ATTRIBUTES_DEFAULT;
    }

    public NotificationChannel a() {
        String str;
        String str2;
        int i = Build.VERSION.SDK_INT;
        if (i < 26) {
            return null;
        }
        f75.a();
        NotificationChannel a = i65.a(this.a, this.b, this.c);
        a.setDescription(this.d);
        a.setGroup(this.e);
        a.setShowBadge(this.f);
        a.setSound(this.g, this.h);
        a.enableLights(this.i);
        a.setLightColor(this.j);
        a.setVibrationPattern(this.l);
        a.enableVibration(this.k);
        if (i >= 30 && (str = this.m) != null && (str2 = this.n) != null) {
            a.setConversationId(str, str2);
        }
        return a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @androidx.annotation.RequiresApi(26)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public o75(@androidx.annotation.NonNull android.app.NotificationChannel r4) {
        /*
            r3 = this;
            java.lang.String r0 = o.n65.a(r4)
            int r1 = o.e65.a(r4)
            r3.<init>(r0, r1)
            java.lang.CharSequence r0 = o.n75.a(r4)
            r3.b = r0
            java.lang.String r0 = o.o65.a(r4)
            r3.d = r0
            java.lang.String r0 = o.p65.a(r4)
            r3.e = r0
            boolean r0 = o.q65.a(r4)
            r3.f = r0
            android.net.Uri r0 = o.r65.a(r4)
            r3.g = r0
            android.media.AudioAttributes r0 = o.s65.a(r4)
            r3.h = r0
            boolean r0 = o.t65.a(r4)
            r3.i = r0
            int r0 = o.u65.a(r4)
            r3.j = r0
            boolean r0 = o.y65.a(r4)
            r3.k = r0
            long[] r0 = o.g75.a(r4)
            r3.l = r0
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 < r1) goto L59
            java.lang.String r2 = o.h75.a(r4)
            r3.m = r2
            java.lang.String r2 = o.i75.a(r4)
            r3.n = r2
        L59:
            boolean r2 = o.j75.a(r4)
            r3.f616o = r2
            int r2 = o.k75.a(r4)
            r3.p = r2
            r2 = 29
            if (r0 < r2) goto L6f
            boolean r2 = o.l75.a(r4)
            r3.q = r2
        L6f:
            if (r0 < r1) goto L77
            boolean r4 = o.m75.a(r4)
            r3.r = r4
        L77:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.o75.<init>(android.app.NotificationChannel):void");
    }
}
