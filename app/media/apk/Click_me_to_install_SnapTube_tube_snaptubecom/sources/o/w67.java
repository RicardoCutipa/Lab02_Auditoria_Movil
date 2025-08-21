package o;

import android.app.Activity;
import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.share.SharePopupFragment;
import com.snaptube.premium.views.SharePopupView;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.List;
/* loaded from: classes4.dex */
public class w67 {
    public v77 a;
    public SharePopupView b;
    public z67 c;
    public g d = new g();
    public com.snaptube.premium.webview.c e;

    /* loaded from: classes4.dex */
    public class a implements SharePopupView.e {
        public a() {
        }

        @Override // com.snaptube.premium.views.SharePopupView.e
        public void onDismiss() {
            w67.this.m("cancel", null);
            w67.this.i(true);
        }
    }

    /* loaded from: classes4.dex */
    public class b implements w3 {
        public b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(List list) {
            if (w67.this.c != null) {
                w67.this.c.d(list);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class c implements w3 {
        public final /* synthetic */ List a;

        public c(List list) {
            this.a = list;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            cf7.b("ShareDelegate", "updateShareDestList FAIL", th);
            w67.this.c.d(this.a);
        }
    }

    /* loaded from: classes4.dex */
    public class d implements pu2 {
        public final /* synthetic */ List a;

        public d(List list) {
            this.a = list;
        }

        @Override // o.pu2
        /* renamed from: a */
        public Boolean call(y67 y67Var) {
            boolean z;
            String e = y67Var.e();
            if (!TextUtils.isEmpty(e) && this.a.contains(e)) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class e {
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
            try {
                a[SharePopupFragment.ShareType.TYPE_SNAPTUBE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[SharePopupFragment.ShareType.TYPE_URL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[SharePopupFragment.ShareType.TYPE_UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[SharePopupFragment.ShareType.TYPE_IMAGE_AND_TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* loaded from: classes4.dex */
    public class f extends AsyncTask {
        public WeakReference a;
        public f77 b;
        public boolean c;

        public f(Context context, f77 f77Var, boolean z) {
            this.a = new WeakReference(context);
            this.b = f77Var;
            this.c = z;
        }

        @Override // android.os.AsyncTask
        /* renamed from: a */
        public o77 doInBackground(Void... voidArr) {
            String str;
            String str2;
            String str3;
            String path;
            WeakReference weakReference = this.a;
            String str4 = null;
            if (weakReference == null || weakReference.get() == null) {
                return null;
            }
            f77 f77Var = this.b;
            if (f77Var != null) {
                str = f77Var.b();
                str2 = this.b.d();
                str3 = this.b.c();
            } else {
                str = null;
                str2 = null;
                str3 = null;
            }
            File d = lk0.d((Context) this.a.get(), str, MBridgeConstans.DYNAMIC_VIEW_WX_APP, str3);
            File b = lk0.b((Context) this.a.get(), str2);
            if (d == null) {
                path = null;
            } else {
                path = d.getPath();
            }
            if (b != null) {
                str4 = b.getPath();
            }
            return new o77(path, str4);
        }

        @Override // android.os.AsyncTask
        /* renamed from: b */
        public void onPostExecute(o77 o77Var) {
            if (o77Var != null && this.c && w67.this.a != null && w67.this.a.c != null) {
                NavigationManager.q1((Context) this.a.get(), w67.this.a.b(o77Var));
                w67.this.m("success", null);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class g implements AdapterView.OnItemClickListener {
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i, long j) {
            if (w67.this.a != null) {
                y67 y67Var = (y67) view.getTag();
                w67.this.a.k(y67Var);
                if (y67Var != null) {
                    w67.this.e.u(new p77(y67Var.e(), y67Var.a()), w67.this.a.d());
                    w67.this.m("click_share_item", y67Var.b());
                }
            }
            w67.this.i(false);
        }

        public g() {
        }
    }

    public w67(com.snaptube.premium.webview.c cVar) {
        this.e = cVar;
    }

    public final rx.c f(List list, List list2) {
        if (list2 != null && list2.size() != 0) {
            return rx.c.I(list).C(new d(list2)).O0();
        }
        return rx.c.O(list);
    }

    public final void g() {
        String f2 = this.a.h().f();
        if (this.a.e().b == R.string.share_copy_url) {
            com.snaptube.premium.share.f.e(f2);
        } else {
            new f(PhoenixApplication.y(), this.a.h(), true).execute(new Void[0]);
        }
    }

    public void h(Context context, uo1 uo1Var) {
        if (!u(uo1Var.b)) {
            if (gb6.s(context, uo1Var)) {
                this.a = new gb6(k(uo1Var.a), uo1Var);
            } else {
                o();
                return;
            }
        }
        this.a.n(uo1Var.a);
        n();
    }

    public final void i(boolean z) {
        if (z && this.a != null) {
            p();
        }
        SharePopupView sharePopupView = this.b;
        if (sharePopupView != null) {
            sharePopupView.setOnDismissListener(null);
            ((ListView) this.b.findViewById(R.id.list)).setOnItemClickListener(null);
            this.b.j();
            this.b = null;
        }
    }

    public String j(Context context, SharePopupFragment.ShareType shareType) {
        int i = e.a[shareType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return context.getString(R.string.share_via);
                    }
                    return context.getString(R.string.share_link_via);
                }
                return context.getString(R.string.share_snaptube_via);
            }
            return context.getString(R.string.share_video_via);
        }
        return context.getString(R.string.share_audio_via);
    }

    public final SharePopupFragment.ShareType k(f77 f77Var) {
        SharePopupFragment.ShareType shareType = SharePopupFragment.ShareType.TYPE_URL;
        if (f77Var.g()) {
            return SharePopupFragment.ShareType.TYPE_SNAPTUBE;
        }
        if (!TextUtils.isEmpty(f77Var.d())) {
            return SharePopupFragment.ShareType.TYPE_IMAGE_AND_TEXT;
        }
        return shareType;
    }

    public final void l(Activity activity) {
        ListView listView = (ListView) bv8.b(activity, R.layout.share_list_view);
        listView.addHeaderView(bv8.c(listView, R.layout.share_view_header));
        z67 z67Var = new z67(activity);
        this.c = z67Var;
        listView.setAdapter((ListAdapter) z67Var);
        listView.setOnItemClickListener(this.d);
        SharePopupView h = SharePopupView.h(activity);
        this.b = h;
        h.setContentView(listView);
        this.b.setOnDismissListener(new a());
    }

    public final void m(String str, String str2) {
        String c2;
        String str3;
        y67 e2;
        v77 v77Var = this.a;
        if (v77Var == null) {
            return;
        }
        String str4 = null;
        if (v77Var.h() == null) {
            c2 = null;
        } else {
            c2 = this.a.h().c();
        }
        if (TextUtils.isEmpty(c2)) {
            c2 = "webview_builtin";
        }
        String str5 = c2;
        if (TextUtils.isEmpty(str2) && (e2 = this.a.e()) != null) {
            if (e2.b == R.string.share_copy_url) {
                str2 = "copy link";
            } else {
                str2 = e2.e();
            }
        }
        String str6 = str2;
        if (this.a.h() != null) {
            str4 = this.a.h().f();
        }
        String g2 = og8.g(str4);
        if (TextUtils.isEmpty(g2)) {
            str3 = str4;
        } else {
            str3 = g2;
        }
        com.snaptube.premium.share.f.O(str5, str, this.a.i(), str6, str3, null);
    }

    public final void n() {
        v77 v77Var = this.a;
        if (v77Var != null && v77Var.q()) {
            g();
        } else {
            o();
        }
    }

    public final void o() {
        Context y = PhoenixApplication.y();
        q48.m(y, y.getString(R.string.error));
        m("fail", null);
    }

    public final void p() {
        this.e.u(new p77(true), this.a.d());
        this.a = null;
    }

    public final void q(SharePopupFragment.ShareType shareType, v77 v77Var) {
        this.a = v77Var;
        v77Var.o(shareType);
        s();
        t();
        cf7.a("ShareDelegate", "sharePopup: " + this.a);
        this.b.l();
        String c2 = v77Var.b.c();
        if (TextUtils.isEmpty(c2)) {
            c2 = "webview_builtin";
        }
        com.snaptube.premium.share.f.L(c2, SharePopupFragment.ShareType.TYPE_URL, SharePopupFragment.DialogType.DIALOG_TYPE_JS);
    }

    public void r(Activity activity, aa7 aa7Var) {
        v77 v77Var = new v77(k(aa7Var.a), aa7Var.a, aa7Var.b);
        v77Var.p(aa7Var.c);
        l(activity);
        q(SharePopupFragment.ShareType.TYPE_URL, v77Var);
        new f(activity, v77Var.h(), false).execute(new Void[0]);
    }

    public final void s() {
        f77 h = this.a.h();
        com.snaptube.premium.share.b.a(this.b.findViewById(R.id.share_header_view), new g77(h.d(), 2, h.e(), h.a(), j(this.b.getContext(), k(h))));
    }

    public final void t() {
        com.snaptube.premium.share.f.F(PhoenixApplication.y());
        this.a.m(com.snaptube.premium.share.f.h());
        List g2 = this.a.g();
        f(g2, this.a.f()).x0(pu6.a()).W(yh.c()).s0(new b(), new c(g2));
    }

    public final boolean u(String str) {
        v77 v77Var = this.a;
        if (v77Var != null && v77Var.r(str)) {
            return true;
        }
        return false;
    }
}
