package com.dayuwuxian.clean.repository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.cr3;
import o.io2;
import o.jv2;
import o.mo2;
import o.nn1;
import org.jetbrains.annotations.NotNull;
import snap.clean.boost.fast.security.master.data.JunkInfoDao;
import snap.clean.boost.fast.security.master.data.JunkSizeInfo;
/* loaded from: classes2.dex */
public final class JunkInfoRepository {
    public final JunkInfoDao a;

    public JunkInfoRepository(JunkInfoDao junkInfoDao) {
        cr3.f(junkInfoDao, "dao");
        this.a = junkInfoDao;
    }

    public final void c(List list) {
        cr3.f(list, "pathList");
        for (List<String> list2 : CollectionsKt___CollectionsKt.O(list, 10)) {
            this.a.deleteByPathList(list2);
        }
    }

    public final List d(int i) {
        return e(100, i, new jv2() { // from class: com.dayuwuxian.clean.repository.JunkInfoRepository$getAllSizePaging$1
            {
                super(2);
            }

            @Override // o.jv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Number) obj).intValue(), ((Number) obj2).intValue());
            }

            @NotNull
            public final List<JunkSizeInfo> invoke(int i2, int i3) {
                JunkInfoDao junkInfoDao;
                junkInfoDao = JunkInfoRepository.this.a;
                return junkInfoDao.getAllSizePaging(i2, i3);
            }
        });
    }

    public final List e(int i, int i2, jv2 jv2Var) {
        ArrayList arrayList = new ArrayList();
        int i3 = i2 / i;
        int i4 = 0;
        do {
            arrayList.addAll((Collection) jv2Var.invoke(Integer.valueOf(i), Integer.valueOf(i4 * i)));
            i4++;
        } while (i4 < i3);
        int i5 = i2 % i;
        if (i5 == 0) {
            return arrayList;
        }
        arrayList.addAll((Collection) jv2Var.invoke(Integer.valueOf(i5), Integer.valueOf(i4 * i)));
        return arrayList;
    }

    public final io2 f() {
        return mo2.I(mo2.g(mo2.E(new JunkInfoRepository$getJunkSizeInfos$$inlined$transform$1(this.a.getTotalDataCountFlow(), null, this)), new JunkInfoRepository$getJunkSizeInfos$2(null)), nn1.b());
    }
}
