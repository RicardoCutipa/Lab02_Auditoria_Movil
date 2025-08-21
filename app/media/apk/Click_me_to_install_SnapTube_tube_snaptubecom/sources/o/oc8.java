package o;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes3.dex */
public class oc8 {
    public a a;

    /* loaded from: classes3.dex */
    public static class a {
        public final List a;
        public int b;
        public int c;

        public a(byte[]... bArr) {
            ArrayList arrayList = new ArrayList();
            this.a = arrayList;
            this.b = 0;
            this.c = 0;
            arrayList.addAll(Arrays.asList(bArr));
        }

        public boolean a(int i, int i2) {
            int i3 = this.b;
            int i4 = this.c + i;
            int i5 = 0;
            while (i3 < this.a.size()) {
                int length = ((byte[]) this.a.get(i3)).length - i4;
                if (length >= i2 - i5) {
                    return true;
                }
                i5 += length;
                i3++;
                i4 = 0;
            }
            return false;
        }

        public void b(int i) {
            this.c += i;
        }

        public byte[] c() {
            return (byte[]) this.a.get(this.b);
        }

        public int d() {
            return this.c;
        }

        public int e(int i) {
            return ((byte[]) this.a.get(this.b))[this.c + i] & 255;
        }

        public d f(int i) {
            int i2 = this.c + i;
            byte[] bArr = (byte[]) this.a.get(this.b);
            byte[] bArr2 = new byte[i];
            System.arraycopy(bArr, this.c, bArr2, 0, i);
            int length = bArr.length - i2;
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArr, i2, bArr3, 0, length);
            ArrayList arrayList = new ArrayList();
            arrayList.add(bArr3);
            List list = this.a;
            arrayList.addAll(list.subList(this.b + 1, list.size()));
            return new d(new a(bArr2), new a((byte[][]) arrayList.toArray(new byte[0])));
        }
    }

    /* loaded from: classes3.dex */
    public static class b {
        public final int a;
        public final int b;
        public final byte[] c;

        public b(int i, int i2, byte[] bArr) {
            this.a = i;
            this.b = i2;
            this.c = bArr;
        }
    }

    /* loaded from: classes3.dex */
    public interface c {
        void a(b bVar);
    }

    /* loaded from: classes3.dex */
    public static class d {
        public final a a;
        public final a b;

        public d(a aVar, a aVar2) {
            this.a = aVar;
            this.b = aVar2;
        }
    }

    public oc8(a aVar) {
        this.a = aVar;
    }

    public void a(c cVar) {
        while (true) {
            int[] b2 = b(0);
            int i = b2[0];
            int[] b3 = b(b2[1]);
            int i2 = b3[0];
            int i3 = b3[1];
            if (i >= 0 && i2 >= 0 && this.a.a(i3, i2)) {
                d f = this.a.f(i3).b.f(i2);
                cVar.a(new b(i, i2, f.a.c()));
                this.a = f.b;
            } else {
                return;
            }
        }
    }

    public final int[] b(int i) {
        int i2;
        int e;
        int i3;
        int i4;
        int e2;
        if (this.a.a(i, 1)) {
            int e3 = this.a.e(i) & 255;
            if (e3 < 128) {
                i2 = 1;
            } else if (e3 < 192) {
                i2 = 2;
            } else if (e3 < 224) {
                i2 = 3;
            } else if (e3 < 240) {
                i2 = 4;
            } else {
                i2 = 5;
            }
        } else {
            i2 = 0;
        }
        if (i2 >= 1 && this.a.a(i, i2)) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            int i5 = i + 1;
                            this.a.b(i5);
                            e = ByteBuffer.wrap(this.a.c()).order(ByteOrder.LITTLE_ENDIAN).getInt(i5 - this.a.d());
                            i3 = i + 5;
                        } else {
                            int e4 = this.a.e(i);
                            int i6 = i + 3;
                            i3 = i + 4;
                            i4 = e4 & 15;
                            e2 = ((this.a.e(i + 1) & 255) + (((this.a.e(i + 2) & 255) + ((this.a.e(i6) & 255) * 256)) * 256)) * 16;
                        }
                    } else {
                        int e5 = this.a.e(i);
                        int i7 = i + 2;
                        i3 = i + 3;
                        i4 = e5 & 31;
                        e2 = ((this.a.e(i + 1) & 255) + ((this.a.e(i7) & 255) * 256)) * 32;
                    }
                } else {
                    int i8 = i + 1;
                    int e6 = this.a.e(i);
                    i3 = i + 2;
                    i4 = e6 & 63;
                    e2 = (this.a.e(i8) & 255) * 64;
                }
                e = i4 + e2;
            } else {
                e = this.a.e(i);
                i3 = i + 1;
            }
            return new int[]{e, i3};
        }
        return new int[]{-1, i};
    }
}
