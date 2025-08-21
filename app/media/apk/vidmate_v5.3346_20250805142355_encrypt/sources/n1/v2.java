package n1;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import n1.i3;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class v2 {

    /* renamed from: b  reason: collision with root package name */
    public static volatile v2 f3098b;

    /* renamed from: c  reason: collision with root package name */
    public static volatile v2 f3099c;

    /* renamed from: d  reason: collision with root package name */
    public static final v2 f3100d = new v2(0);

    /* renamed from: a  reason: collision with root package name */
    public final Map<a, i3.d<?, ?>> f3101a;

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Object f3102a;

        /* renamed from: b  reason: collision with root package name */
        public final int f3103b;

        public a(int i6, Object obj) {
            this.f3102a = obj;
            this.f3103b = i6;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f3102a != aVar.f3102a || this.f3103b != aVar.f3103b) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f3102a) * 65535) + this.f3103b;
        }
    }

    public v2() {
        this.f3101a = new HashMap();
    }

    public static v2 a() {
        v2 v2Var = f3098b;
        if (v2Var == null) {
            synchronized (v2.class) {
                v2Var = f3098b;
                if (v2Var == null) {
                    v2Var = f3100d;
                    f3098b = v2Var;
                }
            }
        }
        return v2Var;
    }

    public final i3.d b(int i6, n4 n4Var) {
        return this.f3101a.get(new a(i6, n4Var));
    }

    public v2(int i6) {
        this.f3101a = Collections.emptyMap();
    }
}
