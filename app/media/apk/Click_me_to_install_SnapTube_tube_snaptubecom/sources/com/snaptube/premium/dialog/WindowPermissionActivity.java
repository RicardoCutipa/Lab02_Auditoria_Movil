package com.snaptube.premium.dialog;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.mixed_list.util.IntentDecoder;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.NoSwipeBackBaseActivity;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.dialog.WindowPermissionActivity;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.playback.window.WindowPlaybackService;
import com.snaptube.premium.utils.WindowPlayUtils;
import io.intercom.android.sdk.metrics.ops.OpsMetricTracker;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.at5;
import o.cr3;
import o.nf1;
import o.nf3;
import o.oh5;
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 &2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0003J)\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u001f\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010%\u001a\u00020\u001e8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/snaptube/premium/dialog/WindowPermissionActivity;", "Lcom/snaptube/premium/activity/NoSwipeBackBaseActivity;", "<init>", "()V", "Lo/dd8;", "L0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", OpsMetricTracker.FINISH, "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "W0", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "N0", "(Landroid/view/View;)V", "O0", "Landroid/widget/CompoundButton;", "buttonView", "", "isChecked", "Q0", "(Landroid/widget/CompoundButton;Z)V", "Landroid/widget/CheckBox;", "e", "Landroid/widget/CheckBox;", "H0", "()Landroid/widget/CheckBox;", "T0", "(Landroid/widget/CheckBox;)V", "mNotShowCheckbox", f.c, "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nWindowPermissionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowPermissionActivity.kt\ncom/snaptube/premium/dialog/WindowPermissionActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,102:1\n262#2,2:103\n*S KotlinDebug\n*F\n+ 1 WindowPermissionActivity.kt\ncom/snaptube/premium/dialog/WindowPermissionActivity\n*L\n57#1:103,2\n*E\n"})
/* loaded from: classes4.dex */
public final class WindowPermissionActivity extends NoSwipeBackBaseActivity {
    public static final a f = new a(null);
    public CheckBox e;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    private final void L0() {
        H0().setChecked(!Config.c());
        if (TextUtils.equals(getIntent().getStringExtra("key.from"), "Minify")) {
            H0().setVisibility(8);
        }
        oh5.a.b((ImageView) findViewById(R.id.top_banner), oh5.b);
    }

    public static final void P0(WindowPermissionActivity windowPermissionActivity, DialogInterface dialogInterface) {
        cr3.f(windowPermissionActivity, "this$0");
        windowPermissionActivity.finish();
    }

    public static final void X0(WindowPermissionActivity windowPermissionActivity, View view) {
        cr3.f(windowPermissionActivity, "this$0");
        cr3.e(view, "v");
        windowPermissionActivity.N0(view);
    }

    public static final void Z0(WindowPermissionActivity windowPermissionActivity, View view) {
        cr3.f(windowPermissionActivity, "this$0");
        cr3.e(view, "v");
        windowPermissionActivity.O0(view);
    }

    public static final void a1(WindowPermissionActivity windowPermissionActivity, CompoundButton compoundButton, boolean z) {
        cr3.f(windowPermissionActivity, "this$0");
        cr3.e(compoundButton, "v");
        windowPermissionActivity.Q0(compoundButton, z);
    }

    public final CheckBox H0() {
        CheckBox checkBox = this.e;
        if (checkBox != null) {
            return checkBox;
        }
        cr3.w("mNotShowCheckbox");
        return null;
    }

    public final void N0(View view) {
        finish();
    }

    public final void O0(View view) {
        WindowPlayUtils.l(z0(), new DialogInterface.OnDismissListener() { // from class: o.e49
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                WindowPermissionActivity.P0(WindowPermissionActivity.this, dialogInterface);
            }
        });
    }

    public final void Q0(CompoundButton compoundButton, boolean z) {
        Config.l5(!z);
    }

    public final void T0(CheckBox checkBox) {
        cr3.f(checkBox, "<set-?>");
        this.e = checkBox;
    }

    public final void W0() {
        findViewById(R.id.tv_dismiss).setOnClickListener(new View.OnClickListener() { // from class: o.b49
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WindowPermissionActivity.X0(WindowPermissionActivity.this, view);
            }
        });
        findViewById(R.id.btn_open_permission).setOnClickListener(new View.OnClickListener() { // from class: o.c49
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WindowPermissionActivity.Z0(WindowPermissionActivity.this, view);
            }
        });
        ((CheckBox) findViewById(R.id.checkbox_not_show)).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o.d49
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                WindowPermissionActivity.a1(WindowPermissionActivity.this, compoundButton, z);
            }
        });
    }

    @Override // com.snaptube.premium.activity.NoSwipeBackBaseActivity, android.app.Activity
    public void finish() {
        super.finish();
        if (getIntent().getBooleanExtra("move_stack_to_back", false)) {
            moveTaskToBack(true);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == WindowPlayUtils.a && WindowPlayUtils.e() && getIntent() != null) {
            Config.N6(true);
            WindowPlaybackService.a aVar = WindowPlaybackService.e;
            Intent intent2 = getIntent();
            cr3.e(intent2, "intent");
            aVar.c(this, intent2);
            finish();
        }
    }

    @Override // com.snaptube.premium.activity.NoSwipeBackBaseActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.window_permission_dialog_layout);
        View findViewById = findViewById(R.id.checkbox_not_show);
        cr3.e(findViewById, "findViewById(R.id.checkbox_not_show)");
        T0((CheckBox) findViewById);
        L0();
        W0();
        Config.j6(0);
        nf3 property = new ReportPropertyBuilder().setEventName("VideoPlay").setAction("window_play.permission_alert").setProperty("from", getIntent().getStringExtra("key.from"));
        cr3.e(property, "ReportPropertyBuilder()\n…ingExtra(EXTRA_KEY_FROM))");
        at5.c(property, IntentDecoder.a(getIntent())).reportEvent();
    }
}
