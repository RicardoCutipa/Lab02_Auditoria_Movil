package o;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
/* loaded from: classes2.dex */
public class pg0 extends p60 {
    public final DecoderInputBuffer l;
    public final em5 m;
    public long n;

    /* renamed from: o  reason: collision with root package name */
    public og0 f631o;
    public long p;

    public pg0() {
        super(5);
        this.l = new DecoderInputBuffer(1);
        this.m = new em5();
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    public int a(Format format) {
        if (MimeTypes.APPLICATION_CAMERA_MOTION.equals(format.i)) {
            return hh6.a(4);
        }
        return hh6.a(0);
    }

    @Override // o.p60, com.google.android.exoplayer2.i.b
    public void handleMessage(int i, Object obj) {
        if (i == 7) {
            this.f631o = (og0) obj;
        } else {
            super.handleMessage(i, obj);
        }
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isEnded() {
        return hasReadStreamToEnd();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isReady() {
        return true;
    }

    @Override // o.p60
    public void n() {
        y();
    }

    @Override // o.p60
    public void p(long j, boolean z) {
        y();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public void render(long j, long j2) {
        float[] x;
        while (!hasReadStreamToEnd() && this.p < 100000 + j) {
            this.l.b();
            if (u(i(), this.l, false) == -4 && !this.l.h()) {
                this.l.m();
                DecoderInputBuffer decoderInputBuffer = this.l;
                this.p = decoderInputBuffer.e;
                if (this.f631o != null && (x = x((ByteBuffer) ni8.j(decoderInputBuffer.c))) != null) {
                    ((og0) ni8.j(this.f631o)).d(this.p - this.n, x);
                }
            } else {
                return;
            }
        }
    }

    @Override // o.p60
    public void t(Format[] formatArr, long j) {
        this.n = j;
    }

    public final float[] x(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.m.K(byteBuffer.array(), byteBuffer.limit());
        this.m.M(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i = 0; i < 3; i++) {
            fArr[i] = Float.intBitsToFloat(this.m.n());
        }
        return fArr;
    }

    public final void y() {
        this.p = 0L;
        og0 og0Var = this.f631o;
        if (og0Var != null) {
            og0Var.h();
        }
    }
}
