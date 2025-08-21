package com.snaptube.premium.activity;

import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.snaptube.base.BaseActivity;
import com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatFragment;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.ActionSendDispatchActivity;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.utils.CopyLinkDownloadUtils;
import com.snaptube.premium.viewmodel.UiDarkConfig;
import com.snaptube.premium.views.CommonPopupView;
import o.e7;
import o.es1;
import o.ir1;
import o.tu2;
import o.v45;
import o.wm7;
import o.xm7;
/* loaded from: classes3.dex */
public class ActionSendDispatchActivity extends BaseActivity implements CommonPopupView.f, DialogInterface.OnDismissListener, wm7 {
    public xm7 b = new xm7(getLifecycle());

    private boolean G0(Intent intent) {
        D0();
        if ("android.intent.action.SEND".equals(intent.getAction())) {
            Config.Y5(System.currentTimeMillis());
            String b = ir1.b(intent);
            if (!TextUtils.isEmpty(b)) {
                es1.n("action_send", b, "action_send", E0(intent));
                W0(b, intent);
            }
            return CopyLinkDownloadUtils.a.d(b, this, "action_send", true, true);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean H0() {
        return Boolean.valueOf(!v45.b(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean L0() {
        return Boolean.valueOf(v45.b(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer N0() {
        return Integer.valueOf(getResources().getColor(R.color.bg));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer O0() {
        return Integer.valueOf(getResources().getColor(R.color.transparent));
    }

    public static void Q0(Bundle bundle) {
        if (29 == Build.VERSION.SDK_INT) {
            String str = Build.BOARD;
            if (((str.contains("samsung") && Build.MODEL.contains("Galaxy")) || str.contains("Xiaomi")) && bundle != null) {
                bundle.remove("android:support:fragments");
            }
        }
    }

    public final void D0() {
        Fragment findFragmentByTag = getSupportFragmentManager().findFragmentByTag("choose_format");
        if (findFragmentByTag instanceof ChooseFormatFragment) {
            ChooseFormatFragment chooseFormatFragment = (ChooseFormatFragment) findFragmentByTag;
            chooseFormatFragment.L2();
            if (chooseFormatFragment.H2() != null) {
                chooseFormatFragment.H2().setVisibility(8);
            }
            chooseFormatFragment.dismiss();
        }
        this.b.b();
    }

    public final String E0(Intent intent) {
        ComponentName component;
        if (intent == null || (component = intent.getComponent()) == null) {
            return null;
        }
        String className = component.getClassName();
        if (TextUtils.isEmpty(className)) {
            return null;
        }
        if (className.contains("FbVideoSendActivity")) {
            return "st_fb";
        }
        if (className.contains("InsVideoSendActivity")) {
            return "st_ins";
        }
        if (className.contains("TiktokVideoSendActivity")) {
            return "st_tt";
        }
        return "st";
    }

    public final /* synthetic */ void P0() {
        T0("external_download_content_drawn");
    }

    public final void T0(String str) {
        PhoenixApplication.E.M(str);
    }

    public final void W0(String str, Intent intent) {
        if (intent == null) {
            return;
        }
        intent.putExtra("app_start_pos_new", "action_send");
        intent.putExtra("app_start_pos", "action_send");
        intent.putExtra("full_url", str);
        intent.putExtra("referrer", e7.g(this));
    }

    @Override // o.wm7
    public xm7 d() {
        return this.b;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.anim_fade_in, R.anim.anim_fade_out);
    }

    @Override // com.snaptube.base.BaseActivity
    public boolean fitsSystemWindowForRoot() {
        return false;
    }

    @Override // com.snaptube.base.BaseActivity
    public UiDarkConfig o0() {
        return new UiDarkConfig(new tu2() { // from class: o.o4
            @Override // o.tu2
            public final Object invoke() {
                Boolean H0;
                H0 = ActionSendDispatchActivity.this.H0();
                return H0;
            }
        }, new tu2() { // from class: o.p4
            @Override // o.tu2
            public final Object invoke() {
                Boolean L0;
                L0 = ActionSendDispatchActivity.this.L0();
                return L0;
            }
        }, new tu2() { // from class: o.q4
            @Override // o.tu2
            public final Object invoke() {
                Integer N0;
                N0 = ActionSendDispatchActivity.this.N0();
                return N0;
            }
        }, new tu2() { // from class: o.r4
            @Override // o.tu2
            public final Object invoke() {
                Integer O0;
                O0 = ActionSendDispatchActivity.this.O0();
                return O0;
            }
        });
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Q0(bundle);
        T0("action_send_on_create");
        super.onCreate(bundle);
        getWindow().setBackgroundDrawableResource(R.drawable.shape_transparent);
        T0("action_send_handle_intent");
        if (!G0(getIntent())) {
            T0("action_send_on_finish");
            finish();
        }
        getWindow().getDecorView().post(new Runnable() { // from class: o.s4
            @Override // java.lang.Runnable
            public final void run() {
                ActionSendDispatchActivity.this.P0();
            }
        });
    }

    @Override // com.snaptube.premium.views.CommonPopupView.f
    public void onDismiss() {
        finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        if (!G0(getIntent())) {
            finish();
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Q0(bundle);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            T0("external_download_content_visible");
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        finish();
    }
}
