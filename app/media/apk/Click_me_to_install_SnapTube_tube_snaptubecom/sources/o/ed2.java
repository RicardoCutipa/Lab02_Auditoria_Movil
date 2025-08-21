package o;

import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.video.videoextractor.impl.facebook.FacebookCodec;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes3.dex */
public class ed2 implements cm8 {
    @Override // o.cm8
    public boolean a(Format format) {
        return FacebookCodec.f(format.getTag());
    }

    @Override // o.cm8
    public Format getMuxAudioFormat(Format format, List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Format format2 = (Format) it2.next();
            if (FacebookCodec.d(format2.getTag())) {
                return format2;
            }
        }
        return null;
    }

    @Override // o.cm8
    public boolean isFormatNeedMux(Format format) {
        return FacebookCodec.e(format.getTag());
    }
}
