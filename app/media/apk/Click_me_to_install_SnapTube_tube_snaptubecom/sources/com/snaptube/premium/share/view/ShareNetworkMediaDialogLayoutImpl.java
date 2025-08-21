package com.snaptube.premium.share.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.google.gson.reflect.TypeToken;
import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.dataadapter.model.CommandType;
import com.snaptube.dataadapter.model.ServiceEndpoint;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.permission.PermissionHelper;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.dialog.DownloadAndSharePopupFragment;
import com.snaptube.premium.dialog.SnaptubeDialog;
import com.snaptube.premium.share.ShareDetailInfo;
import com.snaptube.premium.share.SharePopupFragment;
import com.snaptube.premium.share.e;
import com.snaptube.premium.share.f;
import com.snaptube.premium.share.view.ShareNetworkMediaDialogLayoutImpl;
import com.snaptube.premium.views.CommonPopupView;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import o.bv8;
import o.cc0;
import o.d77;
import o.e08;
import o.fb1;
import o.g03;
import o.hb9;
import o.hu7;
import o.ih3;
import o.io;
import o.l77;
import o.lo5;
import o.no5;
import o.o77;
import o.og8;
import o.qd;
import o.qr7;
import o.vv7;
import o.y67;
import o.y77;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class ShareNetworkMediaDialogLayoutImpl extends d77 {
    public String W;
    public String X;
    public String Y;
    public String Z;
    public String a0;
    public String c0;
    public boolean d0;
    @Inject
    ih3 f0;
    @Inject
    IYouTubeDataAdapter g0;
    public qr7 h0;
    public qr7 i0;
    public String k0;
    public String l0;
    public boolean m0;
    public Boolean o0;
    public boolean b0 = false;
    public final io e0 = new io();
    public int j0 = -1;
    public int n0 = -1;

    /* renamed from: com.snaptube.premium.share.view.ShareNetworkMediaDialogLayoutImpl$4  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass4 extends TypeToken<List<ServiceEndpoint>> {
    }

    /* loaded from: classes4.dex */
    public class a implements DownloadAndSharePopupFragment.n {
        public a() {
        }

        @Override // com.snaptube.premium.dialog.DownloadAndSharePopupFragment.n
        public void a() {
            ShareNetworkMediaDialogLayoutImpl.this.k();
        }
    }

    /* loaded from: classes4.dex */
    public class b extends lo5.a {
        public final /* synthetic */ Context a;
        public final /* synthetic */ y67 b;

        public b(Context context, y67 y67Var) {
            this.a = context;
            this.b = y67Var;
        }

        @Override // o.lo5.a, com.snaptube.permission.PermissionHelper.a
        public void a() {
        }

        @Override // o.lo5.a, com.snaptube.permission.PermissionHelper.a
        public void b() {
            ShareNetworkMediaDialogLayoutImpl.this.B(this.a, this.b);
        }
    }

    /* loaded from: classes4.dex */
    public interface c {
        void f(ShareNetworkMediaDialogLayoutImpl shareNetworkMediaDialogLayoutImpl);
    }

    public static void H0(qr7 qr7Var) {
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            qr7Var.unsubscribe();
        }
    }

    public static SnaptubeDialog n0(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        ShareNetworkMediaDialogLayoutImpl shareNetworkMediaDialogLayoutImpl = new ShareNetworkMediaDialogLayoutImpl();
        shareNetworkMediaDialogLayoutImpl.z0(str, str2, str3, str4, str5, str6);
        return o0(context, shareNetworkMediaDialogLayoutImpl, false);
    }

    private static SnaptubeDialog o0(Context context, ShareNetworkMediaDialogLayoutImpl shareNetworkMediaDialogLayoutImpl, boolean z) {
        SnaptubeDialog n = new SnaptubeDialog.c(context).w(R.style.Theme_NoTitleTransparentDialog).o(true).p(true).s(80).q(new cc0()).r(shareNetworkMediaDialogLayoutImpl).t(z).v("Share Network Dialog").n();
        ((c) fb1.a(context)).f(shareNetworkMediaDialogLayoutImpl);
        n.show();
        return n;
    }

    public static SnaptubeDialog p0(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, boolean z, String str13, int i, String str14, String str15, String str16, CommonPopupView.f fVar, boolean z2, boolean z3) {
        ShareNetworkMediaDialogLayoutImpl shareNetworkMediaDialogLayoutImpl = new ShareNetworkMediaDialogLayoutImpl();
        shareNetworkMediaDialogLayoutImpl.V = str16;
        shareNetworkMediaDialogLayoutImpl.y0(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, z, str13, i, str14, str15, fVar);
        shareNetworkMediaDialogLayoutImpl.T = z2;
        shareNetworkMediaDialogLayoutImpl.U = z3;
        return o0(context, shareNetworkMediaDialogLayoutImpl, false);
    }

    private Bundle u0() {
        Bundle bundle = new Bundle();
        bundle.putString("title", this.m);
        bundle.putString("config_content", this.n);
        bundle.putString("target_url", this.k);
        bundle.putString(IntentUtil.POS, this.l);
        bundle.putString("share_link", this.v);
        bundle.putParcelable("share_detail_info", this.A);
        B0(bundle);
        return bundle;
    }

    public final /* synthetic */ void A0() {
        RxBus.d().i(new RxBus.d(1054, this.j0));
    }

    public void B0(Bundle bundle) {
    }

    public void C0(String str) {
        String str2;
        ShareDetailInfo shareDetailInfo = this.A;
        String str3 = null;
        if (shareDetailInfo == null) {
            str2 = null;
        } else {
            str2 = shareDetailInfo.a;
        }
        if (shareDetailInfo != null) {
            str3 = shareDetailInfo.i;
        }
        com.snaptube.premium.share.c.b(str, this.l).u(v0()).e(og8.g(this.k)).f(this.k).t(this.m).c(this.V).n(this.o0).d(str2).b(str3).w();
    }

    public void D0(boolean z) {
        this.m0 = z;
    }

    public void E0(y77 y77Var) {
        AppCompatActivity v = vv7.v(this.h);
        if (v != null && !v.isFinishing()) {
            FragmentManager supportFragmentManager = v.getSupportFragmentManager();
            if (supportFragmentManager.isDestroyed()) {
                return;
            }
            try {
                DownloadAndSharePopupFragment downloadAndSharePopupFragment = new DownloadAndSharePopupFragment();
                downloadAndSharePopupFragment.d3(new a());
                downloadAndSharePopupFragment.e3(y77Var);
                downloadAndSharePopupFragment.c3(false);
                downloadAndSharePopupFragment.setArguments(u0());
                downloadAndSharePopupFragment.show(supportFragmentManager.beginTransaction(), "download_and_share");
            } catch (IllegalStateException e) {
                ProductionEnv.errorLog("ShareNetworkMediaDialogLayoutImpl", e);
            }
        }
    }

    public final void F0() {
        k();
        l77.I0(vv7.i(this.h), this.l, this.W, this.k, this.m, this.q, String.valueOf(this.r), this.X, this.Y, this.Z, this.p, this.f468o, this.x, this.V, this.i, this.T, this.U);
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public void G(String str) {
        String str2;
        String str3;
        if (TextUtils.equals(this.e, "system share")) {
            str2 = "click_system_share";
        } else {
            str2 = "share_succeed";
        }
        ShareDetailInfo shareDetailInfo = this.A;
        String str4 = null;
        if (shareDetailInfo == null) {
            str3 = null;
        } else {
            str3 = shareDetailInfo.a;
        }
        if (shareDetailInfo != null) {
            str4 = shareDetailInfo.i;
        }
        com.snaptube.premium.share.c.b(str2, this.l).u(v0()).e(og8.g(this.k)).f(this.k).l(this.v).t(this.m).p("<url>").o(this.e).q(str).n(this.o0).c(this.V).d(str3).b(str4).w();
    }

    public void G0() {
        hu7.Z(vv7.i(this.h), this.l, this.W, this.k, this.m, this.q, this.s, this.X, this.Y, this.Z, this.p, this.f468o, this.x, this.a.isNeedCloseByFinishEvent(), this.i);
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public boolean P(String str, String str2, Intent intent) {
        this.b = false;
        if (this.n0 == -1) {
            return false;
        }
        if (TextUtils.isEmpty(this.v)) {
            bv8.h(R.string.share_toast_processing, 0);
            this.b = true;
            return false;
        } else if (this.n0 == 0) {
            o77 o77Var = this.E;
            if (o77Var != null && !TextUtils.isEmpty(o77Var.a)) {
                f.c(this.h, intent, this.E, r0(this.D), this.D);
                return true;
            }
            bv8.h(R.string.share_toast_processing, 0);
            this.b = true;
            return false;
        } else if (TextUtils.equals(str, "com.whatsapp")) {
            o77 o77Var2 = this.E;
            if (o77Var2 != null && !TextUtils.isEmpty(o77Var2.b)) {
                f.c(this.h, intent, this.E, r0(false), false);
                Config.I6(true);
                return true;
            }
            bv8.h(R.string.share_toast_processing, 0);
            this.b = true;
            return false;
        } else {
            return R(intent);
        }
    }

    @Override // o.d77
    public List X() {
        if (TextUtils.isEmpty(this.k)) {
            return new ArrayList();
        }
        return f.A(this.h, this.k);
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl, o.aa3
    public void b() {
        C0("share_popup_close");
    }

    @Override // o.d77, com.snaptube.premium.share.view.AbsShareDialogLayoutImpl, o.aa3
    public View c(Context context, SnaptubeDialog snaptubeDialog) {
        View c2 = super.c(context, snaptubeDialog);
        this.K.setVisibility(8);
        this.N.setText(R.string.share_popup_title);
        this.M.setVisibility(8);
        this.M.setText(R.string.share_video_via);
        this.e0.d(a(), t0());
        return c2;
    }

    @Override // o.d77, com.snaptube.premium.share.view.AbsShareDialogLayoutImpl, o.aa3
    public void e() {
        e eVar = this.C;
        if (eVar != null) {
            eVar.i();
        }
        if (this.S) {
            this.S = false;
            G0();
            this.i = null;
            return;
        }
        super.e();
    }

    @Override // o.aa3
    public void f() {
        t(this.W, this.k, this.m, this.r, this.l, this.X, this.Y, this.Z, this.x, this.k0, this.l0, v0());
        C0("share_popup_open");
    }

    @Override // o.d77
    public void j0(y77 y77Var) {
        if (y77Var == null) {
            return;
        }
        if (TextUtils.equals("copy link", y77Var.a)) {
            this.e = "copy link";
            C();
        } else if (TextUtils.equals("share video file", y77Var.a)) {
            F0();
        } else if (TextUtils.equals("watch later", y77Var.a)) {
            H0(this.h0);
            if (this.A != null) {
                Context context = a().getContext();
                ih3 ih3Var = this.f0;
                IYouTubeDataAdapter iYouTubeDataAdapter = this.g0;
                ShareDetailInfo shareDetailInfo = this.A;
                this.h0 = qd.d(context, ih3Var, iYouTubeDataAdapter, shareDetailInfo.f, shareDetailInfo.a, null);
            } else {
                ProductionEnv.throwExceptForDebugging(new NullPointerException("shareDetailInfo = null when AddToWatchLater"));
            }
            k();
        } else if (TextUtils.equals("remove watch later", y77Var.a)) {
            H0(this.i0);
            if (this.A != null) {
                Context context2 = a().getContext();
                ih3 ih3Var2 = this.f0;
                IYouTubeDataAdapter iYouTubeDataAdapter2 = this.g0;
                ShareDetailInfo shareDetailInfo2 = this.A;
                this.i0 = qd.h(context2, ih3Var2, iYouTubeDataAdapter2, shareDetailInfo2.f, shareDetailInfo2.a, q0(), new Runnable() { // from class: o.n77
                    @Override // java.lang.Runnable
                    public final void run() {
                        ShareNetworkMediaDialogLayoutImpl.this.A0();
                    }
                });
            } else {
                ProductionEnv.throwExceptForDebugging(new NullPointerException("shareDetailInfo = null when RemoveWArchLater"));
            }
            k();
        } else {
            E0(y77Var);
        }
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public void k() {
        super.k();
    }

    @Override // o.d77
    public void k0(y77 y77Var) {
        List list;
        if (y77Var != null) {
            if (this.D && (list = this.F) != null && list.contains(y77Var) && TextUtils.equals("com.whatsapp", y77Var.a)) {
                this.n0 = 0;
            } else {
                this.n0 = 1;
            }
            if (TextUtils.equals("com.whatsapp", y77Var.a)) {
                s0(this.h, y77Var.e);
            } else {
                B(this.h, y77Var.e);
            }
        }
    }

    public final ServiceEndpoint q0() {
        ServiceEndpoint w0 = w0(CommandType.REMOVE_FROM_WATCH_LATER);
        if (w0 == null) {
            ShareDetailInfo shareDetailInfo = this.A;
            if (shareDetailInfo != null) {
                return this.g0.createRemoveWatchLaterServiceEndpoint(shareDetailInfo.a);
            }
            ProductionEnv.throwExceptForDebugging(new NullPointerException("shareDetailInfo = null, method:buildRemoveWatchLaterServiceEndpoint"));
            return w0;
        }
        return w0;
    }

    public final String r0(boolean z) {
        String o2 = o();
        if (TextUtils.isEmpty(o2)) {
            return n(z);
        }
        return o2;
    }

    public final void s0(Context context, y67 y67Var) {
        if (!no5.g()) {
            if (!(context instanceof Activity)) {
                return;
            }
            PermissionHelper.a.h((Activity) context, "share", new b(context, y67Var));
            return;
        }
        B(context, y67Var);
    }

    public final String t0() {
        if (!TextUtils.isEmpty(this.x)) {
            try {
                return new JSONObject(this.x).getString("video_classify_tag");
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public final String v0() {
        if ("downloaded_item".equals(this.l)) {
            if (this.m0) {
                return "single_downloaded_music";
            }
            return "single_downloaded_video";
        } else if (hb9.q(this.k)) {
            return "playlist";
        } else {
            if (hb9.u(this.k)) {
                return "channel";
            }
            return "online_video";
        }
    }

    public final ServiceEndpoint w0(CommandType commandType) {
        List<ServiceEndpoint> list;
        if (TextUtils.isEmpty(this.c0)) {
            return null;
        }
        try {
            list = (List) g03.b(this.c0, new TypeToken<List<ServiceEndpoint>>() { // from class: com.snaptube.premium.share.view.ShareNetworkMediaDialogLayoutImpl.1
            }.getType());
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("Parse watch later string error", e));
            list = null;
        }
        if (list != null) {
            for (ServiceEndpoint serviceEndpoint : list) {
                if (serviceEndpoint.getType() == commandType) {
                    return serviceEndpoint;
                }
            }
        }
        return null;
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public String x() {
        if (TextUtils.isEmpty(this.n)) {
            return Config.Q1(this.h.getString(R.string.share_link_msg_text));
        }
        return this.n;
    }

    public void x0(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, CommonPopupView.f fVar) {
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        this.b0 = false;
        this.l = str;
        this.j = SharePopupFragment.ShareType.TYPE_URL;
        this.k = str3;
        this.m = str4;
        this.q = str5;
        this.r = (int) e08.z(str6);
        this.s = str6;
        this.W = str2;
        this.X = str7;
        this.Y = str8;
        this.Z = str9;
        this.f468o = str11;
        this.p = str10;
        this.x = str12;
        this.i = fVar;
    }

    public void y0(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, boolean z, String str13, int i, String str14, String str15, CommonPopupView.f fVar) {
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        this.b0 = false;
        this.l = str;
        this.j = SharePopupFragment.ShareType.TYPE_URL;
        this.k = str3;
        this.m = str4;
        this.q = str5;
        this.r = (int) e08.z(str6);
        this.s = str6;
        this.W = str2;
        this.X = str7;
        this.Y = str8;
        this.Z = str9;
        this.f468o = str11;
        this.p = str10;
        this.x = str12;
        this.i = fVar;
        this.d0 = z;
        this.c0 = str13;
        this.j0 = i;
        this.k0 = str14;
        this.l0 = str15;
    }

    public void z0(String str, String str2, String str3, String str4, String str5, String str6) {
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        x0(str, str2, str3, str4, str5, null, null, null, null, null, null, null, null);
        this.a0 = str6;
    }
}
