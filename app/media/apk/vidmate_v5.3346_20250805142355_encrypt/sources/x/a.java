package x;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: Configuration.java */
/* loaded from: classes.dex */
public final class a implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicInteger f4591a = new AtomicInteger(0);

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f4592b;

    public a(boolean z5) {
        this.f4592b = z5;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String str;
        if (this.f4592b) {
            str = "WM.task-";
        } else {
            str = "androidx.work-";
        }
        StringBuilder c6 = c.b.c(str);
        c6.append(this.f4591a.incrementAndGet());
        return new Thread(runnable, c6.toString());
    }
}
