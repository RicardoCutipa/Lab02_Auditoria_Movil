package o;

import kotlin.jvm.internal.PropertyReference1Impl;
import snap.clean.boost.fast.security.master.ktx.Preference;
/* loaded from: classes5.dex */
public final class cr0 {
    public static final a a = new a(null);
    public static final Preference b = new Preference("key_is_large_file_size", 10485760, null, 4, null);

    /* loaded from: classes5.dex */
    public static final class a {
        public static final /* synthetic */ rx3[] a = {ve6.i(new PropertyReference1Impl(a.class, "largeFileSize", "getLargeFileSize()I", 0))};

        public a() {
        }

        public final int a() {
            return ((Number) cr0.b.d(this, a[0])).intValue();
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }
}
