package o;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.io.RandomAccessFile;
/* loaded from: classes2.dex */
public final class t55 implements wa3 {
    public final RandomAccessFile a;

    public t55(File file) {
        cr3.f(file, "sourceFile");
        this.a = new RandomAccessFile(file, CampaignEx.JSON_KEY_AD_R);
    }

    @Override // o.wa3
    public int a(long j, byte[] bArr, int i, int i2) {
        cr3.f(bArr, "buffer");
        this.a.seek(j);
        return this.a.read(bArr, i, i2);
    }

    @Override // o.wa3
    public void close() {
        this.a.close();
    }

    @Override // o.wa3
    public long length() {
        return this.a.length();
    }

    @Override // o.wa3
    public int read(byte[] bArr, int i, int i2) {
        cr3.f(bArr, "buffer");
        return this.a.read(bArr, i, i2);
    }

    @Override // o.wa3
    public void seek(long j) {
        this.a.seek(j);
    }
}
