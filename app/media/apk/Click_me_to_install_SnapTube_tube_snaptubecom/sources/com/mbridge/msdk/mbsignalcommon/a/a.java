package com.mbridge.msdk.mbsignalcommon.a;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.entity.n;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.same.report.e.b;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.mbsignalcommon.windvane.g;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class a {
    private static final String c = "a";
    private String d = "handlerNativeResult";
    int a = 0;
    int b = 1;

    /* renamed from: com.mbridge.msdk.mbsignalcommon.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static final class C0304a {
        private static a a = new a();
    }

    public static a a() {
        return C0304a.a;
    }

    public final void a(Object obj, String str, JSONArray jSONArray, int i) {
        String str2;
        String str3;
        String str4;
        String str5;
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        JSONObject optJSONObject3;
        JSONObject optJSONObject4;
        JSONObject optJSONObject5;
        JSONObject optJSONObject6;
        JSONObject optJSONObject7;
        JSONObject optJSONObject8;
        JSONObject optJSONObject9;
        JSONObject optJSONObject10;
        JSONObject optJSONObject11;
        int i2;
        try {
            if (jSONArray == null) {
                a(this.b, "called reporter failed, params empty", obj);
                return;
            }
            int length = jSONArray.length();
            if (length == 0) {
                a(this.b, "called reporter failed, params empty", obj);
                return;
            }
            if ("reportMessageR".equalsIgnoreCase(str)) {
                StringBuffer stringBuffer = new StringBuffer();
                int i3 = 0;
                while (true) {
                    i2 = length - 1;
                    if (i3 >= i2) {
                        break;
                    }
                    JSONObject optJSONObject12 = jSONArray.optJSONObject(i3);
                    if (optJSONObject12 != null) {
                        stringBuffer.append(optJSONObject12.optString("key"));
                        stringBuffer.append("=");
                        stringBuffer.append(optJSONObject12.opt("value"));
                        stringBuffer.append("&");
                    }
                    i3++;
                }
                JSONObject optJSONObject13 = jSONArray.optJSONObject(i2);
                if (optJSONObject13 != null) {
                    stringBuffer.append(optJSONObject13.optString("key"));
                    stringBuffer.append("=");
                    stringBuffer.append(optJSONObject13.opt("value"));
                }
                String stringBuffer2 = stringBuffer.toString();
                Context c2 = c.m().c();
                if (c2 != null && !TextUtils.isEmpty(stringBuffer2)) {
                    try {
                        new com.mbridge.msdk.foundation.same.report.e.a(c2).post(0, d.f().c, q.a(stringBuffer2, c2), new b() { // from class: com.mbridge.msdk.mbsignalcommon.a.a.1
                            @Override // com.mbridge.msdk.foundation.same.report.e.b
                            public final void onFailed(String str6) {
                                ad.b(a.c, str6);
                            }

                            @Override // com.mbridge.msdk.foundation.same.report.e.b
                            public final void onSuccess(String str6) {
                                ad.b(a.c, str6);
                            }
                        });
                    } catch (Exception e) {
                        ad.b(c, e.getMessage());
                    }
                }
            } else if ("reportMessageD".equalsIgnoreCase(str)) {
                String str6 = "";
                if (length <= 0 || (optJSONObject11 = jSONArray.optJSONObject(0)) == null) {
                    str2 = "";
                } else {
                    str2 = optJSONObject11.getString("value");
                }
                int i4 = (length <= 1 || (optJSONObject10 = jSONArray.optJSONObject(1)) == null) ? -1 : optJSONObject10.getInt("value");
                int i5 = (length <= 2 || (optJSONObject9 = jSONArray.optJSONObject(2)) == null) ? -1 : optJSONObject9.getInt("value");
                int i6 = (length <= 3 || (optJSONObject8 = jSONArray.optJSONObject(3)) == null) ? -1 : optJSONObject8.getInt("value");
                int i7 = (length <= 4 || (optJSONObject7 = jSONArray.optJSONObject(4)) == null) ? -1 : optJSONObject7.getInt("value");
                if (length <= 5 || (optJSONObject6 = jSONArray.optJSONObject(5)) == null) {
                    str3 = "";
                } else {
                    str3 = optJSONObject6.getString("value");
                }
                if (length <= 6 || (optJSONObject5 = jSONArray.optJSONObject(6)) == null) {
                    str4 = "";
                } else {
                    str4 = optJSONObject5.getString("value");
                }
                int i8 = (length <= 7 || (optJSONObject4 = jSONArray.optJSONObject(7)) == null) ? -1 : optJSONObject4.getInt("value");
                if (length <= 8 || (optJSONObject3 = jSONArray.optJSONObject(8)) == null) {
                    str5 = "";
                } else {
                    str5 = optJSONObject3.getString("value");
                }
                int i9 = (length <= 9 || (optJSONObject2 = jSONArray.optJSONObject(9)) == null) ? -1 : optJSONObject2.getInt("value");
                if (length > 10 && (optJSONObject = jSONArray.optJSONObject(10)) != null) {
                    str6 = optJSONObject.getString("value");
                }
                String str7 = str6;
                Context c3 = c.m().c();
                if (c3 != null) {
                    com.mbridge.msdk.foundation.db.q.a(h.a(c3)).a(new n(str2, i4, i5, i6, i7, str3, str4, i8, str5, i9, str7));
                }
            }
            a(this.a, "called reporter success", obj);
        } catch (Throwable th) {
            ad.a(c, th.getMessage());
            a(this.b, "exception: " + th.getMessage(), obj);
        }
    }

    private void a(int i, String str, Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            jSONObject.put("message", str);
            g.a().a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (JSONException e) {
            ad.a(c, e.getMessage());
        } catch (Throwable th) {
            ad.a(c, th.getMessage());
        }
    }
}
