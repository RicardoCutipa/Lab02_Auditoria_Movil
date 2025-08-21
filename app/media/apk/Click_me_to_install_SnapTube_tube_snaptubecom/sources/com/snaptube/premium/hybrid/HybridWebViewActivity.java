package com.snaptube.premium.hybrid;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.NoSwipeBackBaseActivity;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.hybrid.HybridWebViewActivity;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.ef5;
import o.nf1;
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\rR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/snaptube/premium/hybrid/HybridWebViewActivity;", "Lcom/snaptube/premium/activity/NoSwipeBackBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "", "url", "G0", "(Ljava/lang/String;)V", "D0", "Landroidx/fragment/app/Fragment;", "e", "Landroidx/fragment/app/Fragment;", "mFragment", f.c, "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nHybridWebViewActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HybridWebViewActivity.kt\ncom/snaptube/premium/hybrid/HybridWebViewActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,99:1\n262#2,2:100\n262#2,2:102\n*S KotlinDebug\n*F\n+ 1 HybridWebViewActivity.kt\ncom/snaptube/premium/hybrid/HybridWebViewActivity\n*L\n78#1:100,2\n83#1:102,2\n*E\n"})
/* loaded from: classes4.dex */
public final class HybridWebViewActivity extends NoSwipeBackBaseActivity {
    public static final a f = new a(null);
    public Fragment e;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void E0(HybridWebViewActivity hybridWebViewActivity, View view) {
        cr3.f(hybridWebViewActivity, "this$0");
        hybridWebViewActivity.onBackPressed();
    }

    public final void D0(String str) {
        boolean booleanExtra = getIntent().getBooleanExtra("arg_key_should_hide_toolbar", false);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        if (!booleanExtra) {
            cr3.e(toolbar, "toolbar");
            toolbar.setVisibility(0);
            String stringExtra = getIntent().getStringExtra("arg_key_title");
            if (stringExtra == null) {
                stringExtra = "";
            }
            toolbar.setTitle(stringExtra);
            setSupportActionBar(toolbar);
            toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: o.w73
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HybridWebViewActivity.E0(HybridWebViewActivity.this, view);
                }
            });
            return;
        }
        cr3.e(toolbar, "toolbar");
        toolbar.setVisibility(8);
    }

    public final void G0(String str) {
        BaseWebViewFragment baseWebViewFragment = new BaseWebViewFragment();
        Bundle arguments = baseWebViewFragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putString("url", str);
        baseWebViewFragment.setArguments(arguments);
        getSupportFragmentManager().beginTransaction().replace(R.id.container, baseWebViewFragment).commitNowAllowingStateLoss();
        this.e = baseWebViewFragment;
    }

    @Override // com.snaptube.premium.activity.NoSwipeBackBaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Fragment fragment = this.e;
        if (fragment == null) {
            super.onBackPressed();
        } else if ((fragment instanceof ef5) && ((ef5) fragment).onBackPressed()) {
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.snaptube.premium.activity.NoSwipeBackBaseActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        getWindow().setBackgroundDrawable(null);
        super.onCreate(bundle);
        setContentView(R.layout.activity_buildid_webview);
        if (getIntent().getData() == null) {
            ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("Intent data must not be null!"));
            finish();
            return;
        }
        String dataString = getIntent().getDataString();
        if (dataString != null) {
            if (StringsKt__StringsKt.R(dataString, "needClientParams=true", false, 2, null)) {
                dataString = PhoenixApplication.B().F().f(dataString);
                cr3.e(dataString, "getInstance().onlineReso…pendPackageInfoToUrl(url)");
            }
            G0(dataString);
            D0(dataString);
        }
    }
}
