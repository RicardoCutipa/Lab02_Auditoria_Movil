package z4;

import java.util.Random;
import y4.f;
/* compiled from: PlatformRandom.kt */
/* loaded from: classes.dex */
public final class b extends z4.a {

    /* renamed from: c  reason: collision with root package name */
    public final a f4853c = new a();

    /* compiled from: PlatformRandom.kt */
    /* loaded from: classes.dex */
    public static final class a extends ThreadLocal<Random> {
        @Override // java.lang.ThreadLocal
        public final Random initialValue() {
            return new Random();
        }
    }

    @Override // z4.a
    public final Random a() {
        Random random = this.f4853c.get();
        f.e(random, "get(...)");
        return random;
    }
}
