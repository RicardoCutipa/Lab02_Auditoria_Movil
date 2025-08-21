package n1;

import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class q8 extends ya {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicReference<Bundle> f3012a = new AtomicReference<>();

    /* renamed from: b  reason: collision with root package name */
    public boolean f3013b;

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0002, code lost:
        r4 = r4.get("r");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T> T F(android.os.Bundle r4, java.lang.Class<T> r5) {
        /*
            if (r4 == 0) goto L37
            java.lang.String r0 = "r"
            java.lang.Object r4 = r4.get(r0)
            if (r4 == 0) goto L37
            java.lang.Object r4 = r5.cast(r4)     // Catch: java.lang.ClassCastException -> Lf
            return r4
        Lf:
            r0 = move-exception
            java.lang.String r5 = r5.getCanonicalName()
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getCanonicalName()
            java.lang.String r1 = "Unexpected object type. Expected, Received"
            java.lang.String r2 = ": %s, %s"
            java.lang.String r1 = r1.concat(r2)
            r2 = 2
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 0
            r2[r3] = r5
            r5 = 1
            r2[r5] = r4
            java.lang.String r4 = java.lang.String.format(r1, r2)
            java.lang.String r5 = "AM"
            android.util.Log.w(r5, r4, r0)
            throw r0
        L37:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.q8.F(android.os.Bundle, java.lang.Class):java.lang.Object");
    }

    public final String G(long j6) {
        return (String) F(H(j6), String.class);
    }

    public final Bundle H(long j6) {
        Bundle bundle;
        synchronized (this.f3012a) {
            if (!this.f3013b) {
                try {
                    this.f3012a.wait(j6);
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            bundle = this.f3012a.get();
        }
        return bundle;
    }

    @Override // n1.za
    public final void f(Bundle bundle) {
        synchronized (this.f3012a) {
            this.f3012a.set(bundle);
            this.f3013b = true;
            this.f3012a.notify();
        }
    }
}
