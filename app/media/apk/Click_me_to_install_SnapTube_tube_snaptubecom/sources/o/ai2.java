package o;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
/* loaded from: classes5.dex */
public interface ai2 {
    public static final a a = a.a;
    public static final ai2 b = new a.C0502a();

    /* loaded from: classes5.dex */
    public static final class a {
        public static final /* synthetic */ a a = new a();

        /* renamed from: o.ai2$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C0502a implements ai2 {
            @Override // o.ai2
            public zc7 appendingSink(File file) {
                cr3.f(file, "file");
                try {
                    return se5.a(file);
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    return se5.a(file);
                }
            }

            @Override // o.ai2
            public void delete(File file) {
                cr3.f(file, "file");
                if (!file.delete() && file.exists()) {
                    throw new IOException(cr3.o("failed to delete ", file));
                }
            }

            @Override // o.ai2
            public void deleteContents(File file) {
                cr3.f(file, "directory");
                File[] listFiles = file.listFiles();
                if (listFiles != null) {
                    int length = listFiles.length;
                    int i = 0;
                    while (i < length) {
                        File file2 = listFiles[i];
                        i++;
                        if (file2.isDirectory()) {
                            cr3.e(file2, "file");
                            deleteContents(file2);
                        }
                        if (!file2.delete()) {
                            throw new IOException(cr3.o("failed to delete ", file2));
                        }
                    }
                    return;
                }
                throw new IOException(cr3.o("not a readable directory: ", file));
            }

            @Override // o.ai2
            public boolean exists(File file) {
                cr3.f(file, "file");
                return file.exists();
            }

            @Override // o.ai2
            public void rename(File file, File file2) {
                cr3.f(file, "from");
                cr3.f(file2, "to");
                delete(file2);
                if (file.renameTo(file2)) {
                    return;
                }
                throw new IOException("failed to rename " + file + " to " + file2);
            }

            @Override // o.ai2
            public zc7 sink(File file) {
                zc7 h;
                zc7 h2;
                cr3.f(file, "file");
                try {
                    h2 = te5.h(file, false, 1, null);
                    return h2;
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    h = te5.h(file, false, 1, null);
                    return h;
                }
            }

            @Override // o.ai2
            public long size(File file) {
                cr3.f(file, "file");
                return file.length();
            }

            @Override // o.ai2
            public bi7 source(File file) {
                cr3.f(file, "file");
                return se5.k(file);
            }

            public String toString() {
                return "FileSystem.SYSTEM";
            }
        }
    }

    zc7 appendingSink(File file);

    void delete(File file);

    void deleteContents(File file);

    boolean exists(File file);

    void rename(File file, File file2);

    zc7 sink(File file);

    long size(File file);

    bi7 source(File file);
}
