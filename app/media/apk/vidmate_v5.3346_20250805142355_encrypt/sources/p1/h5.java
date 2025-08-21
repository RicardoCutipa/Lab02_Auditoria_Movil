package p1;

import android.os.Bundle;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class h5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f3600a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f3601b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f3602c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Bundle f3603d;
    public final /* synthetic */ boolean e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f3604f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ boolean f3605g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f3606h = null;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ e5 f3607i;

    public h5(e5 e5Var, String str, String str2, long j6, Bundle bundle, boolean z5, boolean z6, boolean z7) {
        this.f3607i = e5Var;
        this.f3600a = str;
        this.f3601b = str2;
        this.f3602c = j6;
        this.f3603d = bundle;
        this.e = z5;
        this.f3604f = z6;
        this.f3605g = z7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3607i.C(this.f3600a, this.f3601b, this.f3602c, this.f3603d, this.e, this.f3604f, this.f3605g, this.f3606h);
    }
}
