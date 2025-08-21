package o;

import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.io.File;
import java.io.RandomAccessFile;
/* loaded from: classes2.dex */
public final class mg7 implements ze3 {
    @Override // o.ze3
    public String a(String str, boolean z) {
        cr3.f(str, "filePath");
        return b(new File(str), z);
    }

    public String b(File file, boolean z) {
        long j;
        String path;
        String str;
        cr3.f(file, "originFile");
        b46.b(file);
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        jg7 jg7Var = new jg7(1, 1, 12);
        int a = jg7Var.a();
        long length = randomAccessFile.length();
        long j2 = a;
        randomAccessFile.setLength(length + j2);
        int min = (int) Math.min(length, (long) ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
        byte[] bArr = new byte[min];
        long j3 = min;
        loop0: while (true) {
            length -= j3;
            while (true) {
                long j4 = length + j2;
                int i = (length > 0L ? 1 : (length == 0L ? 0 : -1));
                if (i >= 0) {
                    randomAccessFile.seek(length);
                    int read = randomAccessFile.read(bArr, 0, min);
                    b46.e(bArr, 231451597, read);
                    randomAccessFile.seek(j4);
                    randomAccessFile.write(bArr, 0, read);
                    if (i == 0) {
                        j = 0;
                        break loop0;
                    } else if (length < j3) {
                        min = (int) length;
                        length = 0;
                    }
                } else {
                    j = 0;
                    break loop0;
                }
            }
        }
        randomAccessFile.seek(j);
        jg7Var.d(randomAccessFile);
        randomAccessFile.close();
        if (z) {
            path = b46.a(file).getPath();
            str = "originFile.addSuffix().path";
        } else {
            path = file.getPath();
            str = "originFile.path";
        }
        cr3.e(path, str);
        return path;
    }
}
