package o;

import java.nio.ByteBuffer;
import java.util.UUID;
/* loaded from: classes2.dex */
public abstract class i96 {

    /* loaded from: classes2.dex */
    public static class a {
        public final UUID a;
        public final int b;
        public final byte[] c;

        public a(UUID uuid, int i, byte[] bArr) {
            this.a = uuid;
            this.b = i;
            this.c = bArr;
        }
    }

    public static byte[] a(UUID uuid, byte[] bArr) {
        return b(uuid, null, bArr);
    }

    public static byte[] b(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int i;
        int i2;
        if (bArr != null) {
            i = bArr.length;
        } else {
            i = 0;
        }
        int i3 = i + 32;
        if (uuidArr != null) {
            i3 += (uuidArr.length * 16) + 4;
        }
        ByteBuffer allocate = ByteBuffer.allocate(i3);
        allocate.putInt(i3);
        allocate.putInt(1886614376);
        if (uuidArr != null) {
            i2 = 16777216;
        } else {
            i2 = 0;
        }
        allocate.putInt(i2);
        allocate.putLong(uuid.getMostSignificantBits());
        allocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            allocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                allocate.putLong(uuid2.getMostSignificantBits());
                allocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr != null && bArr.length != 0) {
            allocate.putInt(bArr.length);
            allocate.put(bArr);
        }
        return allocate.array();
    }

    public static a c(byte[] bArr) {
        em5 em5Var = new em5(bArr);
        if (em5Var.d() < 32) {
            return null;
        }
        em5Var.M(0);
        if (em5Var.k() != em5Var.a() + 4 || em5Var.k() != 1886614376) {
            return null;
        }
        int c = com.google.android.exoplayer2.extractor.mp4.a.c(em5Var.k());
        if (c > 1) {
            ga4.i("PsshAtomUtil", "Unsupported pssh version: " + c);
            return null;
        }
        UUID uuid = new UUID(em5Var.s(), em5Var.s());
        if (c == 1) {
            em5Var.N(em5Var.D() * 16);
        }
        int D = em5Var.D();
        if (D != em5Var.a()) {
            return null;
        }
        byte[] bArr2 = new byte[D];
        em5Var.h(bArr2, 0, D);
        return new a(uuid, c, bArr2);
    }

    public static UUID d(byte[] bArr) {
        a c = c(bArr);
        if (c != null) {
            return c.a;
        }
        return null;
    }
}
