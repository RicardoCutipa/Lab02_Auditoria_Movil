package com.google.gson.internal.sql;

import com.google.gson.reflect.TypeToken;
import java.sql.Timestamp;
import java.util.Date;
import o.b03;
import o.ja8;
import o.ka8;
import o.sw3;
import o.wv3;
/* loaded from: classes2.dex */
public class SqlTimestampTypeAdapter extends ja8 {
    public static final ka8 b = new ka8() { // from class: com.google.gson.internal.sql.SqlTimestampTypeAdapter.1
        @Override // o.ka8
        public ja8 a(b03 b03Var, TypeToken typeToken) {
            if (typeToken.getRawType() != Timestamp.class) {
                return null;
            }
            return new SqlTimestampTypeAdapter(b03Var.s(Date.class));
        }
    };
    public final ja8 a;

    @Override // o.ja8
    /* renamed from: e */
    public Timestamp b(wv3 wv3Var) {
        Date date = (Date) this.a.b(wv3Var);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }

    @Override // o.ja8
    /* renamed from: f */
    public void d(sw3 sw3Var, Timestamp timestamp) {
        this.a.d(sw3Var, timestamp);
    }

    public SqlTimestampTypeAdapter(ja8 ja8Var) {
        this.a = ja8Var;
    }
}
