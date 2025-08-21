package com.bytedance.sdk.component.oA.lc.EW.EW;

import android.util.Log;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;
/* loaded from: classes.dex */
public final class EW implements Closeable {
    static final Pattern EW = Pattern.compile("[a-z0-9_-]{1,120}");
    public static final OutputStream lc = new OutputStream() { // from class: com.bytedance.sdk.component.oA.lc.EW.EW.EW.2
        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
        }
    };
    private final int AJB;
    final ExecutorService NP;
    private int Wd;
    private final File Zd;
    private final File bTk;
    private final int dZO;
    private final File oA;
    private final File oIF;
    private long seu;
    private Writer ypP;
    private long YB = 0;
    private final LinkedHashMap<String, NP> dms = new LinkedHashMap<>(0, 0.75f, true);
    private long Jjt = -1;
    private long Mw = 0;
    private final Callable<Void> PS = new Callable<Void>() { // from class: com.bytedance.sdk.component.oA.lc.EW.EW.EW.1
        @Override // java.util.concurrent.Callable
        /* renamed from: EW */
        public Void call() throws Exception {
            synchronized (EW.this) {
                try {
                    if (EW.this.ypP != null) {
                        EW.this.dZO();
                        if (EW.this.bTk()) {
                            EW.this.oA();
                            EW.this.Wd = 0;
                        }
                        return null;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    /* renamed from: com.bytedance.sdk.component.oA.lc.EW.EW.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public final class C0120EW {
        private final NP NP;
        private boolean Zd;
        private final boolean[] lc;
        private boolean oA;

        /* renamed from: com.bytedance.sdk.component.oA.lc.EW.EW.EW$EW$EW  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0121EW extends FilterOutputStream {
            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    C0120EW.this.Zd = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    C0120EW.this.Zd = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i) {
                try {
                    ((FilterOutputStream) this).out.write(i);
                } catch (IOException unused) {
                    C0120EW.this.Zd = true;
                }
            }

            private C0121EW(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                } catch (IOException unused) {
                    C0120EW.this.Zd = true;
                }
            }
        }

        private C0120EW(NP np) {
            this.NP = np;
            this.lc = np.Zd ? null : new boolean[EW.this.AJB];
        }

        public void NP() throws IOException {
            EW.this.EW(this, false);
        }

        public OutputStream EW(int i) throws IOException {
            FileOutputStream fileOutputStream;
            C0121EW c0121ew;
            if (i < 0 || i >= EW.this.AJB) {
                throw new IllegalArgumentException("Expected index " + i + " to be greater than 0 and less than the maximum value count of " + EW.this.AJB);
            }
            synchronized (EW.this) {
                try {
                    if (this.NP.oA == this) {
                        if (!this.NP.Zd) {
                            this.lc[i] = true;
                        }
                        File NP = this.NP.NP(i);
                        try {
                            fileOutputStream = new FileOutputStream(NP);
                        } catch (FileNotFoundException unused) {
                            EW.this.Zd.mkdirs();
                            try {
                                fileOutputStream = new FileOutputStream(NP);
                            } catch (FileNotFoundException unused2) {
                                return EW.lc;
                            }
                        }
                        c0121ew = new C0121EW(fileOutputStream);
                    } else {
                        throw new IllegalStateException();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c0121ew;
        }

        public void EW() throws IOException {
            if (this.Zd) {
                EW.this.EW(this, false);
                EW.this.lc(this.NP.NP);
            } else {
                EW.this.EW(this, true);
            }
            this.oA = true;
        }
    }

    /* loaded from: classes.dex */
    public final class NP {
        private final String NP;
        private boolean Zd;
        private long bTk;
        private final long[] lc;
        private C0120EW oA;

        private NP(String str) {
            this.NP = str;
            this.lc = new long[EW.this.AJB];
        }

        private IOException NP(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public File NP(int i) {
            File file = EW.this.Zd;
            return new File(file, this.NP + "." + i + ".tmp");
        }

        public String EW() throws IOException {
            long[] jArr;
            StringBuilder sb = new StringBuilder();
            for (long j : this.lc) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void EW(String[] strArr) throws IOException {
            if (strArr.length == EW.this.AJB) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.lc[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        throw NP(strArr);
                    }
                }
                return;
            }
            throw NP(strArr);
        }

        public File EW(int i) {
            File file = EW.this.Zd;
            return new File(file, this.NP + "." + i);
        }
    }

    /* loaded from: classes.dex */
    public final class lc implements Closeable {
        private final String NP;
        private final InputStream[] Zd;
        private final long lc;
        private final long[] oA;

        public InputStream EW(int i) {
            return this.Zd[i];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.Zd) {
                com.bytedance.sdk.component.oA.lc.lc.NP.EW(inputStream);
            }
        }

        private lc(String str, long j, InputStream[] inputStreamArr, long[] jArr) {
            this.NP = str;
            this.lc = j;
            this.Zd = inputStreamArr;
            this.oA = jArr;
        }
    }

    private EW(File file, int i, int i2, long j, ExecutorService executorService) {
        this.Zd = file;
        this.dZO = i;
        this.oA = new File(file, "journal");
        this.bTk = new File(file, "journal.tmp");
        this.oIF = new File(file, "journal.bkp");
        this.AJB = i2;
        this.seu = j;
        this.NP = executorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dZO() throws IOException {
        long j = this.seu;
        long j2 = this.Jjt;
        if (j2 >= 0) {
            j = j2;
        }
        while (this.YB > j) {
            lc(this.dms.entrySet().iterator().next().getKey());
        }
        this.Jjt = -1L;
    }

    private void oIF() {
        if (this.ypP != null) {
            return;
        }
        throw new IllegalStateException("cache is closed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.ypP == null) {
                return;
            }
            Iterator it2 = new ArrayList(this.dms.values()).iterator();
            while (it2.hasNext()) {
                NP np = (NP) it2.next();
                if (np.oA != null) {
                    np.oA.NP();
                }
            }
            dZO();
            this.ypP.close();
            this.ypP = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void Zd(String str) throws IOException {
        String substring;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i = indexOf + 1;
            int indexOf2 = str.indexOf(32, i);
            if (indexOf2 == -1) {
                substring = str.substring(i);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    this.dms.remove(substring);
                    return;
                }
            } else {
                substring = str.substring(i, indexOf2);
            }
            NP np = this.dms.get(substring);
            if (np == null) {
                np = new NP(substring);
                this.dms.put(substring, np);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                np.Zd = true;
                np.oA = null;
                np.EW(split);
                return;
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                np.oA = new C0120EW(np);
                return;
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith("READ")) {
                throw new IOException("unexpected journal line: ".concat(str));
            } else {
                return;
            }
        }
        throw new IOException("unexpected journal line: ".concat(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean bTk() {
        int i = this.Wd;
        return i >= 2000 && i >= this.dms.size();
    }

    private void lc() throws IOException {
        com.bytedance.sdk.component.oA.lc.EW.EW.lc lcVar = new com.bytedance.sdk.component.oA.lc.EW.EW.lc(new FileInputStream(this.oA), Zd.EW);
        try {
            String EW2 = lcVar.EW();
            String EW3 = lcVar.EW();
            String EW4 = lcVar.EW();
            String EW5 = lcVar.EW();
            String EW6 = lcVar.EW();
            if (!"libcore.io.DiskLruCache".equals(EW2) || !"1".equals(EW3) || !Integer.toString(this.dZO).equals(EW4) || !Integer.toString(this.AJB).equals(EW5) || !"".equals(EW6)) {
                throw new IOException("unexpected journal header: [" + EW2 + ", " + EW3 + ", " + EW5 + ", " + EW6 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    Zd(lcVar.EW());
                    i++;
                } catch (EOFException unused) {
                    this.Wd = i - this.dms.size();
                    if (lcVar.NP()) {
                        oA();
                    } else {
                        this.ypP = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.oA, true), Zd.EW));
                    }
                    com.bytedance.sdk.component.oA.lc.lc.NP.EW(lcVar);
                    return;
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.oA.lc.lc.NP.EW(lcVar);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void oA() throws IOException {
        try {
            Writer writer = this.ypP;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.bTk), Zd.EW));
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.dZO));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.AJB));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (NP np : this.dms.values()) {
                if (np.oA != null) {
                    bufferedWriter.write("DIRTY " + np.NP + '\n');
                } else {
                    bufferedWriter.write("CLEAN " + np.NP + np.EW() + '\n');
                }
            }
            bufferedWriter.close();
            if (this.oA.exists()) {
                EW(this.oA, this.oIF, true);
            }
            EW(this.bTk, this.oA, false);
            this.oIF.delete();
            this.ypP = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.oA, true), Zd.EW));
        } catch (Throwable th) {
            throw th;
        }
    }

    public C0120EW NP(String str) throws IOException {
        return EW(str, -1L);
    }

    public void NP() throws IOException {
        close();
        Zd.EW(this.Zd);
    }

    public static EW EW(File file, int i, int i2, long j, ExecutorService executorService) throws IOException {
        if (j > 0) {
            if (i2 > 0) {
                File file2 = new File(file, "journal.bkp");
                if (file2.exists()) {
                    File file3 = new File(file, "journal");
                    if (file3.exists()) {
                        file2.delete();
                    } else {
                        EW(file2, file3, false);
                    }
                }
                EW ew = new EW(file, i, i2, j, executorService);
                if (ew.oA.exists()) {
                    try {
                        ew.lc();
                        ew.Zd();
                        return ew;
                    } catch (IOException e) {
                        Log.w("DiskLruCache ", file + " is corrupt: " + e.getMessage() + ", removing");
                        ew.NP();
                    }
                }
                file.mkdirs();
                EW ew2 = new EW(file, i, i2, j, executorService);
                ew2.oA();
                return ew2;
            }
            throw new IllegalArgumentException("valueCount <= 0");
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public synchronized boolean lc(String str) throws IOException {
        try {
            oIF();
            oA(str);
            NP np = this.dms.get(str);
            if (np != null && np.oA == null) {
                for (int i = 0; i < this.AJB; i++) {
                    File EW2 = np.EW(i);
                    if (EW2.exists() && !EW2.delete()) {
                        throw new IOException("failed to delete ".concat(String.valueOf(EW2)));
                    }
                    this.YB -= np.lc[i];
                    np.lc[i] = 0;
                }
                this.Wd++;
                this.ypP.append((CharSequence) ("REMOVE " + str + '\n'));
                this.dms.remove(str);
                if (bTk()) {
                    this.NP.submit(this.PS);
                }
                return true;
            }
            return false;
        } finally {
        }
    }

    private void Zd() throws IOException {
        EW(this.bTk);
        Iterator<NP> it2 = this.dms.values().iterator();
        while (it2.hasNext()) {
            NP next = it2.next();
            int i = 0;
            if (next.oA != null) {
                next.oA = null;
                while (i < this.AJB) {
                    EW(next.EW(i));
                    EW(next.NP(i));
                    i++;
                }
                it2.remove();
            } else {
                while (i < this.AJB) {
                    this.YB += next.lc[i];
                    i++;
                }
            }
        }
    }

    private static void EW(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private static void EW(File file, File file2, boolean z) throws IOException {
        if (z) {
            EW(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    private void oA(String str) {
        if (EW.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }

    public synchronized lc EW(String str) throws IOException {
        InputStream inputStream;
        oIF();
        oA(str);
        NP np = this.dms.get(str);
        if (np == null) {
            return null;
        }
        if (np.Zd) {
            InputStream[] inputStreamArr = new InputStream[this.AJB];
            for (int i = 0; i < this.AJB; i++) {
                try {
                    inputStreamArr[i] = new FileInputStream(np.EW(i));
                } catch (FileNotFoundException unused) {
                    for (int i2 = 0; i2 < this.AJB && (inputStream = inputStreamArr[i2]) != null; i2++) {
                        com.bytedance.sdk.component.oA.lc.lc.NP.EW(inputStream);
                    }
                    return null;
                }
            }
            this.Wd++;
            this.ypP.append((CharSequence) ("READ " + str + '\n'));
            if (bTk()) {
                this.NP.submit(this.PS);
            }
            return new lc(str, np.bTk, inputStreamArr, np.lc);
        }
        return null;
    }

    private synchronized C0120EW EW(String str, long j) throws IOException {
        oIF();
        oA(str);
        NP np = this.dms.get(str);
        if (j == -1 || (np != null && np.bTk == j)) {
            if (np != null) {
                if (np.oA != null) {
                    return null;
                }
            } else {
                np = new NP(str);
                this.dms.put(str, np);
            }
            C0120EW c0120ew = new C0120EW(np);
            np.oA = c0120ew;
            Writer writer = this.ypP;
            writer.write("DIRTY " + str + '\n');
            this.ypP.flush();
            return c0120ew;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void EW(C0120EW c0120ew, boolean z) throws IOException {
        NP np = c0120ew.NP;
        if (np.oA == c0120ew) {
            if (z && !np.Zd) {
                for (int i = 0; i < this.AJB; i++) {
                    if (c0120ew.lc[i]) {
                        if (!np.NP(i).exists()) {
                            c0120ew.NP();
                            return;
                        }
                    } else {
                        c0120ew.NP();
                        throw new IllegalStateException("Newly created entry didn't create value for index ".concat(String.valueOf(i)));
                    }
                }
            }
            for (int i2 = 0; i2 < this.AJB; i2++) {
                File NP2 = np.NP(i2);
                if (z) {
                    if (NP2.exists()) {
                        File EW2 = np.EW(i2);
                        NP2.renameTo(EW2);
                        long j = np.lc[i2];
                        long length = EW2.length();
                        np.lc[i2] = length;
                        this.YB = (this.YB - j) + length;
                    }
                } else {
                    EW(NP2);
                }
            }
            this.Wd++;
            np.oA = null;
            if (!(np.Zd | z)) {
                this.dms.remove(np.NP);
                this.ypP.write("REMOVE " + np.NP + '\n');
            } else {
                np.Zd = true;
                this.ypP.write("CLEAN " + np.NP + np.EW() + '\n');
                if (z) {
                    long j2 = this.Mw;
                    this.Mw = 1 + j2;
                    np.bTk = j2;
                }
            }
            this.ypP.flush();
            if (this.YB > this.seu || bTk()) {
                this.NP.submit(this.PS);
            }
            return;
        }
        throw new IllegalStateException();
    }

    public synchronized void EW() throws IOException {
        oIF();
        dZO();
        this.ypP.flush();
    }
}
