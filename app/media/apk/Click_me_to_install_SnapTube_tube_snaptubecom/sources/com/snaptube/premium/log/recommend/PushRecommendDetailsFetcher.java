package com.snaptube.premium.log.recommend;

import android.net.Uri;
import com.snaptube.dataadapter.utils.TextUtils;
import com.snaptube.mixed_list.data.CacheControl;
import com.snaptube.premium.log.recommend.PushRecommendDetailsFetcher;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import o.al1;
import o.cr3;
import o.dd8;
import o.gb9;
import o.p34;
import o.pu2;
import o.q18;
import o.rb7;
import o.vu2;
import o.w3;
import o.wu0;
import o.yh;
import rx.c;
/* loaded from: classes4.dex */
public final class PushRecommendDetailsFetcher {
    public static final PushRecommendDetailsFetcher a = new PushRecommendDetailsFetcher();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();

    /* loaded from: classes4.dex */
    public static final class a extends rb7 {
        @Override // o.rb7
        /* renamed from: d */
        public void c(List list) {
            Map<String, Object> map;
            cr3.f(list, "t");
            HashMap hashMap = new HashMap();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                al1 al1Var = (al1) it2.next();
                ListPageResponse a = al1Var.a();
                if (a != null) {
                    map = a.recommendExtras;
                } else {
                    map = null;
                }
                if (map != null) {
                    hashMap.put(al1Var.b(), al1Var.a().recommendExtras);
                }
            }
            TaskInfoDBUtils.o(hashMap);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends rb7 {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // o.rb7
        /* renamed from: d */
        public void c(ListPageResponse listPageResponse) {
            Map<String, Object> map;
            if (listPageResponse != null) {
                map = listPageResponse.recommendExtras;
            } else {
                map = null;
            }
            if (map == null) {
                return;
            }
            ConcurrentHashMap g = PushRecommendDetailsFetcher.a.g();
            String str = this.a;
            Map<String, Object> map2 = listPageResponse.recommendExtras;
            cr3.e(map2, "t.recommendExtras");
            g.put(str, map2);
            String str2 = this.a;
            HashMap hashMap = new HashMap();
            hashMap.put(str2, listPageResponse.recommendExtras);
            TaskInfoDBUtils.o(hashMap);
        }
    }

    public static final void d(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final al1 e(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (al1) vu2Var.invoke(obj);
    }

    public final void c(p34 p34Var, List list) {
        c cVar;
        cr3.f(list, "source");
        if (p34Var == null) {
            return;
        }
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : list) {
            String str = (String) obj;
            if (b.get(str) == null && gb9.p(str)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(wu0.t(arrayList, 10));
        for (final String str2 : arrayList) {
            String uri = Uri.parse("/recommend/detail").buildUpon().appendQueryParameter("url", str2).build().toString();
            cr3.e(uri, "parse(C.RECOMMEND_DETAIL…d()\n          .toString()");
            c d = p34Var.d(uri, null, -1, false, CacheControl.NORMAL);
            if (d != null) {
                final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.log.recommend.PushRecommendDetailsFetcher$batchFetch$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((ListPageResponse) obj2);
                        return dd8.a;
                    }

                    public final void invoke(ListPageResponse listPageResponse) {
                        ConcurrentHashMap g = PushRecommendDetailsFetcher.a.g();
                        String str3 = str2;
                        Map<String, Object> map = listPageResponse.recommendExtras;
                        cr3.e(map, "response.recommendExtras");
                        g.put(str3, map);
                    }
                };
                c w = d.w(new w3() { // from class: o.oa6
                    @Override // o.w3
                    public final void call(Object obj2) {
                        PushRecommendDetailsFetcher.d(vu2.this, obj2);
                    }
                });
                if (w != null) {
                    final vu2 vu2Var2 = new vu2() { // from class: com.snaptube.premium.log.recommend.PushRecommendDetailsFetcher$batchFetch$1$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // o.vu2
                        public final al1 invoke(ListPageResponse listPageResponse) {
                            return new al1(str2, listPageResponse);
                        }
                    };
                    cVar = w.S(new pu2() { // from class: o.pa6
                        @Override // o.pu2
                        public final Object call(Object obj2) {
                            al1 e;
                            e = PushRecommendDetailsFetcher.e(vu2.this, obj2);
                            return e;
                        }
                    });
                    arrayList2.add(cVar);
                }
            }
            cVar = null;
            arrayList2.add(cVar);
        }
        c.h(arrayList2).x0(q18.c).O0().W(yh.c()).v0(new a());
    }

    public final void f(p34 p34Var, String str) {
        Object m508constructorimpl;
        c h;
        c x0;
        c W;
        cr3.f(str, "source");
        if (((Map) b.get(str)) != null || !gb9.p(str) || p34Var == null) {
            return;
        }
        try {
            Result.a aVar = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(Uri.parse("/recommend/detail").buildUpon().appendQueryParameter("url", str).build().toString());
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(kotlin.c.a(th));
        }
        if (Result.m513isFailureimpl(m508constructorimpl)) {
            m508constructorimpl = null;
        }
        if (!TextUtils.isEmpty((String) m508constructorimpl) && (h = h(p34Var, str)) != null && (x0 = h.x0(q18.c)) != null && (W = x0.W(yh.c())) != null) {
            W.v0(new b(str));
        }
    }

    public final ConcurrentHashMap g() {
        return b;
    }

    public final c h(p34 p34Var, String str) {
        Object obj;
        if (p34Var != null && str != null && gb9.p(str)) {
            try {
                Result.a aVar = Result.Companion;
                obj = Result.m508constructorimpl(Uri.parse("/recommend/detail").buildUpon().appendQueryParameter("url", str).build().toString());
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                obj = Result.m508constructorimpl(kotlin.c.a(th));
            }
            boolean m513isFailureimpl = Result.m513isFailureimpl(obj);
            Object obj2 = obj;
            if (m513isFailureimpl) {
                obj2 = null;
            }
            String str2 = (String) obj2;
            if (android.text.TextUtils.isEmpty(str2)) {
                return c.O(null);
            }
            return p34Var.d(str2, null, -1, false, CacheControl.NORMAL);
        }
        return c.O(null);
    }
}
