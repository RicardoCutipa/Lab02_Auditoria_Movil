package o;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public class z75 {
    final String a;
    CharSequence b;
    String c;
    private boolean d;
    private List<o75> e;

    /* loaded from: classes.dex */
    public static class a {
        final z75 a;

        public a(@NonNull String str) {
            this.a = new z75(str);
        }

        @NonNull
        public z75 a() {
            return this.a;
        }

        @NonNull
        public a b(@Nullable CharSequence charSequence) {
            this.a.b = charSequence;
            return this;
        }
    }

    public z75(@NonNull String str) {
        this.e = Collections.emptyList();
        this.a = (String) e26.g(str);
    }

    @RequiresApi(26)
    private List<o75> a(List<NotificationChannel> list) {
        String group;
        ArrayList arrayList = new ArrayList();
        for (NotificationChannel notificationChannel : list) {
            NotificationChannel a2 = y75.a(notificationChannel);
            String str = this.a;
            group = a2.getGroup();
            if (str.equals(group)) {
                arrayList.add(new o75(a2));
            }
        }
        return arrayList;
    }

    public NotificationChannelGroup b() {
        int i = Build.VERSION.SDK_INT;
        if (i < 26) {
            return null;
        }
        x75.a();
        NotificationChannelGroup a2 = w75.a(this.a, this.b);
        if (i >= 28) {
            a2.setDescription(this.c);
        }
        return a2;
    }

    @RequiresApi(28)
    public z75(@NonNull NotificationChannelGroup notificationChannelGroup) {
        this(notificationChannelGroup, Collections.emptyList());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @androidx.annotation.RequiresApi(26)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public z75(@androidx.annotation.NonNull android.app.NotificationChannelGroup r4, @androidx.annotation.NonNull java.util.List<android.app.NotificationChannel> r5) {
        /*
            r3 = this;
            java.lang.String r0 = o.q75.a(r4)
            r3.<init>(r0)
            java.lang.CharSequence r0 = o.r75.a(r4)
            r3.b = r0
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L19
            java.lang.String r2 = o.s75.a(r4)
            r3.c = r2
        L19:
            if (r0 < r1) goto L2c
            boolean r5 = o.t75.a(r4)
            r3.d = r5
            java.util.List r4 = o.u75.a(r4)
            java.util.List r4 = r3.a(r4)
            r3.e = r4
            goto L32
        L2c:
            java.util.List r4 = r3.a(r5)
            r3.e = r4
        L32:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.z75.<init>(android.app.NotificationChannelGroup, java.util.List):void");
    }
}
