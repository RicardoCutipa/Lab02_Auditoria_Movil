package com.dayuwuxian.clean.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.ui.SettingsGuideActivity;
import com.snaptube.base.BaseCleanActivity;
import com.snaptube.player_guide.c;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.dd8;
import o.mp3;
import o.nf1;
import o.nf3;
import o.q54;
import o.sh6;
@Metadata(d1 = {"\u0000)\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0006*\u0001\u0010\u0018\u0000 \u00142\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\u0003R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/dayuwuxian/clean/ui/SettingsGuideActivity;", "Lcom/snaptube/base/BaseCleanActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "onStop", "onDestroy", "onAttachedToWindow", "Landroid/view/WindowManager$LayoutParams;", "a", "Landroid/view/WindowManager$LayoutParams;", "param", "com/dayuwuxian/clean/ui/SettingsGuideActivity$receiver$1", "b", "Lcom/dayuwuxian/clean/ui/SettingsGuideActivity$receiver$1;", "receiver", c.a, "clean_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSettingsGuideActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsGuideActivity.kt\ncom/dayuwuxian/clean/ui/SettingsGuideActivity\n+ 2 Any.kt\ncom/snaptube/ktx/AnyKt\n*L\n1#1,92:1\n8#2:93\n*S KotlinDebug\n*F\n+ 1 SettingsGuideActivity.kt\ncom/dayuwuxian/clean/ui/SettingsGuideActivity\n*L\n46#1:93\n*E\n"})
/* loaded from: classes2.dex */
public final class SettingsGuideActivity extends BaseCleanActivity {
    public static final a c = new a(null);
    public WindowManager.LayoutParams a;
    public final SettingsGuideActivity$receiver$1 b = new BroadcastReceiver() { // from class: com.dayuwuxian.clean.ui.SettingsGuideActivity$receiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String str;
            if (intent != null) {
                str = intent.getAction();
            } else {
                str = null;
            }
            if (cr3.a(str, "com.snaptube.premium.ACTION.FINISH")) {
                SettingsGuideActivity.this.finish();
            }
        }
    };

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public final void a(Context context) {
            cr3.f(context, "context");
            q54.b(context).d(new Intent("com.snaptube.premium.ACTION.FINISH"));
        }

        public final void b(Context context, String str, int i, WindowManager.LayoutParams layoutParams, Bundle bundle) {
            cr3.f(context, "context");
            cr3.f(str, "title");
            cr3.f(layoutParams, "param");
            Intent intent = new Intent(context, SettingsGuideActivity.class);
            intent.putExtra("title", str);
            if (bundle != null) {
                intent.putExtra("report_builder", bundle);
            }
            intent.putExtra("layout_id", i);
            intent.putExtra("param", layoutParams);
            context.startActivity(intent);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void p0(SettingsGuideActivity settingsGuideActivity, View view) {
        cr3.f(settingsGuideActivity, "this$0");
        settingsGuideActivity.finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        int i;
        int a2;
        int i2;
        super.onAttachedToWindow();
        View decorView = getWindow().getDecorView();
        cr3.e(decorView, "window.decorView");
        WindowManager windowManager = getWindowManager();
        ViewGroup.LayoutParams layoutParams = decorView.getLayoutParams();
        cr3.d(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        WindowManager.LayoutParams layoutParams3 = this.a;
        if (layoutParams3 != null) {
            i = layoutParams3.width;
        } else {
            i = -1;
        }
        layoutParams2.width = i;
        if (layoutParams3 != null) {
            a2 = layoutParams3.height;
        } else {
            a2 = (int) mp3.a(94);
        }
        layoutParams2.height = a2;
        WindowManager.LayoutParams layoutParams4 = this.a;
        if (layoutParams4 != null) {
            i2 = layoutParams4.gravity;
        } else {
            i2 = 80;
        }
        layoutParams2.gravity = i2;
        dd8 dd8Var = dd8.a;
        windowManager.updateViewLayout(decorView, layoutParams2);
    }

    @Override // com.snaptube.base.BaseCleanActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int i;
        WindowManager.LayoutParams layoutParams;
        Bundle bundleExtra;
        nf3 b;
        String stringExtra;
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent != null) {
            i = intent.getIntExtra("layout_id", R$layout.activity_settings_guide);
        } else {
            i = R$layout.activity_settings_guide;
        }
        Intent intent2 = getIntent();
        if (intent2 == null || (layoutParams = (WindowManager.LayoutParams) intent2.getParcelableExtra("param")) == null) {
            layoutParams = new WindowManager.LayoutParams();
            layoutParams.gravity = 80;
            layoutParams.width = -1;
            layoutParams.height = (int) mp3.a(94);
        }
        this.a = layoutParams;
        setContentView(i);
        q54 b2 = q54.b(this);
        SettingsGuideActivity$receiver$1 settingsGuideActivity$receiver$1 = this.b;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.snaptube.premium.ACTION.FINISH");
        dd8 dd8Var = dd8.a;
        b2.c(settingsGuideActivity$receiver$1, intentFilter);
        Intent intent3 = getIntent();
        if (intent3 != null && (stringExtra = intent3.getStringExtra("title")) != null) {
            View findViewById = findViewById(R$id.tv_guide_permission_title);
            TextView textView = null;
            if (findViewById != null) {
                cr3.e(findViewById, "findViewById<View>(R.id.tv_guide_permission_title)");
                if (!(findViewById instanceof TextView)) {
                    findViewById = null;
                }
                textView = (TextView) findViewById;
            }
            if (textView != null) {
                textView.setText(stringExtra);
            }
        }
        View findViewById2 = findViewById(R$id.iv_float_guide_close);
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(new View.OnClickListener() { // from class: o.r57
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SettingsGuideActivity.p0(SettingsGuideActivity.this, view);
                }
            });
        }
        Intent intent4 = getIntent();
        if (intent4 != null && (bundleExtra = intent4.getBundleExtra("report_builder")) != null && (b = sh6.b(bundleExtra)) != null) {
            b.reportEvent();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        q54.b(this).e(this.b);
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        finish();
        super.onStop();
    }
}
