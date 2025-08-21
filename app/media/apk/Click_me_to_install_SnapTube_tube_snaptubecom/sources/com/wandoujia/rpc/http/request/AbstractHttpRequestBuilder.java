package com.wandoujia.rpc.http.request;

import android.net.Uri;
import android.text.TextUtils;
import com.snaptube.util.ProductionEnv;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.io.IOException;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import o.e08;
import o.h73;
import org.apache.http.HttpEntity;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.message.BasicNameValuePair;
/* loaded from: classes4.dex */
public abstract class AbstractHttpRequestBuilder implements h73 {
    public static final String b = "AbstractHttpRequestBuilder";
    public Method a = Method.GET;

    /* loaded from: classes4.dex */
    public enum Method {
        GET,
        POST
    }

    /* loaded from: classes4.dex */
    public static final class Params implements Serializable {
        private static final long serialVersionUID = -3710306448939240660L;
        private final Map<String, Value> params = new HashMap();

        public void clear() {
            this.params.clear();
        }

        public Set<Map.Entry<String, Value>> entrySet() {
            return this.params.entrySet();
        }

        public Value get(String str) {
            return this.params.get(str);
        }

        public Map<String, String> getParamMap() {
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, Value> entry : this.params.entrySet()) {
                hashMap.put(entry.getKey(), entry.getValue().value);
            }
            return hashMap;
        }

        public void put(String str, String str2) {
            this.params.put(str, new Value(true, str2));
        }

        public void putAll(Map<String, String> map) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.params.put(entry.getKey(), new Value(true, entry.getValue()));
            }
        }

        public String toString() {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, Value> entry : this.params.entrySet()) {
                if (entry.getValue() != null && !TextUtils.isEmpty(entry.getValue().value) && !TextUtils.isEmpty(entry.getKey())) {
                    try {
                        arrayList.add(String.format("%s=%s", URLEncoder.encode(entry.getKey(), "UTF-8"), URLEncoder.encode(entry.getValue().value, "UTF-8")));
                    } catch (UnsupportedEncodingException e) {
                        e.printStackTrace();
                    }
                }
            }
            return e08.y(arrayList, "&");
        }

        public void put(String str, String str2, boolean z) {
            this.params.put(str, new Value(z, str2));
        }

        public void putAll(Params params) {
            this.params.putAll(params.params);
        }
    }

    /* loaded from: classes4.dex */
    public static final class Value implements Serializable {
        private static final long serialVersionUID = -2274761554167685968L;
        public final boolean isCacheableParam;
        public final String value;

        public Value(boolean z, String str) {
            this.isCacheableParam = z;
            this.value = str;
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Method.values().length];
            a = iArr;
            try {
                iArr[Method.GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Method.POST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static List a(Params params) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : params.params.entrySet()) {
            if (entry.getValue() != null) {
                arrayList.add(new BasicNameValuePair((String) entry.getKey(), ((Value) entry.getValue()).value));
            }
        }
        return arrayList;
    }

    public static String b(String str, String str2) {
        if (str2 == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        if (str.indexOf("?") >= 0) {
            if (!str.endsWith("&")) {
                sb.append("&");
            }
        } else {
            sb.append("?");
        }
        sb.append(str2);
        return sb.toString();
    }

    @Override // o.h73
    public final HttpUriRequest build() {
        String e = e();
        HttpPost httpPost = null;
        if (e == null) {
            return null;
        }
        Params params = new Params();
        h(params);
        int i = a.a[this.a.ordinal()];
        if (i != 1) {
            if (i == 2) {
                httpPost = new HttpPost(b(e, null));
                try {
                    httpPost.setEntity(c(params));
                } catch (IOException e2) {
                    e2.printStackTrace();
                } catch (IllegalStateException e3) {
                    e3.printStackTrace();
                }
            }
        } else {
            Uri.Builder buildUpon = Uri.parse(e).buildUpon();
            for (Map.Entry entry : params.params.entrySet()) {
                if (entry.getValue() == null) {
                    String str = b;
                    ProductionEnv.w(str, ((String) entry.getKey()) + " has null value");
                } else {
                    buildUpon.appendQueryParameter((String) entry.getKey(), ((Value) entry.getValue()).value);
                }
            }
            httpPost = new HttpGet(b(buildUpon.toString(), null));
            if (d() > 0) {
                httpPost.getParams().setIntParameter("http.socket.timeout", d());
                httpPost.getParams().setIntParameter("http.connection.timeout", d());
            }
        }
        if (httpPost != null) {
            Params params2 = new Params();
            f(params2);
            for (Map.Entry entry2 : params2.params.entrySet()) {
                httpPost.setHeader((String) entry2.getKey(), ((Value) entry2.getValue()).value);
            }
        }
        return httpPost;
    }

    public HttpEntity c(Params params) {
        return new UrlEncodedFormEntity(a(params), "UTF-8");
    }

    public int d() {
        return -1;
    }

    public abstract String e();

    public void f(Params params) {
        params.put(HttpHeader.KEY_ACCEPT_ENCODING, "gzip, deflate", false);
    }

    public AbstractHttpRequestBuilder g(Method method) {
        this.a = method;
        return this;
    }

    public void h(Params params) {
    }
}
