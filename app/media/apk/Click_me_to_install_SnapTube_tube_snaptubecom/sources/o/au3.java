package o;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import android.webkit.JavascriptInterface;
import io.intercom.android.sdk.metrics.ops.OpsMetricTracker;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class au3 {
    public static String l;
    public eu3 a = new eu3();
    public cu3 b = new cu3(this);
    public String c;
    public String d;
    public final Lock e;
    public final Condition f;
    public ConcurrentLinkedQueue g;
    public AtomicInteger h;
    public String i;
    public String j;
    public String k;

    public au3(String str, String str2, String str3) {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.e = reentrantLock;
        this.f = reentrantLock.newCondition();
        this.g = new ConcurrentLinkedQueue();
        this.h = new AtomicInteger();
        this.i = str;
        this.j = str2;
        this.k = str3;
    }

    public static boolean h() {
        return true;
    }

    public void b(String str, boolean z, String str2, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("success", z);
            jSONObject.put("data", str2);
            jSONObject.put(OpsMetricTracker.FINISH, z2);
            jSONObject.put("id", str);
            n("callback", jSONObject.toString());
        } catch (JSONException e) {
            Log.e("jsBridge", "json serialization failed", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0094 A[Catch: JSONException -> 0x0054, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0054, blocks: (B:15:0x0030, B:38:0x0072, B:39:0x008c, B:40:0x0094, B:22:0x004a, B:27:0x0056, B:30:0x0060), top: B:45:0x0030 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean c(java.lang.String r11, java.lang.String r12, android.webkit.JsPromptResult r13) {
        /*
            r10 = this;
            r0 = 0
            if (r12 == 0) goto Lbe
            if (r11 == 0) goto Lbe
            java.lang.String r1 = "snaptube@"
            boolean r1 = r12.startsWith(r1)
            if (r1 != 0) goto Lf
            goto Lbe
        Lf:
            r1 = 58
            int r1 = r12.indexOf(r1)
            r2 = 1
            if (r1 >= r2) goto L19
            return r0
        L19:
            r3 = 9
            java.lang.String r5 = r12.substring(r3, r1)
            int r1 = r1 + r2
            java.lang.String r12 = r12.substring(r1)
            java.lang.String r1 = "filterPrompt"
            boolean r1 = r10.o(r1, r5)
            if (r1 != 0) goto L30
            r13.cancel()
            return r2
        L30:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L54
            r1.<init>(r11)     // Catch: org.json.JSONException -> L54
            int r11 = r12.hashCode()     // Catch: org.json.JSONException -> L54
            r3 = 3127441(0x2fb891, float:4.382478E-39)
            r4 = 2
            if (r11 == r3) goto L60
            r3 = 1330805781(0x4f527c15, float:3.5313472E9)
            if (r11 == r3) goto L56
            r3 = 2028881231(0x78ee454f, float:3.8661637E34)
            if (r11 == r3) goto L4a
            goto L6a
        L4a:
            java.lang.String r11 = "receiveMessages"
            boolean r11 = r12.equals(r11)     // Catch: org.json.JSONException -> L54
            if (r11 == 0) goto L6a
            r11 = 1
            goto L6b
        L54:
            r11 = move-exception
            goto Lb6
        L56:
            java.lang.String r11 = "fullLoad"
            boolean r11 = r12.equals(r11)     // Catch: org.json.JSONException -> L54
            if (r11 == 0) goto L6a
            r11 = 2
            goto L6b
        L60:
            java.lang.String r11 = "exec"
            boolean r11 = r12.equals(r11)     // Catch: org.json.JSONException -> L54
            if (r11 == 0) goto L6a
            r11 = 0
            goto L6b
        L6a:
            r11 = -1
        L6b:
            if (r11 == 0) goto L94
            if (r11 == r2) goto L8c
            if (r11 == r4) goto L72
            return r0
        L72:
            java.lang.String r11 = "x"
            boolean r11 = r1.optBoolean(r11, r0)     // Catch: org.json.JSONException -> L54
            java.lang.String r12 = "p"
            boolean r12 = r1.optBoolean(r12, r0)     // Catch: org.json.JSONException -> L54
            java.lang.String r0 = "d"
            boolean r0 = r1.optBoolean(r0, r2)     // Catch: org.json.JSONException -> L54
            java.lang.String r11 = r10.jsFullLoad(r5, r11, r12, r0)     // Catch: org.json.JSONException -> L54
            r13.confirm(r11)     // Catch: org.json.JSONException -> L54
            goto Lbd
        L8c:
            java.lang.String r11 = r10.jsReceiveMessages(r5)     // Catch: org.json.JSONException -> L54
            r13.confirm(r11)     // Catch: org.json.JSONException -> L54
            goto Lbd
        L94:
            java.lang.String r11 = "service"
            java.lang.String r6 = r1.getString(r11)     // Catch: org.json.JSONException -> L54
            java.lang.String r11 = "action"
            java.lang.String r7 = r1.getString(r11)     // Catch: org.json.JSONException -> L54
            java.lang.String r11 = "parameters"
            java.lang.String r8 = r1.getString(r11)     // Catch: org.json.JSONException -> L54
            java.lang.String r11 = "callbackId"
            java.lang.String r9 = r1.getString(r11)     // Catch: org.json.JSONException -> L54
            r4 = r10
            r4.jsExec(r5, r6, r7, r8, r9)     // Catch: org.json.JSONException -> L54
            java.lang.String r11 = "ok"
            r13.confirm(r11)     // Catch: org.json.JSONException -> L54
            goto Lbd
        Lb6:
            java.lang.String r12 = "jsBridge"
            java.lang.String r13 = "parse args failed"
            android.util.Log.e(r12, r13, r11)
        Lbd:
            return r2
        Lbe:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.au3.c(java.lang.String, java.lang.String, android.webkit.JsPromptResult):boolean");
    }

    public cu3 d() {
        return this.b;
    }

    public String e(boolean z, boolean z2, boolean z3, boolean z4) {
        if (z) {
            return String.format("eval((%s)(window['%s'],%s,'%s'))", String.format("function(i,o,s){return %s||%s;}", "(i&&i.jsFullLoad(s,o.x,o.p,o.d))", "prompt(JSON.stringify(o),'snaptube@'+s+':fullLoad')"), f(), String.format("{\"d\":%s,\"x\":%s,\"p\": %s}", String.valueOf(z4), String.valueOf(z2), String.valueOf(z3)), this.c);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("debug", z4);
            jSONObject.put("nativeBridge", this.i);
            jSONObject.put("secret", this.c);
            if (z2) {
                jSONObject.put("xhr", this.d);
                jSONObject.put("xhrTimeout", 10000L);
            }
            jSONObject.put("prompt", z3);
            if (z4) {
                jSONObject.put("debugger", this.j);
                jSONObject.put("debugPluginId", this.k);
                Log.i("jsBridge", "in debug mode, use:" + this.j + " as js debug server");
            }
        } catch (JSONException unused) {
            Log.e("jsBridge", "build options failed");
        }
        return String.format("(function(options){%s})(%s)", l, jSONObject.toString());
    }

    public String f() {
        return this.i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.webkit.WebResourceResponse g(java.lang.String r10) {
        /*
            r9 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            android.net.Uri r10 = android.net.Uri.parse(r10)
            java.lang.String r0 = r9.d
            java.lang.String r2 = r10.getPath()
            boolean r0 = android.text.TextUtils.equals(r0, r2)
            if (r0 == 0) goto La7
            java.lang.String r0 = "secret"
            java.lang.String r3 = r10.getQueryParameter(r0)
            java.lang.String r0 = "type"
            java.lang.String r0 = r10.getQueryParameter(r0)
            java.nio.charset.Charset r8 = java.nio.charset.Charset.defaultCharset()
            java.lang.String r2 = "interceptRequest"
            boolean r2 = r9.o(r2, r3)
            if (r2 == 0) goto La7
            r0.hashCode()
            java.lang.String r2 = "exec"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L5c
            java.lang.String r2 = "receiveMessages"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L45
            r10 = r1
            goto L83
        L45:
            java.lang.String r0 = "timeout"
            java.lang.String r10 = r10.getQueryParameter(r0)     // Catch: java.lang.NumberFormatException -> L50
            long r4 = java.lang.Long.parseLong(r10)     // Catch: java.lang.NumberFormatException -> L50
            goto L52
        L50:
            r4 = 500(0x1f4, double:2.47E-321)
        L52:
            o.au3$a r10 = new o.au3$a
            r10.<init>(r9, r3, r4)
            java.nio.charset.Charset r8 = r10.a()
            goto L99
        L5c:
            java.lang.String r2 = "service"
            java.lang.String r4 = r10.getQueryParameter(r2)
            java.lang.String r2 = "action"
            java.lang.String r5 = r10.getQueryParameter(r2)
            java.lang.String r2 = "parameters"
            java.lang.String r6 = r10.getQueryParameter(r2)
            java.lang.String r2 = "callbackId"
            java.lang.String r7 = r10.getQueryParameter(r2)
            r2 = r9
            r2.jsExec(r3, r4, r5, r6, r7)
            java.io.ByteArrayInputStream r10 = new java.io.ByteArrayInputStream
            java.lang.String r2 = "{\"ok\": true}"
            byte[] r2 = r2.getBytes(r8)
            r10.<init>(r2)
        L83:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "unknown request type "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            java.lang.String r2 = "jsBridge"
            android.util.Log.w(r2, r0)
        L99:
            if (r10 == 0) goto La7
            android.webkit.WebResourceResponse r0 = new android.webkit.WebResourceResponse
            java.lang.String r1 = "application/json"
            java.lang.String r2 = r8.name()
            r0.<init>(r1, r2, r10)
            return r0
        La7:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: o.au3.g(java.lang.String):android.webkit.WebResourceResponse");
    }

    public void i(Context context, oa3 oa3Var, Handler handler) {
        if (l == null) {
            InputStream inputStream = null;
            try {
                try {
                    inputStream = context.getAssets().open("js/loader.js");
                    l = gd3.d(inputStream, Charset.defaultCharset());
                } catch (IOException e) {
                    Log.e("jsBridge", "load js loader code failed", e);
                }
            } finally {
                gd3.a(inputStream);
            }
        }
        m();
        this.a.b(context, oa3Var, handler);
    }

    public void j() {
        m();
        this.a.c();
        this.b.removeCallbacksAndMessages(null);
    }

    @JavascriptInterface
    public void jsExec(String str, String str2, String str3, String str4, String str5) {
        if (!o("jsExec", str)) {
            return;
        }
        this.a.a(str2, str3, str4, str5, this.b);
    }

    @JavascriptInterface
    public String jsFullLoad(String str, boolean z, boolean z2, boolean z3) {
        if (!o("jsFullLoad", str)) {
            return null;
        }
        return e(false, z, z2, z3);
    }

    @JavascriptInterface
    public String jsReceiveMessages(String str) {
        return k(str, 0L);
    }

    public final String k(String str, long j) {
        if (!o("jsReceiveMessages", str)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        while (sb.length() < 3072) {
            String str2 = (String) this.g.poll();
            if (str2 == null) {
                if (j <= 0) {
                    break;
                }
                this.e.lock();
                try {
                    try {
                        this.f.await(j, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    j = 0;
                } finally {
                    this.e.unlock();
                }
            } else {
                if (sb.length() > 1) {
                    sb.append(',');
                }
                sb.append(str2);
            }
        }
        sb.append(']');
        return sb.toString();
    }

    public void l(String str, s40 s40Var) {
        this.a.d(str, s40Var);
    }

    public void m() {
        this.e.lock();
        this.f.signalAll();
        this.e.unlock();
        this.g.clear();
        this.a.e();
        this.c = qb6.a(32);
        int b = qb6.b(2) + 1;
        StringBuilder sb = new StringBuilder(b * 6);
        for (int i = 0; i < b; i++) {
            sb.append('/');
            sb.append(qb6.a(5));
        }
        this.d = sb.toString();
    }

    public void n(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", str);
            jSONObject.put("data", str2);
            jSONObject.put("id", this.h.getAndIncrement());
            this.e.lock();
            try {
                this.g.add(jSONObject.toString());
                this.f.signalAll();
            } finally {
                this.e.unlock();
            }
        } catch (JSONException e) {
            Log.e("jsBridge", "json serialization failed", e);
        }
    }

    public final boolean o(String str, String str2) {
        if (str2 != null && str2.equals(this.c)) {
            return true;
        }
        Log.e("jsBridge", "wrong secret from " + str);
        return false;
    }

    /* loaded from: classes4.dex */
    public static class a extends InputStream {
        public WeakReference a;
        public String b;
        public byte[] d;
        public long g;
        public Charset c = Charset.defaultCharset();
        public int e = 0;
        public boolean f = false;

        public a(au3 au3Var, String str, long j) {
            this.a = new WeakReference(au3Var);
            this.b = str;
            this.g = j;
        }

        public Charset a() {
            return this.c;
        }

        public final boolean b() {
            au3 au3Var;
            String k;
            byte[] bArr = this.d;
            if (bArr != null && this.e < bArr.length) {
                return true;
            }
            if (bArr != null || (au3Var = (au3) this.a.get()) == null || (k = au3Var.k(this.b, this.g)) == null || this.f) {
                return false;
            }
            this.d = k.getBytes(this.c);
            this.e = 0;
            return true;
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f = true;
        }

        @Override // java.io.InputStream
        public int read() {
            if (b()) {
                byte[] bArr = this.d;
                int i = this.e;
                this.e = i + 1;
                return bArr[i];
            }
            return -1;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            this.d = null;
            this.e = 0;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            int length;
            if (i >= 0 && i2 >= 0 && i2 + i <= bArr.length) {
                if (!this.f) {
                    if (b() && (length = this.d.length - this.e) != 0) {
                        if (length <= i2) {
                            i2 = length;
                        }
                        for (int i3 = i; i3 < i + i2; i3++) {
                            byte[] bArr2 = this.d;
                            int i4 = this.e;
                            this.e = i4 + 1;
                            bArr[i3] = bArr2[i4];
                        }
                        return i2;
                    }
                    return -1;
                }
                throw new IOException();
            }
            throw new IndexOutOfBoundsException();
        }
    }
}
