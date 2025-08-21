package o;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.HashSet;
import java.util.Set;
import o.lg;
/* loaded from: classes2.dex */
public final class nk9 {
    public final Set a;
    public final lg.b b;
    public final AppMeasurementSdk c;
    public final lk9 d;

    public nk9(AppMeasurementSdk appMeasurementSdk, lg.b bVar) {
        this.b = bVar;
        this.c = appMeasurementSdk;
        lk9 lk9Var = new lk9(this);
        this.d = lk9Var;
        appMeasurementSdk.registerOnMeasurementEventListener(lk9Var);
        this.a = new HashSet();
    }
}
