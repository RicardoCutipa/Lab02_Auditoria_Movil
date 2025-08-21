package o;
/* loaded from: classes4.dex */
public interface uf4 {

    /* loaded from: classes4.dex */
    public static final class a {
        public static /* synthetic */ void a(uf4 uf4Var, long j, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    z = false;
                }
                uf4Var.a(j, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateProgress");
        }
    }

    void a(long j, boolean z);
}
