package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
/* loaded from: classes2.dex */
public final class zu extends xj<Date> {
    public static final xl a = new zv();
    private final DateFormat b = new SimpleDateFormat("MMM d, yyyy");

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.ads.interactivemedia.v3.internal.xj
    /* renamed from: a */
    public final synchronized Date read(abu abuVar) throws IOException {
        if (abuVar.f() == abw.NULL) {
            abuVar.j();
            return null;
        }
        try {
            return new Date(this.b.parse(abuVar.h()).getTime());
        } catch (ParseException e) {
            throw new xh(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.ads.interactivemedia.v3.internal.xj
    /* renamed from: a */
    public final synchronized void write(abx abxVar, Date date) throws IOException {
        abxVar.b(date == null ? null : this.b.format((java.util.Date) date));
    }
}
