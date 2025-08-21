package com.snaptube.premium.localplay.background;

import android.net.Uri;
import com.snaptube.premium.localplay.LocalPlayConfig;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.b;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.cr3;
import o.dd8;
import o.et1;
import o.ht1;
import o.i14;
import o.i57;
import o.ng4;
import o.tm6;
import o.tu2;
import o.wu0;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class DynamicBackgroundManager {
    public static final DynamicBackgroundManager a;
    public static final et1 b;
    public static final i14 c;

    static {
        DynamicBackgroundManager dynamicBackgroundManager = new DynamicBackgroundManager();
        a = dynamicBackgroundManager;
        b = ht1.j(GlobalConfig.getAppContext());
        c = b.b(new tu2() { // from class: com.snaptube.premium.localplay.background.DynamicBackgroundManager$backgroundItems$2
            @Override // o.tu2
            @NotNull
            public final List<Background> invoke() {
                return LocalPlayConfig.b.b();
            }
        });
        dynamicBackgroundManager.c();
    }

    public final void c() {
        tm6.d(null, new tu2() { // from class: com.snaptube.premium.localplay.background.DynamicBackgroundManager$deleteNonConfigCaches$1
            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m146invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m146invoke() {
                et1 et1Var;
                List<Background> d;
                et1 et1Var2;
                et1Var = DynamicBackgroundManager.b;
                Set g = et1Var.g();
                d = DynamicBackgroundManager.a.d();
                ArrayList arrayList = new ArrayList(wu0.t(d, 10));
                for (Background background : d) {
                    arrayList.add(String.valueOf(background.getIndex()));
                }
                Set O0 = CollectionsKt___CollectionsKt.O0(arrayList);
                cr3.e(g, "downloadedItemsIds");
                for (String str : i57.j(g, O0)) {
                    et1Var2 = DynamicBackgroundManager.b;
                    et1Var2.k(str);
                }
            }
        }, 1, null);
    }

    public final List d() {
        return (List) c.getValue();
    }

    public final Background e(String str) {
        cr3.f(str, "lyricPath");
        int size = d().size();
        if (size < 0) {
            return null;
        }
        return (Background) d().get(Math.abs(ng4.e(str).hashCode() % size));
    }

    public final boolean f(List list) {
        Object obj;
        Iterator it2 = list.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (!b.h(String.valueOf(((Background) obj).getIndex()))) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        if (obj == null) {
            return true;
        }
        return false;
    }

    public final void g() {
        if (f(d())) {
            return;
        }
        b.l();
        for (Background background : d()) {
            et1 et1Var = b;
            String valueOf = String.valueOf(background.getIndex());
            Uri parse = Uri.parse(background.getMp4Url());
            cr3.e(parse, "parse(this)");
            et1Var.m(valueOf, parse);
        }
    }

    public final void h() {
        b.j();
    }
}
