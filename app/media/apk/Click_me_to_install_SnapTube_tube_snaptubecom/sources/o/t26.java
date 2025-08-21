package o;

import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
/* loaded from: classes3.dex */
public final class t26 implements bb3 {
    public static final t26 a = new t26();

    /* loaded from: classes3.dex */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return fx0.a(Integer.valueOf(((Format) obj).getQuality()), Integer.valueOf(((Format) obj2).getQuality()));
        }
    }

    @Override // o.bb3
    public Format a(VideoInfo videoInfo, a00 a00Var) {
        int lastVideoQualityId;
        cr3.f(videoInfo, "videoInfo");
        cr3.f(a00Var, "bandwidthMeter");
        List<Format> formats = videoInfo.getFormats();
        if (formats == null || formats.isEmpty() || videoInfo.getFormats() == null || (lastVideoQualityId = GlobalConfig.getLastVideoQualityId()) == Integer.MAX_VALUE) {
            return null;
        }
        ArrayList arrayList = new ArrayList(videoInfo.getFormats());
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((Format) obj).isVideo()) {
                arrayList2.add(obj);
            }
        }
        List<Format> M0 = CollectionsKt___CollectionsKt.M0(arrayList2);
        if (M0 != null && !M0.isEmpty()) {
            if (M0.size() > 1) {
                zu0.w(M0, new a());
            }
            cv0.M(M0);
            for (Format format : M0) {
                if (format.getQuality() <= lastVideoQualityId) {
                    return format;
                }
            }
            return (Format) CollectionsKt___CollectionsKt.k0(M0);
        }
        return null;
    }
}
