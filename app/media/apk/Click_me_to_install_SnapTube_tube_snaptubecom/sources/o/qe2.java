package o;

import android.app.Activity;
import android.app.Dialog;
import android.content.ComponentName;
import android.content.Intent;
import com.google.android.gms.common.GoogleApiAvailability;
import com.snaptube.premium.app.PhoenixApplication;
/* loaded from: classes4.dex */
public final class qe2 {
    public static final qe2 a = new qe2();

    public static final void a() {
        Activity c;
        Dialog errorDialog;
        int isGooglePlayServicesAvailable = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(PhoenixApplication.y());
        if (isGooglePlayServicesAvailable == 0) {
            q48.m(PhoenixApplication.y(), "支持 Google 服务");
            return;
        }
        q48.m(PhoenixApplication.y(), "不支持 Google 服务");
        if (GoogleApiAvailability.getInstance().isUserResolvableError(isGooglePlayServicesAvailable) && (c = x6.c()) != null && (errorDialog = GoogleApiAvailability.getInstance().getErrorDialog(c, isGooglePlayServicesAvailable, 200)) != null) {
            errorDialog.show();
        }
    }

    public static final void b() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.google.android.gms", "com.google.android.gms.gcm.GcmDiagnostics"));
        Activity c = x6.c();
        if (c != null) {
            y41.f(c, intent);
        }
    }
}
