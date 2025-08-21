package com.pgl.ssdk.ces;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.pgl.ssdk.a0;
import com.pgl.ssdk.b0;
import com.pgl.ssdk.b1;
import com.pgl.ssdk.c0;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.pgl.ssdk.d0;
import com.pgl.ssdk.e0;
import com.pgl.ssdk.f0;
import com.pgl.ssdk.g0;
import com.pgl.ssdk.h0;
import com.pgl.ssdk.i0;
import com.pgl.ssdk.j0;
import com.pgl.ssdk.l0;
import com.pgl.ssdk.n0;
import com.pgl.ssdk.o0;
import com.pgl.ssdk.s;
import com.pgl.ssdk.t;
import com.pgl.ssdk.t0;
import com.pgl.ssdk.u;
import com.pgl.ssdk.u0;
import com.pgl.ssdk.v;
import com.pgl.ssdk.v0;
import com.pgl.ssdk.w;
import com.pgl.ssdk.x;
import com.pgl.ssdk.z;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;
import org.mozilla.javascript.Token;
/* loaded from: classes3.dex */
public class b {
    private static volatile b a = null;
    private static boolean b = false;
    public static boolean c = false;
    private static Map<String, Object> d = null;
    private static int e = 1;
    private static t0.a f;
    public Context h;
    private String i;
    private int j;
    private String k;
    private String p;
    public boolean g = false;
    private String l = null;
    private String m = null;
    private String n = null;

    /* renamed from: o  reason: collision with root package name */
    private String f349o = null;
    private boolean q = false;

    /* loaded from: classes3.dex */
    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            x.b(x.b());
        }
    }

    /* renamed from: com.pgl.ssdk.ces.b$b  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public class RunnableC0344b implements Runnable {
        public RunnableC0344b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j0.a(b.this.h).a();
            i0.a(b.this.h).a();
        }
    }

    /* loaded from: classes3.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.b(b.this.h);
        }
    }

    private b(Context context, String str) {
        this.h = context;
        this.i = str;
    }

    public static b a(Context context, String str, int i, int i2, String str2) {
        if (a == null) {
            synchronized (b.class) {
                try {
                    if (a == null) {
                        if (context == null) {
                            context = z.a().getApplicationContext();
                        }
                        if (context == null) {
                            e = 4;
                            return null;
                        }
                        a(i);
                        t0.a b2 = t0.b(context, "nms");
                        if (b2 != null) {
                            e = b2.a;
                            f = b2;
                            return null;
                        }
                        b bVar = new b(context, str);
                        a = bVar;
                        bVar.j = i2;
                        a.k = str2;
                        a.b(context);
                        a.c(a(context));
                        x.c(context);
                        e = 0;
                        o0.b(new a());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    private void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.p = str;
        com.pgl.ssdk.ces.a.meta(104, null, str);
    }

    public static String e() {
        if (h() != null) {
            return h().l;
        }
        return null;
    }

    public static int g() {
        return e;
    }

    public static b h() {
        return a;
    }

    public static t0.a i() {
        return f;
    }

    private void l() {
        b1.a(this.h, this.i);
    }

    public void b() {
        Map<String, Object> map = d;
        if (map != null) {
            Object obj = map.get(PglSSConfig.CUSTOMINFO_KEY_CHECKCLAZZ);
            if (obj instanceof String) {
                String a2 = g0.a((String) obj);
                if (TextUtils.isEmpty(a2)) {
                    return;
                }
                com.pgl.ssdk.ces.a.meta(Token.LETEXPR, null, a2);
            }
        }
    }

    public synchronized void d(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.n)) {
            com.pgl.ssdk.ces.a.meta(112, null, str);
            this.n = str;
            b1.c();
        }
    }

    public long f() {
        return x.a(this.h);
    }

    public String j() {
        return x.c();
    }

    public String k() {
        return b1.b();
    }

    public void m() {
        this.q = true;
        n0.b();
        l();
        a("CZL-L1st", (Map<String, Object>) null);
    }

    public void c() {
        o0.b(new c());
    }

    public static String d() {
        if (h() != null) {
            return h().i;
        }
        return null;
    }

    private void b(Context context) {
        if (context == null || b) {
            return;
        }
        try {
            com.pgl.ssdk.ces.a.meta(101, null, "1");
            com.pgl.ssdk.ces.a.meta(102, null, this.i);
            com.pgl.ssdk.ces.a.meta(114, null, Integer.valueOf(this.j));
            StringBuilder sb = new StringBuilder();
            sb.append(z.g(context));
            com.pgl.ssdk.ces.a.meta(105, null, sb.toString());
            com.pgl.ssdk.ces.a.meta(106, null, z.e(context));
            com.pgl.ssdk.ces.a.meta(107, null, z.d(context));
            com.pgl.ssdk.ces.a.meta(108, null, z.c(context));
            com.pgl.ssdk.ces.a.meta(109, null, z.c());
            com.pgl.ssdk.ces.a.meta(110, null, z.b());
            com.pgl.ssdk.ces.a.meta(115, null, this.k);
            b = true;
        } catch (Throwable unused) {
        }
    }

    public synchronized void b(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.f349o)) {
            com.pgl.ssdk.ces.a.meta(111, null, str);
            this.f349o = str;
            b1.c();
        }
    }

    private static String a(Context context) {
        String a2 = u0.a(context, "iid");
        if (TextUtils.isEmpty(a2)) {
            String uuid = UUID.randomUUID().toString();
            u0.b(context, "iid", uuid);
            return uuid;
        }
        return a2;
    }

    public synchronized void a(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.l)) {
            com.pgl.ssdk.ces.a.meta(103, null, str);
            b1.c();
            this.l = str;
        }
    }

    public void a(String str, String str2, String str3, String str4) {
        this.l = str2;
        this.n = str3;
        this.m = str;
        com.pgl.ssdk.ces.a.meta(113, null, str);
        com.pgl.ssdk.ces.a.meta(112, null, str3);
        com.pgl.ssdk.ces.a.meta(103, null, str2);
        com.pgl.ssdk.ces.a.meta(111, null, str4);
        try {
            m();
        } catch (Throwable unused) {
        }
    }

    public static void a(int i) {
        l0.a(i);
    }

    public Map<String, String> a(String str, byte[] bArr) {
        HashMap hashMap = new HashMap();
        if (str == null) {
            str = "";
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        String str2 = (String) com.pgl.ssdk.ces.a.meta(224, this.h, new Object[]{str, bArr});
        if (!TextUtils.isEmpty(str2)) {
            hashMap.put("X-Armors", str2);
        }
        return hashMap;
    }

    public void a(String str, Map<String, Object> map) {
        try {
            long j = "CZL-L1st".equals(str) ? 10000L : 0L;
            Handler b2 = o0.b();
            if (b2 != null) {
                b2.postDelayed(new com.pgl.ssdk.ces.c(this.h, str, map), j);
            }
            a();
            x.a();
        } catch (Throwable unused) {
        }
    }

    public Object a(int i, Object obj) {
        if (i == 123) {
            return d0.a(this.h);
        }
        if (i == 121) {
            return b0.a();
        }
        if (i == 122) {
            return b0.b();
        }
        if (i == 126) {
            return b0.b(this.h);
        }
        if (i == 128) {
            return b0.c(this.h);
        }
        if (i == 120) {
            return a0.c();
        }
        if (i == 124) {
            return e0.c(this.h);
        }
        if (i == 130) {
            return e0.a(this.h);
        }
        if (i == 145) {
            return f0.b(this.h);
        }
        if (i == 125) {
            return e0.b(this.h);
        }
        if (i == 129) {
            return c0.e(this.h);
        }
        if (i == 141) {
            return c0.d(this.h);
        }
        if (i == 131) {
            return b1.a();
        }
        if (i == 134) {
            return j0.a(this.h).b();
        }
        if (i == 140) {
            return i0.a(this.h).e();
        }
        if (i == 144) {
            return i0.a(this.h).d();
        }
        String str = null;
        if (i == 133) {
            try {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry<String, Object> entry : d.entrySet()) {
                    if (entry.getValue() == null) {
                        jSONObject.put(entry.getKey(), "");
                    } else {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                }
                str = jSONObject.toString();
            } catch (Throwable unused) {
            }
            return str == null ? "{}" : str.trim();
        } else if (i == 135) {
            return t.f();
        } else {
            if (i == 201) {
                return b0.a(this.h);
            }
            if (i == 202) {
                return b0.c();
            }
            if (i == 236) {
                return v0.a((String) obj);
            }
            if (i == 142) {
                return z.f(this.h);
            }
            if (i == 143) {
                return f0.a(this.h);
            }
            if (i == 146) {
                try {
                    return t.b();
                } catch (Throwable unused2) {
                    return null;
                }
            } else if (i == 147) {
                return Boolean.valueOf(z.h(this.h));
            } else {
                if (i == 148) {
                    return s.b(this.h);
                }
                if (i == 149) {
                    return u.a(this.h);
                }
                if (i == 150) {
                    return Integer.valueOf(v.a());
                }
                if (i == 151) {
                    return u.c();
                }
                if (i == 161) {
                    return Boolean.valueOf(t.g());
                }
                if (i == 163) {
                    return h0.a();
                }
                return null;
            }
        }
    }

    public void a(MotionEvent motionEvent) {
        w.a(motionEvent, this.h);
    }

    public void a(Map<String, Object> map) {
        if (map != null) {
            d = map;
        }
    }

    public void a() {
        o0.b(new RunnableC0344b());
    }
}
