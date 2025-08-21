package com.snaptube.premium.search.local;

import androidx.lifecycle.LiveData;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.premium.R;
import com.snaptube.premium.locker.LockerManager;
import com.snaptube.premium.search.local.LocalSearchViewModel;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import o.a74;
import o.cr3;
import o.cz4;
import o.di2;
import o.gt8;
import o.lc3;
import o.m84;
import o.pu2;
import o.q18;
import o.qr7;
import o.rb7;
import o.ry6;
import o.vu0;
import o.vu2;
import o.wu0;
import o.yh;
import rx.c;
/* loaded from: classes4.dex */
public final class LocalSearchViewModel extends gt8 {
    public final lc3 a;
    public final boolean b;
    public final cz4 c;
    public final LiveData d;
    public String e;
    public qr7 f;

    /* loaded from: classes4.dex */
    public static final class a extends rb7 {
        public a() {
        }

        @Override // o.rb7
        /* renamed from: d */
        public void c(List list) {
            cr3.f(list, "t");
            LocalSearchViewModel.this.c.p(list);
        }
    }

    public LocalSearchViewModel(lc3 lc3Var, boolean z) {
        cr3.f(lc3Var, "mediaDb");
        this.a = lc3Var;
        this.b = z;
        cz4 cz4Var = new cz4();
        this.c = cz4Var;
        this.d = cz4Var;
    }

    public static final List k0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (List) vu2Var.invoke(obj);
    }

    public static final List n0(String str) {
        cr3.f(str, "$query");
        return TaskInfoDBUtils.L0(str, false);
    }

    public static final c o0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (c) vu2Var.invoke(obj);
    }

    public static final List q0(String str) {
        cr3.f(str, "$query");
        List f = LockerManager.a.f(str);
        if (f != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : f) {
                if (di2.v(((m84) obj).b())) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return vu0.j();
    }

    public static final List r0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (List) vu2Var.invoke(obj);
    }

    public static final c s0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (c) vu2Var.invoke(obj);
    }

    public final void b0(ArrayList arrayList, Map map, TaskInfo.ContentType... contentTypeArr) {
        int d;
        boolean z = false;
        for (TaskInfo.ContentType contentType : contentTypeArr) {
            List<TaskInfo> list = (List) map.get(contentType);
            if (list != null && !list.isEmpty()) {
                if (!z) {
                    d = a74.d(contentType);
                    arrayList.add(new ry6.e(i0(d), 0, 2, null));
                    z = true;
                }
                for (TaskInfo taskInfo : list) {
                    arrayList.add(new ry6.d(ry6.b.a(contentType), null, taskInfo, 2, null));
                }
            }
        }
    }

    public final void d0(ArrayList arrayList, Map map, int i) {
        int c;
        List<IMediaFile> list = (List) map.get(Integer.valueOf(i));
        if (list != null && !list.isEmpty()) {
            arrayList.add(new ry6.e(i0(i), 0, 2, null));
            for (IMediaFile iMediaFile : list) {
                ry6.a aVar = ry6.b;
                c = a74.c(i);
                arrayList.add(new ry6.d(aVar.b(c), iMediaFile, null, 4, null));
            }
        }
    }

    public final c e0(List list) {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            TaskInfo.ContentType contentType = ((TaskInfo) obj).B;
            Object obj2 = linkedHashMap.get(contentType);
            if (obj2 == null) {
                obj2 = new ArrayList();
                linkedHashMap.put(contentType, obj2);
            }
            ((List) obj2).add(obj);
        }
        b0(arrayList, linkedHashMap, TaskInfo.ContentType.AUDIO);
        b0(arrayList, linkedHashMap, TaskInfo.ContentType.VIDEO);
        b0(arrayList, linkedHashMap, TaskInfo.ContentType.IMAGE, TaskInfo.ContentType.APK);
        c O = c.O(arrayList);
        cr3.e(O, "just(searchResult)");
        return O;
    }

    public final c f0(List list) {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            Integer valueOf = Integer.valueOf(((IMediaFile) obj).getMediaType());
            Object obj2 = linkedHashMap.get(valueOf);
            if (obj2 == null) {
                obj2 = new ArrayList();
                linkedHashMap.put(valueOf, obj2);
            }
            ((List) obj2).add(obj);
        }
        d0(arrayList, linkedHashMap, 2);
        d0(arrayList, linkedHashMap, 3);
        c O = c.O(arrayList);
        cr3.e(O, "just(searchResult)");
        return O;
    }

    public final LiveData g0() {
        return this.d;
    }

    public final c h0(String str) {
        if (this.b) {
            return p0(str);
        }
        return m0(str);
    }

    public final int i0(int i) {
        return i != 2 ? i != 3 ? R.string.setting_category_others : R.string.video : R.string.audio;
    }

    public final void j0(String str) {
        qr7 qr7Var = this.f;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
        c h0 = h0(str);
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.search.local.LocalSearchViewModel$loadFromDb$1
            {
                super(1);
            }

            @Override // o.vu2
            public final List<ry6> invoke(List<? extends ry6> list) {
                List<ry6> l0;
                LocalSearchViewModel localSearchViewModel = LocalSearchViewModel.this;
                cr3.e(list, "it");
                l0 = localSearchViewModel.l0(list);
                return l0;
            }
        };
        this.f = h0.S(new pu2() { // from class: o.u64
            @Override // o.pu2
            public final Object call(Object obj) {
                List k0;
                k0 = LocalSearchViewModel.k0(vu2.this, obj);
                return k0;
            }
        }).x0(q18.b).W(yh.c()).v0(new a());
    }

    public final List l0(List list) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        String str = this.e;
        if (str != null) {
            if (arrayList.isEmpty()) {
                arrayList.add(new ry6.b(str, 0, 2, null));
            } else {
                arrayList.add(new ry6.c(str, 0, 2, null));
            }
        }
        return arrayList;
    }

    public final c m0(final String str) {
        c K = c.K(new Callable() { // from class: o.y64
            @Override // java.util.concurrent.Callable
            public final Object call() {
                List n0;
                n0 = LocalSearchViewModel.n0(str);
                return n0;
            }
        });
        final LocalSearchViewModel$queryDownloadMedia$2 localSearchViewModel$queryDownloadMedia$2 = new LocalSearchViewModel$queryDownloadMedia$2(this);
        c F = K.F(new pu2() { // from class: o.z64
            @Override // o.pu2
            public final Object call(Object obj) {
                rx.c o0;
                o0 = LocalSearchViewModel.o0(vu2.this, obj);
                return o0;
            }
        });
        cr3.e(F, "fromCallable {\n      Tas… }.flatMap(this::convert)");
        return F;
    }

    @Override // o.gt8
    public void onCleared() {
        super.onCleared();
        qr7 qr7Var = this.f;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
    }

    public final c p0(final String str) {
        c K = c.K(new Callable() { // from class: o.v64
            @Override // java.util.concurrent.Callable
            public final Object call() {
                List q0;
                q0 = LocalSearchViewModel.q0(str);
                return q0;
            }
        });
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.search.local.LocalSearchViewModel$querySecretMedia$2
            {
                super(1);
            }

            @Override // o.vu2
            public final List<IMediaFile> invoke(List<m84> list) {
                lc3 lc3Var;
                lc3Var = LocalSearchViewModel.this.a;
                cr3.e(list, "it");
                ArrayList arrayList = new ArrayList(wu0.t(list, 10));
                for (m84 m84Var : list) {
                    arrayList.add(m84Var.b());
                }
                return lc3Var.P(arrayList);
            }
        };
        c S = K.S(new pu2() { // from class: o.w64
            @Override // o.pu2
            public final Object call(Object obj) {
                List r0;
                r0 = LocalSearchViewModel.r0(vu2.this, obj);
                return r0;
            }
        });
        final LocalSearchViewModel$querySecretMedia$3 localSearchViewModel$querySecretMedia$3 = new LocalSearchViewModel$querySecretMedia$3(this);
        c F = S.F(new pu2() { // from class: o.x64
            @Override // o.pu2
            public final Object call(Object obj) {
                rx.c s0;
                s0 = LocalSearchViewModel.s0(vu2.this, obj);
                return s0;
            }
        });
        cr3.e(F, "private fun querySecretM…::convertSearchModel)\n  }");
        return F;
    }

    public final void t0() {
        String str = this.e;
        if (str != null && str.length() != 0) {
            String str2 = this.e;
            cr3.c(str2);
            j0(str2);
        }
    }

    public final void u0(String str) {
        cr3.f(str, "query");
        this.e = str;
        if (str != null && str.length() != 0) {
            j0(str);
        } else {
            this.c.p(vu0.j());
        }
    }
}
