package com.google.ads.interactivemedia.v3.internal;

import android.os.Handler;
import android.util.Log;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class os implements gc {
    final /* synthetic */ op a;
    private final mq b;
    private final bu c = new bu();
    private final ex d = new ex();

    public os(op opVar, mq mqVar) {
        this.a = opVar;
        this.b = mqVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.gc
    public final void a(bs bsVar) {
        this.b.a(bsVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.gc
    public final int a(fr frVar, int i, boolean z) throws IOException, InterruptedException {
        return this.b.a(frVar, i, z);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.gc
    public final void a(ut utVar, int i) {
        this.b.a(utVar, i);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.gc
    public final void a(long j, int i, int i2, int i3, gd gdVar) {
        ex exVar;
        long b;
        Handler handler;
        Handler handler2;
        this.b.a(j, i, i2, i3, gdVar);
        while (this.b.d()) {
            this.d.a();
            if (this.b.a(this.c, this.d, false, false, 0L) == -4) {
                this.d.g();
                exVar = this.d;
            } else {
                exVar = null;
            }
            if (exVar != null) {
                long j2 = exVar.c;
                ByteBuffer byteBuffer = exVar.b;
                byte[] array = byteBuffer.array();
                int limit = byteBuffer.limit();
                ut utVar = new ut(array, limit);
                String str = (String) qi.a(utVar.r());
                String str2 = (String) qi.a(utVar.r());
                long j3 = utVar.j();
                long j4 = utVar.j();
                if (j4 != 0) {
                    StringBuilder sb = new StringBuilder(63);
                    sb.append("Ignoring non-zero presentation_time_delta: ");
                    sb.append(j4);
                    Log.w("EventMessageDecoder", sb.toString());
                }
                ju juVar = (ju) new js(new ju(str, str2, vf.c(utVar.j(), 1000L, j3), utVar.j(), Arrays.copyOfRange(array, utVar.d(), limit))).a(0);
                String str3 = juVar.a;
                String str4 = juVar.b;
                if ("urn:mpeg:dash:event:2012".equals(str3) && ("1".equals(str4) || MBridgeConstans.API_REUQEST_CATEGORY_APP.equals(str4) || "3".equals(str4))) {
                    b = op.b(juVar);
                    if (b != C.TIME_UNSET) {
                        oq oqVar = new oq(j2, b);
                        handler = this.a.d;
                        handler2 = this.a.d;
                        handler.sendMessage(handler2.obtainMessage(1, oqVar));
                    }
                }
            }
        }
        this.b.m();
    }

    public final void a() {
        this.b.a();
    }
}
