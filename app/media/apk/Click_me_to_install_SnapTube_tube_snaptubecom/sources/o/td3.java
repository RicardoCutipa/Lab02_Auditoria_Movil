package o;
/* loaded from: classes3.dex */
public interface td3 {

    /* loaded from: classes3.dex */
    public static final class a {
        public static /* synthetic */ boolean a(td3 td3Var, int i, boolean z, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 2) != 0) {
                    z = true;
                }
                return td3Var.M1(i, z);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onPlayNextVideo");
        }
    }

    boolean M1(int i, boolean z);

    boolean x1();
}
