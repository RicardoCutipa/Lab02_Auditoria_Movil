package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.util.Locale;
import java.util.StringTokenizer;
/* loaded from: classes2.dex */
final class aay extends xj<Locale> {
    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ Locale read(abu abuVar) throws IOException {
        String str;
        String str2;
        String str3 = null;
        if (abuVar.f() == abw.NULL) {
            abuVar.j();
            return null;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(abuVar.h(), "_");
        if (stringTokenizer.hasMoreElements()) {
            str = stringTokenizer.nextToken();
        } else {
            str = null;
        }
        if (stringTokenizer.hasMoreElements()) {
            str2 = stringTokenizer.nextToken();
        } else {
            str2 = null;
        }
        if (stringTokenizer.hasMoreElements()) {
            str3 = stringTokenizer.nextToken();
        }
        if (str2 == null && str3 == null) {
            return new Locale(str);
        }
        if (str3 == null) {
            return new Locale(str, str2);
        }
        return new Locale(str, str2, str3);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ void write(abx abxVar, Locale locale) throws IOException {
        String locale2;
        Locale locale3 = locale;
        if (locale3 == null) {
            locale2 = null;
        } else {
            locale2 = locale3.toString();
        }
        abxVar.b(locale2);
    }
}
