package o;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import o.lg;
/* loaded from: classes2.dex */
public final class pk9 {
    public final lg.b a;
    public final AppMeasurementSdk b;
    public final ok9 c;

    public pk9(AppMeasurementSdk appMeasurementSdk, lg.b bVar) {
        this.a = bVar;
        this.b = appMeasurementSdk;
        ok9 ok9Var = new ok9(this);
        this.c = ok9Var;
        appMeasurementSdk.registerOnMeasurementEventListener(ok9Var);
    }
}
