package o;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.premium.R;
import com.snaptube.premium.dialog.DownloadAndSharePopupFragment;
import com.snaptube.premium.dialog.SnaptubeDialog;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.share.SharePopupFragment;
import com.snaptube.premium.share.model.ShareParamsConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes4.dex */
public class j77 extends d77 {
    public int W = -1;

    /* loaded from: classes4.dex */
    public class a implements DownloadAndSharePopupFragment.n {
        public a() {
        }

        @Override // com.snaptube.premium.dialog.DownloadAndSharePopupFragment.n
        public void a() {
            j77.this.k();
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SharePopupFragment.ShareType.values().length];
            a = iArr;
            try {
                iArr[SharePopupFragment.ShareType.TYPE_AUDIO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[SharePopupFragment.ShareType.TYPE_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static SnaptubeDialog n0(Context context, SharePopupFragment.ShareType shareType, IMediaFile iMediaFile, String str, boolean z, boolean z2, boolean z3) {
        j77 j77Var = new j77();
        j77Var.T = z2;
        j77Var.U = z3;
        j77Var.v0(shareType, iMediaFile);
        j77Var.l = str;
        return o0(context, j77Var, z);
    }

    private static SnaptubeDialog o0(Context context, j77 j77Var, boolean z) {
        SnaptubeDialog n = new SnaptubeDialog.c(context).w(R.style.Theme_NoTitleTransparentDialog).o(true).p(true).s(80).q(new cc0()).r(j77Var).t(z).v("Share Local Media Dialog").n();
        n.show();
        return n;
    }

    private void z0(String str) {
        String str2;
        if (TextUtils.equals(this.l, "downloaded_item")) {
            str2 = "myfiles_download";
        } else {
            str2 = this.l;
        }
        com.snaptube.premium.share.c.k(this.t, str, com.snaptube.premium.share.c.d(this.j), str2);
    }

    @Override // o.d77, com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public boolean A() {
        return u67.a.a();
    }

    public final boolean A0() {
        AppCompatActivity v = vv7.v(this.h);
        if (v == null || v.isFinishing()) {
            return false;
        }
        FragmentManager supportFragmentManager = v.getSupportFragmentManager();
        if (supportFragmentManager.isDestroyed()) {
            return false;
        }
        DownloadAndSharePopupFragment downloadAndSharePopupFragment = new DownloadAndSharePopupFragment();
        downloadAndSharePopupFragment.d3(new a());
        downloadAndSharePopupFragment.setArguments(s0());
        downloadAndSharePopupFragment.show(supportFragmentManager.beginTransaction(), "download_and_share");
        return true;
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public void G(String str) {
        String str2;
        if (TextUtils.equals(str, "system share")) {
            str2 = "click_system_share";
        } else {
            str2 = "share_succeed";
        }
        com.snaptube.premium.share.c.h(this.t, str2, com.snaptube.premium.share.c.d(this.j), this.l, str, this.e);
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public boolean P(String str, String str2, Intent intent) {
        ShareParamsConfig shareParamsConfig;
        o77 o77Var;
        ShareParamsConfig shareParamsConfig2;
        o77 o77Var2;
        o77 o77Var3;
        if (this.h == null) {
            return false;
        }
        this.b = false;
        if (this.W == 0 && !TextUtils.isEmpty(this.t)) {
            if (TextUtils.equals("com.whatsapp", str) && TextUtils.isEmpty(this.k)) {
                if (this.D && ((o77Var3 = this.E) == null || TextUtils.isEmpty(o77Var3.a))) {
                    this.b = true;
                    return false;
                } else if (A0()) {
                    return false;
                }
            }
            if (this.D && (o77Var = this.E) != null && !TextUtils.isEmpty(o77Var.a) && TextUtils.equals(intent.getPackage(), "com.whatsapp")) {
                if (this.D && ((o77Var2 = this.E) == null || TextUtils.isEmpty(o77Var2.a))) {
                    this.b = true;
                    return false;
                }
                this.y = this.h.getString(R.string.share_content_install_apk);
                if (TextUtils.isEmpty(this.v) && (shareParamsConfig2 = com.snaptube.premium.share.f.h) != null && !TextUtils.isEmpty(shareParamsConfig2.getLinkUrl())) {
                    this.v = shareParamsConfig2.getLinkUrl();
                }
                com.snaptube.premium.share.f.b(this.h, intent, this.E.a, this.t, SharePopupFragment.d3(this.v, null, this.y));
                return true;
            }
            if (!TextUtils.isEmpty(this.n)) {
                this.y = this.n;
            } else if (TextUtils.isEmpty(this.k)) {
                SharePopupFragment.ShareType shareType = this.j;
                if (shareType == SharePopupFragment.ShareType.TYPE_AUDIO) {
                    this.y = this.h.getString(R.string.share_local_audio_msg_text);
                } else if (shareType == SharePopupFragment.ShareType.TYPE_VIDEO) {
                    this.y = this.h.getString(R.string.share_local_video_msg_text);
                }
            } else {
                SharePopupFragment.ShareType shareType2 = this.j;
                if (shareType2 == SharePopupFragment.ShareType.TYPE_AUDIO) {
                    this.y = this.h.getString(R.string.share_downloaded_audio_msg_text);
                } else if (shareType2 == SharePopupFragment.ShareType.TYPE_VIDEO) {
                    this.y = this.h.getString(R.string.share_downloaded_video_msg_text);
                }
            }
            if (TextUtils.isEmpty(this.v) && (shareParamsConfig = com.snaptube.premium.share.f.h) != null && !TextUtils.isEmpty(shareParamsConfig.getLinkUrl())) {
                this.v = shareParamsConfig.getLinkUrl();
            }
            com.snaptube.premium.share.f.f(this.h, intent, this.t, q0());
            return true;
        }
        return R(intent);
    }

    @Override // o.d77
    public List X() {
        int i = b.a[this.j.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return com.snaptube.premium.share.f.j(this.h, "*/*", com.snaptube.premium.share.f.f);
            }
            return com.snaptube.premium.share.f.j(this.h, "video/*", com.snaptube.premium.share.f.e);
        }
        return com.snaptube.premium.share.f.j(this.h, "audio/*", com.snaptube.premium.share.f.e);
    }

    @Override // o.d77
    public int Y() {
        return R.layout.dialog_share_snaptube_apk_link_view;
    }

    @Override // o.d77
    public RecyclerView.LayoutManager Z() {
        return new LinearLayoutManager(this.h);
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl, o.aa3
    public void b() {
        z0("share_popup_close");
    }

    @Override // o.d77
    public RecyclerView.Adapter b0(List list) {
        lz4 lz4Var = new lz4();
        lz4Var.p(new vu2() { // from class: o.i77
            @Override // o.vu2
            public final Object invoke(Object obj) {
                dd8 x0;
                x0 = j77.this.x0((nz4) obj);
                return x0;
            }
        });
        lz4Var.k(p0(list));
        return lz4Var;
    }

    @Override // o.d77, com.snaptube.premium.share.view.AbsShareDialogLayoutImpl, o.aa3
    public View c(Context context, SnaptubeDialog snaptubeDialog) {
        this.y = this.m;
        View c = super.c(context, snaptubeDialog);
        this.K.setVisibility(8);
        this.M.setText(u0());
        this.N.setText(R.string.share_link_via);
        return c;
    }

    @Override // o.d77, com.snaptube.premium.share.view.AbsShareDialogLayoutImpl, o.aa3
    public void e() {
        com.snaptube.premium.share.e eVar = this.C;
        if (eVar != null) {
            eVar.i();
        }
        if (this.S) {
            this.S = false;
            gu7.Z(vv7.i(this.h), this.j, this.l, this.k, this.m, this.r, this.q, this.t);
            this.i = null;
            return;
        }
        super.e();
    }

    @Override // o.aa3
    public void f() {
        String str;
        if (TextUtils.isEmpty(this.k)) {
            str = "apk";
        } else {
            str = "watch_video";
        }
        String str2 = str;
        String str3 = this.k;
        String str4 = this.m;
        int i = this.r;
        String str5 = this.l;
        s(str2, str3, str4, i, str5, null, null, null, null, t0(str5));
        z0("share_popup_open");
    }

    @Override // o.d77
    public void j0(y77 y77Var) {
        if (y77Var == null) {
            return;
        }
        y0(0, y77Var);
    }

    @Override // o.d77
    public void k0(y77 y77Var) {
        if (y77Var == null) {
            return;
        }
        y0(1, y77Var);
    }

    public final List p0(List list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                y77 y77Var = (y77) it2.next();
                y77Var.c = r0(y77Var.a, y77Var.c);
                arrayList.add(new nz4(y77Var, com.snaptube.premium.share.f.v(y77Var.a)));
            }
            return arrayList;
        }
        return new ArrayList(0);
    }

    public final String q0() {
        int i = b.a[this.j.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return "*/*";
            }
            return "video/*";
        }
        return "audio/*";
    }

    public final int r0(String str, int i) {
        if (!TextUtils.isEmpty(str)) {
            str.hashCode();
            char c = 65535;
            switch (str.hashCode()) {
                case -716376573:
                    if (str.equals("com.mediatek.bluetooth")) {
                        c = 0;
                        break;
                    }
                    break;
                case -341579449:
                    if (str.equals("com.google.android.bluetooth")) {
                        c = 1;
                        break;
                    }
                    break;
                case 1948807874:
                    if (str.equals("com.android.bluetooth")) {
                        c = 2;
                        break;
                    }
                    break;
                case 2145662638:
                    if (str.equals("system share")) {
                        c = 3;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                case 2:
                    return R.drawable.ic_share_bluetooth;
                case 3:
                    return R.drawable.ic_share_more;
                default:
                    return i;
            }
        }
        return i;
    }

    public final Bundle s0() {
        o77 o77Var;
        Bundle bundle = new Bundle();
        bundle.putString("title", this.m);
        bundle.putString("config_content", this.n);
        bundle.putString("local_file_path", this.t);
        bundle.putString(IntentUtil.POS, this.l);
        bundle.putString("share_link", this.v);
        if (this.D && (o77Var = this.E) != null && !TextUtils.isEmpty(o77Var.a)) {
            bundle.putString("share_apk_path", this.E.a);
        }
        bundle.putParcelable("share_detail_info", this.A);
        return bundle;
    }

    public final String t0(String str) {
        if ("downloaded_item".equals(str)) {
            if (this.j == SharePopupFragment.ShareType.TYPE_AUDIO) {
                return "single_downloaded_music";
            }
            return "single_downloaded_video";
        } else if (this.j == SharePopupFragment.ShareType.TYPE_AUDIO) {
            return "local_music";
        } else {
            return "local_video";
        }
    }

    public final int u0() {
        int i = b.a[this.j.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return R.string.share_via;
            }
            return R.string.share_video_via;
        }
        return R.string.share_audio_via;
    }

    public void v0(SharePopupFragment.ShareType shareType, IMediaFile iMediaFile) {
        this.j = shareType;
        this.l = "downloaded_item";
        if (iMediaFile != null) {
            this.k = iMediaFile.f0();
            this.m = iMediaFile.getTitle();
            this.r = (int) iMediaFile.getDuration();
            this.q = iMediaFile.L();
            this.t = iMediaFile.z();
        }
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public String w() {
        if (TextUtils.isEmpty(this.y)) {
            return this.m;
        }
        return this.y;
    }

    public void w0(SharePopupFragment.ShareType shareType, LocalVideoAlbumInfo localVideoAlbumInfo) {
        this.l = "downloaded_item";
        this.j = shareType;
        if (localVideoAlbumInfo != null && localVideoAlbumInfo.getNetVideoInfo() != null) {
            this.k = localVideoAlbumInfo.getNetVideoInfo().getSource();
            this.m = localVideoAlbumInfo.getNetVideoInfo().getTitle();
            this.r = (int) localVideoAlbumInfo.getNetVideoInfo().getDuration();
            this.q = localVideoAlbumInfo.getNetVideoInfo().getCover().getL();
            this.t = localVideoAlbumInfo.getFilePath();
        }
    }

    @Override // com.snaptube.premium.share.view.AbsShareDialogLayoutImpl
    public String x() {
        return this.n;
    }

    public final /* synthetic */ dd8 x0(nz4 nz4Var) {
        l0(nz4Var.b(), "<no_url>");
        j0(nz4Var.b());
        return null;
    }

    public void y0(int i, y77 y77Var) {
        this.W = i;
        if (y77Var != null) {
            B(this.h, y77Var.e);
        }
    }
}
