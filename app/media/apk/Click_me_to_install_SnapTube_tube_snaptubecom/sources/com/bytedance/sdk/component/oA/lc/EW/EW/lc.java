package com.bytedance.sdk.component.oA.lc.EW.EW;

import androidx.fragment.app.FragmentTransaction;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
/* loaded from: classes.dex */
class lc implements Closeable {
    private final InputStream EW;
    private final Charset NP;
    private int Zd;
    private byte[] lc;
    private int oA;

    public lc(InputStream inputStream, Charset charset) {
        this(inputStream, FragmentTransaction.TRANSIT_EXIT_MASK, charset);
    }

    private void lc() throws IOException {
        InputStream inputStream = this.EW;
        byte[] bArr = this.lc;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read != -1) {
            this.Zd = 0;
            this.oA = read;
            return;
        }
        throw new EOFException();
    }

    public boolean NP() {
        if (this.oA == -1) {
            return true;
        }
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.EW) {
            try {
                if (this.lc != null) {
                    this.lc = null;
                    this.EW.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public lc(InputStream inputStream, int i, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i >= 0) {
            if (charset.equals(Zd.EW)) {
                this.EW = inputStream;
                this.NP = charset;
                this.lc = new byte[i];
                return;
            }
            throw new IllegalArgumentException("Unsupported encoding");
        }
        throw new IllegalArgumentException("capacity <= 0");
    }

    public String EW() throws IOException {
        int i;
        byte[] bArr;
        int i2;
        synchronized (this.EW) {
            try {
                if (this.lc != null) {
                    if (this.Zd >= this.oA) {
                        lc();
                    }
                    for (int i3 = this.Zd; i3 != this.oA; i3++) {
                        byte[] bArr2 = this.lc;
                        if (bArr2[i3] == 10) {
                            int i4 = this.Zd;
                            if (i3 != i4) {
                                i2 = i3 - 1;
                                if (bArr2[i2] == 13) {
                                    String str = new String(bArr2, i4, i2 - i4, this.NP.name());
                                    this.Zd = i3 + 1;
                                    return str;
                                }
                            }
                            i2 = i3;
                            String str2 = new String(bArr2, i4, i2 - i4, this.NP.name());
                            this.Zd = i3 + 1;
                            return str2;
                        }
                    }
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((this.oA - this.Zd) + 80) { // from class: com.bytedance.sdk.component.oA.lc.EW.EW.lc.1
                        @Override // java.io.ByteArrayOutputStream
                        public String toString() {
                            int i5 = ((ByteArrayOutputStream) this).count;
                            if (i5 > 0 && ((ByteArrayOutputStream) this).buf[i5 - 1] == 13) {
                                i5--;
                            }
                            try {
                                return new String(((ByteArrayOutputStream) this).buf, 0, i5, lc.this.NP.name());
                            } catch (UnsupportedEncodingException e) {
                                throw new AssertionError(e);
                            }
                        }
                    };
                    loop1: while (true) {
                        byte[] bArr3 = this.lc;
                        int i5 = this.Zd;
                        byteArrayOutputStream.write(bArr3, i5, this.oA - i5);
                        this.oA = -1;
                        lc();
                        i = this.Zd;
                        while (i != this.oA) {
                            bArr = this.lc;
                            if (bArr[i] == 10) {
                                break loop1;
                            }
                            i++;
                        }
                    }
                    int i6 = this.Zd;
                    if (i != i6) {
                        byteArrayOutputStream.write(bArr, i6, i - i6);
                    }
                    this.Zd = i + 1;
                    return byteArrayOutputStream.toString();
                }
                throw new IOException("LineReader is closed");
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
