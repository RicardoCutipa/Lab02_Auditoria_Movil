package o;

import androidx.fragment.app.FragmentTransaction;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.nio.ByteBuffer;
/* loaded from: classes3.dex */
public class vb8 {
    public no0 a;

    /* loaded from: classes3.dex */
    public interface a {
        void a(jm5 jm5Var);
    }

    /* loaded from: classes3.dex */
    public static class b {
        public final int a;
        public final int b;

        public b(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    public vb8(no0 no0Var) {
        this.a = no0Var;
    }

    public void a(a aVar) {
        while (true) {
            b b2 = b(0);
            int i = b2.a;
            b b3 = b(b2.b);
            int i2 = b3.a;
            int i3 = b3.b;
            if (i >= 0 && i2 >= 0 && this.a.a(i3, i2)) {
                aVar.a(new jm5(i, i2, this.a.d(i3, i2)));
                int i4 = i3 + i2;
                this.a = new no0(this.a.d(i4, this.a.c() - i4));
            } else {
                return;
            }
        }
    }

    public final b b(int i) {
        int i2;
        int b2;
        int b3;
        int b4;
        int i3 = 0;
        if (this.a.a(i, 1)) {
            int b5 = this.a.b(i);
            if (b5 < 128) {
                i2 = 1;
            } else if (b5 < 192) {
                i2 = 2;
            } else if (b5 < 224) {
                i2 = 3;
            } else if (b5 < 240) {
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
                            b2 = 0;
                            while (i3 < 5) {
                                b2 = (b2 << 8) | this.a.b(i);
                                i3++;
                                i++;
                            }
                        } else {
                            int i4 = i + 3;
                            b3 = (this.a.b(i) & 15) + (this.a.b(i + 1) * 16) + (this.a.b(i + 2) * 4096);
                            i += 4;
                            b4 = this.a.b(i4) * ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        }
                    } else {
                        int i5 = i + 2;
                        b3 = (this.a.b(i) & 31) + (this.a.b(i + 1) * 32);
                        i += 3;
                        b4 = this.a.b(i5) * FragmentTransaction.TRANSIT_EXIT_MASK;
                    }
                } else {
                    int i6 = i + 1;
                    b3 = this.a.b(i) & 63;
                    i += 2;
                    b4 = this.a.b(i6) * 64;
                }
                b2 = b3 + b4;
            } else {
                b2 = this.a.b(i);
                i++;
            }
            return new b(b2, i);
        }
        return new b(-1, i);
    }

    public vb8(byte[] bArr) {
        this(new no0(ByteBuffer.wrap(bArr)));
    }
}
