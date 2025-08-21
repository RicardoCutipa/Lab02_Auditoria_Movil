package o;

import com.snaptube.extractor.pluginlib.models.Format;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
/* loaded from: classes4.dex */
public abstract class th6 {
    public static final nf3 a(nf3 nf3Var, List list, boolean z) {
        cr3.f(nf3Var, "<this>");
        for (Map.Entry entry : b(list, z).entrySet()) {
            nf3Var.setProperty((String) entry.getKey(), entry.getValue());
        }
        return nf3Var;
    }

    public static final Map b(List list, boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            linkedHashMap.put("audio_count", 1);
            linkedHashMap.put("video_count", 1);
        } else if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Format format = (Format) it2.next();
                if (format != null) {
                    int i = 0;
                    if (format.isAudio()) {
                        Integer num = (Integer) linkedHashMap.get("audio_count");
                        if (num != null) {
                            i = num.intValue();
                        }
                        linkedHashMap.put("audio_count", Integer.valueOf(i + 1));
                    } else if (format.isVideo()) {
                        Integer num2 = (Integer) linkedHashMap.get("video_count");
                        if (num2 != null) {
                            i = num2.intValue();
                        }
                        linkedHashMap.put("video_count", Integer.valueOf(i + 1));
                    } else if (format.isImage()) {
                        Integer num3 = (Integer) linkedHashMap.get("image_count");
                        if (num3 != null) {
                            i = num3.intValue();
                        }
                        linkedHashMap.put("image_count", Integer.valueOf(i + 1));
                    }
                }
            }
        }
        if (!linkedHashMap.isEmpty()) {
            linkedHashMap.put("media_count", Integer.valueOf(CollectionsKt___CollectionsKt.B0(linkedHashMap.values())));
        }
        return linkedHashMap;
    }
}
