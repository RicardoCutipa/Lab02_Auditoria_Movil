package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
/* loaded from: classes2.dex */
public final class zg extends xj<Date> {
    public static final xl a = new zh();
    private final List<DateFormat> b;

    public zg() {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (yl.b()) {
            arrayList.add(qi.a(2, 2));
        }
    }

    private final synchronized Date a(String str) {
        for (DateFormat dateFormat : this.b) {
            try {
                return dateFormat.parse(str);
            } catch (ParseException unused) {
            }
        }
        try {
            return abp.a(str, new ParsePosition(0));
        } catch (ParseException e) {
            throw new xh(str, e);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ Date read(abu abuVar) throws IOException {
        if (abuVar.f() == abw.NULL) {
            abuVar.j();
            return null;
        }
        return a(abuVar.h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.ads.interactivemedia.v3.internal.xj
    /* renamed from: a */
    public final synchronized void write(abx abxVar, Date date) throws IOException {
        if (date == null) {
            abxVar.f();
        } else {
            abxVar.b(this.b.get(0).format(date));
        }
    }
}
