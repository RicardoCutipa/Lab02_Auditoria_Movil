package com.snaptube.extractor.pluginlib.common;

import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.video.videoextractor.net.HttpHeader;
import com.snaptube.video.videoextractor.net.HttpRequest;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import o.b03;
import o.gm3;
import o.j73;
import okio.ByteString;
/* loaded from: classes3.dex */
public class HostAppHttpExecutor {
    public b03 a;

    public static Map e(b03 b03Var, j73 j73Var) {
        HashMap hashMap = new HashMap();
        hashMap.put("statusCode", String.valueOf(j73Var.h()));
        hashMap.put("statusDescription", j73Var.i());
        hashMap.put("stringContent", j73Var.j());
        hashMap.put("proxyHost", j73Var.f());
        if (j73Var.e() != null) {
            hashMap.put(Format.Fields.HEADERS, b03Var.x(j73Var.e()));
        }
        if (j73Var.c() != null) {
            hashMap.put("data", ByteString.of(j73Var.c()).base64());
        }
        hashMap.put("redirectUrl", j73Var.g());
        return hashMap;
    }

    public final List a(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.a == null) {
                this.a = new b03();
            }
            return (List) this.a.l(str, new TypeToken<List<HttpHeader>>() { // from class: com.snaptube.extractor.pluginlib.common.HostAppHttpExecutor.1
            }.getType());
        }
        return null;
    }

    public boolean b() {
        return gm3.d().c().b();
    }

    public j73 c(HttpRequest httpRequest) {
        return d(gm3.d().c().c(f(httpRequest)));
    }

    public final j73 d(Map map) {
        try {
            String str = (String) map.get("statusCode");
            if (str != null) {
                j73 j73Var = new j73(Integer.parseInt(str));
                j73Var.n((String) map.get("statusDescription"));
                j73Var.o((String) map.get("stringContent"));
                j73Var.l((String) map.get("proxyHost"));
                String str2 = (String) map.get("data");
                if (!TextUtils.isEmpty(str2)) {
                    j73Var.k(ByteString.decodeBase64(str2).toByteArray());
                }
                List a = a((String) map.get(Format.Fields.HEADERS));
                if (a != null) {
                    j73Var.a(a);
                }
                j73Var.m((String) map.get("redirectUrl"));
                return j73Var;
            }
            throw new IOException("responseFromMap error statusCode is null");
        } catch (Exception e) {
            throw new IOException("responseFromMap error ", e);
        }
    }

    public final String f(Object obj) {
        if (this.a == null) {
            this.a = new b03();
        }
        return this.a.x(obj);
    }
}
