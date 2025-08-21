package q5;

import javax.annotation.Nullable;
/* compiled from: SegmentPool.java */
/* loaded from: classes.dex */
public final class t {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public static s f4173a;

    /* renamed from: b  reason: collision with root package name */
    public static long f4174b;

    public static void a(s sVar) {
        if (sVar.f4171f == null && sVar.f4172g == null) {
            if (sVar.f4170d) {
                return;
            }
            synchronized (t.class) {
                long j6 = f4174b + 8192;
                if (j6 > 65536) {
                    return;
                }
                f4174b = j6;
                sVar.f4171f = f4173a;
                sVar.f4169c = 0;
                sVar.f4168b = 0;
                f4173a = sVar;
                return;
            }
        }
        throw new IllegalArgumentException();
    }

    public static s b() {
        synchronized (t.class) {
            s sVar = f4173a;
            if (sVar != null) {
                f4173a = sVar.f4171f;
                sVar.f4171f = null;
                f4174b -= 8192;
                return sVar;
            }
            return new s();
        }
    }
}
