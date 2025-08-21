package o;

import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* loaded from: classes3.dex */
public abstract class um8 {
    public static final VideoInfo a(VideoDetailInfo videoDetailInfo) {
        List list;
        cr3.f(videoDetailInfo, "<this>");
        String str = videoDetailInfo.U;
        Set<Map.Entry> set = null;
        if ((str == null || str.length() == 0) && ((list = videoDetailInfo.Y) == null || list.isEmpty())) {
            return null;
        }
        VideoInfo videoInfo = new VideoInfo();
        String str2 = videoDetailInfo.m;
        if (str2 == null) {
            z73 z73Var = z73.a;
            String str3 = videoDetailInfo.l;
            if (str3 == null) {
                str3 = "";
            }
            str2 = z73Var.b(str3);
        }
        videoInfo.setTitle(str2);
        videoInfo.setSource(videoDetailInfo.n);
        videoInfo.setThumbnailUrl(videoDetailInfo.q);
        videoInfo.setExtractFrom(VideoInfo.ExtractFrom.TRANSFORM);
        videoInfo.setDurationInSecond(videoDetailInfo.a() / 1000);
        ArrayList arrayList = new ArrayList();
        List list2 = videoDetailInfo.Y;
        if (list2 != null && !list2.isEmpty()) {
            List list3 = videoDetailInfo.Y;
            cr3.e(list3, "this.formats");
            arrayList.addAll(list3);
        } else {
            String str4 = videoDetailInfo.U;
            cr3.e(str4, "fileUrl");
            if (str4.length() > 0) {
                Format format = new Format();
                format.setDownloadUrl(videoDetailInfo.U);
                format.setAlias("");
                arrayList.add(format);
            }
        }
        Map b = videoDetailInfo.b();
        if (b != null) {
            set = b.entrySet();
        }
        if (set == null) {
            set = h57.e();
        }
        for (Map.Entry entry : set) {
            videoInfo.putReportData((String) entry.getKey(), entry.getValue());
        }
        videoInfo.setFormats(arrayList);
        return videoInfo;
    }
}
