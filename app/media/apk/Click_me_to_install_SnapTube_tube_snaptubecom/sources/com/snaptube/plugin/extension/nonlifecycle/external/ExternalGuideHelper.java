package com.snaptube.plugin.extension.nonlifecycle.external;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.plugin.extension.nonlifecycle.external.ExternalGuideHelper;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.log.model.DismissReason;
import com.snaptube.premium.notification.STNotification;
import com.snaptube.premium.utils.LifecycleKtxKt;
import com.snaptube.premium.utils.permission.PermissionRequestFrequencyHelper;
import com.wandoujia.base.utils.RxBus;
import o.ac5;
import o.cn0;
import o.cr3;
import o.dd8;
import o.eo5;
import o.jo5;
import o.nf3;
import o.sq5;
import o.tu2;
import o.wn0;
import o.z06;
/* loaded from: classes3.dex */
public final class ExternalGuideHelper {
    public static final ExternalGuideHelper a = new ExternalGuideHelper();
    public static sq5 b;

    /* loaded from: classes3.dex */
    public static final class a implements sq5.b {
        public final /* synthetic */ Activity a;

        public a(Activity activity) {
            this.a = activity;
        }

        @Override // o.sq5.b
        public void a(View view, sq5 sq5Var) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(sq5Var, "dialog");
            ExternalGuideHelper.o(ExternalGuideHelper.a, this.a, "click_external_download_guide_popup_view", null, 4, null);
            NavigationManager.h0(view.getContext());
        }

        @Override // o.sq5.b
        public void b(View view, sq5 sq5Var) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(sq5Var, "dialog");
            ExternalGuideHelper.a.p(this.a, DismissReason.NOT_NOW);
        }

        @Override // o.sq5.b
        public void c(sq5 sq5Var) {
            cr3.f(sq5Var, "dialog");
            ExternalGuideHelper.a.p(this.a, DismissReason.BACK_PRESSED);
        }
    }

    /* loaded from: classes3.dex */
    public static final class b implements sq5.b {
        public final /* synthetic */ Activity a;

        public b(Activity activity) {
            this.a = activity;
        }

        @Override // o.sq5.b
        public void a(View view, sq5 sq5Var) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(sq5Var, "dialog");
            ExternalGuideHelper.a.g(this.a, sq5Var);
        }

        @Override // o.sq5.b
        public void b(View view, sq5 sq5Var) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(sq5Var, "dialog");
            ExternalGuideHelper.a.h(this.a, sq5Var);
        }

        @Override // o.sq5.b
        public void c(sq5 sq5Var) {
            cr3.f(sq5Var, "dialog");
            RxBus.d().f(1209);
            jo5.a("permission_cancel", "push_permission", "Dialog", "external_download");
        }
    }

    public static final void l(DialogInterface dialogInterface) {
        b = null;
        RxBus.d().f(1209);
    }

    public static /* synthetic */ void o(ExternalGuideHelper externalGuideHelper, Activity activity, String str, DismissReason dismissReason, int i, Object obj) {
        if ((i & 4) != 0) {
            dismissReason = null;
        }
        externalGuideHelper.n(activity, str, dismissReason);
    }

    public final boolean f(Intent intent) {
        String str;
        boolean z;
        Bundle extras = intent.getExtras();
        if (extras != null) {
            str = cn0.j(extras);
        } else {
            str = null;
        }
        if (!z06.a(str)) {
            return false;
        }
        Bundle extras2 = intent.getExtras();
        if (extras2 != null) {
            z = cr3.a(cn0.p(extras2), Boolean.TRUE);
        } else {
            z = false;
        }
        if (z) {
            return false;
        }
        return true;
    }

    public final void g(Context context, sq5 sq5Var) {
        jo5.a("permission_allow", "push_permission", "Dialog", "external_download");
        if (!Config.j4()) {
            com.snaptube.premium.notification.a.a.b(context, STNotification.DOWNLOAD_AND_PLAY.getChannelId());
            NavigationManager.u0(context);
            eo5.b(true, "external_download");
        } else if (Build.VERSION.SDK_INT >= 26) {
            STNotification sTNotification = STNotification.DOWNLOAD_AND_PLAY;
            if (!sTNotification.isChannelEnabled()) {
                com.snaptube.premium.notification.a.a.b(context, sTNotification.getChannelId());
                NavigationManager.t0(context, sTNotification.getChannelId());
                eo5.b(true, "external_download");
            }
        }
        ac5.n(context, "A_Channel_Id_Download_Progress", true);
        sq5Var.dismiss();
        RxBus.d().f(1209);
    }

    public final void h(Context context, sq5 sq5Var) {
        jo5.a("permission_denied", "push_permission", "Dialog", "external_download");
        sq5Var.dismiss();
        RxBus.d().f(1209);
    }

    public final void i(sq5 sq5Var) {
        b = sq5Var;
    }

    public final void j(Activity activity) {
        if (!activity.isFinishing() && !activity.isDestroyed()) {
            if (PermissionRequestFrequencyHelper.d()) {
                m(activity);
            } else {
                k(activity);
            }
        }
    }

    public final void k(Activity activity) {
        sq5 b2 = sq5.a.f654o.a(activity).v("outside_download_guide.lottie").E(R.string.download_started).A(R.string.view).w(R.string.not_now).e(new a(activity)).d(true).b();
        b2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o.v92
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                ExternalGuideHelper.l(dialogInterface);
            }
        });
        b = b2;
        b2.show();
        o(a, activity, "external_download_guide_popup", null, 4, null);
    }

    public final void m(Activity activity) {
        sq5.a.f654o.a(activity).B(activity.getString(R.string.notification_dialog_button)).F(activity.getString(R.string.notification_dialog_title)).D(activity.getString(R.string.notification_dialog_subtitle)).z(ContextCompat.getDrawable(activity, R.drawable.pic_show_notification)).c(true).d(true).e(new b(activity)).b().show();
        jo5.a("permission_request", "push_permission", "Dialog", "external_download");
    }

    public final void n(Activity activity, String str, DismissReason dismissReason) {
        String str2;
        nf3 action = ReportPropertyBuilder.e().setEventName("Task").setAction(str);
        if (dismissReason != null) {
            str2 = dismissReason.toTriggerTag();
        } else {
            str2 = null;
        }
        action.setProperty("trigger_pos", str2);
        Intent intent = activity.getIntent();
        if (intent != null) {
            cr3.e(intent, "intent");
            VideoInfo videoInfo = (VideoInfo) intent.getParcelableExtra("videoInfo");
            if (videoInfo != null) {
                wn0 wn0Var = wn0.a;
                cr3.e(action, "track$lambda$5$lambda$4$lambda$2");
                wn0Var.e(action, videoInfo);
            }
            Format format = (Format) intent.getParcelableExtra(SnaptubeAdModel.KEY_FORMAT);
            if (format != null) {
                wn0 wn0Var2 = wn0.a;
                cr3.e(action, "track$lambda$5$lambda$4$lambda$3");
                wn0Var2.c(action, format);
            }
        }
        action.reportEvent();
    }

    public final void p(Activity activity, DismissReason dismissReason) {
        n(activity, "click_external_download_guide_popup_close", dismissReason);
    }

    public final boolean q(final ComponentActivity componentActivity) {
        cr3.f(componentActivity, "activity");
        Intent intent = componentActivity.getIntent();
        cr3.e(intent, "activity.intent");
        if (!f(intent) || b != null || componentActivity.isFinishing() || componentActivity.isDestroyed()) {
            return false;
        }
        Lifecycle lifecycle = componentActivity.getLifecycle();
        cr3.e(lifecycle, "activity.lifecycle");
        LifecycleKtxKt.b(lifecycle, new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.external.ExternalGuideHelper$tryShow$1
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m124invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m124invoke() {
                ExternalGuideHelper.a.j(ComponentActivity.this);
            }
        });
        return true;
    }
}
