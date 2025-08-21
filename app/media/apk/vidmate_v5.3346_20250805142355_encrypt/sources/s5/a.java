package s5;

import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: ByteArrayOutputStream.java */
/* loaded from: classes.dex */
public final class a extends OutputStream {

    /* renamed from: f  reason: collision with root package name */
    public static final byte[] f4416f = new byte[0];

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f4417a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public int f4418b;

    /* renamed from: c  reason: collision with root package name */
    public int f4419c;

    /* renamed from: d  reason: collision with root package name */
    public byte[] f4420d;
    public int e;

    public a() {
        synchronized (this) {
            a(1024);
        }
    }

    public final void a(int i6) {
        if (this.f4418b < this.f4417a.size() - 1) {
            this.f4419c += this.f4420d.length;
            int i7 = this.f4418b + 1;
            this.f4418b = i7;
            this.f4420d = (byte[]) this.f4417a.get(i7);
            return;
        }
        byte[] bArr = this.f4420d;
        if (bArr == null) {
            this.f4419c = 0;
        } else {
            i6 = Math.max(bArr.length << 1, i6 - this.f4419c);
            this.f4419c += this.f4420d.length;
        }
        this.f4418b++;
        byte[] bArr2 = new byte[i6];
        this.f4420d = bArr2;
        this.f4417a.add(bArr2);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    public final synchronized byte[] m() {
        int i6 = this.e;
        if (i6 == 0) {
            return f4416f;
        }
        byte[] bArr = new byte[i6];
        Iterator it = this.f4417a.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            int min = Math.min(bArr2.length, i6);
            System.arraycopy(bArr2, 0, bArr, i7, min);
            i7 += min;
            i6 -= min;
            if (i6 == 0) {
                break;
            }
        }
        return bArr;
    }

    @Deprecated
    public final String toString() {
        return new String(m(), Charset.defaultCharset());
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i6, int i7) {
        int i8;
        if (i6 < 0 || i6 > bArr.length || i7 < 0 || (i8 = i6 + i7) > bArr.length || i8 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i7 == 0) {
            return;
        }
        synchronized (this) {
            int i9 = this.e;
            int i10 = i9 + i7;
            int i11 = i9 - this.f4419c;
            while (i7 > 0) {
                int min = Math.min(i7, this.f4420d.length - i11);
                System.arraycopy(bArr, i8 - i7, this.f4420d, i11, min);
                i7 -= min;
                if (i7 > 0) {
                    a(i10);
                    i11 = 0;
                }
            }
            this.e = i10;
        }
    }

    @Override // java.io.OutputStream
    public final synchronized void write(int i6) {
        int i7 = this.e;
        int i8 = i7 - this.f4419c;
        if (i8 == this.f4420d.length) {
            a(i7 + 1);
            i8 = 0;
        }
        this.f4420d[i8] = (byte) i6;
        this.e++;
    }
}
