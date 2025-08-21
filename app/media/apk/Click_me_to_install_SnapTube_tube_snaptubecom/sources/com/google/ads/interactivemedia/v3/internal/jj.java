package com.google.ads.interactivemedia.v3.internal;

import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
final class jj implements ji {
    @Override // com.google.ads.interactivemedia.v3.internal.ji
    public final List<jf> a(String str, boolean z) throws jm {
        List<jf> a = jl.a(str, z);
        if (a.isEmpty()) {
            return Collections.emptyList();
        }
        return Collections.singletonList(a.get(0));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ji
    public final jf a() throws jm {
        return jl.a();
    }
}
