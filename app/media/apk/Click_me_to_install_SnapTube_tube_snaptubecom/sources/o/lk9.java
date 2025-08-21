package o;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzjb;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.measurement.internal.zzhc;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import o.lg;
/* loaded from: classes2.dex */
public final class lk9 implements AppMeasurementSdk.OnEventListener {
    public final /* synthetic */ nk9 a;

    public lk9(nk9 nk9Var) {
        this.a = nk9Var;
    }

    @Override // com.google.android.gms.measurement.api.AppMeasurementSdk.OnEventListener, com.google.android.gms.measurement.internal.zzhg
    public final void onEvent(String str, String str2, Bundle bundle, long j) {
        lg.b bVar;
        if (!this.a.a.contains(str2)) {
            return;
        }
        Bundle bundle2 = new Bundle();
        zzjb zzjbVar = jk9.a;
        String zza = zzhc.zza(str2);
        if (zza != null) {
            str2 = zza;
        }
        bundle2.putString(DbParams.TABLE_EVENTS, str2);
        bVar = this.a.b;
        bVar.a(2, bundle2);
    }
}
