package f;

import android.os.Bundle;
/* compiled from: NotificationCompat.java */
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a  reason: collision with root package name */
    public h f1275a;

    public void a(Bundle bundle) {
        String c6 = c();
        if (c6 != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", c6);
        }
    }

    public abstract void b(j jVar);

    public abstract String c();
}
