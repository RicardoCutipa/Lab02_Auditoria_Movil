package o;

import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes3.dex */
public final class bw implements bb3 {
    public final bb3 a;

    public bw(bb3 bb3Var) {
        cr3.f(bb3Var, "videoFormatSelector");
        this.a = bb3Var;
    }

    @Override // o.bb3
    public Format a(VideoInfo videoInfo, a00 a00Var) {
        Format format;
        Object next;
        cr3.f(videoInfo, "videoInfo");
        cr3.f(a00Var, "bandwidthMeter");
        List<Format> formats = videoInfo.getFormats();
        Format format2 = null;
        Object obj = null;
        if (formats != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : formats) {
                Format format3 = (Format) obj2;
                if (cr3.a(format3.getTag(), YoutubeCodec.M4A_128K.getTag()) || cr3.a(format3.getTag(), YoutubeCodec.M4A_256K.getTag())) {
                    arrayList.add(obj2);
                }
            }
            Iterator it2 = arrayList.iterator();
            if (!it2.hasNext()) {
                next = null;
            } else {
                next = it2.next();
                if (it2.hasNext()) {
                    int quality = ((Format) next).getQuality();
                    do {
                        Object next2 = it2.next();
                        int quality2 = ((Format) next2).getQuality();
                        if (quality < quality2) {
                            next = next2;
                            quality = quality2;
                        }
                    } while (it2.hasNext());
                }
            }
            format = (Format) next;
        } else {
            format = null;
        }
        if (format != null) {
            return format;
        }
        List<Format> formats2 = videoInfo.getFormats();
        if (formats2 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : formats2) {
                if (((Format) obj3).isAudio()) {
                    arrayList2.add(obj3);
                }
            }
            Iterator it3 = arrayList2.iterator();
            if (it3.hasNext()) {
                obj = it3.next();
                if (it3.hasNext()) {
                    int quality3 = ((Format) obj).getQuality();
                    do {
                        Object next3 = it3.next();
                        int quality4 = ((Format) next3).getQuality();
                        if (quality3 < quality4) {
                            obj = next3;
                            quality3 = quality4;
                        }
                    } while (it3.hasNext());
                }
            }
            format2 = (Format) obj;
        }
        if (format2 != null) {
            return format2;
        }
        return this.a.a(videoInfo, a00Var);
    }
}
