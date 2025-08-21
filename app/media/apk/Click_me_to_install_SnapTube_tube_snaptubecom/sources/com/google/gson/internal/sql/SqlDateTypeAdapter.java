package com.google.gson.internal.sql;

import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonToken;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import o.b03;
import o.ja8;
import o.ka8;
import o.sw3;
import o.wv3;
/* loaded from: classes2.dex */
public final class SqlDateTypeAdapter extends ja8 {
    public static final ka8 b = new ka8() { // from class: com.google.gson.internal.sql.SqlDateTypeAdapter.1
        @Override // o.ka8
        public ja8 a(b03 b03Var, TypeToken typeToken) {
            if (typeToken.getRawType() != Date.class) {
                return null;
            }
            return new SqlDateTypeAdapter();
        }
    };
    public final DateFormat a;

    @Override // o.ja8
    /* renamed from: e */
    public Date b(wv3 wv3Var) {
        java.util.Date parse;
        if (wv3Var.n0() == JsonToken.NULL) {
            wv3Var.d0();
            return null;
        }
        String g0 = wv3Var.g0();
        try {
            synchronized (this) {
                parse = this.a.parse(g0);
            }
            return new Date(parse.getTime());
        } catch (ParseException e) {
            throw new JsonSyntaxException("Failed parsing '" + g0 + "' as SQL Date; at path " + wv3Var.o(), e);
        }
    }

    @Override // o.ja8
    /* renamed from: f */
    public void d(sw3 sw3Var, Date date) {
        String format;
        if (date == null) {
            sw3Var.v();
            return;
        }
        synchronized (this) {
            format = this.a.format((java.util.Date) date);
        }
        sw3Var.r0(format);
    }

    private SqlDateTypeAdapter() {
        this.a = new SimpleDateFormat("MMM d, yyyy");
    }
}
