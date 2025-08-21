package o;

import android.text.TextUtils;
import com.snaptube.dataadapter.youtube.BaseYoutubeDataAdapter;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.app.d;
import com.snaptube.premium.log.recommend.PushRecommendDetailsFetcher;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
/* loaded from: classes4.dex */
public class ma6 implements ff3 {
    public static volatile ma6 b;
    @Inject
    p34 a;

    /* loaded from: classes4.dex */
    public class a implements pu2 {
        public a() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public Boolean call(ListPageResponse listPageResponse) {
            boolean z;
            if (listPageResponse == null) {
                return Boolean.TRUE;
            }
            Map<String, Object> map = listPageResponse.recommendExtras;
            if (map == null) {
                return Boolean.TRUE;
            }
            Object obj = map.get(BaseYoutubeDataAdapter.YTB_ISFAMILYSAFE);
            if ((obj instanceof String) && !TextUtils.equals((String) obj, "family_safe")) {
                z = false;
            } else {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* loaded from: classes4.dex */
    public interface b {
        void e(ma6 ma6Var);
    }

    public ma6() {
        ((d.b) PhoenixApplication.y().getApplicationContext()).b().e(this);
    }

    public static ma6 g() {
        if (b == null) {
            synchronized (ma6.class) {
                try {
                    if (b == null) {
                        b = new ma6();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public static /* synthetic */ Boolean i(Throwable th) {
        return Boolean.TRUE;
    }

    @Override // o.ff3
    public Map a(String str) {
        if (hb9.B(str)) {
            return (Map) PushRecommendDetailsFetcher.a.g().get(str);
        }
        return null;
    }

    @Override // o.ff3
    public void b(String str) {
        if (na6.a()) {
            PushRecommendDetailsFetcher.a.f(this.a, str);
        }
    }

    public void d(List list) {
        if (list != null && !list.isEmpty() && na6.a()) {
            int c = na6.c();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < c && i < list.size(); i++) {
                arrayList.add((String) list.get(i));
            }
            PushRecommendDetailsFetcher.a.c(this.a, arrayList);
        }
    }

    public void e(List list) {
        if (na6.b()) {
            d(list);
        }
    }

    public void f(String str) {
        if (na6.b()) {
            b(str);
        }
    }

    public rx.c h(String str) {
        return PushRecommendDetailsFetcher.a.h(this.a, str).S(new a()).x0(q18.c).e0(new pu2() { // from class: o.la6
            @Override // o.pu2
            public final Object call(Object obj) {
                Boolean i;
                i = ma6.i((Throwable) obj);
                return i;
            }
        });
    }
}
