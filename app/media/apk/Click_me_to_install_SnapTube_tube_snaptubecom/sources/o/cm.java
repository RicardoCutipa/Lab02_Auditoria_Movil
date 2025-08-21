package o;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
/* loaded from: classes3.dex */
public class cm {
    public final int a;
    public final ByteBuffer b;
    public final int c;

    public cm(int i, ByteBuffer byteBuffer) {
        this.a = i;
        if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
            this.b = byteBuffer;
            this.c = byteBuffer.remaining() + 12;
            return;
        }
        throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
    }

    public byte[] a() {
        byte[] array = this.b.array();
        int arrayOffset = this.b.arrayOffset();
        return Arrays.copyOfRange(array, this.b.position() + arrayOffset, arrayOffset + this.b.limit());
    }

    public int b() {
        return this.a;
    }

    public int c() {
        return this.c;
    }
}
