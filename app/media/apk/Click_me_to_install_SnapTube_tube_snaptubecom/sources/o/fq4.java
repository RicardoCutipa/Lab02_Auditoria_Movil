package o;

import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes3.dex */
public class fq4 implements n34 {
    public Map a;

    /* loaded from: classes3.dex */
    public static class a {
        public String a;
        public String b;

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public final boolean a(Object obj, Object obj2) {
            if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
                return false;
            }
            return true;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (a(this.a, aVar.a) && a(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            String str = this.a;
            int i2 = 0;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int i3 = i * 31;
            String str2 = this.b;
            if (str2 != null) {
                i2 = str2.hashCode();
            }
            return i3 + i2;
        }
    }

    @Override // o.n34
    public void a(String str, String str2, ListPageResponse listPageResponse) {
        a aVar = new a(str, str2);
        if (this.a == null) {
            this.a = new ConcurrentHashMap();
        }
        this.a.put(aVar, listPageResponse);
    }

    @Override // o.n34
    public ListPageResponse remove(String str, String str2) {
        Map map = this.a;
        if (map == null) {
            return null;
        }
        return (ListPageResponse) map.remove(new a(str, str2));
    }
}
