package o;

import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.video.videoextractor.impl.instagram.InstagramCodec;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes3.dex */
public class yn3 implements cm8 {
    @Override // o.cm8
    public boolean a(Format format) {
        if (bn3.a(format.getTag()) != null) {
            return true;
        }
        return false;
    }

    @Override // o.cm8
    public Format getMuxAudioFormat(Format format, List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Format format2 = (Format) it2.next();
            if (format2.isAudio()) {
                return format2;
            }
        }
        return null;
    }

    @Override // o.cm8
    public boolean isFormatNeedMux(Format format) {
        InstagramCodec a = bn3.a(format.getTag());
        if (a != null && a.isNeedMixAudio()) {
            return true;
        }
        return false;
    }
}
