package o;

import org.mozilla.classfile.ClassFileWriter;
/* loaded from: classes5.dex */
public final class dp0 {
    public short a;
    public short b;
    public short c;
    public boolean d = false;
    public short e;
    public short f;
    public short g;
    public int h;

    public dp0(short s, short s2, short s3) {
        this.a = s;
        this.b = s2;
        this.c = s3;
    }

    public int a() {
        if (!this.d) {
            return 8;
        }
        return 16;
    }

    public int b(byte[] bArr, int i) {
        int x0 = ClassFileWriter.x0(this.b, bArr, ClassFileWriter.x0(this.a, bArr, ClassFileWriter.x0(this.c, bArr, i)));
        if (!this.d) {
            return ClassFileWriter.x0(0, bArr, x0);
        }
        return ClassFileWriter.x0(this.h, bArr, ClassFileWriter.x0(this.g, bArr, ClassFileWriter.x0(this.f, bArr, ClassFileWriter.x0(this.e, bArr, ClassFileWriter.x0(1, bArr, x0)))));
    }
}
