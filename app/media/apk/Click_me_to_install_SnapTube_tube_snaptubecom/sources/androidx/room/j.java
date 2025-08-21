package androidx.room;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;
import o.dj1;
import o.ea1;
import o.ei2;
import o.it7;
import o.jt7;
import o.w51;
import o.yt2;
/* loaded from: classes.dex */
public class j implements jt7, dj1 {
    public final Context a;
    public final String b;
    public final File c;
    public final Callable d;
    public final int e;
    public final jt7 f;
    public androidx.room.a g;
    public boolean h;

    public j(Context context, String str, File file, Callable callable, int i, jt7 jt7Var) {
        this.a = context;
        this.b = str;
        this.c = file;
        this.d = callable;
        this.e = i;
        this.f = jt7Var;
    }

    public final void a(File file, boolean z) {
        ReadableByteChannel newChannel;
        if (this.b != null) {
            newChannel = Channels.newChannel(this.a.getAssets().open(this.b));
        } else if (this.c != null) {
            newChannel = new FileInputStream(this.c).getChannel();
        } else {
            Callable callable = this.d;
            if (callable != null) {
                try {
                    newChannel = Channels.newChannel((InputStream) callable.call());
                } catch (Exception e) {
                    throw new IOException("inputStreamCallable exception on call", e);
                }
            } else {
                throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
            }
        }
        File createTempFile = File.createTempFile("room-copy-helper", ".tmp", this.a.getCacheDir());
        createTempFile.deleteOnExit();
        ei2.a(newChannel, new FileOutputStream(createTempFile).getChannel());
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create directories for " + file.getAbsolutePath());
        }
        c(createTempFile, z);
        if (createTempFile.renameTo(file)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + createTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
    }

    public final jt7 b(File file) {
        try {
            return new yt2().a(jt7.b.a(this.a).c(file.getAbsolutePath()).b(new a(Math.max(ea1.c(file), 1))).a());
        } catch (IOException e) {
            throw new RuntimeException("Malformed database file, unable to read version.", e);
        }
    }

    public final void c(File file, boolean z) {
        it7 readableDatabase;
        androidx.room.a aVar = this.g;
        if (aVar != null && aVar.f != null) {
            jt7 b = b(file);
            try {
                if (z) {
                    readableDatabase = b.getWritableDatabase();
                } else {
                    readableDatabase = b.getReadableDatabase();
                }
                this.g.f.a(readableDatabase);
                b.close();
            } catch (Throwable th) {
                b.close();
                throw th;
            }
        }
    }

    @Override // o.jt7, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f.close();
        this.h = false;
    }

    public void d(androidx.room.a aVar) {
        this.g = aVar;
    }

    public final void f(boolean z) {
        boolean z2;
        String databaseName = getDatabaseName();
        File databasePath = this.a.getDatabasePath(databaseName);
        androidx.room.a aVar = this.g;
        if (aVar != null && !aVar.m) {
            z2 = false;
        } else {
            z2 = true;
        }
        w51 w51Var = new w51(databaseName, this.a.getFilesDir(), z2);
        try {
            w51Var.b();
            if (!databasePath.exists()) {
                try {
                    a(databasePath, z);
                    w51Var.c();
                    return;
                } catch (IOException e) {
                    throw new RuntimeException("Unable to copy database file.", e);
                }
            } else if (this.g == null) {
                w51Var.c();
                return;
            } else {
                try {
                    int c = ea1.c(databasePath);
                    int i = this.e;
                    if (c == i) {
                        w51Var.c();
                        return;
                    } else if (this.g.a(c, i)) {
                        w51Var.c();
                        return;
                    } else {
                        if (this.a.deleteDatabase(databaseName)) {
                            try {
                                a(databasePath, z);
                            } catch (IOException e2) {
                                Log.w("ROOM", "Unable to copy database file.", e2);
                            }
                        } else {
                            Log.w("ROOM", "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                        }
                        w51Var.c();
                        return;
                    }
                } catch (IOException e3) {
                    Log.w("ROOM", "Unable to read database version.", e3);
                    w51Var.c();
                    return;
                }
            }
        } catch (Throwable th) {
            w51Var.c();
            throw th;
        }
        w51Var.c();
        throw th;
    }

    @Override // o.jt7
    public String getDatabaseName() {
        return this.f.getDatabaseName();
    }

    @Override // o.dj1
    public jt7 getDelegate() {
        return this.f;
    }

    @Override // o.jt7
    public synchronized it7 getReadableDatabase() {
        try {
            if (!this.h) {
                f(false);
                this.h = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f.getReadableDatabase();
    }

    @Override // o.jt7
    public synchronized it7 getWritableDatabase() {
        try {
            if (!this.h) {
                f(true);
                this.h = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f.getWritableDatabase();
    }

    @Override // o.jt7
    public void setWriteAheadLoggingEnabled(boolean z) {
        this.f.setWriteAheadLoggingEnabled(z);
    }

    /* loaded from: classes.dex */
    public class a extends jt7.a {
        public a(int i) {
            super(i);
        }

        @Override // o.jt7.a
        public void f(it7 it7Var) {
            int i = this.a;
            if (i < 1) {
                it7Var.W(i);
            }
        }

        @Override // o.jt7.a
        public void d(it7 it7Var) {
        }

        @Override // o.jt7.a
        public void g(it7 it7Var, int i, int i2) {
        }
    }
}
