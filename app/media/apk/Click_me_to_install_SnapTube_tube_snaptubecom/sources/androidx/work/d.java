package androidx.work;

import android.os.Build;
import androidx.work.e;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public final class d extends e {

    /* loaded from: classes.dex */
    public static final class a extends e.a {
        public a(Class cls, long j, TimeUnit timeUnit) {
            super(cls);
            this.c.e(timeUnit.toMillis(j));
        }

        @Override // androidx.work.e.a
        /* renamed from: g */
        public d c() {
            if (this.a && Build.VERSION.SDK_INT >= 23 && this.c.j.h()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            return new d(this);
        }

        @Override // androidx.work.e.a
        /* renamed from: h */
        public a d() {
            return this;
        }
    }

    public d(a aVar) {
        super(aVar.b, aVar.c, aVar.d);
    }
}
