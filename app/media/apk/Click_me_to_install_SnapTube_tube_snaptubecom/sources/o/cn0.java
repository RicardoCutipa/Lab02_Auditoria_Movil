package o;

import android.os.Bundle;
import com.snaptube.extractor.pluginlib.common.ExtractException;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import o.wr1;
/* loaded from: classes3.dex */
public abstract class cn0 {
    public static final Bundle a(Bundle bundle) {
        cr3.f(bundle, "bundle");
        Bundle bundle2 = new Bundle(bundle);
        Map i = i(bundle);
        if (i != null) {
            HashMap hashMap = new HashMap();
            hashMap.putAll(i);
            dd8 dd8Var = dd8.a;
            bundle2.putSerializable("logic_extras", hashMap);
        }
        Map k = k(bundle);
        if (k != null) {
            HashMap hashMap2 = new HashMap();
            hashMap2.putAll(k);
            dd8 dd8Var2 = dd8.a;
            bundle2.putSerializable("report_extras", hashMap2);
        }
        Map m = m(bundle);
        if (m != null) {
            HashMap hashMap3 = new HashMap();
            hashMap3.putAll(m);
            dd8 dd8Var3 = dd8.a;
            bundle2.putSerializable("taskinfo_extras", hashMap3);
        }
        return bundle2;
    }

    public static final Boolean b(Bundle bundle) {
        if (bundle != null) {
            return Boolean.valueOf(bundle.getBoolean("close_on_stop"));
        }
        return null;
    }

    public static final List c(Bundle bundle) {
        Map i = i(bundle);
        if (i != null) {
            Object obj = i.get("video_cover_list");
            if (obj instanceof List) {
                return (List) obj;
            }
            return null;
        }
        return null;
    }

    public static final String d(Bundle bundle) {
        Map m = m(bundle);
        if (m != null) {
            Object obj = m.get(wr1.b.g);
            if (obj instanceof String) {
                return (String) obj;
            }
            return null;
        }
        return null;
    }

    public static final Map e(Bundle bundle) {
        Map m;
        if (bundle != null && (m = m(bundle)) != null) {
            String str = wr1.b.k;
            cr3.e(str, "REPORT_DATA_MAP");
            xh4.a(m, str, k(bundle));
            String str2 = wr1.b.e;
            cr3.e(str2, "REPORT_META_STRING");
            xh4.a(m, str2, l(bundle));
            return m;
        }
        return null;
    }

    public static final Long f(Bundle bundle) {
        Map i = i(bundle);
        if (i == null) {
            return null;
        }
        Object obj = i.get("video_duration_second");
        if (!(obj instanceof Long)) {
            return null;
        }
        return (Long) obj;
    }

    public static final ExtractException g(Bundle bundle) {
        Serializable serializable;
        if (bundle != null) {
            serializable = bundle.getSerializable("video_extract_info");
        } else {
            serializable = null;
        }
        if (!(serializable instanceof ExtractException)) {
            return null;
        }
        return (ExtractException) serializable;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0017, code lost:
        if (r0 == null) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String h(android.os.Bundle r3) {
        /*
            java.util.Map r0 = k(r3)
            r1 = 0
            if (r0 == 0) goto L19
            java.lang.String r2 = "content_url"
            java.lang.Object r0 = r0.get(r2)
            if (r0 == 0) goto L19
            boolean r2 = r0 instanceof java.lang.String
            if (r2 == 0) goto L14
            goto L15
        L14:
            r0 = r1
        L15:
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L28
        L19:
            java.util.List r3 = o(r3)
            if (r3 == 0) goto L27
            java.lang.Object r3 = kotlin.collections.CollectionsKt___CollectionsKt.a0(r3)
            r0 = r3
            java.lang.String r0 = (java.lang.String) r0
            goto L28
        L27:
            r0 = r1
        L28:
            if (r0 == 0) goto L36
            int r3 = r0.length()
            if (r3 != 0) goto L31
            goto L36
        L31:
            java.lang.String r3 = o.og8.j(r0)
            return r3
        L36:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: o.cn0.h(android.os.Bundle):java.lang.String");
    }

    public static final Map i(Bundle bundle) {
        Serializable serializable;
        if (bundle != null) {
            serializable = bundle.getSerializable("logic_extras");
        } else {
            serializable = null;
        }
        if (!(serializable instanceof Map)) {
            return null;
        }
        return (Map) serializable;
    }

    public static final String j(Bundle bundle) {
        Map k = k(bundle);
        if (k == null) {
            return null;
        }
        Object obj = k.get("position_source");
        if (!(obj instanceof String)) {
            return null;
        }
        return (String) obj;
    }

    public static final Map k(Bundle bundle) {
        Serializable serializable;
        if (bundle != null) {
            serializable = bundle.getSerializable("report_extras");
        } else {
            serializable = null;
        }
        if (!(serializable instanceof Map)) {
            return null;
        }
        return (Map) serializable;
    }

    public static final String l(Bundle bundle) {
        if (bundle != null) {
            return bundle.getString("report_meta");
        }
        return null;
    }

    public static final Map m(Bundle bundle) {
        Serializable serializable;
        if (bundle != null) {
            serializable = bundle.getSerializable("taskinfo_extras");
        } else {
            serializable = null;
        }
        if (!(serializable instanceof Map)) {
            return null;
        }
        return (Map) serializable;
    }

    public static final List n(Bundle bundle) {
        Map i = i(bundle);
        if (i != null) {
            Object obj = i.get("video_title_list");
            if (obj instanceof List) {
                return (List) obj;
            }
            return null;
        }
        return null;
    }

    public static final List o(Bundle bundle) {
        if (bundle != null) {
            return bundle.getStringArrayList("urls");
        }
        return null;
    }

    public static final Boolean p(Bundle bundle) {
        Map m = m(bundle);
        if (m != null) {
            Object obj = m.get(wr1.b.h);
            if (obj instanceof Boolean) {
                return (Boolean) obj;
            }
        }
        return Boolean.FALSE;
    }

    public static final boolean q(Bundle bundle) {
        if (bundle == null) {
            return true;
        }
        return bundle.getBoolean("extract_by_native", true);
    }

    public static final void r(Bundle bundle, String str, Object obj) {
        cr3.f(str, "key");
        cr3.f(obj, "value");
        Map k = k(bundle);
        if (k != null) {
            xh4.a(k, str, obj);
            if (bundle != null) {
                bundle.putSerializable("report_extras", (Serializable) k);
            }
        }
    }
}
