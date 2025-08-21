package com.mbridge.msdk.c;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.r;
import com.mbridge.msdk.foundation.tools.v;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class b {
    public static int a = 1500;
    private long G;
    private ArrayList<Integer> I;
    private d J;
    private C0282b K;
    private HashMap<String, String> P;
    private String Q;
    private int V;
    private String Y;
    private Map<String, String> Z;
    private boolean aE;
    private JSONArray aG;
    private JSONObject aH;
    private long aJ;
    private long aO;
    private boolean aP;
    private String aV;
    private String aZ;
    private int ai;
    private String al;
    private String am;
    private int ap;
    private int aq;
    private int ar;
    private int as;
    private long av;
    private long aw;
    private int m;

    /* renamed from: o  reason: collision with root package name */
    private List<com.mbridge.msdk.foundation.entity.a> f269o;
    private long q;
    private com.mbridge.msdk.c.a r;
    private String s;
    private Map<String, a> t;
    private boolean u;
    private int v;
    private boolean b = false;
    private JSONArray c = new JSONArray();
    private JSONArray d = new JSONArray();
    private String e = "";
    private int f = 0;
    private int g = 0;
    private int h = 2;
    private int i = 0;
    private String j = "";
    private String k = "";
    private String l = "";
    private int n = 0;
    private int p = 0;
    private int w = 1;
    private boolean x = false;
    private String y = "";
    private String z = "";
    private String A = "";
    private String B = "";
    private String C = "";
    private int D = 120;
    private String E = com.mbridge.msdk.foundation.same.net.g.d.f().h;
    private String F = com.mbridge.msdk.foundation.same.net.g.d.f().l;
    private int H = a;
    private int L = 0;
    private long M = 86400;
    private int N = 0;
    private int O = 0;
    private boolean R = true;
    private int S = 0;
    private boolean T = false;
    private boolean U = false;
    private int W = 0;
    private int X = 0;
    private String aa = "1.0";
    private int ab = 30;
    private int ac = 9377;
    private int ad = 0;
    private int ae = 5;
    private int af = 0;
    private int ag = 8000;
    private String ah = "";
    private int aj = 10;
    private int ak = 120;
    private String an = "";
    private String ao = "";
    private String at = "";
    private String au = "";
    private List<Integer> ax = new ArrayList();
    private int ay = 3;
    private int az = 0;
    private int aA = 3;
    private int aB = 0;
    private int aC = 10;
    private int aD = Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE;
    private int aF = 0;
    private String aI = "";
    private int aK = 8000;
    private int aL = 1;
    private long aM = 10;
    private int aN = 0;
    private int aQ = 1;
    private int aR = 1;
    private int aS = 1;
    private int aT = 1;
    private String aU = "";
    private int aW = 1300;
    private int aX = 0;
    private int aY = 0;

    /* loaded from: classes2.dex */
    public static class a {
        private List<String> a;
        private List<String> b;
        private List<String> c;
        private List<String> d;

        public final List<String> a() {
            return this.a;
        }

        public final List<String> b() {
            return this.b;
        }

        public final List<String> c() {
            return this.c;
        }

        public final List<String> d() {
            return this.d;
        }

        public final void a(JSONObject jSONObject) {
            try {
                JSONArray optJSONArray = jSONObject.optJSONArray(SnapAdConstants.KEY_X);
                if (optJSONArray != null) {
                    this.c = r.a(optJSONArray);
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray(SnapAdConstants.KEY_Y);
                if (optJSONArray2 != null) {
                    this.d = r.a(optJSONArray2);
                }
                JSONArray optJSONArray3 = jSONObject.optJSONArray("width");
                if (optJSONArray3 != null) {
                    this.b = r.a(optJSONArray3);
                }
                JSONArray optJSONArray4 = jSONObject.optJSONArray("height");
                if (optJSONArray4 != null) {
                    this.a = r.a(optJSONArray4);
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static String a(Context context, String str) {
        try {
            g b = h.a().b(com.mbridge.msdk.foundation.controller.c.m().k());
            if (b != null && ((b) b).Z != null) {
                String host = Uri.parse(str).getHost();
                for (Map.Entry<String, String> entry : ((b) b).Z.entrySet()) {
                    String key = entry.getKey();
                    if (!TextUtils.isEmpty(host) && host.contains(key)) {
                        String str2 = ((b) b).Z.get(key);
                        if (TextUtils.isEmpty(str2)) {
                            return "";
                        }
                        return str2.replace("{gaid}", com.mbridge.msdk.foundation.tools.e.c());
                    }
                }
                return "";
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    private static Map<String, a> e(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            HashMap hashMap = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                a aVar = new a();
                JSONObject optJSONObject = jSONObject.optJSONObject(next);
                if (optJSONObject != null) {
                    aVar.a(optJSONObject);
                }
                hashMap.put(next, aVar);
            }
            return hashMap;
        } catch (JSONException e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
            return null;
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
            return null;
        }
    }

    public final long A() {
        return this.G;
    }

    public final ArrayList<Integer> B() {
        return this.I;
    }

    public final d C() {
        return this.J;
    }

    public final C0282b D() {
        return this.K;
    }

    public final long E() {
        return this.M;
    }

    public final int F() {
        return this.O;
    }

    public final HashMap<String, String> G() {
        return this.P;
    }

    public final String H() {
        return this.Q;
    }

    public final int I() {
        return this.S;
    }

    public final int J() {
        return this.V;
    }

    public final int K() {
        return this.W;
    }

    public final JSONArray L() {
        return this.c;
    }

    public final JSONArray M() {
        return this.d;
    }

    public final String N() {
        return this.aa;
    }

    public final int O() {
        return this.af;
    }

    public final int P() {
        return this.ag;
    }

    public final int Q() {
        return this.aj;
    }

    public final int R() {
        return this.ai;
    }

    public final int S() {
        return this.ak;
    }

    public final String T() {
        return this.al;
    }

    public final String U() {
        return this.am;
    }

    public final String V() {
        return this.an;
    }

    public final String W() {
        return this.ao;
    }

    public final int X() {
        return this.ap;
    }

    public final int Y() {
        return this.aq;
    }

    public final int Z() {
        return this.ar;
    }

    public final int aA() {
        return this.aX;
    }

    public final int aB() {
        return this.aY;
    }

    public final boolean aC() {
        return this.R;
    }

    public final boolean aD() {
        return this.u;
    }

    public final boolean aE() {
        return this.x;
    }

    public final boolean aF() {
        return this.T;
    }

    public final boolean aG() {
        return this.b;
    }

    public final boolean aH() {
        return this.U;
    }

    public final boolean aI() {
        return this.aE;
    }

    public final boolean aJ() {
        return this.aP;
    }

    public final void aK() {
        String language = Locale.getDefault().getLanguage();
        if (TextUtils.isEmpty(this.C) || TextUtils.isEmpty(this.A) || TextUtils.isEmpty(this.B) || TextUtils.isEmpty(this.z)) {
            if (!TextUtils.isEmpty(language) && language.equals("zh")) {
                this.C = "确认关闭？";
                this.A = "关闭后您将不会获得任何奖励噢~ ";
                this.B = "确认关闭";
                this.z = "继续观看";
            } else {
                this.C = "Confirm to close? ";
                this.A = "You will not be rewarded after closing the window";
                this.B = "Close it";
                this.z = "Continue";
            }
        }
        if (TextUtils.isEmpty(this.C) || TextUtils.isEmpty(this.A) || TextUtils.isEmpty(this.B) || TextUtils.isEmpty(this.y)) {
            if (!TextUtils.isEmpty(language) && language.equals("zh")) {
                this.C = "确认关闭？";
                this.A = "关闭后您将不会获得任何奖励噢~ ";
                this.B = "确认关闭";
                this.y = "继续试玩";
                return;
            }
            this.C = "Confirm to close? ";
            this.A = "You will not be rewarded after closing the window";
            this.B = "Close it";
            this.y = "Continue";
        }
    }

    public final int aa() {
        return this.as;
    }

    public final long ab() {
        return this.av;
    }

    public final long ac() {
        if (this.aw <= 0) {
            this.aw = 7200L;
        }
        return this.aw;
    }

    public final int ad() {
        return this.ay;
    }

    public final int ae() {
        return this.az;
    }

    public final int af() {
        return this.aA;
    }

    public final int ag() {
        return this.aB;
    }

    public final int ah() {
        return this.aC;
    }

    public final int ai() {
        return this.aD;
    }

    public final int aj() {
        return this.aF;
    }

    public final JSONArray ak() {
        return this.aG;
    }

    public final JSONObject al() {
        return this.aH;
    }

    public final String am() {
        return this.aI;
    }

    public final long an() {
        return this.aJ;
    }

    public final int ao() {
        return this.aK;
    }

    public final int ap() {
        return this.aL;
    }

    public final long aq() {
        return this.aM * 1000;
    }

    public final int ar() {
        return this.aN;
    }

    public final long as() {
        return this.aO;
    }

    public final int at() {
        return this.aQ;
    }

    public final int au() {
        return this.aR;
    }

    public final int av() {
        return this.aS;
    }

    public final int aw() {
        return this.aT;
    }

    public final String ax() {
        return this.aU;
    }

    public final String ay() {
        return this.aV;
    }

    public final int az() {
        return this.aW;
    }

    public final int b() {
        return this.f;
    }

    public final int c() {
        return this.g;
    }

    public final int d() {
        return this.h;
    }

    public final String f() {
        return this.j;
    }

    public final String g() {
        return this.k;
    }

    public final String h() {
        return this.l;
    }

    public final int i() {
        return this.m;
    }

    public final int j() {
        return this.n;
    }

    public final List<com.mbridge.msdk.foundation.entity.a> k() {
        return this.f269o;
    }

    public final int l() {
        return this.p;
    }

    public final long m() {
        return this.q;
    }

    public final com.mbridge.msdk.c.a n() {
        return this.r;
    }

    public final String o() {
        return this.s;
    }

    public final Map<String, a> p() {
        return this.t;
    }

    public final int q() {
        return this.v;
    }

    public final int r() {
        return this.w;
    }

    public final String s() {
        return this.y;
    }

    public final String t() {
        return this.z;
    }

    public String toString() {
        return " cfc=" + this.v + " getpf=" + this.M + " rurl=" + this.aE;
    }

    public final String u() {
        return this.A;
    }

    public final String v() {
        return this.B;
    }

    public final String w() {
        return this.C;
    }

    public final int x() {
        return this.D;
    }

    public final String y() {
        return this.E;
    }

    public final String z() {
        return this.F;
    }

    public final void b(int i) {
        this.g = i;
    }

    public final void c(int i) {
        this.h = i;
    }

    public final void d(int i) {
        this.i = i;
    }

    public final void f(int i) {
        this.n = i;
    }

    public final void g(int i) {
        this.p = i;
    }

    public final void h(int i) {
        this.v = i;
    }

    public final void i(int i) {
        this.w = i;
    }

    public final void j(int i) {
        this.D = i;
    }

    public final void k(int i) {
        this.O = i;
    }

    public final void l(int i) {
        this.S = i;
    }

    public final void m(int i) {
        this.V = i;
    }

    public final void n(int i) {
        this.W = i;
    }

    public final void o(int i) {
        if (i > 0) {
            this.aj = i;
        }
    }

    public final void p(int i) {
        this.ai = i;
    }

    public final void q(int i) {
        this.ak = i;
    }

    public final void r(int i) {
        this.aF = i;
    }

    public final void s(int i) {
        this.aL = i;
    }

    public final void t(int i) {
        this.aN = i;
    }

    public final void u(int i) {
        this.aQ = i;
    }

    public final void v(int i) {
        this.aR = i;
    }

    public final void w(int i) {
        this.aS = i;
    }

    public final void x(int i) {
        this.aT = i;
    }

    public final boolean y(int i) {
        return this.ax.contains(Integer.valueOf(i));
    }

    public final void b(String str) {
        this.am = str;
    }

    public final void c(String str) {
        this.an = str;
    }

    public final void d(String str) {
        this.ao = str;
    }

    public final void f(boolean z) {
        this.aP = z;
    }

    public final void b(long j) {
        this.av = j;
    }

    public final void c(long j) {
        this.aw = j;
    }

    public final void d(long j) {
        this.aJ = j;
    }

    public final void b(boolean z) {
        this.x = z;
    }

    public final void c(boolean z) {
        this.T = z;
    }

    public final void d(boolean z) {
        this.b = z;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:163:0x0578
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:81)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:47)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    public static com.mbridge.msdk.c.g a(org.json.JSONObject r17) {
        /*
            Method dump skipped, instructions count: 1738
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.c.b.a(org.json.JSONObject):com.mbridge.msdk.c.g");
    }

    public final int e() {
        return this.i;
    }

    /* renamed from: com.mbridge.msdk.c.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0282b {
        private String a;
        private JSONArray b;
        private String c;
        private String d;
        private String e;
        private String f;

        public static C0282b a(JSONObject jSONObject) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            C0282b c0282b = new C0282b();
            Context c = com.mbridge.msdk.foundation.controller.c.m().c();
            c0282b.f = jSONObject.optString("title", c.getString(v.a(c, "mbridge_cm_feedback_dialog_title", "string")));
            c0282b.a = jSONObject.optString("cancel", c.getString(v.a(c, "mbridge_cm_feedback_dialog_close_close", "string")));
            c0282b.d = jSONObject.optString("submit", c.getString(v.a(c, "mbridge_cm_feedback_dialog_close_submit", "string")));
            c0282b.e = jSONObject.optString("submit_notice", c.getString(v.a(c, "mbridge_cm_feedback_dialog_submit_notice", "string")));
            c0282b.c = jSONObject.optString("privacy", c.getString(v.a(c, "mbridge_cm_feedback_dialog_privacy_des", "string")));
            JSONArray optJSONArray = jSONObject.optJSONArray("content");
            c0282b.b = optJSONArray;
            if (optJSONArray == null) {
                JSONArray jSONArray = new JSONArray();
                c0282b.b = jSONArray;
                jSONArray.put(c.getString(v.a(c, "mbridge_cm_feedback_dialog_content_not_play", "string")));
                c0282b.b.put(c.getString(v.a(c, "mbridge_cm_feedback_dialog_content_sound_problems", "string")));
                c0282b.b.put(c.getString(v.a(c, "mbridge_cm_feedback_dialog_content_misleading", "string")));
                c0282b.b.put(c.getString(v.a(c, "mbridge_cm_feedback_dialog_content_fraud", "string")));
                c0282b.b.put(c.getString(v.a(c, "mbridge_cm_feedback_dialog_content_por_violence", "string")));
                c0282b.b.put(c.getString(v.a(c, "mbridge_cm_feedback_dialog_content_other", "string")));
            }
            return c0282b;
        }

        public final JSONArray b() {
            return this.b;
        }

        public final String c() {
            return this.c;
        }

        public final String d() {
            return this.d;
        }

        public final String e() {
            return this.e;
        }

        public final String f() {
            return this.f;
        }

        public final String a() {
            return this.a;
        }
    }

    public final void e(int i) {
        this.m = i;
    }

    public final void e(long j) {
        this.aM = j;
    }

    public final void e(boolean z) {
        this.aE = z;
    }

    public final String a() {
        return this.e;
    }

    public final void a(int i) {
        this.f = i;
    }

    public final void a(long j) {
        this.q = j;
    }

    public final void a(String str) {
        this.Q = str;
    }

    public final void a(boolean z) {
        this.u = z;
    }
}
