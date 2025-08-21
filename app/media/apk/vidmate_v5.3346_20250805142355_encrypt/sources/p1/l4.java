package p1;

import java.lang.Thread;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class l4 implements Thread.UncaughtExceptionHandler {

    /* renamed from: a  reason: collision with root package name */
    public final String f3701a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ j4 f3702b;

    public l4(j4 j4Var, String str) {
        this.f3702b = j4Var;
        this.f3701a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.f3702b.k().f3767g.a(th, this.f3701a);
    }
}
