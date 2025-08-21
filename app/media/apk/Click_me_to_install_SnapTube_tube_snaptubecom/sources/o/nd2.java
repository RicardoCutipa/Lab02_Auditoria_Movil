package o;

import java.util.Random;
/* loaded from: classes5.dex */
public final class nd2 extends e1 {
    public final a b = new a();

    /* loaded from: classes5.dex */
    public static final class a extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public Random initialValue() {
            return new Random();
        }
    }

    @Override // o.e1
    public Random a() {
        Object obj = this.b.get();
        cr3.e(obj, "get(...)");
        return (Random) obj;
    }
}
