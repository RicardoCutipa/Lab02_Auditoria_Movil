package com.snaptube.premium.reyclerbin;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import o.cr3;
import o.dd8;
import o.lk4;
import o.ok4;
import o.pk4;
import o.tm6;
import o.tu2;
import o.vu0;
/* loaded from: classes4.dex */
public final class MediaBakProvider {
    public static final MediaBakProvider a = new MediaBakProvider();
    public static final ok4 b = c.a.a(new pk4(null, 1, null));

    public static final void b(final List list) {
        cr3.f(list, "list");
        tm6.d(null, new tu2() { // from class: com.snaptube.premium.reyclerbin.MediaBakProvider$asyncDelete$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m182invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m182invoke() {
                ok4 ok4Var;
                ok4Var = MediaBakProvider.b;
                ok4Var.b(list);
            }
        }, 1, null);
    }

    public static final List c() {
        List e = a.e();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : e) {
            Boolean valueOf = Boolean.valueOf(new File(((lk4) obj).g()).exists());
            Object obj2 = linkedHashMap.get(valueOf);
            if (obj2 == null) {
                obj2 = new ArrayList();
                linkedHashMap.put(valueOf, obj2);
            }
            ((List) obj2).add(obj);
        }
        List list = (List) linkedHashMap.get(Boolean.FALSE);
        if (list != null) {
            b(list);
        }
        List list2 = (List) linkedHashMap.get(Boolean.TRUE);
        if (list2 == null) {
            return vu0.j();
        }
        return list2;
    }

    public static final boolean f(String str, String str2) {
        cr3.f(str, "oldPath");
        cr3.f(str2, "newPath");
        ok4 ok4Var = b;
        lk4 c = ok4Var.c(str);
        if (c != null) {
            ok4Var.e(c);
            ok4Var.d(c.a(str2));
            return true;
        }
        return false;
    }

    public final void d(List list) {
        cr3.f(list, "list");
        b.a(list);
    }

    public final List e() {
        List f = b.f();
        if (f == null) {
            return new ArrayList();
        }
        return f;
    }
}
