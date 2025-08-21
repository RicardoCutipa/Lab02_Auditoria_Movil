package androidx.work;

import android.os.Build;
import androidx.work.e;
/* loaded from: classes.dex */
public final class c extends e {

    /* loaded from: classes.dex */
    public static final class a extends e.a {
        public a(Class cls) {
            super(cls);
            this.c.d = OverwritingInputMerger.class.getName();
        }

        @Override // androidx.work.e.a
        /* renamed from: g */
        public c c() {
            if (this.a && Build.VERSION.SDK_INT >= 23 && this.c.j.h()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            return new c(this);
        }

        @Override // androidx.work.e.a
        /* renamed from: h */
        public a d() {
            return this;
        }
    }

    public c(a aVar) {
        super(aVar.b, aVar.c, aVar.d);
    }

    public static c d(Class cls) {
        return (c) new a(cls).b();
    }
}
