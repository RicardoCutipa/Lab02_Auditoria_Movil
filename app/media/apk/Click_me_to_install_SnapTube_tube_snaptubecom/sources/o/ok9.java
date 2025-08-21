package o;

import android.os.Bundle;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.snaptube.ads.mraid.SnapAdConstants;
import o.lg;
/* loaded from: classes2.dex */
public final class ok9 implements AppMeasurementSdk.OnEventListener {
    public final /* synthetic */ pk9 a;

    public ok9(pk9 pk9Var) {
        this.a = pk9Var;
    }

    @Override // com.google.android.gms.measurement.api.AppMeasurementSdk.OnEventListener, com.google.android.gms.measurement.internal.zzhg
    public final void onEvent(String str, String str2, Bundle bundle, long j) {
        lg.b bVar;
        if (str != null && jk9.c(str2)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("name", str2);
            bundle2.putLong("timestampInMillis", j);
            bundle2.putBundle(SnapAdConstants.KEY_PARAMS, bundle);
            bVar = this.a.a;
            bVar.a(3, bundle2);
        }
    }
}
