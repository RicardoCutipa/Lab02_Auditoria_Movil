package com.google.android.exoplayer2.mediacodec;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.ads.mraid.SnapAdConstants;
import o.ga4;
import o.ju;
import o.ni8;
import o.ys4;
/* loaded from: classes2.dex */
public final class a {
    public final String a;
    public final String b;
    public final String c;
    public final MediaCodecInfo.CodecCapabilities d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;

    public a(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        boolean z7;
        boolean z8;
        this.a = (String) ju.e(str);
        this.b = str2;
        this.c = str3;
        this.d = codecCapabilities;
        this.h = z;
        this.i = z2;
        this.j = z3;
        this.k = z4;
        boolean z9 = false;
        if (!z5 && codecCapabilities != null && g(codecCapabilities)) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.e = z7;
        if (codecCapabilities != null && r(codecCapabilities)) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.f = z8;
        if (z6 || (codecCapabilities != null && p(codecCapabilities))) {
            z9 = true;
        }
        this.g = z9;
        this.l = ys4.n(str2);
    }

    public static int a(String str, String str2, int i) {
        int i2;
        if (i <= 1 && ((ni8.a < 26 || i <= 0) && !MimeTypes.AUDIO_MPEG.equals(str2) && !MimeTypes.AUDIO_AMR_NB.equals(str2) && !MimeTypes.AUDIO_AMR_WB.equals(str2) && !MimeTypes.AUDIO_AAC.equals(str2) && !MimeTypes.AUDIO_VORBIS.equals(str2) && !MimeTypes.AUDIO_OPUS.equals(str2) && !MimeTypes.AUDIO_RAW.equals(str2) && !MimeTypes.AUDIO_FLAC.equals(str2) && !MimeTypes.AUDIO_ALAW.equals(str2) && !MimeTypes.AUDIO_MLAW.equals(str2) && !MimeTypes.AUDIO_MSGSM.equals(str2))) {
            if (MimeTypes.AUDIO_AC3.equals(str2)) {
                i2 = 6;
            } else if (MimeTypes.AUDIO_E_AC3.equals(str2)) {
                i2 = 16;
            } else {
                i2 = 30;
            }
            ga4.i(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, "AssumedMaxChannelAdjustment: " + str + ", [" + i + " to " + i2 + "]");
            return i2;
        }
        return i;
    }

    public static Point c(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(ni8.l(i, widthAlignment) * widthAlignment, ni8.l(i2, heightAlignment) * heightAlignment);
    }

    public static boolean d(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        Point c = c(videoCapabilities, i, i2);
        int i3 = c.x;
        int i4 = c.y;
        if (d != -1.0d && d >= 1.0d) {
            return videoCapabilities.areSizeAndRateSupported(i3, i4, Math.floor(d));
        }
        return videoCapabilities.isSizeSupported(i3, i4);
    }

    public static final boolean e(String str) {
        if ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(ni8.b)) {
            return false;
        }
        return true;
    }

    public static boolean g(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        if (ni8.a >= 19 && h(codecCapabilities)) {
            return true;
        }
        return false;
    }

    public static boolean h(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    public static boolean p(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        if (ni8.a >= 21 && q(codecCapabilities)) {
            return true;
        }
        return false;
    }

    public static boolean q(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    public static boolean r(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        if (ni8.a >= 21 && s(codecCapabilities)) {
            return true;
        }
        return false;
    }

    public static boolean s(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    public static a w(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return new a(str, str2, str3, codecCapabilities, false, z, z2, z3, z4, z5);
    }

    public static a x(String str) {
        return new a(str, null, null, null, true, false, true, false, false, false);
    }

    public Point b(int i, int i2) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return c(videoCapabilities, i, i2);
    }

    public MediaCodecInfo.CodecProfileLevel[] f() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
            return new MediaCodecInfo.CodecProfileLevel[0];
        }
        return codecProfileLevelArr;
    }

    public boolean i(int i) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            v("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            v("channelCount.aCaps");
            return false;
        } else if (a(this.a, this.b, audioCapabilities.getMaxInputChannelCount()) < i) {
            v("channelCount.support, " + i);
            return false;
        } else {
            return true;
        }
    }

    public boolean j(int i) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            v("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            v("sampleRate.aCaps");
            return false;
        } else if (!audioCapabilities.isSampleRateSupported(i)) {
            v("sampleRate.support, " + i);
            return false;
        } else {
            return true;
        }
    }

    public boolean k(Format format) {
        String e;
        MediaCodecInfo.CodecProfileLevel[] f;
        String str = format.f;
        if (str == null || this.b == null || (e = ys4.e(str)) == null) {
            return true;
        }
        if (!this.b.equals(e)) {
            v("codec.mime " + format.f + ", " + e);
            return false;
        }
        Pair l = MediaCodecUtil.l(format);
        if (l == null) {
            return true;
        }
        int intValue = ((Integer) l.first).intValue();
        int intValue2 = ((Integer) l.second).intValue();
        if (!this.l && intValue != 42) {
            return true;
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : f()) {
            if (codecProfileLevel.profile == intValue && codecProfileLevel.level >= intValue2) {
                return true;
            }
        }
        v("codec.profileLevel, " + format.f + ", " + e);
        return false;
    }

    public boolean l(Format format) {
        int i;
        boolean z = false;
        if (!k(format)) {
            return false;
        }
        if (this.l) {
            int i2 = format.n;
            if (i2 <= 0 || (i = format.f178o) <= 0) {
                return true;
            }
            if (ni8.a >= 21) {
                return t(i2, i, format.p);
            }
            if (i2 * i <= MediaCodecUtil.H()) {
                z = true;
            }
            if (!z) {
                v("legacyFrameSize, " + format.n + SnapAdConstants.KEY_X + format.f178o);
            }
            return z;
        }
        if (ni8.a >= 21) {
            int i3 = format.w;
            if (i3 != -1 && !j(i3)) {
                return false;
            }
            int i4 = format.v;
            if (i4 != -1 && !i(i4)) {
                return false;
            }
        }
        return true;
    }

    public boolean m() {
        if (ni8.a >= 29 && MimeTypes.VIDEO_VP9.equals(this.b)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : f()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean n(Format format) {
        if (this.l) {
            return this.e;
        }
        Pair l = MediaCodecUtil.l(format);
        if (l != null && ((Integer) l.first).intValue() == 42) {
            return true;
        }
        return false;
    }

    public boolean o(Format format, Format format2, boolean z) {
        if (this.l) {
            if (format.i.equals(format2.i) && format.q == format2.q && ((this.e || (format.n == format2.n && format.f178o == format2.f178o)) && ((!z && format2.u == null) || ni8.e(format.u, format2.u)))) {
                return true;
            }
            return false;
        }
        if (MimeTypes.AUDIO_AAC.equals(this.b) && format.i.equals(format2.i) && format.v == format2.v && format.w == format2.w) {
            Pair l = MediaCodecUtil.l(format);
            Pair l2 = MediaCodecUtil.l(format2);
            if (l != null && l2 != null) {
                int intValue = ((Integer) l.first).intValue();
                int intValue2 = ((Integer) l2.first).intValue();
                if (intValue == 42 && intValue2 == 42) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public boolean t(int i, int i2, double d) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            v("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            v("sizeAndRate.vCaps");
            return false;
        } else if (!d(videoCapabilities, i, i2, d)) {
            if (i < i2 && e(this.a) && d(videoCapabilities, i2, i, d)) {
                u("sizeAndRate.rotated, " + i + SnapAdConstants.KEY_X + i2 + SnapAdConstants.KEY_X + d);
                return true;
            }
            v("sizeAndRate.support, " + i + SnapAdConstants.KEY_X + i2 + SnapAdConstants.KEY_X + d);
            return false;
        } else {
            return true;
        }
    }

    public String toString() {
        return this.a;
    }

    public final void u(String str) {
        ga4.b(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, "AssumedSupport [" + str + "] [" + this.a + ", " + this.b + "] [" + ni8.e + "]");
    }

    public final void v(String str) {
        ga4.b(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, "NoSupport [" + str + "] [" + this.a + ", " + this.b + "] [" + ni8.e + "]");
    }
}
