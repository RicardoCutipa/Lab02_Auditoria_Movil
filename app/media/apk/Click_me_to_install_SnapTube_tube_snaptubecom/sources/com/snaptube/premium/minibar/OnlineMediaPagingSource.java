package com.snaptube.premium.minibar;

import androidx.paging.PagingSource;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import java.util.List;
import kotlin.coroutines.Continuation;
import o.cr3;
import o.dd8;
import o.dr3;
import o.ml5;
import o.nn1;
import o.ru0;
import o.xd0;
/* loaded from: classes4.dex */
public final class OnlineMediaPagingSource extends PagingSource {
    public final String b = "OnlineMediaPagingSource";

    @Override // androidx.paging.PagingSource
    public Object e(PagingSource.a aVar, Continuation continuation) {
        return xd0.g(nn1.b(), new OnlineMediaPagingSource$load$2(aVar, this, null), continuation);
    }

    @Override // androidx.paging.PagingSource
    /* renamed from: h */
    public Long c(ml5 ml5Var) {
        cr3.f(ml5Var, RemoteConfigConstants$ResponseFieldKey.STATE);
        return null;
    }

    public final Object i(List list, Continuation continuation) {
        if (ru0.c(list)) {
            return dd8.a;
        }
        Object g = xd0.g(nn1.b(), new OnlineMediaPagingSource$setCachedStatus$2(list, null), continuation);
        if (g == dr3.f()) {
            return g;
        }
        return dd8.a;
    }
}
