package o;

import com.snaptube.extractor.pluginlib.models.Format;
import java.util.List;
/* loaded from: classes3.dex */
public interface cm8 {
    boolean a(Format format);

    Format getMuxAudioFormat(Format format, List list);

    boolean isFormatNeedMux(Format format);
}
