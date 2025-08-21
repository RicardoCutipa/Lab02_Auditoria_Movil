package f1;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class a implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final String f1304a;

    /* renamed from: b  reason: collision with root package name */
    public final ThreadFactory f1305b = Executors.defaultThreadFactory();

    public a(String str) {
        this.f1304a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread newThread = this.f1305b.newThread(new b(runnable));
        newThread.setName(this.f1304a);
        return newThread;
    }
}
