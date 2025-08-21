package n1;

import android.content.Context;
import javax.annotation.Nullable;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class i1 implements h1 {

    /* renamed from: c  reason: collision with root package name */
    public static i1 f2868c;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final Context f2869a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final c1 f2870b;

    public i1(Context context) {
        this.f2869a = context;
        c1 c1Var = new c1();
        this.f2870b = c1Var;
        context.getContentResolver().registerContentObserver(a1.f2701a, true, c1Var);
    }

    public static i1 a(Context context) {
        i1 i1Var;
        boolean z5;
        i1 i1Var2;
        synchronized (i1.class) {
            if (f2868c == null) {
                if (c1.a.i(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    i1Var2 = new i1(context);
                } else {
                    i1Var2 = new i1();
                }
                f2868c = i1Var2;
            }
            i1Var = f2868c;
        }
        return i1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    @Override // n1.h1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(java.lang.String r4) {
        /*
            r3 = this;
            android.content.Context r0 = r3.f2869a
            if (r0 != 0) goto L5
            goto L41
        L5:
            p.f r0 = new p.f     // Catch: java.lang.SecurityException -> L23 java.lang.IllegalStateException -> L25
            r1 = 3
            r0.<init>(r1, r3, r4)     // Catch: java.lang.SecurityException -> L23 java.lang.IllegalStateException -> L25
            java.lang.Object r0 = r0.e()     // Catch: java.lang.SecurityException -> L10 java.lang.IllegalStateException -> L25
            goto L1b
        L10:
            long r1 = android.os.Binder.clearCallingIdentity()     // Catch: java.lang.SecurityException -> L23 java.lang.IllegalStateException -> L25
            java.lang.Object r0 = r0.e()     // Catch: java.lang.Throwable -> L1e
            android.os.Binder.restoreCallingIdentity(r1)     // Catch: java.lang.SecurityException -> L23 java.lang.IllegalStateException -> L25
        L1b:
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.SecurityException -> L23 java.lang.IllegalStateException -> L25
            goto L42
        L1e:
            r0 = move-exception
            android.os.Binder.restoreCallingIdentity(r1)     // Catch: java.lang.SecurityException -> L23 java.lang.IllegalStateException -> L25
            throw r0     // Catch: java.lang.SecurityException -> L23 java.lang.IllegalStateException -> L25
        L23:
            r0 = move-exception
            goto L26
        L25:
            r0 = move-exception
        L26:
            java.lang.String r1 = "Unable to read GServices for: "
            java.lang.String r4 = java.lang.String.valueOf(r4)
            int r2 = r4.length()
            if (r2 == 0) goto L37
            java.lang.String r4 = r1.concat(r4)
            goto L3c
        L37:
            java.lang.String r4 = new java.lang.String
            r4.<init>(r1)
        L3c:
            java.lang.String r1 = "GservicesLoader"
            android.util.Log.e(r1, r4, r0)
        L41:
            r0 = 0
        L42:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.i1.h(java.lang.String):java.lang.Object");
    }

    public i1() {
        this.f2869a = null;
        this.f2870b = null;
    }
}
