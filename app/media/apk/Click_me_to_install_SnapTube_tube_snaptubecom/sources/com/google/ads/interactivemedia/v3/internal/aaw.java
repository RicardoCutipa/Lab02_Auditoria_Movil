package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.Date;
/* loaded from: classes2.dex */
final class aaw extends xj<Timestamp> {
    private final /* synthetic */ xj a;

    public aaw(aav aavVar, xj xjVar) {
        this.a = xjVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ Timestamp read(abu abuVar) throws IOException {
        Date date = (Date) this.a.read(abuVar);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ void write(abx abxVar, Timestamp timestamp) throws IOException {
        this.a.write(abxVar, timestamp);
    }
}
