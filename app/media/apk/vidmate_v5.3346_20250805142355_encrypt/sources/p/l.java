package p;

import java.io.File;
/* compiled from: SQLiteCopyOpenHelper.java */
/* loaded from: classes.dex */
public final class l implements s.c {

    /* renamed from: a  reason: collision with root package name */
    public a f3397a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f3398b;

    @Override // s.c
    public final synchronized s.b B() {
        if (!this.f3398b) {
            m();
            this.f3398b = true;
        }
        throw null;
    }

    public final void a(File file) {
        throw new IllegalStateException("copyFromAssetPath and copyFromFile == null!");
    }

    @Override // s.c, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        throw null;
    }

    @Override // s.c
    public final String getDatabaseName() {
        throw null;
    }

    public final void m() {
        getDatabaseName();
        throw null;
    }

    @Override // s.c
    public final void setWriteAheadLoggingEnabled(boolean z5) {
        throw null;
    }
}
