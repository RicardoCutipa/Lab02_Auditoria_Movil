package com.google.ads.interactivemedia.v3.internal;

import java.sql.Timestamp;
import java.util.Date;
/* loaded from: classes2.dex */
final class aav implements xl {
    @Override // com.google.ads.interactivemedia.v3.internal.xl
    public final <T> xj<T> a(wo woVar, abt<T> abtVar) {
        if (abtVar.a() != Timestamp.class) {
            return null;
        }
        return new aaw(this, woVar.a((Class) Date.class));
    }
}
