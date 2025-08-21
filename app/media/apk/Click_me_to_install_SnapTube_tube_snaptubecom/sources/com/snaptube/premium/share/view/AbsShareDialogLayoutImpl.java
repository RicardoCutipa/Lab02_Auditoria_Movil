package com.snaptube.premium.share.view;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.dialog.SnaptubeDialog;
import com.snaptube.premium.share.ShareDetailInfo;
import com.snaptube.premium.share.SharePopupFragment;
import com.snaptube.premium.share.e;
import com.snaptube.premium.share.request.SharelinkResponse;
import com.snaptube.premium.views.CommonPopupView;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import o.aa3;
import o.bv8;
import o.c87;
import o.cg3;
import o.co1;
import o.di2;
import o.e08;
import o.eb8;
import o.g6;
import o.hb9;
import o.hq6;
import o.kv2;
import o.l31;
import o.nr7;
import o.o77;
import o.og8;
import o.q48;
import o.qr7;
import o.u67;
import o.vc5;
import o.vv7;
import o.w3;
import o.xw0;
import o.y67;
import o.zc2;
/* loaded from: classes4.dex */
public abstract class AbsShareDialogLayoutImpl implements aa3 {
    public ShareDetailInfo A;
    public qr7 B;
    public com.snaptube.premium.share.e C;
    public co1 G;
    public SnaptubeDialog a;
    public String c;
    public String d;
    public String e;
    public c87 f;
    public qr7 g;
    public Context h;
    public CommonPopupView.f i;
    public String k;
    public String l;
    public String m;
    public String n;

    /* renamed from: o  reason: collision with root package name */
    public String f468o;
    public String p;
    public String q;
    public int r;
    public String s;
    public String t;
    public String u;
    public String v;
    public String w;
    public String x;
    public String y;
    public String z;
    public boolean b = false;
    public SharePopupFragment.ShareType j = SharePopupFragment.ShareType.TYPE_UNKNOWN;
    public boolean D = u67.a.a();
    public o77 E = null;
    public List F = new ArrayList();

    /* loaded from: classes4.dex */
    public enum ShareType {
        TYPE_UNKNOWN(0),
        TYPE_SNAPTUBE(1),
        TYPE_VIDEO(2),
        TYPE_AUDIO(3),
        TYPE_CHANNEL_LIST(4),
        TYPE_URL(5),
        TYPE_CREATOR(6),
        TYPE_BATCH_FILE(7),
        TYPE_BATCH_URL(8);
        
        public int id;

        ShareType(int i) {
            this.id = i;
        }

        public int id() {
            return this.id;
        }
    }

    /* loaded from: classes4.dex */
    public class a implements DialogInterface.OnDismissListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            CommonPopupView.f fVar = AbsShareDialogLayoutImpl.this.i;
            if (fVar != null) {
                fVar.onDismiss();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements cg3 {
        public b() {
        }

        @Override // o.cg3
        public void a(boolean z, o77 o77Var) {
            AbsShareDialogLayoutImpl absShareDialogLayoutImpl = AbsShareDialogLayoutImpl.this;
            absShareDialogLayoutImpl.E = o77Var;
            if (TextUtils.isEmpty(absShareDialogLayoutImpl.v)) {
                AbsShareDialogLayoutImpl.this.b = true;
            } else if (!z && o77Var.a != null) {
                AbsShareDialogLayoutImpl absShareDialogLayoutImpl2 = AbsShareDialogLayoutImpl.this;
                if (absShareDialogLayoutImpl2.D) {
                    absShareDialogLayoutImpl2.I();
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class c implements l31 {
        public final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        @Override // o.l31
        /* renamed from: a */
        public void accept(Long l) {
            if (zc2.b().size() > 0 || l.longValue() == 20) {
                NavigationManager.I(PhoenixApplication.y());
                AbsShareDialogLayoutImpl.this.l("com.facebook.katana", this.a);
                if (AbsShareDialogLayoutImpl.this.G != null) {
                    AbsShareDialogLayoutImpl.this.G.dispose();
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class d implements l31 {
        public d() {
        }

        @Override // o.l31
        /* renamed from: a */
        public void accept(Throwable th) {
        }
    }

    /* loaded from: classes4.dex */
    public class e implements kv2 {
        public e() {
        }

        @Override // o.kv2
        /* renamed from: a */
        public Long apply(Long l) {
            return Long.valueOf(l.longValue() + 1);
        }
    }

    /* loaded from: classes4.dex */
    public class f extends nr7 {
        public final /* synthetic */ String a;

        public f(String str) {
            this.a = str;
        }

        @Override // o.qd5
        /* renamed from: c */
        public void onNext(SharelinkResponse sharelinkResponse) {
            String str;
            AbsShareDialogLayoutImpl absShareDialogLayoutImpl = AbsShareDialogLayoutImpl.this;
            if (TextUtils.isEmpty(sharelinkResponse.shortenUrl)) {
                if (TextUtils.isEmpty(AbsShareDialogLayoutImpl.this.u)) {
                    str = this.a;
                } else {
                    str = AbsShareDialogLayoutImpl.this.u;
                }
            } else {
                str = sharelinkResponse.shortenUrl;
            }
            absShareDialogLayoutImpl.u = str;
            if (TextUtils.isEmpty(AbsShareDialogLayoutImpl.this.u)) {
                AbsShareDialogLayoutImpl.this.u = hq6.d();
            }
            AbsShareDialogLayoutImpl.this.J(sharelinkResponse);
        }

        @Override // o.qd5
        public void onCompleted() {
            AbsShareDialogLayoutImpl absShareDialogLayoutImpl = AbsShareDialogLayoutImpl.this;
            absShareDialogLayoutImpl.v = absShareDialogLayoutImpl.u;
            absShareDialogLayoutImpl.u = null;
            absShareDialogLayoutImpl.I();
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            ProductionEnv.debugLog("request error", th.getMessage());
            if (TextUtils.isEmpty(AbsShareDialogLayoutImpl.this.v)) {
                AbsShareDialogLayoutImpl.this.v = hq6.d();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class g implements w3 {
        public g() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(RxBus.d dVar) {
            if (dVar != null && dVar.a == 1100) {
                Object obj = dVar.d;
                if ((obj instanceof Long) && ((Long) obj).longValue() >= TTAdConstant.AD_MAX_EVENT_TIME) {
                    AbsShareDialogLayoutImpl.this.k();
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class h implements w3 {
        public h() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(new IllegalStateException(th));
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class i {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SharePopupFragment.ShareType.values().length];
            a = iArr;
            try {
                iArr[SharePopupFragment.ShareType.TYPE_SNAPTUBE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[SharePopupFragment.ShareType.TYPE_AUDIO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[SharePopupFragment.ShareType.TYPE_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[SharePopupFragment.ShareType.TYPE_URL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[SharePopupFragment.ShareType.TYPE_CHANNEL_LIST.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[SharePopupFragment.ShareType.TYPE_BATCH_FILE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[SharePopupFragment.ShareType.TYPE_BATCH_URL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[SharePopupFragment.ShareType.TYPE_UNKNOWN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private void L() {
        S();
        this.B = RxBus.d().c(1100).g(RxBus.f).s0(new g(), new h());
    }

    private void S() {
        qr7 qr7Var = this.B;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            this.B.unsubscribe();
        }
    }

    public static String r(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        sb.append(str);
        sb.append("\n");
        sb.append(str3);
        sb.append("\n");
        sb.append(str2);
        int length = sb.length() - 1024;
        if (length > 0 && str.length() > length) {
            sb = new StringBuilder(str.substring(0, str.length() - length));
            sb.append("\n");
            sb.append(str2);
            sb.append("\n");
            sb.append(str3);
        }
        return sb.toString();
    }

    public abstract boolean A();

    public void B(Context context, y67 y67Var) {
        if (y67Var != null && context != null) {
            String c2 = y67Var.c(context.getPackageManager());
            String d2 = y67Var.d(context.getPackageManager());
            String e2 = y67Var.e();
            if (e2 != null && e2.startsWith("st_plugin_")) {
                M(e2);
                k();
            } else if (!TextUtils.isEmpty(c2) && !TextUtils.isEmpty(d2)) {
                this.e = c2;
                Q(y67Var.e(), y67Var.b());
            } else if (TextUtils.equals("copy link", y67Var.e())) {
                this.e = "copy link";
                C();
            } else if (TextUtils.equals("system share", y67Var.e())) {
                this.e = "system share";
                E();
            } else if (TextUtils.equals("system share apk", y67Var.e())) {
                this.e = "system share apk";
                D();
            }
        }
    }

    public void C() {
        String h2;
        if (TextUtils.isEmpty(this.v)) {
            bv8.h(R.string.share_toast_processing, 0);
            return;
        }
        i("copy link");
        com.snaptube.premium.share.f.e(this.v);
        if (!TextUtils.isEmpty(this.w)) {
            h2 = this.w;
        } else {
            String str = this.v;
            h2 = og8.h(str, str);
        }
        com.snaptube.premium.share.f.N(this.l, SharePopupFragment.ShareType.TYPE_URL, "copy link", h2, this.A);
        G("copy link");
        k();
    }

    public void D() {
        G("system share apk");
        k();
    }

    public void E() {
        String h2;
        if (!TextUtils.isEmpty(this.w)) {
            h2 = this.w;
        } else {
            String str = this.v;
            h2 = og8.h(str, str);
        }
        com.snaptube.premium.share.f.N(this.l, SharePopupFragment.ShareType.TYPE_URL, "system share", h2, this.A);
        G("system share");
        k();
    }

    public boolean F() {
        return false;
    }

    public void G(String str) {
    }

    public final void H(String str, String str2, String str3, int i2, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        String str11;
        String g2 = eb8.g(this.h);
        if (!TextUtils.isEmpty(str5)) {
            str11 = "video_id:" + str5;
        } else {
            str11 = null;
        }
        this.w = str11;
        this.g = this.f.b(g2, str, str2, str3, i2, str4, str5, str6, str7, str8, str9, str10, true).v0(new f(str2));
    }

    public void I() {
        if (this.b && !TextUtils.isEmpty(this.d) && !TextUtils.isEmpty(this.d)) {
            O(this.c, this.d);
        }
    }

    public void J(SharelinkResponse sharelinkResponse) {
        if (!TextUtils.isEmpty(sharelinkResponse.message)) {
            this.y = sharelinkResponse.message;
        }
        if (!TextUtils.isEmpty(sharelinkResponse.content)) {
            this.n = sharelinkResponse.content;
        }
    }

    public void K(String str, String str2, String str3, String str4, String str5, String str6) {
        ShareDetailInfo shareDetailInfo = new ShareDetailInfo();
        this.A = shareDetailInfo;
        shareDetailInfo.a = str;
        shareDetailInfo.b = this.f468o;
        shareDetailInfo.c = this.p;
        shareDetailInfo.f = str3;
        shareDetailInfo.e = str4;
        shareDetailInfo.h = str5;
        shareDetailInfo.g = str2;
        shareDetailInfo.i = str6;
    }

    public final void M(String str) {
        if ("st_plugin_transfer".equals(str)) {
            this.e = "transfer";
            G("transfer");
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.t);
            NavigationManager.Q0(this.h, p(), arrayList);
        }
    }

    public final void N(String str) {
        Intent launchIntentForPackage;
        if (zc2.b().size() <= 0) {
            Activity d2 = g6.d();
            if (d2 != null) {
                try {
                    PackageManager packageManager = PhoenixApplication.y().getPackageManager();
                    if (packageManager != null && (launchIntentForPackage = packageManager.getLaunchIntentForPackage("com.facebook.katana")) != null) {
                        d2.startActivity(launchIntentForPackage);
                        this.G = vc5.o(0L, 20L, TimeUnit.MILLISECONDS).r(new e()).x(new c(str), new d());
                        return;
                    }
                } catch (Throwable unused) {
                }
            }
            l("com.facebook.katana", str);
            return;
        }
        l("com.facebook.katana", str);
    }

    public final boolean O(String str, String str2) {
        String str3;
        String str4;
        if (this.h != null && j()) {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setPackage(str);
            intent.setClassName(str, str2);
            intent.setFlags(268435456);
            intent.setFlags(67108864);
            this.c = str;
            this.d = str2;
            i(str);
            if (!P(str, str2, intent)) {
                return false;
            }
            switch (i.a[this.j.ordinal()]) {
                case 1:
                    str3 = "SnapTube";
                    break;
                case 2:
                case 3:
                    str3 = di2.D(this.t);
                    if (!TextUtils.isEmpty(v()) && !TextUtils.equals("text/plain", intent.getType()) && !TextUtils.equals("*/*", intent.getType())) {
                        String str5 = this.v;
                        if (TextUtils.isEmpty(str5)) {
                            str5 = hq6.d();
                        }
                        if (!TextUtils.isEmpty(str5)) {
                            str4 = "\n" + str5;
                        } else {
                            str4 = "";
                        }
                        intent.putExtra("android.intent.extra.TEXT", v() + str4);
                        break;
                    }
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    if (!TextUtils.isEmpty(this.w)) {
                        str3 = this.w;
                        break;
                    } else {
                        String str6 = this.v;
                        str3 = og8.h(str6, str6);
                        break;
                    }
                default:
                    str3 = null;
                    break;
            }
            if (!TextUtils.isEmpty(intent.getType()) && intent.getType().equals("text/plain") && SharePopupFragment.ShareType.TYPE_BATCH_URL != this.j) {
                this.j = SharePopupFragment.ShareType.TYPE_URL;
            }
            NavigationManager.q1(this.h, intent);
            com.snaptube.premium.share.f.N(this.l, this.j, str, str3, this.A);
            G(str);
            return true;
        }
        Context y = PhoenixApplication.y();
        q48.m(y, y.getString(R.string.no_enough_space_with_size, e08.m(2.62144E7d)));
        return false;
    }

    public abstract boolean P(String str, String str2, Intent intent);

    public final void Q(String str, String str2) {
        if (TextUtils.equals(str, "com.facebook.katana")) {
            N(str2);
        } else {
            l(str, str2);
        }
    }

    public boolean R(Intent intent) {
        if (TextUtils.isEmpty(this.v)) {
            bv8.h(R.string.share_toast_processing, 0);
            this.b = true;
            return false;
        }
        this.d = null;
        this.c = null;
        this.b = false;
        if (!vv7.U(this.h)) {
            return false;
        }
        String o2 = o();
        if (TextUtils.isEmpty(o2)) {
            String x = x();
            if (hb9.q(this.k)) {
                o2 = r(w(), this.v, q());
            } else {
                o2 = r(w(), x, this.v);
            }
        }
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", o2);
        return true;
    }

    @Override // o.aa3
    public void b() {
        com.snaptube.premium.share.e eVar = this.C;
        if (eVar != null) {
            eVar.i();
        }
    }

    @Override // o.aa3
    public View c(Context context, SnaptubeDialog snaptubeDialog) {
        L();
        this.f = new xw0();
        snaptubeDialog.setOnDismissListener(new a());
        this.D = A();
        this.C = new e.c().i(context).n(this).j(this.l).o(this.j).k(this.q).m(true).l(this.D).h();
        z();
        this.C.h(this.E, new b());
        return null;
    }

    @Override // o.aa3
    public void e() {
        S();
        com.snaptube.premium.share.e eVar = this.C;
        if (eVar != null) {
            eVar.i();
        }
        co1 co1Var = this.G;
        if (co1Var != null) {
            co1Var.dispose();
        }
        RxBus.d().f(1209);
    }

    public final void i(String str) {
        if (!TextUtils.isEmpty(this.v)) {
            this.v = com.snaptube.premium.share.f.a(str, this.v);
        }
    }

    public final boolean j() {
        int i2 = i.a[this.j.ordinal()];
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                return true;
            }
            return vv7.c(Math.max(di2.H(this.t), 26214400L));
        }
        return vv7.b(26214400L);
    }

    public void k() {
        SnaptubeDialog snaptubeDialog = this.a;
        if (snaptubeDialog != null) {
            snaptubeDialog.dismiss();
        }
    }

    public final void l(String str, String str2) {
        if (O(str, str2)) {
            k();
        }
    }

    public boolean m() {
        return false;
    }

    public String n(boolean z) {
        if (z) {
            return r(w(), y(), this.v);
        }
        if (hb9.q(this.k)) {
            return r(w(), this.v, q());
        }
        return r(w(), x(), this.v);
    }

    public String o() {
        return null;
    }

    public final String p() {
        String str = this.l;
        str.hashCode();
        if (!str.equals("myfiles_music")) {
            if (!str.equals("myfiles_video")) {
                return "myfiles_downloaded_item_share_popup";
            }
            return "myfiles_video_item_share_popup";
        }
        return "myfiles_music_item_share_popup";
    }

    public String q() {
        return this.h.getString(R.string.share_playlist);
    }

    public void s(String str, String str2, String str3, int i2, String str4, String str5, String str6, String str7, String str8, String str9) {
        t(str, str2, str3, i2, str4, str5, str6, str7, str8, null, null, str9);
    }

    public void t(String str, String str2, String str3, int i2, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        F();
        if (!TextUtils.isEmpty(this.v)) {
            return;
        }
        H(str, str2, str3, i2, str4, str5, str6, str7, str9, str10, str11);
        K(str5, str2, str3, null, str4, str8);
    }

    public void u(String str, String str2, String str3, String str4) {
        s(str, str2, this.m, -1, str3, null, null, null, null, str4);
    }

    public String v() {
        if (TextUtils.isEmpty(this.y)) {
            return this.m;
        }
        return this.y;
    }

    public String w() {
        if (TextUtils.isEmpty(this.m)) {
            return this.y;
        }
        return this.m;
    }

    public String x() {
        return this.h.getString(R.string.share_link_msg_text);
    }

    public String y() {
        return this.h.getString(R.string.share_content_install_apk);
    }

    public final void z() {
        Context context = this.h;
        if (context == null) {
            context = PhoenixApplication.y();
        }
        this.F = com.snaptube.premium.share.f.k(context);
    }
}
