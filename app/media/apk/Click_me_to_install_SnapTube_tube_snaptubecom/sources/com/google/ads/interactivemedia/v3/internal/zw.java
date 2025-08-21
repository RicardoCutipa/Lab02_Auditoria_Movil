package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
/* loaded from: classes2.dex */
public final class zw extends xj<Time> {
    public static final xl a = new zx();
    private final DateFormat b = new SimpleDateFormat("hh:mm:ss a");

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.ads.interactivemedia.v3.internal.xj
    /* renamed from: a */
    public final synchronized Time read(abu abuVar) throws IOException {
        if (abuVar.f() == abw.NULL) {
            abuVar.j();
            return null;
        }
        try {
            return new Time(this.b.parse(abuVar.h()).getTime());
        } catch (ParseException e) {
            throw new xh(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.ads.interactivemedia.v3.internal.xj
    /* renamed from: a */
    public final synchronized void write(abx abxVar, Time time) throws IOException {
        abxVar.b(time == null ? null : this.b.format((Date) time));
    }
}
