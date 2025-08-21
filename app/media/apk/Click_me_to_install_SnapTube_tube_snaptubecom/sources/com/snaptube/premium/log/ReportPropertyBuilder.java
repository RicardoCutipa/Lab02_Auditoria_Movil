package com.snaptube.premium.log;

import android.text.TextUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import o.fb1;
import o.j10;
import o.nf3;
import o.sv3;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class ReportPropertyBuilder implements nf3 {
    public static SimpleDateFormat d;
    public final Map a = new ConcurrentHashMap();
    public String b;
    public long c;

    public static nf3 e() {
        return new ReportPropertyBuilder();
    }

    @Override // o.nf3
    public nf3 a(long j) {
        this.c = j;
        return this;
    }

    @Override // o.nf3
    public nf3 addAllProperties(JSONObject jSONObject) {
        if (jSONObject == null) {
            return this;
        }
        try {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (!jSONObject.isNull(next)) {
                    setProperty(next, jSONObject.get(next));
                }
            }
        } catch (JSONException e) {
            ProductionEnv.throwExceptForDebugging(e);
        }
        return this;
    }

    @Override // o.nf3
    public nf3 b(Map map) {
        if (map != null && !map.isEmpty()) {
            try {
                for (Map.Entry entry : map.entrySet()) {
                    if (entry.getKey() != null) {
                        setProperty((String) entry.getKey(), entry.getValue());
                    }
                }
            } catch (Throwable th) {
                ProductionEnv.throwExceptForDebugging(th);
            }
        }
        return this;
    }

    @Override // o.nf3
    public JSONObject build() {
        return new JSONObject(this.a);
    }

    @Override // o.nf3
    public long c() {
        return this.c;
    }

    public final synchronized String d(Date date) {
        try {
            if (d == null) {
                d = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss.SSS", Locale.US);
            }
        } catch (Throwable th) {
            throw th;
        }
        return d.format(date);
    }

    @Override // o.nf3
    public String getAction() {
        return (String) this.a.get("action");
    }

    @Override // o.nf3
    public String getEventName() {
        return this.b;
    }

    @Override // o.nf3
    public Map getPropertyMap() {
        return this.a;
    }

    @Override // o.nf3
    public void reportEvent() {
        ((j10) fb1.a(GlobalConfig.getAppContext())).K0().g(this);
    }

    @Override // o.nf3
    public nf3 setAction(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.a.put("action", str);
        }
        return this;
    }

    @Override // o.nf3
    public nf3 setEventName(String str) {
        this.b = str;
        return this;
    }

    @Override // o.nf3
    public nf3 setProperty(String str, Object obj) {
        if (obj == null) {
            return this;
        }
        if (obj instanceof Date) {
            try {
                obj = d((Date) obj);
            } catch (Throwable th) {
                ProductionEnv.throwExceptForDebugging(th);
            }
        }
        try {
            if (obj instanceof sv3) {
                if (((sv3) obj).q()) {
                    obj = Boolean.valueOf(((sv3) obj).a());
                } else if (((sv3) obj).s()) {
                    obj = Long.valueOf(((sv3) obj).p().longValue());
                } else if (((sv3) obj).t()) {
                    obj = ((sv3) obj).k();
                }
            }
        } catch (Throwable unused) {
        }
        this.a.put(str, obj);
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("event name = " + getEventName());
        sb.append(", action = " + this.a.get("action") + "\n");
        for (String str : this.a.keySet()) {
            if (!TextUtils.equals(str, "action")) {
                String obj = this.a.get(str).toString();
                sb.append(str + "=" + obj + ", ");
            }
        }
        return sb.toString();
    }

    @Override // o.nf3
    public nf3 addAllProperties(String str) {
        if (TextUtils.isEmpty(str)) {
            return this;
        }
        try {
            addAllProperties(new JSONObject(str));
        } catch (JSONException e) {
            ProductionEnv.throwExceptForDebugging(e);
        }
        return this;
    }
}
