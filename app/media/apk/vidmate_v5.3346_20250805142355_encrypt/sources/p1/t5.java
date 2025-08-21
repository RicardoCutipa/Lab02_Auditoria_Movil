package p1;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import n1.za;
/* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.4.0 */
/* loaded from: classes.dex */
public final class t5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ za f3953a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f3954b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f3955c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f3956d;
    public final /* synthetic */ AppMeasurementDynamiteService e;

    public t5(AppMeasurementDynamiteService appMeasurementDynamiteService, za zaVar, String str, String str2, boolean z5) {
        this.e = appMeasurementDynamiteService;
        this.f3953a = zaVar;
        this.f3954b = str;
        this.f3955c = str2;
        this.f3956d = z5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c6 r6 = this.e.f452a.r();
        za zaVar = this.f3953a;
        String str = this.f3954b;
        String str2 = this.f3955c;
        boolean z5 = this.f3956d;
        r6.n();
        r6.y();
        r6.a(new n5(r6, str, str2, z5, r6.B(false), zaVar));
    }
}
