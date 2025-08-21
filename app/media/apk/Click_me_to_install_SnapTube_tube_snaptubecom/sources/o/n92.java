package o;

import androidx.lifecycle.LiveData;
import com.snaptube.premium.home.SearchTabNavigationFragment;
import java.util.LinkedHashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public final class n92 extends gt8 {
    public final Map a = new LinkedHashMap();
    public final LiveData b = t(SearchTabNavigationFragment.class);

    public final LiveData s() {
        return this.b;
    }

    public final LiveData t(Class cls) {
        cr3.f(cls, "clz");
        Map map = this.a;
        Object obj = map.get(cls);
        if (obj == null) {
            obj = new hc7(Boolean.FALSE);
            map.put(cls, obj);
        }
        return (LiveData) obj;
    }

    public final void y(Class cls) {
        cr3.f(cls, "clz");
        Map map = this.a;
        Object obj = map.get(cls);
        if (obj == null) {
            obj = new hc7(Boolean.FALSE);
            map.put(cls, obj);
        }
        ((hc7) obj).m(Boolean.TRUE);
    }
}
