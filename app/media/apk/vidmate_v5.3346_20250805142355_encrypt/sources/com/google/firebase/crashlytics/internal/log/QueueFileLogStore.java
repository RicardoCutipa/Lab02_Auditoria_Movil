package com.google.firebase.crashlytics.internal.log;

import c.b;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Locale;
/* loaded from: classes.dex */
class QueueFileLogStore implements FileLogStore {

    /* renamed from: d  reason: collision with root package name */
    public static final Charset f697d = Charset.forName("UTF-8");

    /* renamed from: a  reason: collision with root package name */
    public final File f698a;

    /* renamed from: b  reason: collision with root package name */
    public final int f699b = 65536;

    /* renamed from: c  reason: collision with root package name */
    public QueueFile f700c;

    /* loaded from: classes.dex */
    public class LogBytes {
        public final byte[] bytes;
        public final int offset;

        public LogBytes(byte[] bArr, int i6) {
            this.bytes = bArr;
            this.offset = i6;
        }
    }

    public QueueFileLogStore(File file) {
        this.f698a = file;
    }

    public final void a() {
        if (this.f700c == null) {
            try {
                this.f700c = new QueueFile(this.f698a);
            } catch (IOException e) {
                Logger logger = Logger.getLogger();
                StringBuilder c6 = b.c("Could not open log file: ");
                c6.append(this.f698a);
                logger.e(c6.toString(), e);
            }
        }
    }

    @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
    public void closeLogFile() {
        CommonUtils.closeOrLog(this.f700c, "There was a problem closing the Crashlytics log file.");
        this.f700c = null;
    }

    @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
    public void deleteLogFile() {
        closeLogFile();
        this.f698a.delete();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public byte[] getLogAsBytes() {
        /*
            r7 = this;
            java.io.File r0 = r7.f698a
            boolean r0 = r0.exists()
            r1 = 0
            r2 = 0
            if (r0 != 0) goto Lb
            goto L12
        Lb:
            r7.a()
            com.google.firebase.crashlytics.internal.log.QueueFile r0 = r7.f700c
            if (r0 != 0) goto L14
        L12:
            r4 = r1
            goto L3b
        L14:
            r3 = 1
            int[] r3 = new int[r3]
            r3[r2] = r2
            int r0 = r0.usedBytes()
            byte[] r0 = new byte[r0]
            com.google.firebase.crashlytics.internal.log.QueueFile r4 = r7.f700c     // Catch: java.io.IOException -> L2a
            com.google.firebase.crashlytics.internal.log.QueueFileLogStore$1 r5 = new com.google.firebase.crashlytics.internal.log.QueueFileLogStore$1     // Catch: java.io.IOException -> L2a
            r5.<init>()     // Catch: java.io.IOException -> L2a
            r4.forEach(r5)     // Catch: java.io.IOException -> L2a
            goto L34
        L2a:
            r4 = move-exception
            com.google.firebase.crashlytics.internal.Logger r5 = com.google.firebase.crashlytics.internal.Logger.getLogger()
            java.lang.String r6 = "A problem occurred while reading the Crashlytics log file."
            r5.e(r6, r4)
        L34:
            com.google.firebase.crashlytics.internal.log.QueueFileLogStore$LogBytes r4 = new com.google.firebase.crashlytics.internal.log.QueueFileLogStore$LogBytes
            r3 = r3[r2]
            r4.<init>(r0, r3)
        L3b:
            if (r4 != 0) goto L3e
            return r1
        L3e:
            int r0 = r4.offset
            byte[] r1 = new byte[r0]
            byte[] r3 = r4.bytes
            java.lang.System.arraycopy(r3, r2, r1, r2, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.crashlytics.internal.log.QueueFileLogStore.getLogAsBytes():byte[]");
    }

    @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
    public String getLogAsString() {
        byte[] logAsBytes = getLogAsBytes();
        if (logAsBytes != null) {
            return new String(logAsBytes, f697d);
        }
        return null;
    }

    @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
    public void writeToLog(long j6, String str) {
        int i6;
        a();
        if (this.f700c != null) {
            if (str == null) {
                str = "null";
            }
            try {
                if (str.length() > this.f699b / 4) {
                    str = "..." + str.substring(str.length() - i6);
                }
                this.f700c.add(String.format(Locale.US, "%d %s%n", Long.valueOf(j6), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(f697d));
                while (!this.f700c.isEmpty() && this.f700c.usedBytes() > this.f699b) {
                    this.f700c.remove();
                }
            } catch (IOException e) {
                Logger.getLogger().e("There was a problem writing to the Crashlytics log.", e);
            }
        }
    }
}
