package o;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
/* loaded from: classes4.dex */
public class ji2 {
    public String a;
    public RandomAccessFile b;

    public ji2(String str) {
        this.a = str;
        b(str);
        this.b = new RandomAccessFile(this.a, "rw");
    }

    public synchronized void a() {
        try {
            this.b.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public final void b(String str) {
        File file = new File(rh2.e(str));
        if (!file.exists()) {
            file.mkdirs();
        }
    }

    public void c(long j) {
        this.b.seek(j);
    }

    public void d(byte[] bArr, int i, int i2) {
        this.b.write(bArr, i, i2);
    }
}
