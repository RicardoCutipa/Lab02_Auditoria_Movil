package o;

import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.DetailPageRules;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* loaded from: classes4.dex */
public class kn8 {
    public static kn8 i;
    public final y63 a;
    public List b;
    public aj1 c;
    public List d = new ArrayList();
    public final ThreadLocal e = new ThreadLocal();
    public final ThreadLocal f = new ThreadLocal();
    public final vh3 g;
    public final pa3 h;

    public kn8(y63 y63Var, aj1 aj1Var, vh3 vh3Var, pa3 pa3Var) {
        this.a = y63Var;
        this.c = aj1Var;
        this.g = vh3Var;
        this.h = pa3Var;
    }

    public static kn8 j() {
        return i;
    }

    public static void n(y63 y63Var, aj1 aj1Var, vh3 vh3Var, pa3 pa3Var) {
        if (y63Var != null) {
            if (i == null) {
                i = new kn8(y63Var, aj1Var, vh3Var, pa3Var);
                return;
            }
            throw new IllegalStateException("cannot initialize twice");
        }
        throw new IllegalArgumentException("httpExecutor cannot be null");
    }

    public static void q(ThreadLocal threadLocal, Object obj) {
        if (obj == null) {
            threadLocal.remove();
        } else {
            threadLocal.set(obj);
        }
    }

    public void a(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            in8 in8Var = (in8) it2.next();
            for (in8 in8Var2 : this.d) {
                if (in8Var2.getClass() == in8Var.getClass()) {
                    throw new IllegalArgumentException("duplicated extractor found");
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.d);
        arrayList.addAll(list);
        this.d = arrayList;
    }

    public VideoInfo b(String str, Map map) {
        if (map == null) {
            map = new HashMap();
        }
        w46 w46Var = new w46(zb8.c(str.trim()), map, null);
        List<t46> list = this.b;
        if (list != null) {
            for (t46 t46Var : list) {
                t46Var.b(w46Var);
                if (w46Var.g()) {
                    break;
                }
            }
        }
        if (w46Var.b() == null) {
            URI uri = new URI(w46Var.e());
            w46Var.h(h(uri));
            w46Var.j(c(uri, w46Var.d(), w46Var.c()));
            w46Var.i(false);
            if (list != null) {
                for (t46 t46Var2 : list) {
                    t46Var2.a(w46Var);
                    if (w46Var.g()) {
                        break;
                    }
                }
            }
            if (w46Var.b() == null) {
                return w46Var.f();
            }
            throw new ExtractException("error after extraction", w46Var.b());
        }
        throw new ExtractException("error before extraction", w46Var.b());
    }

    public VideoInfo c(URI uri, Map map, in8 in8Var) {
        if (in8Var != null) {
            o(new ha2());
            try {
                in8Var.init();
                return in8Var.b(uri, map);
            } finally {
                o(null);
            }
        }
        throw new ExtractException("extractor not found");
    }

    public pa3 d() {
        return this.h;
    }

    public ha2 e() {
        return (ha2) this.e.get();
    }

    public String f() {
        pa3 pa3Var = this.h;
        if (pa3Var != null) {
            return pa3Var.i();
        }
        return null;
    }

    public aj1 g() {
        return this.c;
    }

    public in8 h(URI uri) {
        for (in8 in8Var : this.d) {
            if (in8Var.e(uri)) {
                return in8Var;
            }
        }
        return null;
    }

    public y63 i() {
        return this.a;
    }

    public oa2 k() {
        return (oa2) this.f.get();
    }

    public DetailPageRules.SiteRules l() {
        ArrayList arrayList = new ArrayList();
        ArrayList<in8> arrayList2 = new ArrayList();
        arrayList2.addAll(this.d);
        for (in8 in8Var : arrayList2) {
            if (in8Var instanceof com.snaptube.video.videoextractor.impl.a) {
                arrayList.add(((com.snaptube.video.videoextractor.impl.a) in8Var).h());
            }
        }
        return new DetailPageRules.SiteRules(lm1.d(arrayList.toString()), arrayList);
    }

    public String m(String str) {
        vh3 vh3Var = this.g;
        if (vh3Var == null) {
            return "";
        }
        return vh3Var.a(str);
    }

    public final void o(ha2 ha2Var) {
        q(this.e, ha2Var);
    }

    public void p(oa2 oa2Var) {
        q(this.f, oa2Var);
    }
}
