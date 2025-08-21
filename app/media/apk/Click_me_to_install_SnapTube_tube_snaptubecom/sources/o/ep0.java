package o;

import org.mozilla.classfile.ClassFileWriter;
/* loaded from: classes5.dex */
public final class ep0 {
    public String a;
    public String b;
    public short c;
    public short d;
    public short e;
    public byte[] f;

    public ep0(String str, short s, String str2, short s2, short s3) {
        this.a = str;
        this.c = s;
        this.b = str2;
        this.d = s2;
        this.e = s3;
    }

    public short a() {
        return this.e;
    }

    public String b() {
        return this.a;
    }

    public String c() {
        return this.b;
    }

    public int d() {
        return this.f.length + 8;
    }

    public void e(byte[] bArr) {
        this.f = bArr;
    }

    public int f(byte[] bArr, int i) {
        int x0 = ClassFileWriter.x0(1, bArr, ClassFileWriter.x0(this.d, bArr, ClassFileWriter.x0(this.c, bArr, ClassFileWriter.x0(this.e, bArr, i))));
        byte[] bArr2 = this.f;
        System.arraycopy(bArr2, 0, bArr, x0, bArr2.length);
        return x0 + this.f.length;
    }
}
