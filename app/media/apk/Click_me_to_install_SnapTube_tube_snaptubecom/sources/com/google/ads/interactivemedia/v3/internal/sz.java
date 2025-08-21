package com.google.ads.interactivemedia.v3.internal;

import android.net.Uri;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;
/* loaded from: classes2.dex */
public final class sz extends sj {
    private RandomAccessFile a;
    private Uri b;
    private long c;
    private boolean d;

    public sz() {
        super(false);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.sn
    public final long a(sr srVar) throws ta {
        try {
            this.b = srVar.a;
            b(srVar);
            RandomAccessFile randomAccessFile = new RandomAccessFile(srVar.a.getPath(), CampaignEx.JSON_KEY_AD_R);
            this.a = randomAccessFile;
            randomAccessFile.seek(srVar.e);
            long j = srVar.f;
            if (j == -1) {
                j = this.a.length() - srVar.e;
            }
            this.c = j;
            if (j >= 0) {
                this.d = true;
                c(srVar);
                return this.c;
            }
            throw new EOFException();
        } catch (IOException e) {
            throw new ta(e);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.sn
    public final void c() throws ta {
        this.b = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.a;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e) {
                throw new ta(e);
            }
        } finally {
            this.a = null;
            if (this.d) {
                this.d = false;
                d();
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.sn
    public final int a(byte[] bArr, int i, int i2) throws ta {
        if (i2 == 0) {
            return 0;
        }
        long j = this.c;
        if (j == 0) {
            return -1;
        }
        try {
            int read = this.a.read(bArr, i, (int) Math.min(j, i2));
            if (read > 0) {
                this.c -= read;
                a(read);
            }
            return read;
        } catch (IOException e) {
            throw new ta(e);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.sn
    public final Uri a() {
        return this.b;
    }
}
