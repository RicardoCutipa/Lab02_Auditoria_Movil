package com.google.gson.internal.sql;

import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonToken;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import o.b03;
import o.ja8;
import o.ka8;
import o.sw3;
import o.wv3;
/* loaded from: classes2.dex */
public final class SqlTimeTypeAdapter extends ja8 {
    public static final ka8 b = new ka8() { // from class: com.google.gson.internal.sql.SqlTimeTypeAdapter.1
        @Override // o.ka8
        public ja8 a(b03 b03Var, TypeToken typeToken) {
            if (typeToken.getRawType() != Time.class) {
                return null;
            }
            return new SqlTimeTypeAdapter();
        }
    };
    public final DateFormat a;

    @Override // o.ja8
    /* renamed from: e */
    public Time b(wv3 wv3Var) {
        Time time;
        if (wv3Var.n0() == JsonToken.NULL) {
            wv3Var.d0();
            return null;
        }
        String g0 = wv3Var.g0();
        try {
            synchronized (this) {
                time = new Time(this.a.parse(g0).getTime());
            }
            return time;
        } catch (ParseException e) {
            throw new JsonSyntaxException("Failed parsing '" + g0 + "' as SQL Time; at path " + wv3Var.o(), e);
        }
    }

    @Override // o.ja8
    /* renamed from: f */
    public void d(sw3 sw3Var, Time time) {
        String format;
        if (time == null) {
            sw3Var.v();
            return;
        }
        synchronized (this) {
            format = this.a.format((Date) time);
        }
        sw3Var.r0(format);
    }

    private SqlTimeTypeAdapter() {
        this.a = new SimpleDateFormat("hh:mm:ss a");
    }
}
