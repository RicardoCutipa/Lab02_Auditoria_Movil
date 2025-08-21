package com.google.android.exoplayer2.audio;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.view.Surface;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.audio.a;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.extractor.pluginlib.models.Format;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import o.ga4;
import o.hh6;
import o.hz;
import o.it5;
import o.jv;
import o.km4;
import o.ni8;
import o.p60;
import o.rt2;
import o.wk4;
import o.yp2;
import o.ys4;
/* loaded from: classes2.dex */
public class f extends MediaCodecRenderer implements wk4 {
    public final Context P0;
    public final a.C0208a Q0;
    public final AudioSink R0;
    public final long[] S0;
    public int T0;
    public boolean U0;
    public boolean V0;
    public boolean W0;
    public MediaFormat X0;
    public Format Y0;
    public long Z0;
    public boolean a1;
    public boolean b1;
    public long c1;
    public int d1;

    /* loaded from: classes2.dex */
    public final class b implements AudioSink.a {
        public b() {
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void onAudioSessionId(int i) {
            f.this.Q0.g(i);
            f.this.V0(i);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void onPositionDiscontinuity() {
            f.this.W0();
            f.this.b1 = true;
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void onUnderrun(int i, long j, long j2) {
            f.this.Q0.h(i, j, j2);
            f.this.X0(i, j, j2);
        }
    }

    public f(Context context, com.google.android.exoplayer2.mediacodec.b bVar, com.google.android.exoplayer2.drm.a aVar, boolean z, boolean z2, Handler handler, com.google.android.exoplayer2.audio.a aVar2, AudioSink audioSink) {
        super(1, bVar, aVar, z, z2, 44100.0f);
        this.P0 = context.getApplicationContext();
        this.R0 = audioSink;
        this.c1 = C.TIME_UNSET;
        this.S0 = new long[10];
        this.Q0 = new a.C0208a(handler, aVar2);
        audioSink.d(new b());
    }

    public static boolean N0(String str) {
        if (ni8.a < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(ni8.c)) {
            String str2 = ni8.b;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                return true;
            }
        }
        return false;
    }

    public static boolean O0(String str) {
        if (ni8.a < 21 && "OMX.SEC.mp3.dec".equals(str) && "samsung".equals(ni8.c)) {
            String str2 = ni8.b;
            if (str2.startsWith("baffin") || str2.startsWith("grand") || str2.startsWith("fortuna") || str2.startsWith("gprimelte") || str2.startsWith("j2y18lte") || str2.startsWith("ms01")) {
                return true;
            }
        }
        return false;
    }

    public static boolean P0() {
        if (ni8.a == 23) {
            String str = ni8.d;
            if ("ZTE B2017G".equals(str) || "AXON 7 mini".equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static int U0(Format format) {
        if (MimeTypes.AUDIO_RAW.equals(format.i)) {
            return format.x;
        }
        return 2;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public int F0(com.google.android.exoplayer2.mediacodec.b bVar, com.google.android.exoplayer2.drm.a aVar, Format format) {
        int i;
        boolean z;
        String str = format.i;
        if (!ys4.l(str)) {
            return hh6.a(0);
        }
        if (ni8.a >= 21) {
            i = 32;
        } else {
            i = 0;
        }
        if (format.l != null && !rt2.class.equals(format.C) && (format.C != null || !p60.w(aVar, format.l))) {
            z = false;
        } else {
            z = true;
        }
        int i2 = 8;
        int i3 = 4;
        if (z && L0(format.v, str) && bVar.getPassthroughDecoderInfo() != null) {
            return hh6.b(4, 8, i);
        }
        if ((MimeTypes.AUDIO_RAW.equals(str) && !this.R0.f(format.v, format.x)) || !this.R0.f(format.v, 2)) {
            return hh6.a(1);
        }
        List V = V(bVar, format, false);
        if (V.isEmpty()) {
            return hh6.a(1);
        }
        if (!z) {
            return hh6.a(2);
        }
        com.google.android.exoplayer2.mediacodec.a aVar2 = (com.google.android.exoplayer2.mediacodec.a) V.get(0);
        boolean l = aVar2.l(format);
        if (l && aVar2.n(format)) {
            i2 = 16;
        }
        if (!l) {
            i3 = 3;
        }
        return hh6.b(i3, i2, i);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void H(com.google.android.exoplayer2.mediacodec.a aVar, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto, float f) {
        String str;
        this.T0 = R0(aVar, format, k());
        this.V0 = N0(aVar.a);
        this.W0 = O0(aVar.a);
        boolean z = aVar.h;
        this.U0 = z;
        if (z) {
            str = MimeTypes.AUDIO_RAW;
        } else {
            str = aVar.c;
        }
        MediaFormat S0 = S0(format, str, this.T0, f);
        mediaCodec.configure(S0, (Surface) null, mediaCrypto, 0);
        if (this.U0) {
            this.X0 = S0;
            S0.setString(Format.Fields.MIME, format.i);
            return;
        }
        this.X0 = null;
    }

    public boolean L0(int i, String str) {
        if (T0(i, str) != 0) {
            return true;
        }
        return false;
    }

    public boolean M0(com.google.android.exoplayer2.Format format, com.google.android.exoplayer2.Format format2) {
        if (ni8.e(format.i, format2.i) && format.v == format2.v && format.w == format2.w && format.x == format2.x && format.Q(format2) && !MimeTypes.AUDIO_OPUS.equals(format.i)) {
            return true;
        }
        return false;
    }

    public final int Q0(com.google.android.exoplayer2.mediacodec.a aVar, com.google.android.exoplayer2.Format format) {
        int i;
        if ("OMX.google.raw.decoder".equals(aVar.a) && (i = ni8.a) < 24 && (i != 23 || !ni8.o0(this.P0))) {
            return -1;
        }
        return format.j;
    }

    public int R0(com.google.android.exoplayer2.mediacodec.a aVar, com.google.android.exoplayer2.Format format, com.google.android.exoplayer2.Format[] formatArr) {
        int Q0 = Q0(aVar, format);
        if (formatArr.length == 1) {
            return Q0;
        }
        for (com.google.android.exoplayer2.Format format2 : formatArr) {
            if (aVar.o(format, format2, false)) {
                Q0 = Math.max(Q0, Q0(aVar, format2));
            }
        }
        return Q0;
    }

    public MediaFormat S0(com.google.android.exoplayer2.Format format, String str, int i, float f) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(Format.Fields.MIME, str);
        mediaFormat.setInteger("channel-count", format.v);
        mediaFormat.setInteger("sample-rate", format.w);
        km4.e(mediaFormat, format.k);
        km4.d(mediaFormat, "max-input-size", i);
        int i2 = ni8.a;
        if (i2 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f != -1.0f && !P0()) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (i2 <= 28 && "audio/ac4".equals(format.i)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        return mediaFormat;
    }

    public int T0(int i, String str) {
        if (MimeTypes.AUDIO_E_AC3_JOC.equals(str)) {
            if (this.R0.f(-1, 18)) {
                return ys4.d(MimeTypes.AUDIO_E_AC3_JOC);
            }
            str = MimeTypes.AUDIO_E_AC3;
        }
        int d = ys4.d(str);
        if (this.R0.f(i, d)) {
            return d;
        }
        return 0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public float U(float f, com.google.android.exoplayer2.Format format, com.google.android.exoplayer2.Format[] formatArr) {
        int i = -1;
        for (com.google.android.exoplayer2.Format format2 : formatArr) {
            int i2 = format2.w;
            if (i2 != -1) {
                i = Math.max(i, i2);
            }
        }
        if (i == -1) {
            return -1.0f;
        }
        return f * i;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public List V(com.google.android.exoplayer2.mediacodec.b bVar, com.google.android.exoplayer2.Format format, boolean z) {
        com.google.android.exoplayer2.mediacodec.a passthroughDecoderInfo;
        String str = format.i;
        if (str == null) {
            return Collections.emptyList();
        }
        if (L0(format.v, str) && (passthroughDecoderInfo = bVar.getPassthroughDecoderInfo()) != null) {
            return Collections.singletonList(passthroughDecoderInfo);
        }
        List p = MediaCodecUtil.p(bVar.a(str, z, false), format);
        if (MimeTypes.AUDIO_E_AC3_JOC.equals(str)) {
            ArrayList arrayList = new ArrayList(p);
            arrayList.addAll(bVar.a(MimeTypes.AUDIO_E_AC3, z, false));
            p = arrayList;
        }
        return Collections.unmodifiableList(p);
    }

    public void V0(int i) {
    }

    public void W0() {
    }

    public void X0(int i, long j, long j2) {
    }

    public final void Y0() {
        long currentPositionUs = this.R0.getCurrentPositionUs(isEnded());
        if (currentPositionUs != Long.MIN_VALUE) {
            if (!this.b1) {
                currentPositionUs = Math.max(this.Z0, currentPositionUs);
            }
            this.Z0 = currentPositionUs;
            this.b1 = false;
        }
    }

    @Override // o.wk4
    public void b(it5 it5Var) {
        this.R0.b(it5Var);
    }

    @Override // o.wk4
    public it5 getPlaybackParameters() {
        return this.R0.getPlaybackParameters();
    }

    @Override // o.wk4
    public long getPositionUs() {
        if (getState() == 2) {
            Y0();
        }
        return this.Z0;
    }

    @Override // o.p60, com.google.android.exoplayer2.i.b
    public void handleMessage(int i, Object obj) {
        if (i != 2) {
            if (i != 3) {
                if (i != 5) {
                    super.handleMessage(i, obj);
                    return;
                }
                this.R0.e((hz) obj);
                return;
            }
            this.R0.c((jv) obj);
            return;
        }
        this.R0.setVolume(((Float) obj).floatValue());
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.Renderer
    public boolean isEnded() {
        if (super.isEnded() && this.R0.isEnded()) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.Renderer
    public boolean isReady() {
        if (!this.R0.hasPendingData() && !super.isReady()) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void j0(String str, long j, long j2) {
        this.Q0.i(str, j, j2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void k0(yp2 yp2Var) {
        super.k0(yp2Var);
        com.google.android.exoplayer2.Format format = yp2Var.c;
        this.Y0 = format;
        this.Q0.l(format);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void l0(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        int U0;
        int i;
        int[] iArr;
        int i2;
        MediaFormat mediaFormat2 = this.X0;
        if (mediaFormat2 != null) {
            i = T0(mediaFormat2.getInteger("channel-count"), mediaFormat2.getString(Format.Fields.MIME));
            mediaFormat = mediaFormat2;
        } else {
            if (mediaFormat.containsKey("v-bits-per-sample")) {
                U0 = ni8.T(mediaFormat.getInteger("v-bits-per-sample"));
            } else {
                U0 = U0(this.Y0);
            }
            i = U0;
        }
        int integer = mediaFormat.getInteger("channel-count");
        int integer2 = mediaFormat.getInteger("sample-rate");
        if (this.V0 && integer == 6 && (i2 = this.Y0.v) < 6) {
            iArr = new int[i2];
            for (int i3 = 0; i3 < this.Y0.v; i3++) {
                iArr[i3] = i3;
            }
        } else {
            iArr = null;
        }
        int[] iArr2 = iArr;
        try {
            AudioSink audioSink = this.R0;
            com.google.android.exoplayer2.Format format = this.Y0;
            audioSink.configure(i, integer, integer2, 0, iArr2, format.y, format.z);
        } catch (AudioSink.ConfigurationException e) {
            throw g(e, this.Y0);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void m0(long j) {
        while (this.d1 != 0 && j >= this.S0[0]) {
            this.R0.handleDiscontinuity();
            int i = this.d1 - 1;
            this.d1 = i;
            long[] jArr = this.S0;
            System.arraycopy(jArr, 1, jArr, 0, i);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, o.p60
    public void n() {
        try {
            this.c1 = C.TIME_UNSET;
            this.d1 = 0;
            this.R0.flush();
            try {
                super.n();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.n();
                throw th;
            } finally {
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void n0(DecoderInputBuffer decoderInputBuffer) {
        if (this.a1 && !decoderInputBuffer.g()) {
            if (Math.abs(decoderInputBuffer.e - this.Z0) > 500000) {
                this.Z0 = decoderInputBuffer.e;
            }
            this.a1 = false;
        }
        this.c1 = Math.max(decoderInputBuffer.e, this.c1);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, o.p60
    public void o(boolean z) {
        super.o(z);
        this.Q0.k(this.N0);
        int i = h().a;
        if (i != 0) {
            this.R0.enableTunnelingV21(i);
        } else {
            this.R0.disableTunneling();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, o.p60
    public void p(long j, boolean z) {
        super.p(j, z);
        this.R0.flush();
        this.Z0 = j;
        this.a1 = true;
        this.b1 = true;
        this.c1 = C.TIME_UNSET;
        this.d1 = 0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public boolean p0(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z, boolean z2, com.google.android.exoplayer2.Format format) {
        if (this.W0 && j3 == 0 && (i2 & 4) != 0) {
            long j4 = this.c1;
            if (j4 != C.TIME_UNSET) {
                j3 = j4;
            }
        }
        if (this.U0 && (i2 & 2) != 0) {
            mediaCodec.releaseOutputBuffer(i, false);
            return true;
        } else if (z) {
            mediaCodec.releaseOutputBuffer(i, false);
            this.N0.f++;
            this.R0.handleDiscontinuity();
            return true;
        } else {
            try {
                if (!this.R0.handleBuffer(byteBuffer, j3)) {
                    return false;
                }
                mediaCodec.releaseOutputBuffer(i, false);
                this.N0.e++;
                return true;
            } catch (AudioSink.InitializationException | AudioSink.WriteException e) {
                throw g(e, this.Y0);
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, o.p60
    public void q() {
        try {
            super.q();
        } finally {
            this.R0.reset();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, o.p60
    public void r() {
        super.r();
        this.R0.play();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, o.p60
    public void s() {
        Y0();
        this.R0.pause();
        super.s();
    }

    @Override // o.p60
    public void t(com.google.android.exoplayer2.Format[] formatArr, long j) {
        super.t(formatArr, j);
        if (this.c1 != C.TIME_UNSET) {
            int i = this.d1;
            if (i == this.S0.length) {
                ga4.i("MediaCodecAudioRenderer", "Too many stream changes, so dropping change at " + this.S0[this.d1 - 1]);
            } else {
                this.d1 = i + 1;
            }
            this.S0[this.d1 - 1] = this.c1;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void v0() {
        try {
            this.R0.playToEndOfStream();
        } catch (AudioSink.WriteException e) {
            throw g(e, this.Y0);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public int x(MediaCodec mediaCodec, com.google.android.exoplayer2.mediacodec.a aVar, com.google.android.exoplayer2.Format format, com.google.android.exoplayer2.Format format2) {
        if (Q0(aVar, format2) <= this.T0 && format.y == 0 && format.z == 0 && format2.y == 0 && format2.z == 0) {
            if (aVar.o(format, format2, true)) {
                return 3;
            }
            if (M0(format, format2)) {
                return 1;
            }
        }
        return 0;
    }

    @Override // o.p60, com.google.android.exoplayer2.Renderer
    public wk4 getMediaClock() {
        return this;
    }
}
