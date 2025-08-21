package o;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.snaptube.premium.configs.Config;
import com.snaptube.video.videoextractor.model.DownloadInfo;
/* loaded from: classes4.dex */
public class wg2 {
    public static final int[] a = {64, 96, 128, 160, PsExtractor.AUDIO_STREAM, 224, 256, 320};

    public static String[] a(String[] strArr) {
        if (strArr != null && strArr.length > 0 && !Config.p3()) {
            String[] strArr2 = new String[strArr.length + 2];
            strArr2[0] = "-loglevel";
            strArr2[1] = "quiet";
            for (int i = 0; i < strArr.length; i++) {
                strArr2[i + 2] = strArr[i];
            }
            return strArr2;
        }
        return strArr;
    }

    public static String[] b(String str, String str2, String str3) {
        return new String[]{"-i", "\"" + str2 + "\"", "-i", "\"" + str + "\"", "-y", "-c", "copy", "-f", DownloadInfo.EXT_MP4, "\"" + str3 + "\""};
    }

    public static String[] c(String str, String str2, String str3, long j) {
        long j2;
        long j3 = j % 3;
        if (j3 != 0) {
            j2 = j + (3 - j3);
        } else {
            j2 = j;
        }
        if (TextUtils.isEmpty(str2)) {
            return new String[]{"-start_number 1", "-framerate 0.33", "-loop 1", "-i", "\"" + str + "\"", "-stream_loop -1", "-c:v mpeg4", "-t", j2 + "", "-y", "-f", DownloadInfo.EXT_MP4, "\"" + str3 + "\""};
        }
        long j4 = 352800 * j;
        if (j4 > 52428800) {
            j4 = 52428800;
        }
        return new String[]{"-start_number 1", "-framerate 0.33", "-loop 1", "-i", "\"" + str + "\"", "-i", "\"" + str2 + "\"", "-filter_complex", "[1]aloop=loop=-1:size=" + j4 + "[audio]", "-map", "0:v", "-map", "[audio]", "-c:v mpeg4", "-c:a aac", "-async 1", "-t", j2 + "", "-y", "-f", DownloadInfo.EXT_MP4, "\"" + str3 + "\""};
    }

    public static String[] d(String str, String str2) {
        return new String[]{"-f", "concat", "-safe", MBridgeConstans.ENDCARD_URL_TYPE_PL, "-i", m(str), "-c", "copy", m(str2)};
    }

    public static String[] e(String str, long j, String str2) {
        return new String[]{"-i", "\"" + str + "\"", "-vn", "-acodec", l(), "-ab", k(j), "-y", "-f", "mp3", "\"" + str2 + "\""};
    }

    public static String[] f(String str, String str2) {
        return new String[]{"-i", "\"" + str + "\"", "-vn", "-acodec", l(), "-ab", "128K", "-ar", "44100", "-y", "-f", "mp3", "\"" + str2 + "\""};
    }

    public static String[] g(String str, String str2) {
        return new String[]{"-i", "\"" + str + "\"", "-y", "-vn", "-c:a", "aac", "\"" + str2 + "\""};
    }

    public static String[] h(String str, String str2) {
        return new String[]{"-i", "\"" + str + "\"", "-y", "-c", "copy", "\"" + str2 + "\""};
    }

    public static String[] i(String str, String str2, String str3) {
        return new String[]{"-i", "\"" + str2 + "\"", "-i", "\"" + str + "\"", "-y", "-c", "copy", "-f", "webm", "\"" + str3 + "\""};
    }

    public static int j(long j) {
        int[] iArr;
        for (int i : a) {
            if (i >= j) {
                return i;
            }
        }
        return 128;
    }

    public static String k(long j) {
        return j(j) + CampaignEx.JSON_KEY_AD_K;
    }

    public static String l() {
        if (Config.s3()) {
            return "libshine";
        }
        return "libmp3lame";
    }

    public static String m(String str) {
        return "\"" + str + "\"";
    }
}
