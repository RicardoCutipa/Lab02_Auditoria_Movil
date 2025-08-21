package g1;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Binder;
import android.os.Process;
import e1.e;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final Context f1484a;

    public b(Context context) {
        this.f1484a = context;
    }

    public final ApplicationInfo a(String str, int i6) {
        return this.f1484a.getPackageManager().getApplicationInfo(str, i6);
    }

    public final PackageInfo b(String str, int i6) {
        return this.f1484a.getPackageManager().getPackageInfo(str, i6);
    }

    public final boolean c() {
        String nameForUid;
        if (Binder.getCallingUid() == Process.myUid()) {
            return a.a(this.f1484a);
        }
        if (e.a() && (nameForUid = this.f1484a.getPackageManager().getNameForUid(Binder.getCallingUid())) != null) {
            return this.f1484a.getPackageManager().isInstantApp(nameForUid);
        }
        return false;
    }
}
