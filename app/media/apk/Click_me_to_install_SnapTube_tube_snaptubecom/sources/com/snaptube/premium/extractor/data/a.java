package com.snaptube.premium.extractor.data;

import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.utils.MediaUtil;
import com.snaptube.premium.extractor.data.MovieVideoConfig;
import java.util.Set;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.wq7;
/* loaded from: classes4.dex */
public abstract class a {
    public static final boolean a(long j) {
        long j2;
        MovieVideoConfig.MovieVideoData b = MovieVideoConfig.a.b();
        if (b != null) {
            j2 = b.getDuration();
        } else {
            j2 = 600;
        }
        if (j > j2) {
            return true;
        }
        return false;
    }

    public static final boolean b(Format format) {
        if (format == null || MediaUtil.s(format.getMime()) == MediaUtil.MediaType.VIDEO || MediaUtil.e.contains(format.getExt())) {
            return true;
        }
        return false;
    }

    public static final boolean c(VideoInfo videoInfo, Format format) {
        cr3.f(videoInfo, "<this>");
        if (b(format) && videoInfo.isYoutube() && a(videoInfo.getDurationInSecond()) && d(videoInfo.getTitle())) {
            return true;
        }
        return false;
    }

    public static final boolean d(String str) {
        Set<String> set;
        if (str != null && !wq7.A(str)) {
            MovieVideoConfig.MovieVideoData b = MovieVideoConfig.a.b();
            if (b != null) {
                set = b.getKeywords();
            } else {
                set = null;
            }
            if (set != null && !set.isEmpty()) {
                for (String str2 : set) {
                    if (StringsKt__StringsKt.P(str, str2, true)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
