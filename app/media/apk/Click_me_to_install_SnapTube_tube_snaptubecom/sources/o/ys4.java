package o;

import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import org.mozilla.javascript.Context;
/* loaded from: classes2.dex */
public abstract class ys4 {
    public static final ArrayList a = new ArrayList();

    public static boolean a(String str) {
        if (str == null) {
            return false;
        }
        char c = 65535;
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals(MimeTypes.AUDIO_E_AC3_JOC)) {
                    c = 0;
                    break;
                }
                break;
            case -432837260:
                if (str.equals(MimeTypes.AUDIO_MPEG_L1)) {
                    c = 1;
                    break;
                }
                break;
            case -432837259:
                if (str.equals(MimeTypes.AUDIO_MPEG_L2)) {
                    c = 2;
                    break;
                }
                break;
            case 187078296:
                if (str.equals(MimeTypes.AUDIO_AC3)) {
                    c = 3;
                    break;
                }
                break;
            case 187094639:
                if (str.equals(MimeTypes.AUDIO_RAW)) {
                    c = 4;
                    break;
                }
                break;
            case 1504578661:
                if (str.equals(MimeTypes.AUDIO_E_AC3)) {
                    c = 5;
                    break;
                }
                break;
            case 1504619009:
                if (str.equals(MimeTypes.AUDIO_FLAC)) {
                    c = 6;
                    break;
                }
                break;
            case 1504831518:
                if (str.equals(MimeTypes.AUDIO_MPEG)) {
                    c = 7;
                    break;
                }
                break;
            case 1504891608:
                if (str.equals(MimeTypes.AUDIO_OPUS)) {
                    c = '\b';
                    break;
                }
                break;
            case 1903231877:
                if (str.equals(MimeTypes.AUDIO_ALAW)) {
                    c = '\t';
                    break;
                }
                break;
            case 1903589369:
                if (str.equals(MimeTypes.AUDIO_MLAW)) {
                    c = '\n';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case '\b':
            case '\t':
            case '\n':
                return true;
            default:
                return false;
        }
    }

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : ni8.L0(str)) {
            String e = e(str2);
            if (e != null && l(e)) {
                return e;
            }
        }
        return null;
    }

    public static String c(String str) {
        ArrayList arrayList = a;
        if (arrayList.size() <= 0) {
            return null;
        }
        j58.a(arrayList.get(0));
        throw null;
    }

    public static int d(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals(MimeTypes.AUDIO_E_AC3_JOC)) {
                    c = 0;
                    break;
                }
                break;
            case -1095064472:
                if (str.equals(MimeTypes.AUDIO_DTS)) {
                    c = 1;
                    break;
                }
                break;
            case 187078296:
                if (str.equals(MimeTypes.AUDIO_AC3)) {
                    c = 2;
                    break;
                }
                break;
            case 187078297:
                if (str.equals("audio/ac4")) {
                    c = 3;
                    break;
                }
                break;
            case 1504578661:
                if (str.equals(MimeTypes.AUDIO_E_AC3)) {
                    c = 4;
                    break;
                }
                break;
            case 1504831518:
                if (str.equals(MimeTypes.AUDIO_MPEG)) {
                    c = 5;
                    break;
                }
                break;
            case 1505942594:
                if (str.equals(MimeTypes.AUDIO_DTS_HD)) {
                    c = 6;
                    break;
                }
                break;
            case 1556697186:
                if (str.equals(MimeTypes.AUDIO_TRUEHD)) {
                    c = 7;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 18;
            case 1:
                return 7;
            case 2:
                return 5;
            case 3:
                return 17;
            case 4:
                return 6;
            case 5:
                return 9;
            case 6:
                return 8;
            case 7:
                return 14;
            default:
                return 0;
        }
    }

    public static String e(String str) {
        String str2 = null;
        if (str == null) {
            return null;
        }
        String Q0 = ni8.Q0(str.trim());
        if (!Q0.startsWith("avc1") && !Q0.startsWith("avc3")) {
            if (!Q0.startsWith("hev1") && !Q0.startsWith("hvc1")) {
                if (!Q0.startsWith("dvav") && !Q0.startsWith("dva1") && !Q0.startsWith("dvhe") && !Q0.startsWith("dvh1")) {
                    if (Q0.startsWith("av01")) {
                        return "video/av01";
                    }
                    if (!Q0.startsWith("vp9") && !Q0.startsWith("vp09")) {
                        if (!Q0.startsWith("vp8") && !Q0.startsWith("vp08")) {
                            if (Q0.startsWith("mp4a")) {
                                if (Q0.startsWith("mp4a.")) {
                                    String substring = Q0.substring(5);
                                    if (substring.length() >= 2) {
                                        try {
                                            str2 = f(Integer.parseInt(ni8.S0(substring.substring(0, 2)), 16));
                                        } catch (NumberFormatException unused) {
                                        }
                                    }
                                }
                                if (str2 == null) {
                                    return MimeTypes.AUDIO_AAC;
                                }
                                return str2;
                            } else if (!Q0.startsWith("ac-3") && !Q0.startsWith("dac3")) {
                                if (!Q0.startsWith("ec-3") && !Q0.startsWith("dec3")) {
                                    if (Q0.startsWith("ec+3")) {
                                        return MimeTypes.AUDIO_E_AC3_JOC;
                                    }
                                    if (!Q0.startsWith("ac-4") && !Q0.startsWith("dac4")) {
                                        if (!Q0.startsWith("dtsc") && !Q0.startsWith("dtse")) {
                                            if (!Q0.startsWith("dtsh") && !Q0.startsWith("dtsl")) {
                                                if (Q0.startsWith("opus")) {
                                                    return MimeTypes.AUDIO_OPUS;
                                                }
                                                if (Q0.startsWith("vorbis")) {
                                                    return MimeTypes.AUDIO_VORBIS;
                                                }
                                                if (Q0.startsWith("flac")) {
                                                    return MimeTypes.AUDIO_FLAC;
                                                }
                                                if (Q0.startsWith("stpp")) {
                                                    return MimeTypes.APPLICATION_TTML;
                                                }
                                                if (Q0.startsWith("wvtt")) {
                                                    return MimeTypes.TEXT_VTT;
                                                }
                                                return c(Q0);
                                            }
                                            return MimeTypes.AUDIO_DTS_HD;
                                        }
                                        return MimeTypes.AUDIO_DTS;
                                    }
                                    return "audio/ac4";
                                }
                                return MimeTypes.AUDIO_E_AC3;
                            } else {
                                return MimeTypes.AUDIO_AC3;
                            }
                        }
                        return MimeTypes.VIDEO_VP8;
                    }
                    return MimeTypes.VIDEO_VP9;
                }
                return "video/dolby-vision";
            }
            return MimeTypes.VIDEO_H265;
        }
        return MimeTypes.VIDEO_H264;
    }

    public static String f(int i) {
        if (i != 32) {
            if (i != 33) {
                if (i != 35) {
                    if (i != 64) {
                        if (i != 163) {
                            if (i != 177) {
                                if (i != 165) {
                                    if (i != 166) {
                                        switch (i) {
                                            case 96:
                                            case 97:
                                            case 98:
                                            case 99:
                                            case 100:
                                            case 101:
                                                return MimeTypes.VIDEO_MPEG2;
                                            case 102:
                                            case 103:
                                            case 104:
                                                return MimeTypes.AUDIO_AAC;
                                            case 105:
                                            case 107:
                                                return MimeTypes.AUDIO_MPEG;
                                            case 106:
                                                return MimeTypes.VIDEO_MPEG;
                                            default:
                                                switch (i) {
                                                    case 169:
                                                    case 172:
                                                        return MimeTypes.AUDIO_DTS;
                                                    case Context.VERSION_1_7 /* 170 */:
                                                    case 171:
                                                        return MimeTypes.AUDIO_DTS_HD;
                                                    case 173:
                                                        return MimeTypes.AUDIO_OPUS;
                                                    case 174:
                                                        return "audio/ac4";
                                                    default:
                                                        return null;
                                                }
                                        }
                                    }
                                    return MimeTypes.AUDIO_E_AC3;
                                }
                                return MimeTypes.AUDIO_AC3;
                            }
                            return MimeTypes.VIDEO_VP9;
                        }
                        return MimeTypes.VIDEO_VC1;
                    }
                    return MimeTypes.AUDIO_AAC;
                }
                return MimeTypes.VIDEO_H265;
            }
            return MimeTypes.VIDEO_H264;
        }
        return MimeTypes.VIDEO_MP4V;
    }

    public static String g(String str) {
        int indexOf;
        if (str == null || (indexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, indexOf);
    }

    public static int h(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (l(str)) {
            return 1;
        }
        if (n(str)) {
            return 2;
        }
        if (!m(str) && !MimeTypes.APPLICATION_CEA608.equals(str) && !MimeTypes.APPLICATION_CEA708.equals(str) && !MimeTypes.APPLICATION_MP4CEA608.equals(str) && !MimeTypes.APPLICATION_SUBRIP.equals(str) && !MimeTypes.APPLICATION_TTML.equals(str) && !MimeTypes.APPLICATION_TX3G.equals(str) && !MimeTypes.APPLICATION_MP4VTT.equals(str) && !MimeTypes.APPLICATION_RAWCC.equals(str) && !MimeTypes.APPLICATION_VOBSUB.equals(str) && !MimeTypes.APPLICATION_PGS.equals(str) && !MimeTypes.APPLICATION_DVBSUBS.equals(str)) {
            if (!MimeTypes.APPLICATION_ID3.equals(str) && !MimeTypes.APPLICATION_EMSG.equals(str) && !MimeTypes.APPLICATION_SCTE35.equals(str)) {
                if (MimeTypes.APPLICATION_CAMERA_MOTION.equals(str)) {
                    return 5;
                }
                return i(str);
            }
            return 4;
        }
        return 3;
    }

    public static int i(String str) {
        ArrayList arrayList = a;
        if (arrayList.size() <= 0) {
            return -1;
        }
        j58.a(arrayList.get(0));
        throw null;
    }

    public static int j(String str) {
        return h(e(str));
    }

    public static String k(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : ni8.L0(str)) {
            String e = e(str2);
            if (e != null && n(e)) {
                return e;
            }
        }
        return null;
    }

    public static boolean l(String str) {
        return MimeTypes.BASE_TYPE_AUDIO.equals(g(str));
    }

    public static boolean m(String str) {
        return "text".equals(g(str));
    }

    public static boolean n(String str) {
        return "video".equals(g(str));
    }
}
