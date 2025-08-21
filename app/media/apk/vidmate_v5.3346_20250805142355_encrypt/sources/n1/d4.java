package n1;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class d4 extends y3 {
    @Override // n1.y3
    public final void a(long j6, Object obj, Object obj2) {
        q3 q3Var = (q3) v5.t(obj, j6);
        q3 q3Var2 = (q3) v5.t(obj2, j6);
        int size = q3Var.size();
        int size2 = q3Var2.size();
        if (size > 0 && size2 > 0) {
            if (!q3Var.a()) {
                q3Var = q3Var.c(size2 + size);
            }
            q3Var.addAll(q3Var2);
        }
        if (size > 0) {
            q3Var2 = q3Var;
        }
        v5.i(j6, obj, q3Var2);
    }

    @Override // n1.y3
    public final void b(Object obj, long j6) {
        ((q3) v5.t(obj, j6)).b();
    }
}
