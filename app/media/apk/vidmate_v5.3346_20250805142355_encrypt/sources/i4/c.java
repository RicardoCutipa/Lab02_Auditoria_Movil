package i4;

import java.util.concurrent.ThreadFactory;
import v3.i;
/* compiled from: NewThreadScheduler.java */
/* loaded from: classes.dex */
public final class c extends v3.i {

    /* renamed from: b  reason: collision with root package name */
    public static final e f1941b = new e(Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())), "RxNewThreadScheduler", false);

    /* renamed from: a  reason: collision with root package name */
    public final ThreadFactory f1942a = f1941b;

    @Override // v3.i
    public final i.b a() {
        return new d(this.f1942a);
    }
}
