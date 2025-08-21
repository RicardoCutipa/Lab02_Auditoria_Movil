package o;

import com.snaptube.extractor.pluginlib.models.Format;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes3.dex */
public class xe7 implements cm8 {
    @Override // o.cm8
    public boolean a(Format format) {
        return du4.b(format.getTag(), "SC_VIDEO_MIX_");
    }

    @Override // o.cm8
    public Format getMuxAudioFormat(Format format, List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Format format2 = (Format) it2.next();
            if (du4.a(format2.getTag(), "SC_AUDIO_MIX_")) {
                return format2;
            }
        }
        return null;
    }

    @Override // o.cm8
    public boolean isFormatNeedMux(Format format) {
        return du4.b(format.getTag(), "SC_VIDEO_MIX_");
    }
}
