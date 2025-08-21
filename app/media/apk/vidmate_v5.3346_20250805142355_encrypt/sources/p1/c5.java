package p1;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import n1.za;
/* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.4.0 */
/* loaded from: classes.dex */
public final class c5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3468a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ za f3469b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f3470c;

    public /* synthetic */ c5(AppMeasurementDynamiteService appMeasurementDynamiteService, za zaVar, int i6) {
        this.f3468a = i6;
        this.f3470c = appMeasurementDynamiteService;
        this.f3469b = zaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5 = false;
        switch (this.f3468a) {
            case 0:
                c6 r6 = this.f3470c.f452a.r();
                za zaVar = this.f3469b;
                r6.n();
                r6.y();
                r6.a(new g4(r6, r6.B(false), zaVar, 4));
                return;
            default:
                c7 o6 = this.f3470c.f452a.o();
                za zaVar2 = this.f3469b;
                m4 m4Var = this.f3470c.f452a;
                if (m4Var.A != null && m4Var.A.booleanValue()) {
                    z5 = true;
                }
                o6.Q(zaVar2, z5);
                return;
        }
    }
}
