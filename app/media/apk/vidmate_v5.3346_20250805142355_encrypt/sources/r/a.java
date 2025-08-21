package r;

import java.io.File;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import k3.e;
/* compiled from: CopyLock.java */
/* loaded from: classes.dex */
public final class a {
    public static final HashMap e = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    public final File f4182a;

    /* renamed from: b  reason: collision with root package name */
    public final Lock f4183b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f4184c;

    /* renamed from: d  reason: collision with root package name */
    public FileChannel f4185d;

    public a(String str, File file, boolean z5) {
        Lock lock;
        File file2 = new File(file, e.e(str, ".lck"));
        this.f4182a = file2;
        String absolutePath = file2.getAbsolutePath();
        HashMap hashMap = e;
        synchronized (hashMap) {
            lock = (Lock) hashMap.get(absolutePath);
            if (lock == null) {
                lock = new ReentrantLock();
                hashMap.put(absolutePath, lock);
            }
        }
        this.f4183b = lock;
        this.f4184c = z5;
    }

    public final void a() {
        FileChannel fileChannel = this.f4185d;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (IOException unused) {
            }
        }
        this.f4183b.unlock();
    }
}
