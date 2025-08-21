package o;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
/* loaded from: classes.dex */
public final class ks4 extends uw7 {
    public static ks4 h(ByteBuffer byteBuffer) {
        return i(byteBuffer, new ks4());
    }

    public static ks4 i(ByteBuffer byteBuffer, ks4 ks4Var) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return ks4Var.f(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public ks4 f(int i, ByteBuffer byteBuffer) {
        g(i, byteBuffer);
        return this;
    }

    public void g(int i, ByteBuffer byteBuffer) {
        c(i, byteBuffer);
    }

    public js4 j(js4 js4Var, int i) {
        int b = b(6);
        if (b != 0) {
            return js4Var.f(a(d(b) + (i * 4)), this.b);
        }
        return null;
    }

    public int k() {
        int b = b(6);
        if (b != 0) {
            return e(b);
        }
        return 0;
    }

    public int l() {
        int b = b(4);
        if (b != 0) {
            return this.b.getInt(b + this.a);
        }
        return 0;
    }
}
