package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonToken;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import o.b03;
import o.et3;
import o.i16;
import o.ja8;
import o.ka8;
import o.sf3;
import o.sw3;
import o.wv3;
/* loaded from: classes2.dex */
public final class DateTypeAdapter extends ja8 {
    public static final ka8 b = new ka8() { // from class: com.google.gson.internal.bind.DateTypeAdapter.1
        @Override // o.ka8
        public ja8 a(b03 b03Var, TypeToken typeToken) {
            if (typeToken.getRawType() == Date.class) {
                return new DateTypeAdapter();
            }
            return null;
        }
    };
    public final List a;

    public DateTypeAdapter() {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (et3.d()) {
            arrayList.add(i16.c(2, 2));
        }
    }

    public final Date e(wv3 wv3Var) {
        String g0 = wv3Var.g0();
        synchronized (this.a) {
            try {
                for (DateFormat dateFormat : this.a) {
                    try {
                        return dateFormat.parse(g0);
                    } catch (ParseException unused) {
                    }
                }
                try {
                    return sf3.c(g0, new ParsePosition(0));
                } catch (ParseException e) {
                    throw new JsonSyntaxException("Failed parsing '" + g0 + "' as Date; at path " + wv3Var.o(), e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o.ja8
    /* renamed from: f */
    public Date b(wv3 wv3Var) {
        if (wv3Var.n0() == JsonToken.NULL) {
            wv3Var.d0();
            return null;
        }
        return e(wv3Var);
    }

    @Override // o.ja8
    /* renamed from: g */
    public void d(sw3 sw3Var, Date date) {
        String format;
        if (date == null) {
            sw3Var.v();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.a.get(0);
        synchronized (this.a) {
            format = dateFormat.format(date);
        }
        sw3Var.r0(format);
    }
}
