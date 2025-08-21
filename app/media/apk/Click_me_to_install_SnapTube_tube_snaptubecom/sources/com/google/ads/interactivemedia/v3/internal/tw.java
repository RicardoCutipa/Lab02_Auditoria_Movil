package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.RawResourceDataSource;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes2.dex */
public final class tw extends sj {
    private final Resources a;
    private Uri b;
    private AssetFileDescriptor c;
    private InputStream d;
    private long e;
    private boolean f;

    public tw(Context context) {
        super(false);
        this.a = context.getResources();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.sn
    public final long a(sr srVar) throws tx {
        try {
            Uri uri = srVar.a;
            this.b = uri;
            if (TextUtils.equals(RawResourceDataSource.RAW_RESOURCE_SCHEME, uri.getScheme())) {
                try {
                    int parseInt = Integer.parseInt(this.b.getLastPathSegment());
                    b(srVar);
                    this.c = this.a.openRawResourceFd(parseInt);
                    FileInputStream fileInputStream = new FileInputStream(this.c.getFileDescriptor());
                    this.d = fileInputStream;
                    fileInputStream.skip(this.c.getStartOffset());
                    if (this.d.skip(srVar.e) >= srVar.e) {
                        long j = srVar.f;
                        long j2 = -1;
                        if (j != -1) {
                            this.e = j;
                        } else {
                            long length = this.c.getLength();
                            if (length != -1) {
                                j2 = length - srVar.e;
                            }
                            this.e = j2;
                        }
                        this.f = true;
                        c(srVar);
                        return this.e;
                    }
                    throw new EOFException();
                } catch (NumberFormatException unused) {
                    throw new tx("Resource identifier must be an integer.");
                }
            }
            throw new tx("URI must use scheme rawresource");
        } catch (IOException e) {
            throw new tx(e);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.sn
    public final void c() throws tx {
        this.b = null;
        try {
            try {
                InputStream inputStream = this.d;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.d = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.c;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } finally {
                        this.c = null;
                        if (this.f) {
                            this.f = false;
                            d();
                        }
                    }
                } catch (IOException e) {
                    throw new tx(e);
                }
            } catch (Throwable th) {
                this.d = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor2 = this.c;
                        if (assetFileDescriptor2 != null) {
                            assetFileDescriptor2.close();
                        }
                        this.c = null;
                        if (this.f) {
                            this.f = false;
                            d();
                        }
                        throw th;
                    } finally {
                        this.c = null;
                        if (this.f) {
                            this.f = false;
                            d();
                        }
                    }
                } catch (IOException e2) {
                    throw new tx(e2);
                }
            }
        } catch (IOException e3) {
            throw new tx(e3);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.sn
    public final int a(byte[] bArr, int i, int i2) throws tx {
        if (i2 == 0) {
            return 0;
        }
        long j = this.e;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new tx(e);
            }
        }
        int read = this.d.read(bArr, i, i2);
        if (read == -1) {
            if (this.e == -1) {
                return -1;
            }
            throw new tx(new EOFException());
        }
        long j2 = this.e;
        if (j2 != -1) {
            this.e = j2 - read;
        }
        a(read);
        return read;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.sn
    public final Uri a() {
        return this.b;
    }
}
