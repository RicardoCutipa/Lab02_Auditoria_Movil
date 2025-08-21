package p1;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class s4 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3932a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f3933b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f3934c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f3935d;
    public final /* synthetic */ q4 e;

    public /* synthetic */ s4(q4 q4Var, String str, String str2, String str3, int i6) {
        this.f3932a = i6;
        this.e = q4Var;
        this.f3933b = str;
        this.f3934c = str2;
        this.f3935d = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        switch (this.f3932a) {
            case 0:
                this.e.f3883a.I();
                return this.e.f3883a.D().F(this.f3933b, this.f3934c, this.f3935d);
            default:
                this.e.f3883a.I();
                return this.e.f3883a.D().Y(this.f3933b, this.f3934c, this.f3935d);
        }
    }
}
