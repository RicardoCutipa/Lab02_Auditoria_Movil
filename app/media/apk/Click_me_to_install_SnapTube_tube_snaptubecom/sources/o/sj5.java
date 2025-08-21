package o;

import com.google.android.exoplayer2.Format;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import o.qp7;
/* loaded from: classes2.dex */
public final class sj5 extends qp7 {

    /* renamed from: o  reason: collision with root package name */
    public static final byte[] f653o = {79, 112, 117, 115, 72, 101, 97, 100};
    public boolean n;

    public static boolean n(em5 em5Var) {
        int a = em5Var.a();
        byte[] bArr = f653o;
        if (a < bArr.length) {
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        em5Var.h(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // o.qp7
    public long e(em5 em5Var) {
        return b(l(em5Var.a));
    }

    @Override // o.qp7
    public boolean h(em5 em5Var, long j, qp7.b bVar) {
        boolean z = true;
        if (!this.n) {
            byte[] copyOf = Arrays.copyOf(em5Var.a, em5Var.d());
            int i = copyOf[9] & 255;
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(copyOf);
            m(arrayList, ((copyOf[11] & 255) << 8) | (copyOf[10] & 255));
            m(arrayList, 3840);
            bVar.a = Format.B(null, MimeTypes.AUDIO_OPUS, null, -1, -1, i, 48000, arrayList, null, 0, null);
            this.n = true;
            return true;
        }
        if (em5Var.k() != 1332770163) {
            z = false;
        }
        em5Var.M(0);
        return z;
    }

    @Override // o.qp7
    public void j(boolean z) {
        super.j(z);
        if (z) {
            this.n = false;
        }
    }

    public final long l(byte[] bArr) {
        int i;
        int i2;
        byte b = bArr[0];
        int i3 = b & 255;
        int i4 = b & 3;
        if (i4 != 0) {
            i = 2;
            if (i4 != 1 && i4 != 2) {
                i = bArr[1] & 63;
            }
        } else {
            i = 1;
        }
        int i5 = i3 >> 3;
        int i6 = i5 & 3;
        if (i5 >= 16) {
            i2 = DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS << i6;
        } else if (i5 >= 12) {
            i2 = 10000 << (i5 & 1);
        } else if (i6 == 3) {
            i2 = MBridgeCommon.DEFAULT_LOAD_TIMEOUT;
        } else {
            i2 = 10000 << i6;
        }
        return i * i2;
    }

    public final void m(List list, int i) {
        list.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong((i * 1000000000) / 48000).array());
    }
}
