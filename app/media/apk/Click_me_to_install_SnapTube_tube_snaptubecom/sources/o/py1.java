package o;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.dywx.dyapm.DyApmConfig;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.Format;
import com.tencent.matrix.trace.tracer.FrameTracer$DropStatus;
import com.tencent.matrix.util.DeviceUtil;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class py1 {
    public static String a;
    public static String b;
    public static String c;

    public static v52 a(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("scene");
            String string2 = jSONObject.getString(Format.Fields.TAG);
            String string3 = jSONObject.getString("stackKey");
            String string4 = jSONObject.getString("threadStack");
            boolean z = jSONObject.getBoolean("isProcessForeground");
            String string5 = jSONObject.getString("process");
            long j = jSONObject.getLong(SiteExtractLog.INFO_TIME);
            v52 v52Var = new v52();
            v52Var.b = string;
            v52Var.a = string2;
            v52Var.f = string5;
            v52Var.g = j;
            v52Var.d = string3;
            v52Var.e = string4;
            v52Var.c = z;
            return v52Var;
        } catch (Exception e) {
            Log.e("DyApm_TAG", "convert Json To EvilTraceData e = " + e.toString());
            return null;
        }
    }

    public static jq2 b(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("scene");
            int i = jSONObject.getInt("sumFrame");
            double doubleValue = ((Double) jSONObject.get("sumFrameCost")).doubleValue();
            int i2 = jSONObject.getInt("sumDroppedFrame");
            JSONObject jSONObject2 = jSONObject.getJSONObject("dropLevel");
            FrameTracer$DropStatus frameTracer$DropStatus = FrameTracer$DropStatus.DROPPED_FROZEN;
            int i3 = jSONObject2.getInt(frameTracer$DropStatus.name());
            FrameTracer$DropStatus frameTracer$DropStatus2 = FrameTracer$DropStatus.DROPPED_HIGH;
            int i4 = jSONObject2.getInt(frameTracer$DropStatus2.name());
            FrameTracer$DropStatus frameTracer$DropStatus3 = FrameTracer$DropStatus.DROPPED_MIDDLE;
            int i5 = jSONObject2.getInt(frameTracer$DropStatus3.name());
            FrameTracer$DropStatus frameTracer$DropStatus4 = FrameTracer$DropStatus.DROPPED_NORMAL;
            int i6 = jSONObject2.getInt(frameTracer$DropStatus4.name());
            FrameTracer$DropStatus frameTracer$DropStatus5 = FrameTracer$DropStatus.DROPPED_BEST;
            int i7 = jSONObject2.getInt(frameTracer$DropStatus5.name());
            JSONObject jSONObject3 = jSONObject.getJSONObject("dropSum");
            int i8 = jSONObject3.getInt(frameTracer$DropStatus.name());
            int i9 = jSONObject3.getInt(frameTracer$DropStatus2.name());
            int i10 = jSONObject3.getInt(frameTracer$DropStatus3.name());
            int i11 = jSONObject3.getInt(frameTracer$DropStatus4.name());
            int i12 = jSONObject3.getInt(frameTracer$DropStatus5.name());
            double doubleValue2 = ((Double) jSONObject.get("fps")).doubleValue();
            String string2 = jSONObject.getString(Format.Fields.TAG);
            String string3 = jSONObject.getString("process");
            long j = jSONObject.getLong(SiteExtractLog.INFO_TIME);
            jq2 jq2Var = new jq2();
            jq2Var.b = string;
            jq2Var.a = string2;
            jq2Var.q = string3;
            jq2Var.r = j;
            jq2Var.p = doubleValue2;
            jq2Var.c = i;
            jq2Var.d = doubleValue;
            jq2Var.e = i2;
            jq2Var.f = i3;
            jq2Var.g = i4;
            jq2Var.h = i5;
            jq2Var.i = i6;
            jq2Var.j = i7;
            jq2Var.k = i8;
            jq2Var.l = i9;
            jq2Var.m = i10;
            jq2Var.n = i11;
            jq2Var.f586o = i12;
            return jq2Var;
        } catch (Exception e) {
            Log.e("DyApm_TAG", "convert Json To FpsData e = " + e.toString());
            return null;
        }
    }

    public static String c(Context context) {
        Integer num;
        JSONObject jSONObject = new JSONObject();
        try {
            try {
                if (TextUtils.isEmpty(a)) {
                    a = iq4.a(DeviceUtil.f(context));
                }
                if (!TextUtils.isEmpty(a)) {
                    jSONObject.put("mem", a);
                }
                if (TextUtils.isEmpty(c)) {
                    c = DeviceUtil.c(context).name();
                }
                if (!TextUtils.isEmpty(c)) {
                    jSONObject.put("machine", c);
                }
                if (TextUtils.isEmpty(b)) {
                    String a2 = iq4.a(DeviceUtil.d(context));
                    b = a2;
                    jSONObject.put("mem_free", a2);
                }
                ty1 e = com.dywx.dyapm.a.d().e();
                if (e != null) {
                    HashMap q = e.q();
                    if (q != null && (num = (Integer) q.get("mem_totalPss")) != null && num.intValue() != 0) {
                        for (Map.Entry entry : q.entrySet()) {
                            jSONObject.put((String) entry.getKey(), entry.getValue());
                        }
                    }
                    String p = e.p();
                    if (!TextUtils.isEmpty(p)) {
                        b = p;
                        jSONObject.put("mem_free", p);
                    }
                }
                com.dywx.dyapm.a.d().b();
            } catch (Exception e2) {
                hj4.b("DyApm_TAG", "get Device Raw Report Data e = " + e2.toString(), new Object[0]);
            }
            return jSONObject.toString();
        } catch (Throwable th) {
            jSONObject.toString();
            throw th;
        }
    }

    public static String d(jq2 jq2Var) {
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        double d7;
        double d8;
        double d9;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fps", jq2Var.p);
            jSONObject.put("fps_scene", jq2Var.b);
            jSONObject.put("sumFrame", jq2Var.c);
            jSONObject.put("sumDroppedFrame", jq2Var.e);
            jSONObject.put("sumFrameCost", jq2Var.d);
            jSONObject.put(jq2.s, jq2Var.f);
            jSONObject.put(jq2.t, jq2Var.g);
            jSONObject.put(jq2.u, jq2Var.h);
            jSONObject.put(jq2.v, jq2Var.i);
            jSONObject.put(jq2.w, jq2Var.j);
            jSONObject.put(jq2.x, jq2Var.k);
            jSONObject.put(jq2.y, jq2Var.l);
            jSONObject.put(jq2.z, jq2Var.m);
            jSONObject.put(jq2.A, jq2Var.n);
            jSONObject.put(jq2.B, jq2Var.f586o);
            String str = jq2.C;
            float f = jq2Var.c;
            double d10 = 0.0d;
            if (f == 0.0f) {
                d = 0.0d;
            } else {
                d = jq2Var.f / f;
            }
            jSONObject.put(str, d);
            String str2 = jq2.D;
            float f2 = jq2Var.c;
            if (f2 == 0.0f) {
                d2 = 0.0d;
            } else {
                d2 = jq2Var.g / f2;
            }
            jSONObject.put(str2, d2);
            String str3 = jq2.E;
            float f3 = jq2Var.c;
            if (f3 == 0.0f) {
                d3 = 0.0d;
            } else {
                d3 = jq2Var.h / f3;
            }
            jSONObject.put(str3, d3);
            String str4 = jq2.F;
            float f4 = jq2Var.c;
            if (f4 == 0.0f) {
                d4 = 0.0d;
            } else {
                d4 = jq2Var.i / f4;
            }
            jSONObject.put(str4, d4);
            String str5 = jq2.G;
            float f5 = jq2Var.c;
            if (f5 == 0.0f) {
                d5 = 0.0d;
            } else {
                d5 = jq2Var.j / f5;
            }
            jSONObject.put(str5, d5);
            String str6 = jq2.H;
            float f6 = jq2Var.e;
            if (f6 == 0.0f) {
                d6 = 0.0d;
            } else {
                d6 = jq2Var.k / f6;
            }
            jSONObject.put(str6, d6);
            String str7 = jq2.I;
            float f7 = jq2Var.e;
            if (f7 == 0.0f) {
                d7 = 0.0d;
            } else {
                d7 = jq2Var.l / f7;
            }
            jSONObject.put(str7, d7);
            String str8 = jq2.J;
            float f8 = jq2Var.e;
            if (f8 == 0.0f) {
                d8 = 0.0d;
            } else {
                d8 = jq2Var.m / f8;
            }
            jSONObject.put(str8, d8);
            String str9 = jq2.K;
            float f9 = jq2Var.e;
            if (f9 == 0.0f) {
                d9 = 0.0d;
            } else {
                d9 = jq2Var.n / f9;
            }
            jSONObject.put(str9, d9);
            String str10 = jq2.L;
            float f10 = jq2Var.e;
            if (f10 != 0.0f) {
                d10 = jq2Var.f586o / f10;
            }
            jSONObject.put(str10, d10);
            return jSONObject.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static DyApmConfig.SampleStrategy e() {
        DyApmConfig c2 = com.dywx.dyapm.a.d().c();
        if (c2 != null) {
            return c2.c();
        }
        return DyApmConfig.SampleStrategy.DefaultStrategy;
    }

    public static boolean f() {
        DyApmConfig c2 = com.dywx.dyapm.a.d().c();
        if (c2 != null && c2.d()) {
            return true;
        }
        return false;
    }

    public static boolean g(String str) {
        DyApmConfig c2 = com.dywx.dyapm.a.d().c();
        if (c2 != null && c2.b() != null && c2.b().contains(str)) {
            return true;
        }
        return false;
    }

    public static boolean h() {
        DyApmConfig c2 = com.dywx.dyapm.a.d().c();
        if (c2 != null && c2.c() == DyApmConfig.SampleStrategy.TestStrategy) {
            return true;
        }
        return false;
    }
}
