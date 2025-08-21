package o;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
/* loaded from: classes.dex */
public abstract class ls4 {

    /* loaded from: classes.dex */
    public static class a implements c {
        public final ByteBuffer a;

        public a(ByteBuffer byteBuffer) {
            this.a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // o.ls4.c
        public int a() {
            return this.a.getInt();
        }

        @Override // o.ls4.c
        public long b() {
            return ls4.c(this.a.getInt());
        }

        @Override // o.ls4.c
        public long getPosition() {
            return this.a.position();
        }

        @Override // o.ls4.c
        public int readUnsignedShort() {
            return ls4.d(this.a.getShort());
        }

        @Override // o.ls4.c
        public void skip(int i) {
            ByteBuffer byteBuffer = this.a;
            byteBuffer.position(byteBuffer.position() + i);
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        public final long a;
        public final long b;

        public b(long j, long j2) {
            this.a = j;
            this.b = j2;
        }

        public long a() {
            return this.a;
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        int a();

        long b();

        long getPosition();

        int readUnsignedShort();

        void skip(int i);
    }

    public static b a(c cVar) {
        long j;
        cVar.skip(4);
        int readUnsignedShort = cVar.readUnsignedShort();
        if (readUnsignedShort <= 100) {
            cVar.skip(6);
            int i = 0;
            while (true) {
                if (i < readUnsignedShort) {
                    int a2 = cVar.a();
                    cVar.skip(4);
                    j = cVar.b();
                    cVar.skip(4);
                    if (1835365473 == a2) {
                        break;
                    }
                    i++;
                } else {
                    j = -1;
                    break;
                }
            }
            if (j != -1) {
                cVar.skip((int) (j - cVar.getPosition()));
                cVar.skip(12);
                long b2 = cVar.b();
                for (int i2 = 0; i2 < b2; i2++) {
                    int a3 = cVar.a();
                    long b3 = cVar.b();
                    long b4 = cVar.b();
                    if (1164798569 == a3 || 1701669481 == a3) {
                        return new b(b3 + j, b4);
                    }
                }
            }
            throw new IOException("Cannot read metadata.");
        }
        throw new IOException("Cannot read metadata.");
    }

    public static ks4 b(ByteBuffer byteBuffer) {
        ByteBuffer duplicate = byteBuffer.duplicate();
        duplicate.position((int) a(new a(duplicate)).a());
        return ks4.h(duplicate);
    }

    public static long c(int i) {
        return i & 4294967295L;
    }

    public static int d(short s) {
        return s & 65535;
    }
}
