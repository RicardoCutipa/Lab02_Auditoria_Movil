package androidx.work;

import androidx.work.b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import o.vm3;
/* loaded from: classes.dex */
public final class OverwritingInputMerger extends vm3 {
    @Override // o.vm3
    public b b(List list) {
        b.a aVar = new b.a();
        HashMap hashMap = new HashMap();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            hashMap.putAll(((b) it2.next()).h());
        }
        aVar.d(hashMap);
        return aVar.a();
    }
}
