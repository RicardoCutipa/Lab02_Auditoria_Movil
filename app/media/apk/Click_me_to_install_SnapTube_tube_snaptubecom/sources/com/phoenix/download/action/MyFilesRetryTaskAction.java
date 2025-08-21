package com.phoenix.download.action;

import android.content.Context;
import android.view.View;
import android.webkit.URLUtil;
import com.mbridge.msdk.MBridgeConstans;
import com.phoenix.download.action.MyFilesRetryTaskAction;
import com.snaptube.premium.LoginState;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.controller.DialogHelper;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.log.model.DismissReason;
import com.snaptube.premium.views.CommonPopupView;
import com.snaptube.premium.youtube.YtbLoginStatusHelper;
import com.snaptube.taskManager.datasets.TaskInfo;
import o.cr3;
import o.ga9;
import o.hl6;
import o.id7;
import o.jb9;
import o.nf1;
import o.qr7;
import o.sq5;
import o.vv7;
/* loaded from: classes3.dex */
public final class MyFilesRetryTaskAction extends hl6 {
    public static final a e = new a(null);
    public final String c;
    public qr7 d;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LoginState.values().length];
            try {
                iArr[LoginState.NOT_LOGIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoginState.LOGIN_INVALID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* loaded from: classes3.dex */
    public static final class c implements sq5.b {
        public c() {
        }

        @Override // o.sq5.b
        public void a(View view, sq5 sq5Var) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(sq5Var, "dialog");
            MyFilesRetryTaskAction.this.q();
        }

        @Override // o.sq5.b
        public void b(View view, sq5 sq5Var) {
            sq5.b.a.b(this, view, sq5Var);
        }

        @Override // o.sq5.b
        public void c(sq5 sq5Var) {
            sq5.b.a.a(this, sq5Var);
        }
    }

    /* loaded from: classes3.dex */
    public static final class d implements sq5.b {
        public final /* synthetic */ String b;

        public d(String str) {
            this.b = str;
        }

        @Override // o.sq5.b
        public void a(View view, sq5 sq5Var) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(sq5Var, "dialog");
            MyFilesRetryTaskAction myFilesRetryTaskAction = MyFilesRetryTaskAction.this;
            NavigationManager.T0(myFilesRetryTaskAction.a, myFilesRetryTaskAction.b.n(), this.b);
            MyFilesRetryTaskAction.B(MyFilesRetryTaskAction.this, "click_ytb_fail_popup_check", null, 2, null);
        }

        @Override // o.sq5.b
        public void b(View view, sq5 sq5Var) {
            sq5.b.a.b(this, view, sq5Var);
        }

        @Override // o.sq5.b
        public void c(sq5 sq5Var) {
            sq5.b.a.a(this, sq5Var);
        }
    }

    /* loaded from: classes3.dex */
    public static final class e implements sq5.b {
        public e() {
        }

        @Override // o.sq5.b
        public void a(View view, sq5 sq5Var) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(sq5Var, "dialog");
            NavigationManager.k1(MyFilesRetryTaskAction.this.a, "ytb_fail_popup_sign_in");
            MyFilesRetryTaskAction.B(MyFilesRetryTaskAction.this, "click_ytb_fail_popup_sign_in", null, 2, null);
        }

        @Override // o.sq5.b
        public void b(View view, sq5 sq5Var) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(sq5Var, "dialog");
            MyFilesRetryTaskAction myFilesRetryTaskAction = MyFilesRetryTaskAction.this;
            NavigationManager.T0(myFilesRetryTaskAction.a, myFilesRetryTaskAction.b.n(), "ytb_fail_popup_sign_in");
            MyFilesRetryTaskAction.B(MyFilesRetryTaskAction.this, "click_ytb_fail_popup_sign_in_check ", null, 2, null);
        }

        @Override // o.sq5.b
        public void c(sq5 sq5Var) {
            sq5.b.a.a(this, sq5Var);
        }
    }

    /* loaded from: classes3.dex */
    public static final class f implements sq5.b {
        public f() {
        }

        @Override // o.sq5.b
        public void a(View view, sq5 sq5Var) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(sq5Var, "dialog");
            NavigationManager.p0(MyFilesRetryTaskAction.this.a, "ytb_fail_popup_clean");
            MyFilesRetryTaskAction.B(MyFilesRetryTaskAction.this, "click_ytb_fail_popup_clean", null, 2, null);
        }

        @Override // o.sq5.b
        public void b(View view, sq5 sq5Var) {
            sq5.b.a.b(this, view, sq5Var);
        }

        @Override // o.sq5.b
        public void c(sq5 sq5Var) {
            sq5.b.a.a(this, sq5Var);
        }
    }

    public MyFilesRetryTaskAction(Context context, TaskInfo taskInfo) {
        super(context, taskInfo);
        this.c = "download_task_extract_fail";
    }

    public static /* synthetic */ void B(MyFilesRetryTaskAction myFilesRetryTaskAction, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        myFilesRetryTaskAction.A(str, str2);
    }

    public static final void v(MyFilesRetryTaskAction myFilesRetryTaskAction, DismissReason dismissReason) {
        cr3.f(myFilesRetryTaskAction, "this$0");
        if (DismissReason.GUIDE == dismissReason) {
            super.f();
        }
    }

    public final void A(String str, String str2) {
        new ReportPropertyBuilder().setEventName("Click").setAction(str).setProperty("fail_reason", str2).reportEvent();
    }

    public final void C(String str) {
        new ReportPropertyBuilder().setEventName("Exposure").setAction(str).reportEvent();
    }

    @Override // o.hl6
    public void f() {
        String str;
        if (jb9.g(this.b.n())) {
            String K = Config.K();
            if (this.b.x() && !ga9.a.g()) {
                y();
                str = "ytb_fail_popup_sign_in";
            } else if (com.phoenix.download.b.e(K, this.b.d) && vv7.e0(K)) {
                if (s()) {
                    str = o();
                    x();
                } else if (this.b.w()) {
                    int i = b.a[YtbLoginStatusHelper.a.b().ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            super.f();
                            str = "ytb_other";
                        } else {
                            w(true);
                            str = "ytb_401expired_popup";
                        }
                    } else {
                        w(false);
                        str = "ytb_401login_popup";
                    }
                } else if (this.b.C()) {
                    super.f();
                    str = "network_error";
                } else {
                    super.f();
                    str = "ytb_other";
                }
            } else {
                z();
                str = "ytb_fail_popup_clean";
            }
        } else if ((this.b.x() || this.b.w()) && !id7.a.e(this.b.n())) {
            u();
            str = "social_login_required";
        } else if (this.b.C()) {
            super.f();
            str = "social_network_error";
        } else if (this.b.y()) {
            t();
            str = "social_content_unavailable";
        } else {
            TaskInfo taskInfo = this.b;
            if (taskInfo.C >= 2 && URLUtil.isValidUrl(taskInfo.n())) {
                q();
            } else {
                super.f();
            }
            str = "social_other";
        }
        A("click_download_retry", str);
    }

    public final String o() {
        String str = this.b.q0;
        if (str != null && str.length() != 0) {
            return "ytb_fail_popup_check";
        }
        return "ytb_fail_popup_other";
    }

    public final sq5.a p() {
        String string;
        sq5.a.C0563a c0563a = sq5.a.f654o;
        Context context = this.a;
        cr3.e(context, "context");
        sq5.a t = c0563a.a(context).t(R.drawable.pic_youtube);
        String str = this.b.q0;
        if (str != null && str.length() != 0) {
            string = this.b.q0;
        } else {
            string = this.a.getString(R.string.the_video_may_be_unplayable);
        }
        return t.F(string);
    }

    public final void q() {
        NavigationManager.X0(this.a, this.b.n(), this.b.k, false, null, null, true);
    }

    public final void r() {
        qr7 qr7Var = this.d;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
    }

    public final boolean s() {
        TaskInfo.FailReason failReason = this.b.p0;
        if (failReason != TaskInfo.FailReason.EXTRACT_STATUS_ERROR && failReason != TaskInfo.FailReason.EXTRACT_UNPLAYABLE && failReason != TaskInfo.FailReason.EXTRACT_LIVE_STREAM_OFFLINE) {
            return false;
        }
        return true;
    }

    public final void t() {
        sq5.a.C0563a c0563a = sq5.a.f654o;
        Context context = this.a;
        cr3.e(context, "context");
        c0563a.a(context).t(R.drawable.pic_search_unavailable_colored).F(this.a.getString(R.string.the_content_might_be_unavailable)).A(R.string.check_the_content).e(new c()).b().show();
    }

    public final void u() {
        String c2 = id7.c(this.b.n());
        if (c2 != null) {
            NavigationManager.K0(this.a, c2, new CommonPopupView.g() { // from class: o.kz4
                @Override // com.snaptube.premium.views.CommonPopupView.g
                public final void H0(DismissReason dismissReason) {
                    MyFilesRetryTaskAction.v(MyFilesRetryTaskAction.this, dismissReason);
                }
            });
        }
    }

    public final void w(boolean z) {
        DialogHelper.Companion companion = DialogHelper.a;
        Context context = this.a;
        cr3.e(context, "context");
        DialogHelper.Companion.s(companion, context, this.b.n(), 0, false, new MyFilesRetryTaskAction$showYtb401Login$1(this), null, z, "youtube_download_retry", 44, null);
    }

    public final void x() {
        String o2 = o();
        p().A(R.string.check_video).e(new d(o2)).b().show();
        C(o2);
    }

    public final void y() {
        p().A(R.string.youtube_sign_in).w(R.string.check_video).e(new e()).b().show();
        C("ytb_fail_popup_sign_in");
    }

    public final void z() {
        p().t(R.drawable.pic_storage_full).A(R.string.large_files_clean_title).e(new f()).b().show();
        C("ytb_fail_popup_clean");
    }
}
