package a5;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import y4.f;
/* compiled from: PlatformThreadLocalRandom.kt */
/* loaded from: classes.dex */
public final class a extends z4.a {
    @Override // z4.a
    public final Random a() {
        ThreadLocalRandom current = ThreadLocalRandom.current();
        f.e(current, "current(...)");
        return current;
    }
}
