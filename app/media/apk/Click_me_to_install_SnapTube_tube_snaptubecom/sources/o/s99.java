package o;

import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.premium.utils.BatchDownloadUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
/* loaded from: classes4.dex */
public class s99 {

    /* loaded from: classes4.dex */
    public class a implements Comparator {
        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(Format format, Format format2) {
            return format.getOrder() - format2.getOrder();
        }
    }

    public static double a(long j, float f) {
        long j2 = 0;
        if (j > 0) {
            j2 = j / 60;
        }
        return ((float) j2) * f * 1048576.0f;
    }

    public static double b(Format format, long j) {
        if (format != null && !TextUtils.isEmpty(format.getAlias())) {
            return a(j, i(format));
        }
        return 0.0d;
    }

    public static YoutubeCodec[] c(String str) {
        YoutubeCodec[][] youtubeCodecArr;
        for (YoutubeCodec.a aVar : YoutubeCodec.MP3_BITRATE_MOCK_CODEC_HOLDER) {
            for (YoutubeCodec[] youtubeCodecArr2 : aVar.b) {
                if (TextUtils.equals(youtubeCodecArr2[0].getTag(), str)) {
                    return youtubeCodecArr2;
                }
            }
        }
        return null;
    }

    public static void d(VideoInfo videoInfo) {
        Format format = null;
        Format format2 = null;
        for (Format format3 : videoInfo.getFormats()) {
            if (YoutubeCodec.MP3_128K.getTag().equals(format3.getTag())) {
                format = format3;
            }
            if (YoutubeCodec.MP3_160K.getTag().equals(format3.getTag())) {
                format2 = format3;
            }
        }
        if (format != null && format2 != null && cq2.b(format2) <= cq2.b(format)) {
            for (Format format4 : BatchDownloadUtil.g((float) TimeUnit.SECONDS.toMinutes(videoInfo.getDurationInSecond()))) {
                if (YoutubeCodec.MP3_160K.getTag().equals(format4.getTag())) {
                    if (format4.getSize() > format.getSize()) {
                        format2.setFileSize(format4.getSize());
                        return;
                    } else {
                        format2.setFileSize(((float) format.getSize()) * 1.25f);
                        return;
                    }
                }
            }
        }
    }

    public static void e(VideoInfo videoInfo) {
        ArrayList<Format> arrayList = new ArrayList(videoInfo.getFormats());
        Collections.sort(arrayList, new a());
        for (Format format : arrayList) {
            if (format.getTag() != null && format.getTag().contains("_mp3_mock_")) {
                g(format, videoInfo);
            }
        }
    }

    public static void f(Format format, long j) {
        float f;
        YoutubeCodec[] c = c(format.getTag());
        if (c == null) {
            return;
        }
        YoutubeCodec youtubeCodec = c[0];
        YoutubeCodec youtubeCodec2 = c[1];
        if (youtubeCodec2.getRecommendBitrate() > 0) {
            f = youtubeCodec.getRecommendBitrate() / youtubeCodec2.getRecommendBitrate();
        } else {
            f = 0.0f;
        }
        if (f > 0.0f) {
            format.setFileSize(f * ((float) j));
        } else {
            format.setFileSize(j);
        }
    }

    public static void g(Format format, VideoInfo videoInfo) {
        YoutubeCodec[] c;
        Format format2;
        if (format == null || (c = c(format.getTag())) == null) {
            return;
        }
        YoutubeCodec youtubeCodec = c[0];
        YoutubeCodec youtubeCodec2 = c[1];
        Iterator<Format> it2 = videoInfo.getFormats().iterator();
        while (true) {
            if (it2.hasNext()) {
                format2 = it2.next();
                if (TextUtils.equals(format2.getTag(), youtubeCodec2.getTag())) {
                    break;
                }
            } else {
                format2 = null;
                break;
            }
        }
        long b = cq2.b(format2);
        if (b < cq2.b(format)) {
            return;
        }
        if (b > 0) {
            f(format, b);
        } else if (format.getSize() > 0) {
            f(format, format.getSize());
        } else {
            format.setFileSize(BatchDownloadUtil.h(youtubeCodec, (float) videoInfo.getDurationInSecond()));
        }
    }

    public static void h(VideoInfo videoInfo) {
        if (videoInfo == null || videoInfo.getFormats() == null || videoInfo.getDurationInSecond() <= 0) {
            return;
        }
        d(videoInfo);
        e(videoInfo);
    }

    public static float i(Format format) {
        String alias = format.getAlias();
        if (TextUtils.isEmpty(alias)) {
            return 0.0f;
        }
        if (format.isAudio()) {
            return 0.94f;
        }
        if (alias.contains("144")) {
            return 0.6f;
        }
        if (alias.contains("240")) {
            return 1.6f;
        }
        if (alias.contains("360")) {
            return 5.1f;
        }
        if (alias.contains("480")) {
            return 6.6f;
        }
        if (alias.contains("540")) {
            return 10.9f;
        }
        if (alias.contains("720")) {
            return 15.5f;
        }
        if (!alias.contains("1080")) {
            return 0.0f;
        }
        return 23.0f;
    }
}
