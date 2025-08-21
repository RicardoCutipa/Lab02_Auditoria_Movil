package o;

import android.content.Context;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.premium.extractor.BaseVideoUrlExtractor;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public abstract class er8 extends BaseVideoUrlExtractor {
    public hd7 f;

    public er8(Context context, String str) {
        super(context, str);
    }

    @Override // com.snaptube.premium.extractor.BaseVideoUrlExtractor
    public oa3 f() {
        hd7 hd7Var = new hd7(g());
        this.f = hd7Var;
        return hd7Var;
    }

    @Override // com.snaptube.premium.extractor.BaseVideoUrlExtractor
    public List q() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new z36());
        arrayList.add(new kb2());
        arrayList.add(new pb2(g()));
        arrayList.add(new rn3());
        return arrayList;
    }

    public boolean x(Format format) {
        return this.f.isFormatNeedMux(format);
    }

    public boolean y(ClassLoader classLoader) {
        return this.f.h(classLoader);
    }

    public Format[] z(Format format, List list) {
        return new Format[]{format, this.f.getMuxAudioFormat(format, list)};
    }
}
