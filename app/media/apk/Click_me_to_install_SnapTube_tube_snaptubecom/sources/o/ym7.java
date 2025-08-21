package o;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.snaptube.ads.R$id;
import com.snaptube.ads.R$layout;
import com.snaptube.base.BaseApplication;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.pubnative.mediation.request.model.PubnativeAdModel;
/* loaded from: classes3.dex */
public class ym7 {
    public static final int[] a;
    public static final int[] b;
    public static final int[] c;
    public static final int[][] d;
    public static final int e;
    public static final Map f;
    public static SharedPreferences g;
    public static final SharedPreferences.OnSharedPreferenceChangeListener h;

    /* loaded from: classes3.dex */
    public class a implements SharedPreferences.OnSharedPreferenceChangeListener {
        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            if (TextUtils.equals(str, "_version")) {
                synchronized (ym7.class) {
                    ym7.f.clear();
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class b {
        public final boolean A;
        public final boolean B;
        public final int C;
        public final int D;
        public final int E;
        public final int F;
        public final int G;
        public final boolean H;
        public final int I;
        public final int J;
        public final String a;
        public final String b;
        public final int c;
        public final int d;
        public final int[] e;
        public final boolean f;
        public final String g;
        public final int h;
        public final int i;
        public final int j;
        public final int k;
        public final int l;
        public final boolean m;
        public final boolean n;

        /* renamed from: o  reason: collision with root package name */
        public final boolean f687o;
        public final int p;
        public final int q;
        public final int r;
        public final int s;
        public final boolean t;
        public final String u;
        public final String v;
        public final boolean w;
        public final boolean x;
        public final boolean y;
        public final boolean z;

        public b(String str, String str2, int i, int i2, int[] iArr, boolean z, String str3, int i3, int i4, int i5, int i6, int i7, boolean z2, boolean z3, int i8, int i9, int i10, boolean z4, int i11, boolean z5, boolean z6, boolean z7, boolean z8, int i12, int i13, boolean z9, int i14, boolean z10, boolean z11, boolean z12, int i15, int i16, boolean z13, String str4, String str5, int i17, int i18) {
            this.a = str;
            this.b = str2;
            this.c = i;
            this.d = i2;
            this.e = iArr == null ? null : Arrays.copyOf(iArr, iArr.length);
            this.f = z;
            this.g = str3;
            this.h = i3;
            this.i = i4;
            this.j = i5;
            this.k = i6;
            this.l = i7;
            this.m = z2;
            this.n = z3;
            this.p = i8;
            this.q = i9;
            this.r = i10;
            this.f687o = z4;
            this.s = i11;
            this.t = z5;
            this.w = z7;
            this.x = z8;
            this.H = z12;
            this.u = str4;
            this.v = str5;
            this.C = i12;
            this.D = i13;
            this.y = z9;
            this.E = i14;
            this.z = z10;
            this.A = z11;
            this.F = i15;
            this.G = i16;
            this.B = z13;
            this.I = i17;
            this.J = i18;
        }
    }

    static {
        int i = R$layout.ad_splash_vertical_content;
        int[] iArr = {i};
        a = iArr;
        b = new int[]{i};
        c = new int[]{R$layout.ad_close_layout};
        d = new int[][]{new int[]{R$id.nativeAdCallToAction, R$id.nativeAdIcon, R$id.nativeAdTitle, R$id.nativeAdSocialContext, R$id.nativeAdCover, com.snaptube.premium.base.ui.R$id.nativeAdPlayerContainer, R$id.nativeAdBody}};
        e = iArr.length;
        f = new HashMap();
        g = null;
        h = new a();
    }

    public static b b(String str) {
        return null;
    }

    public static b c(String str) {
        List list;
        synchronized (ym7.class) {
            try {
                if (g == null) {
                    SharedPreferences sharedPreferences = BaseApplication.d().getSharedPreferences(PubnativeAdModel.PREF_NAME, 0);
                    g = sharedPreferences;
                    sharedPreferences.registerOnSharedPreferenceChangeListener(h);
                }
                Map map = f;
                list = (List) map.get(str);
                if (list == null) {
                    list = d(str);
                    map.put(str, list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (list.isEmpty()) {
            return b(str);
        }
        return (b) list.get(new Random().nextInt(list.size()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    public static List d(String str) {
        ArrayList arrayList = new ArrayList();
        ?? r2 = 0;
        int i = 0;
        while (i < e) {
            String str2 = str + String.valueOf(i);
            String string = g.getString("/" + str2 + "/placement_id", null);
            boolean z = g.getBoolean("/" + str2 + "/cta_fullscreen_clickable", r2);
            int i2 = g.getInt("/" + str + "/auto_close_duration", r2);
            boolean z2 = g.getBoolean("/" + str + "/interstitial_first", r2);
            String string2 = g.getString("/" + str + "/interstitial_pid", null);
            int i3 = g.getInt("/" + str + "/impression_gap", 900000);
            int i4 = g.getInt("/" + str + "/background_gap", 30000);
            int i5 = g.getInt("/" + str + "/load_timeout_cold_start", 4000);
            int i6 = g.getInt("/" + str + "/load_timeout_warm_start", AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS);
            int i7 = g.getInt("/" + str + "/render_timeout_duration", -1);
            boolean z3 = g.getBoolean("/" + str + "/enable_render_progress_view", true);
            boolean z4 = g.getBoolean("/" + str + "/enable_large_close_area", true);
            boolean z5 = g.getBoolean("/" + str + "/hot_launch_background_click_dismiss", true);
            boolean z6 = g.getBoolean("/" + str + "/close_interstitial_launch_jump", true);
            boolean z7 = g.getBoolean("/" + str + "/cold_launch_style", true);
            int i8 = g.getInt("/" + str + "/min_splash", 1500);
            boolean z8 = g.getBoolean("/" + str + "/shouldIgnoreShowAdTimeout", false);
            boolean z9 = g.getBoolean("/" + str + "/auto_close_splash", false);
            boolean z10 = g.getBoolean("/" + str + "/click_out_of_area_response", true);
            boolean z11 = g.getBoolean("/" + str + "/back_close", false);
            boolean z12 = g.getBoolean("/" + str + "/cta_visible", true);
            boolean z13 = g.getBoolean("/" + str + "/video_duration_show", true);
            boolean z14 = g.getBoolean("/" + str + "/def_launch_mode", false);
            int i9 = g.getInt("/" + str + "/ad_click_area_width_percentage", 100);
            int i10 = g.getInt("/" + str + "/ad_click_area_height_percentage", 100);
            int i11 = g.getInt("/" + str + "/min_hot_splash", 500);
            int i12 = g.getInt("/" + str + "/min_impression_seconds_for_reward", -1);
            int i13 = g.getInt("/" + str + "/cta_visible_time_ms", 0);
            int i14 = g.getInt("/" + str + "/splash_max_load_time_ms", -1);
            int i15 = g.getInt("/" + str + "/close_layout_id", 0);
            int i16 = g.getInt("/" + str + "/picture_count_down", 0);
            int i17 = g.getInt("/" + str + "/video_count_down", 5000);
            int r = wd.r();
            if (r < 0) {
                r = i15;
            }
            int[] iArr = c;
            if (r >= iArr.length) {
                r = 0;
            }
            int i18 = iArr[r];
            int i19 = a[i];
            int[] iArr2 = z ? null : d[i];
            arrayList.add(new b(string, str2, i2, i19, iArr2, z2, string2, i3, i4, i5, i6, i7, z3, z4, i8, i11, i12, z8, b[0], z5, z6, z9, z10, i9, i10, z11, i13, z12, z13, z7, i14, i18, z14, "ad_style_cold_start_v" + i, "ad_style_hot_start_v0", i16, i17));
            i++;
            r2 = 0;
        }
        return arrayList;
    }
}
