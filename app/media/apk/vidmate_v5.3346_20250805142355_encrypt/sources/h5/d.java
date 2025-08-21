package h5;

import java.util.concurrent.ThreadFactory;
/* compiled from: Util.java */
/* loaded from: classes.dex */
public final class d implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f1863a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f1864b;

    public d(String str, boolean z5) {
        this.f1863a = str;
        this.f1864b = z5;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f1863a);
        thread.setDaemon(this.f1864b);
        return thread;
    }
}
