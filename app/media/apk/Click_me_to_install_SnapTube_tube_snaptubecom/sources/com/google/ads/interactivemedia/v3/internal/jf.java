package com.google.ads.interactivemedia.v3.internal;

import android.annotation.TargetApi;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Log;
import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.ads.mraid.SnapAdConstants;
/* loaded from: classes2.dex */
public final class jf {
    public final String a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    private final MediaCodecInfo.CodecCapabilities f;
    private final boolean g;
    private final boolean h;

    private jf(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        this.a = (String) qi.a(str);
        this.b = str2;
        this.f = codecCapabilities;
        this.e = z;
        boolean z6 = false;
        if (!z2 && codecCapabilities != null && vf.a >= 19 && codecCapabilities.isFeatureSupported("adaptive-playback")) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.g = z4;
        if (codecCapabilities != null && vf.a >= 21 && codecCapabilities.isFeatureSupported("tunneled-playback")) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.c = z5;
        if (z3 || (codecCapabilities != null && vf.a >= 21 && codecCapabilities.isFeatureSupported("secure-playback"))) {
            z6 = true;
        }
        this.d = z6;
        this.h = un.b(str2);
    }

    public static jf a(String str) {
        return new jf(str, null, null, true, false, false);
    }

    public final boolean b(bs bsVar) {
        if (this.h) {
            return this.g;
        }
        Pair<Integer, Integer> a = jl.a(bsVar.e);
        return a != null && ((Integer) a.first).intValue() == 42;
    }

    public final String toString() {
        return this.a;
    }

    public static jf a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2) {
        return new jf(str, str2, codecCapabilities, false, z, z2);
    }

    public final MediaCodecInfo.CodecProfileLevel[] a() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    public final boolean a(bs bsVar) throws jm {
        int i;
        int i2;
        String f;
        MediaCodecInfo.CodecProfileLevel[] a;
        String str = bsVar.e;
        if (str != null && this.b != null && (f = un.f(str)) != null) {
            if (!this.b.equals(f)) {
                StringBuilder sb = new StringBuilder(str.length() + 13 + f.length());
                sb.append("codec.mime ");
                sb.append(str);
                sb.append(", ");
                sb.append(f);
                b(sb.toString());
            } else {
                Pair<Integer, Integer> a2 = jl.a(str);
                if (a2 != null) {
                    int intValue = ((Integer) a2.first).intValue();
                    int intValue2 = ((Integer) a2.second).intValue();
                    if (this.h || intValue == 42) {
                        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : a()) {
                            if (codecProfileLevel.profile != intValue || codecProfileLevel.level < intValue2) {
                            }
                        }
                        StringBuilder sb2 = new StringBuilder(str.length() + 22 + f.length());
                        sb2.append("codec.profileLevel, ");
                        sb2.append(str);
                        sb2.append(", ");
                        sb2.append(f);
                        b(sb2.toString());
                    }
                }
            }
            return false;
        }
        if (this.h) {
            int i3 = bsVar.m;
            if (i3 <= 0 || (i2 = bsVar.n) <= 0) {
                return true;
            }
            if (vf.a >= 21) {
                return a(i3, i2, bsVar.f133o);
            }
            boolean z = i3 * i2 <= jl.b();
            if (!z) {
                int i4 = bsVar.m;
                int i5 = bsVar.n;
                StringBuilder sb3 = new StringBuilder(40);
                sb3.append("legacyFrameSize, ");
                sb3.append(i4);
                sb3.append(SnapAdConstants.KEY_X);
                sb3.append(i5);
                b(sb3.toString());
            }
            return z;
        }
        int i6 = vf.a;
        if (i6 >= 21) {
            int i7 = bsVar.t;
            if (i7 != -1) {
                MediaCodecInfo.CodecCapabilities codecCapabilities = this.f;
                if (codecCapabilities == null) {
                    b("sampleRate.caps");
                } else {
                    MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                    if (audioCapabilities == null) {
                        b("sampleRate.aCaps");
                    } else if (!audioCapabilities.isSampleRateSupported(i7)) {
                        StringBuilder sb4 = new StringBuilder(31);
                        sb4.append("sampleRate.support, ");
                        sb4.append(i7);
                        b(sb4.toString());
                    }
                }
                return false;
            }
            int i8 = bsVar.s;
            if (i8 != -1) {
                MediaCodecInfo.CodecCapabilities codecCapabilities2 = this.f;
                if (codecCapabilities2 == null) {
                    b("channelCount.caps");
                } else {
                    MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities2.getAudioCapabilities();
                    if (audioCapabilities2 == null) {
                        b("channelCount.aCaps");
                    } else {
                        String str2 = this.a;
                        String str3 = this.b;
                        int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                        if (maxInputChannelCount <= 1 && ((i6 < 26 || maxInputChannelCount <= 0) && !MimeTypes.AUDIO_MPEG.equals(str3) && !MimeTypes.AUDIO_AMR_NB.equals(str3) && !MimeTypes.AUDIO_AMR_WB.equals(str3) && !MimeTypes.AUDIO_AAC.equals(str3) && !MimeTypes.AUDIO_VORBIS.equals(str3) && !MimeTypes.AUDIO_OPUS.equals(str3) && !MimeTypes.AUDIO_RAW.equals(str3) && !MimeTypes.AUDIO_FLAC.equals(str3) && !MimeTypes.AUDIO_ALAW.equals(str3) && !MimeTypes.AUDIO_MLAW.equals(str3) && !MimeTypes.AUDIO_MSGSM.equals(str3))) {
                            if (MimeTypes.AUDIO_AC3.equals(str3)) {
                                i = 6;
                            } else {
                                i = MimeTypes.AUDIO_E_AC3.equals(str3) ? 16 : 30;
                            }
                            StringBuilder sb5 = new StringBuilder(String.valueOf(str2).length() + 59);
                            sb5.append("AssumedMaxChannelAdjustment: ");
                            sb5.append(str2);
                            sb5.append(", [");
                            sb5.append(maxInputChannelCount);
                            sb5.append(" to ");
                            sb5.append(i);
                            sb5.append("]");
                            Log.w(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, sb5.toString());
                            maxInputChannelCount = i;
                        }
                        if (maxInputChannelCount < i8) {
                            StringBuilder sb6 = new StringBuilder(33);
                            sb6.append("channelCount.support, ");
                            sb6.append(i8);
                            b(sb6.toString());
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    private final void b(String str) {
        String str2 = this.a;
        String str3 = this.b;
        String str4 = vf.e;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 20 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length());
        sb.append("NoSupport [");
        sb.append(str);
        sb.append("] [");
        sb.append(str2);
        sb.append(", ");
        sb.append(str3);
        sb.append("] [");
        sb.append(str4);
        sb.append("]");
        Log.d(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, sb.toString());
    }

    public final boolean a(bs bsVar, bs bsVar2, boolean z) {
        if (this.h) {
            return bsVar.h.equals(bsVar2.h) && bsVar.p == bsVar2.p && (this.g || (bsVar.m == bsVar2.m && bsVar.n == bsVar2.n)) && ((!z && bsVar2.r == null) || vf.a(bsVar.r, bsVar2.r));
        }
        if (MimeTypes.AUDIO_AAC.equals(this.b) && bsVar.h.equals(bsVar2.h) && bsVar.s == bsVar2.s && bsVar.t == bsVar2.t) {
            Pair<Integer, Integer> a = jl.a(bsVar.e);
            Pair<Integer, Integer> a2 = jl.a(bsVar2.e);
            if (a != null && a2 != null) {
                int intValue = ((Integer) a.first).intValue();
                int intValue2 = ((Integer) a2.first).intValue();
                if (intValue == 42 && intValue2 == 42) {
                    return true;
                }
            }
        }
        return false;
    }

    @TargetApi(21)
    public final boolean a(int i, int i2, double d) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f;
        if (codecCapabilities == null) {
            b("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            b("sizeAndRate.vCaps");
            return false;
        } else if (a(videoCapabilities, i, i2, d)) {
            return true;
        } else {
            if (i < i2 && a(videoCapabilities, i2, i, d)) {
                StringBuilder sb = new StringBuilder(69);
                sb.append("sizeAndRate.rotated, ");
                sb.append(i);
                sb.append(SnapAdConstants.KEY_X);
                sb.append(i2);
                sb.append(SnapAdConstants.KEY_X);
                sb.append(d);
                String sb2 = sb.toString();
                String str = this.a;
                String str2 = this.b;
                String str3 = vf.e;
                StringBuilder sb3 = new StringBuilder(String.valueOf(sb2).length() + 25 + String.valueOf(str).length() + String.valueOf(str2).length() + String.valueOf(str3).length());
                sb3.append("AssumedSupport [");
                sb3.append(sb2);
                sb3.append("] [");
                sb3.append(str);
                sb3.append(", ");
                sb3.append(str2);
                sb3.append("] [");
                sb3.append(str3);
                sb3.append("]");
                Log.d(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, sb3.toString());
                return true;
            }
            StringBuilder sb4 = new StringBuilder(69);
            sb4.append("sizeAndRate.support, ");
            sb4.append(i);
            sb4.append(SnapAdConstants.KEY_X);
            sb4.append(i2);
            sb4.append(SnapAdConstants.KEY_X);
            sb4.append(d);
            b(sb4.toString());
            return false;
        }
    }

    @TargetApi(21)
    public final Point a(int i, int i2) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f;
        if (codecCapabilities == null) {
            b("align.caps");
            return null;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            b("align.vCaps");
            return null;
        }
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(vf.a(i, widthAlignment) * widthAlignment, vf.a(i2, heightAlignment) * heightAlignment);
    }

    @TargetApi(21)
    private static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        if (d != -1.0d && d > 0.0d) {
            return videoCapabilities.areSizeAndRateSupported(i, i2, d);
        }
        return videoCapabilities.isSizeSupported(i, i2);
    }
}
