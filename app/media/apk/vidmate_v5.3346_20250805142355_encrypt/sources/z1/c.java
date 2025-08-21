package z1;

import com.google.android.gms.measurement.AppMeasurement;
import java.util.HashSet;
import y1.a;
/* compiled from: com.google.android.gms:play-services-measurement-api@@17.4.0 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public HashSet f4845a;

    /* renamed from: b  reason: collision with root package name */
    public a.InterfaceC0066a f4846b;

    public c(AppMeasurement appMeasurement, b2.a aVar) {
        this.f4846b = aVar;
        b bVar = new b(this);
        if (appMeasurement.f448c) {
            appMeasurement.f447b.j(bVar);
        } else {
            appMeasurement.f446a.n().I(bVar);
        }
        this.f4845a = new HashSet();
    }
}
