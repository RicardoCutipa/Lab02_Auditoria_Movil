package com.snaptube.premium.share;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.dialog.SnaptubeDialog;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.share.c;
import com.snaptube.premium.share.view.ShareNetworkMediaDialogLayoutImpl;
import com.snaptube.premium.views.CommonPopupView;
import com.snaptube.premium.views.PopupFragment;
import com.snaptube.util.ProductionEnv;
import java.util.List;
import o.bv8;
import o.c87;
import o.di2;
import o.e08;
import o.e77;
import o.hb9;
import o.j77;
import o.og8;
import o.q48;
import o.qr7;
import o.vv7;
import o.xw0;
import o.y67;
import o.z67;
/* loaded from: classes4.dex */
public abstract class SharePopupFragment extends PopupFragment {
    public String A;
    public int B;
    public String C;
    public String D;
    public String E;
    public String F;
    public String G;
    public View H;
    public ShareDetailInfo I;
    public BaseAdapter J;
    public String r;
    public String s;
    public String t;
    public c87 u;
    public qr7 v;
    public String x;
    public String y;
    public String z;
    public boolean q = false;
    public ShareType w = ShareType.TYPE_UNKNOWN;

    /* loaded from: classes4.dex */
    public enum DialogType {
        DIALOG_TYPE_UNKNOWN,
        DIALOG_TYPE_SNAPTUBE,
        DIALOG_TYPE_NETWORK,
        DIALOG_TYPE_NETWORK_PL,
        DIALOG_TYPE_NETWORK_CL,
        DIALOG_TYPE_NETWORK_WV,
        DIALOG_TYPE_LOCAL_DL,
        DIALOG_TYPE_LOCAL_AV,
        DIALOG_TYPE_LOCAL_PL,
        DIALOG_TYPE_BATCH_FILE,
        DIALOG_TYPE_BATCH_URL,
        DIALOG_TYPE_CREATOR,
        DIALOG_TYPE_CHANNEL_LIST,
        DIALOG_TYPE_WEBVIEW,
        DIALOG_TYPE_JS,
        DIALOG_TYPE_FLOAT
    }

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
        TYPE_BATCH_URL(8),
        TYPE_IMAGE_AND_TEXT(9),
        TYPE_IMAGE(10),
        TYPE_WEB_LINK(11);
        
        public int id;

        ShareType(int i) {
            this.id = i;
        }

        public int id() {
            return this.id;
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ShareType.values().length];
            a = iArr;
            try {
                iArr[ShareType.TYPE_SNAPTUBE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ShareType.TYPE_AUDIO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ShareType.TYPE_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ShareType.TYPE_URL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ShareType.TYPE_CHANNEL_LIST.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ShareType.TYPE_BATCH_FILE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ShareType.TYPE_BATCH_URL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[ShareType.TYPE_UNKNOWN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements AdapterView.OnItemClickListener {
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i, long j) {
            if ((adapterView.getAdapter() instanceof HeaderViewListAdapter) && i < ((HeaderViewListAdapter) adapterView.getAdapter()).getHeadersCount()) {
                return;
            }
            Object item = adapterView.getAdapter().getItem(i);
            if (item instanceof y67) {
                y67 y67Var = (y67) item;
                String c = y67Var.c(view.getContext().getPackageManager());
                String d = y67Var.d(view.getContext().getPackageManager());
                if (!TextUtils.isEmpty(c) && !TextUtils.isEmpty(d)) {
                    SharePopupFragment sharePopupFragment = SharePopupFragment.this;
                    sharePopupFragment.t = c;
                    if (sharePopupFragment.u3(y67Var.e(), y67Var.b())) {
                        SharePopupFragment.this.dismiss();
                        return;
                    }
                    return;
                }
                int i2 = y67Var.b;
                if (i2 == R.string.share_copy_url) {
                    SharePopupFragment sharePopupFragment2 = SharePopupFragment.this;
                    sharePopupFragment2.t = "copy link";
                    sharePopupFragment2.j3();
                } else if (i2 == R.string.transfer) {
                    SharePopupFragment.this.t = "transfer";
                } else if (i2 == R.string.share_by_system) {
                    SharePopupFragment sharePopupFragment3 = SharePopupFragment.this;
                    sharePopupFragment3.t = "system share";
                    sharePopupFragment3.k3();
                }
            }
        }

        public b() {
        }
    }

    public static String c3(String str) {
        return og8.c(str, "ajax", null);
    }

    public static String d3(String str, String str2, String str3) {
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
        sb.append(str2);
        sb.append("\n");
        sb.append(str3);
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

    public static void l3(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        if (TextUtils.isEmpty(str5)) {
            str5 = "menu";
        }
        c.b("click_share", str).e(str2).f(str3).t(str4).r(str5).u(str6).c(str7).d(str8).b(str9).w();
    }

    public static void o3(Context context, ShareType shareType, IMediaFile iMediaFile, String str, boolean z, boolean z2) {
        String str2;
        j77.n0(context, shareType, iMediaFile, str, Config.Y3(context), z, z2);
        f.L("downloaded_item", shareType, DialogType.DIALOG_TYPE_LOCAL_AV);
        ShareType shareType2 = ShareType.TYPE_AUDIO;
        if (shareType == shareType2 || shareType == ShareType.TYPE_VIDEO) {
            c.k b2 = c.b("click_share", str);
            if (shareType == shareType2) {
                str2 = "local_music";
            } else {
                str2 = "local_video";
            }
            b2.u(str2).s(1).m(iMediaFile.v0()).w();
        }
    }

    public static void p3(Context context, ShareType shareType, LocalVideoAlbumInfo localVideoAlbumInfo, boolean z, boolean z2) {
        e77.B0(context, shareType, localVideoAlbumInfo, Config.Y3(context), z, true);
        f.L("downloaded_item", shareType, DialogType.DIALOG_TYPE_LOCAL_DL);
        c.j(localVideoAlbumInfo.getFilePath(), "myfiles_download", c.d(shareType));
    }

    public static Object q3(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, CommonPopupView.f fVar) {
        return r3(context, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, null, false, null, -1, null, null, fVar, false, false);
    }

    public static Object r3(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, boolean z, String str14, int i, String str15, String str16, CommonPopupView.f fVar, boolean z2, boolean z3) {
        String str17;
        SnaptubeDialog p0;
        String c3 = c3(str2);
        String str18 = hb9.u(c3) ? "channel" : "watch_video";
        if (TextUtils.equals("channel", str18)) {
            p0 = ShareNetworkMediaDialogLayoutImpl.n0(vv7.i(context), str, str18, c3, str3, str4, str15);
            str17 = c3;
        } else {
            str17 = c3;
            p0 = ShareNetworkMediaDialogLayoutImpl.p0(vv7.i(context), str, str18, c3, str3, str4, str5, str6, str7, str8, str9, str10, str11, z, str14, i, str15, str16, str13, fVar, z2, z3);
        }
        f.M(str, ShareType.TYPE_URL, DialogType.DIALOG_TYPE_NETWORK, str11);
        String str19 = str17;
        l3(str, og8.g(str19), str19, str3, str12, c.c(str, str19), str13, str6, str11);
        return p0;
    }

    public static Object s3(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, boolean z, String str13, int i, String str14, String str15, CommonPopupView.f fVar) {
        return r3(context, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, null, z, str13, i, str14, str15, fVar, false, false);
    }

    public static void t3(Context context, String str, String str2, String str3) {
        q3(context, str3, str, str2, null, null, null, null, null, null, null, null, null, null);
        f.L(str3, ShareType.TYPE_URL, DialogType.DIALOG_TYPE_NETWORK_WV);
        c.b("click_share", str3).l(str).r("menu").u(c.c(str3, str)).w();
    }

    public final void X2() {
        Y2();
    }

    public final void Y2() {
        Z2(this.v);
        this.v = null;
    }

    public final void Z2(qr7 qr7Var) {
        if (qr7Var != null) {
            try {
                if (!qr7Var.isUnsubscribed()) {
                    qr7Var.unsubscribe();
                }
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging(e);
            }
        }
    }

    public final boolean a3() {
        int i = a.a[this.w.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                return true;
            }
            return vv7.c(Math.max(di2.H(this.D), 26214400L));
        }
        return vv7.b(26214400L);
    }

    public void b3() {
        Y2();
        this.H = null;
    }

    public String e3() {
        if (TextUtils.isEmpty(this.G)) {
            return this.z;
        }
        return this.G;
    }

    public final ShareType f3(int i) {
        ShareType[] values;
        for (ShareType shareType : ShareType.values()) {
            if (shareType.id() == i) {
                return shareType;
            }
        }
        return ShareType.TYPE_UNKNOWN;
    }

    public BaseAdapter g3(Context context) {
        return new z67(context);
    }

    public void h3() {
        n3(f.h());
    }

    public View i3(ListView listView) {
        return bv8.c(listView, R.layout.share_view_header);
    }

    public void j3() {
        String h;
        if (TextUtils.isEmpty(this.E)) {
            bv8.h(R.string.share_toast_processing, 0);
            return;
        }
        this.w = ShareType.TYPE_URL;
        f.e(this.E);
        if (!TextUtils.isEmpty(this.F)) {
            h = this.F;
        } else {
            String str = this.E;
            h = og8.h(str, str);
        }
        f.N(this.y, this.w, "copy link", h, this.I);
        m3("copy link");
        dismiss();
    }

    public void k3() {
        String h;
        if (!TextUtils.isEmpty(this.F)) {
            h = this.F;
        } else {
            String str = this.E;
            h = og8.h(str, str);
        }
        f.N(this.y, ShareType.TYPE_URL, "system share", h, this.I);
        m3("system share");
        dismiss();
    }

    public void m3(String str) {
    }

    public void n3(List list) {
        BaseAdapter baseAdapter = this.J;
        if (baseAdapter instanceof z67) {
            ((z67) baseAdapter).d(list);
        }
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (getActivity() != null && Build.VERSION.SDK_INT != 26) {
            getActivity().setRequestedOrientation(1);
        }
        h3();
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.u = new xw0();
        Q2().v();
        if (bundle != null && !bundle.isEmpty()) {
            this.w = f3(bundle.getInt("type_id"));
            this.y = bundle.getString("entrance");
            this.x = bundle.getString("referrer");
            this.E = bundle.getString("share_link");
            this.B = bundle.getInt("duration_int");
            this.C = bundle.getString("duration_string");
            this.z = bundle.getString("title");
            this.D = bundle.getString("file_path");
            this.A = bundle.getString(Format.Fields.THUMBNAIL);
            this.F = bundle.getString("content_id");
        }
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ListView listView = (ListView) layoutInflater.inflate(R.layout.share_list_view, viewGroup);
        f.F(getContext());
        this.J = g3(getContext());
        View i3 = i3(listView);
        this.H = i3;
        listView.addHeaderView(i3);
        listView.setAdapter((ListAdapter) this.J);
        listView.setOnItemClickListener(new b());
        return listView;
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.premium.views.CommonPopupView.f
    public void onDismiss() {
        b3();
        super.onDismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("type_id", this.w.id());
        bundle.putString("entrance", this.y);
        bundle.putString("referrer", this.x);
        bundle.putString("share_link", this.E);
        bundle.putInt("duration_int", this.B);
        bundle.putString("duration_string", this.C);
        bundle.putString("title", this.z);
        bundle.putString("file_path", this.D);
        bundle.putString(Format.Fields.THUMBNAIL, this.A);
        bundle.putString("content_id", this.F);
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        X2();
    }

    public final boolean u3(String str, String str2) {
        String str3;
        if (!a3()) {
            Context y = PhoenixApplication.y();
            q48.m(y, y.getString(R.string.no_enough_space_with_size, e08.m(2.62144E7d)));
            return false;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setPackage(str);
        intent.setClassName(str, str2);
        intent.setFlags(268435456);
        intent.setFlags(67108864);
        this.r = str;
        this.s = str2;
        if (!v3(str, str2, intent)) {
            return false;
        }
        switch (a.a[this.w.ordinal()]) {
            case 1:
                str3 = "SnapTube";
                break;
            case 2:
            case 3:
                str3 = di2.D(this.D);
                if (!TextUtils.isEmpty(e3()) && !TextUtils.equals("text/plain", intent.getType())) {
                    intent.putExtra("android.intent.extra.TEXT", e3());
                    break;
                }
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                if (!TextUtils.isEmpty(this.F)) {
                    str3 = this.F;
                    break;
                } else {
                    String str4 = this.E;
                    str3 = og8.h(str4, str4);
                    break;
                }
            default:
                str3 = null;
                break;
        }
        if (!TextUtils.isEmpty(intent.getType()) && intent.getType().equals("text/plain") && ShareType.TYPE_BATCH_URL != this.w) {
            this.w = ShareType.TYPE_URL;
        }
        NavigationManager.q1(getContext(), intent);
        f.N(this.y, this.w, str, str3, this.I);
        m3(str);
        return true;
    }

    public abstract boolean v3(String str, String str2, Intent intent);
}
