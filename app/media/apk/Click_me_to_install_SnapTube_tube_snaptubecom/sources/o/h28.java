package o;

import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import java.util.List;
/* loaded from: classes3.dex */
public abstract class h28 {
    public static final String a(Format format) {
        String downloadUrl;
        cr3.f(format, "<this>");
        String thumbnail = format.getThumbnail();
        if (thumbnail != null && thumbnail.length() > 0) {
            return format.getThumbnail();
        }
        if (yw5.d(format.getTag())) {
            return xn3.c(format.getTag());
        }
        if ((xp2.r(format) || xp2.v(format)) && (downloadUrl = format.getDownloadUrl()) != null && downloadUrl.length() > 0) {
            return format.getDownloadUrl();
        }
        return format.getThumbnail();
    }

    public static final String b(VideoInfo videoInfo) {
        Format format;
        cr3.f(videoInfo, "<this>");
        String thumbnailUrl = videoInfo.getThumbnailUrl();
        if (thumbnailUrl != null && thumbnailUrl.length() > 0) {
            return videoInfo.getThumbnailUrl();
        }
        List<Format> formats = videoInfo.getFormats();
        if (formats != null && formats.size() > 0 && (format = videoInfo.getFormats().get(0)) != null) {
            cr3.e(format, "formats[0]");
            String a = a(format);
            if (a != null && a.length() > 0) {
                return a(format);
            }
        }
        return videoInfo.getThumbnailUrl();
    }
}
