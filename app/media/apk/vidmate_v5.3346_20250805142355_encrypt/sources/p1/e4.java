package p1;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class e4 {

    /* renamed from: a  reason: collision with root package name */
    public final m4 f3507a;

    public /* synthetic */ e4(m4 m4Var) {
        this.f3507a = m4Var;
    }

    public final void a(String str) {
        String str2;
        if (str != null && !str.isEmpty()) {
            this.f3507a.i().n();
            if (!b()) {
                this.f3507a.k().f3773m.b("Install Referrer Reporter is not available");
                return;
            }
            d4 d4Var = new d4(this, str);
            this.f3507a.i().n();
            Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
            intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
            PackageManager packageManager = this.f3507a.f3776a.getPackageManager();
            if (packageManager == null) {
                this.f3507a.k().f3771k.b("Failed to obtain Package Manager to verify binding conditions for Install Referrer");
                return;
            }
            List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (queryIntentServices != null && !queryIntentServices.isEmpty()) {
                ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
                if (serviceInfo != null) {
                    String str3 = serviceInfo.packageName;
                    if (serviceInfo.name != null && "com.android.vending".equals(str3) && b()) {
                        Intent intent2 = new Intent(intent);
                        try {
                            d1.a b6 = d1.a.b();
                            Context context = this.f3507a.f3776a;
                            b6.getClass();
                            boolean a6 = d1.a.a(context, intent2, d4Var, 1);
                            o3 o3Var = this.f3507a.k().f3775o;
                            if (a6) {
                                str2 = "available";
                            } else {
                                str2 = "not available";
                            }
                            o3Var.a(str2, "Install Referrer Service is");
                            return;
                        } catch (Exception e) {
                            this.f3507a.k().f3767g.a(e.getMessage(), "Exception occurred while binding to Install Referrer Service");
                            return;
                        }
                    }
                    this.f3507a.k().f3770j.b("Play Store version 8.3.73 or higher required for Install Referrer");
                    return;
                }
                return;
            }
            this.f3507a.k().f3773m.b("Play Service for fetching Install Referrer is unavailable on device");
            return;
        }
        this.f3507a.k().f3771k.b("Install Referrer Reporter was called with invalid app package name");
    }

    public final boolean b() {
        try {
            g1.b a6 = g1.c.a(this.f3507a.f3776a);
            if (a6 == null) {
                this.f3507a.k().f3775o.b("Failed to get PackageManager for Install Referrer Play Store compatibility check");
                return false;
            } else if (a6.b("com.android.vending", 128).versionCode < 80837300) {
                return false;
            } else {
                return true;
            }
        } catch (Exception e) {
            this.f3507a.k().f3775o.a(e, "Failed to retrieve Play Store version for Install Referrer");
            return false;
        }
    }
}
