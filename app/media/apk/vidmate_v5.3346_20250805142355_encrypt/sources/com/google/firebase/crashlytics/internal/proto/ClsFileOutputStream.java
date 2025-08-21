package com.google.firebase.crashlytics.internal.proto;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import k3.e;
/* loaded from: classes.dex */
public class ClsFileOutputStream extends FileOutputStream {
    public static final String IN_PROGRESS_SESSION_FILE_EXTENSION = ".cls_temp";
    public static final String SESSION_FILE_EXTENSION = ".cls";
    public static final FilenameFilter TEMP_FILENAME_FILTER = new FilenameFilter() { // from class: com.google.firebase.crashlytics.internal.proto.ClsFileOutputStream.1
        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.endsWith(ClsFileOutputStream.IN_PROGRESS_SESSION_FILE_EXTENSION);
        }
    };

    /* renamed from: a  reason: collision with root package name */
    public final String f920a;

    /* renamed from: b  reason: collision with root package name */
    public File f921b;

    /* renamed from: c  reason: collision with root package name */
    public File f922c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f923d;

    public ClsFileOutputStream(String str, String str2) {
        this(new File(str), str2);
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f923d) {
            return;
        }
        this.f923d = true;
        super.flush();
        super.close();
        File file = new File(this.f920a + SESSION_FILE_EXTENSION);
        if (this.f921b.renameTo(file)) {
            this.f921b = null;
            this.f922c = file;
            return;
        }
        String str = "";
        if (!file.exists()) {
            if (!this.f921b.exists()) {
                str = " (source does not exist)";
            }
        } else {
            str = " (target already exists)";
        }
        throw new IOException("Could not rename temp file: " + this.f921b + " -> " + file + str);
    }

    public void closeInProgressStream() {
        if (this.f923d) {
            return;
        }
        this.f923d = true;
        super.flush();
        super.close();
    }

    public File getCompleteFile() {
        return this.f922c;
    }

    public File getInProgressFile() {
        return this.f921b;
    }

    public ClsFileOutputStream(File file, String str) {
        super(new File(file, e.e(str, IN_PROGRESS_SESSION_FILE_EXTENSION)));
        this.f923d = false;
        StringBuilder sb = new StringBuilder();
        sb.append(file);
        String f6 = e.f(sb, File.separator, str);
        this.f920a = f6;
        this.f921b = new File(e.e(f6, IN_PROGRESS_SESSION_FILE_EXTENSION));
    }
}
