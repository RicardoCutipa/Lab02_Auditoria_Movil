package p1;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class r4 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3896a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e7 f3897b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f3898c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f3899d;
    public final /* synthetic */ q4 e;

    public /* synthetic */ r4(q4 q4Var, e7 e7Var, String str, String str2, int i6) {
        this.f3896a = i6;
        this.e = q4Var;
        this.f3897b = e7Var;
        this.f3898c = str;
        this.f3899d = str2;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        switch (this.f3896a) {
            case 0:
                this.e.f3883a.I();
                return this.e.f3883a.D().F(this.f3897b.f3518a, this.f3898c, this.f3899d);
            default:
                this.e.f3883a.I();
                return this.e.f3883a.D().Y(this.f3897b.f3518a, this.f3898c, this.f3899d);
        }
    }
}
