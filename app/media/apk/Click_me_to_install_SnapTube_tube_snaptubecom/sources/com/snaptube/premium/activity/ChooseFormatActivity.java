package com.snaptube.premium.activity;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatFragment;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.ChooseFormatActivity;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.selfupgrade.CheckSelfUpgradeManager;
import com.snaptube.premium.viewmodel.UiDarkConfig;
import com.snaptube.premium.views.CommonPopupView;
import java.util.Collections;
import o.e7;
import o.pn0;
import o.tu2;
import o.v45;
import o.wm7;
import o.xm7;
/* loaded from: classes3.dex */
public class ChooseFormatActivity extends BaseSwipeBackActivity implements CommonPopupView.f, DialogInterface.OnDismissListener, wm7 {
    public String h;
    public String i;
    public String j;
    public String k;
    public ChooseFormatFragment l;
    public xm7 m = new xm7(getLifecycle());

    public static Intent O0(Context context, String str, String str2, String str3) {
        Intent intent = new Intent(context, ChooseFormatActivity.class);
        intent.setPackage(context.getPackageName());
        intent.setAction("android.intent.action.VIEW");
        intent.putExtra(IntentUtil.POS, str2);
        intent.setData(Uri.parse(str));
        String h = e7.h(context);
        if (!TextUtils.isEmpty(h)) {
            intent.putExtra("referrer", h);
        }
        if (!TextUtils.isEmpty(str2)) {
            intent.putExtra("app_start_pos", str2);
            intent.putExtra("app_start_pos_new", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            intent.putExtra("trigger_pos", str3);
        }
        intent.putExtra("full_url", str);
        intent.setFlags(intent.getFlags() | 276824064);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P0() {
        this.l = new pn0.a().c(new pn0.c().m(this.h).j(this.j).s(this.k)).a(this).f(Collections.singletonList(this.i), true, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean T0() {
        return Boolean.valueOf(!v45.b(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean W0() {
        return Boolean.valueOf(v45.b(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer X0() {
        return Integer.valueOf(getResources().getColor(R.color.bg));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer Z0() {
        return Integer.valueOf(getResources().getColor(R.color.transparent));
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity
    public void D0() {
    }

    public final void Q0() {
        ChooseFormatFragment chooseFormatFragment = this.l;
        if (chooseFormatFragment != null) {
            chooseFormatFragment.L2();
            if (this.l.H2() != null) {
                this.l.H2().setVisibility(8);
            }
            this.l.dismiss();
        }
        this.m.b();
        Intent intent = getIntent();
        this.i = getIntent().getDataString();
        this.h = intent.getStringExtra(IntentUtil.POS);
        this.j = intent.getStringExtra("referrer");
        this.k = intent.getStringExtra("trigger_pos");
        PhoenixApplication.L().post(new Runnable() { // from class: o.vm0
            @Override // java.lang.Runnable
            public final void run() {
                ChooseFormatActivity.this.P0();
            }
        });
    }

    @Override // o.wm7
    public xm7 d() {
        return this.m;
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.anim_fade_in, R.anim.anim_fade_out);
    }

    @Override // com.snaptube.base.BaseActivity
    public UiDarkConfig o0() {
        return new UiDarkConfig(new tu2() { // from class: o.wm0
            @Override // o.tu2
            public final Object invoke() {
                Boolean T0;
                T0 = ChooseFormatActivity.this.T0();
                return T0;
            }
        }, new tu2() { // from class: o.xm0
            @Override // o.tu2
            public final Object invoke() {
                Boolean W0;
                W0 = ChooseFormatActivity.this.W0();
                return W0;
            }
        }, new tu2() { // from class: o.ym0
            @Override // o.tu2
            public final Object invoke() {
                Integer X0;
                X0 = ChooseFormatActivity.this.X0();
                return X0;
            }
        }, new tu2() { // from class: o.zm0
            @Override // o.tu2
            public final Object invoke() {
                Integer Z0;
                Z0 = ChooseFormatActivity.this.Z0();
                return Z0;
            }
        });
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawableResource(R.drawable.shape_transparent);
        Q0();
    }

    @Override // com.snaptube.premium.views.CommonPopupView.f
    public void onDismiss() {
        finish();
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        Q0();
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        CheckSelfUpgradeManager.r(this, "ChooseFormatActivity");
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        finish();
    }
}
