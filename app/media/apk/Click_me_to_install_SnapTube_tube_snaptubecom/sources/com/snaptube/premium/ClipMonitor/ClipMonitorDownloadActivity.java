package com.snaptube.premium.ClipMonitor;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.n;
import com.snaptube.base.BaseActivity;
import com.snaptube.player_guide.c;
import com.snaptube.premium.ClipMonitor.ClipMonitorDownloadActivity;
import com.snaptube.premium.R;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.search.viewmodel.ClipboardLinkViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.gk3;
import o.i14;
import o.k24;
import o.mt8;
import o.r5;
import o.tu2;
import o.ve6;
import o.x71;
import o.xp2;
import o.zd0;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/snaptube/premium/ClipMonitor/ClipMonitorDownloadActivity;", "Lcom/snaptube/base/BaseActivity;", "<init>", "()V", "Lo/dd8;", "H0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "enableTransparentStatusBar", "()Z", "useThemeColor", "Q0", "", "action", "T0", "(Ljava/lang/String;)V", "b", "Ljava/lang/String;", "url", "Lcom/snaptube/premium/search/viewmodel/ClipboardLinkViewModel;", c.a, "Lo/i14;", "G0", "()Lcom/snaptube/premium/search/viewmodel/ClipboardLinkViewModel;", "clipboardViewModel", "Lo/r5;", "d", "Lo/r5;", "binding", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nClipMonitorDownloadActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClipMonitorDownloadActivity.kt\ncom/snaptube/premium/ClipMonitor/ClipMonitorDownloadActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n*L\n1#1,117:1\n75#2,13:118\n*S KotlinDebug\n*F\n+ 1 ClipMonitorDownloadActivity.kt\ncom/snaptube/premium/ClipMonitor/ClipMonitorDownloadActivity\n*L\n29#1:118,13\n*E\n"})
/* loaded from: classes3.dex */
public final class ClipMonitorDownloadActivity extends BaseActivity {
    public String b;
    public final i14 c = new ViewModelLazy(ve6.b(ClipboardLinkViewModel.class), new tu2() { // from class: com.snaptube.premium.ClipMonitor.ClipMonitorDownloadActivity$special$$inlined$viewModels$default$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final mt8 invoke() {
            return ComponentActivity.this.getViewModelStore();
        }
    }, new tu2() { // from class: com.snaptube.premium.ClipMonitor.ClipMonitorDownloadActivity$special$$inlined$viewModels$default$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final n.b invoke() {
            return ComponentActivity.this.getDefaultViewModelProviderFactory();
        }
    }, new tu2() { // from class: com.snaptube.premium.ClipMonitor.ClipMonitorDownloadActivity$special$$inlined$viewModels$default$3
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final x71 invoke() {
            x71 x71Var;
            tu2 tu2Var = tu2.this;
            return (tu2Var == null || (x71Var = (x71) tu2Var.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : x71Var;
        }
    });
    public r5 d;

    private final void H0() {
        r5 r5Var = this.d;
        if (r5Var == null) {
            cr3.w("binding");
            r5Var = null;
        }
        r5Var.h.setOnClickListener(new View.OnClickListener() { // from class: o.jt0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ClipMonitorDownloadActivity.L0(ClipMonitorDownloadActivity.this, view);
            }
        });
        r5 r5Var2 = this.d;
        if (r5Var2 == null) {
            cr3.w("binding");
            r5Var2 = null;
        }
        r5Var2.e.setOnClickListener(new View.OnClickListener() { // from class: o.kt0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ClipMonitorDownloadActivity.N0(view);
            }
        });
        r5 r5Var3 = this.d;
        if (r5Var3 == null) {
            cr3.w("binding");
            r5Var3 = null;
        }
        r5Var3.g.setImageDrawable(gk3.h(this, R.drawable.bg_default_cover_place_holder, R.drawable.ic_copylink));
        r5 r5Var4 = this.d;
        if (r5Var4 == null) {
            cr3.w("binding");
            r5Var4 = null;
        }
        TextView textView = r5Var4.k;
        String str = this.b;
        if (str == null) {
            cr3.w("url");
            str = null;
        }
        textView.setText(str);
        r5 r5Var5 = this.d;
        if (r5Var5 == null) {
            cr3.w("binding");
            r5Var5 = null;
        }
        TextView textView2 = r5Var5.j;
        xp2 xp2Var = xp2.a;
        String str2 = this.b;
        if (str2 == null) {
            cr3.w("url");
            str2 = null;
        }
        textView2.setText(xp2Var.o(str2));
        r5 r5Var6 = this.d;
        if (r5Var6 == null) {
            cr3.w("binding");
            r5Var6 = null;
        }
        r5Var6.b.setOnClickListener(new View.OnClickListener() { // from class: o.lt0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ClipMonitorDownloadActivity.O0(ClipMonitorDownloadActivity.this, view);
            }
        });
        r5 r5Var7 = this.d;
        if (r5Var7 == null) {
            cr3.w("binding");
            r5Var7 = null;
        }
        r5Var7.c.setOnClickListener(new View.OnClickListener() { // from class: o.mt0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ClipMonitorDownloadActivity.P0(ClipMonitorDownloadActivity.this, view);
            }
        });
        zd0.d(k24.a(this), null, null, new ClipMonitorDownloadActivity$initView$5(this, null), 3, null);
    }

    public static final void L0(ClipMonitorDownloadActivity clipMonitorDownloadActivity, View view) {
        cr3.f(clipMonitorDownloadActivity, "this$0");
        clipMonitorDownloadActivity.finish();
        clipMonitorDownloadActivity.T0("close");
    }

    public static final void N0(View view) {
    }

    public static final void O0(ClipMonitorDownloadActivity clipMonitorDownloadActivity, View view) {
        cr3.f(clipMonitorDownloadActivity, "this$0");
        ClipboardLinkViewModel G0 = clipMonitorDownloadActivity.G0();
        String str = clipMonitorDownloadActivity.b;
        if (str == null) {
            cr3.w("url");
            str = null;
        }
        G0.d0(clipMonitorDownloadActivity, str, "outside_clipboard");
        clipMonitorDownloadActivity.T0("click");
        clipMonitorDownloadActivity.finish();
    }

    public static final void P0(ClipMonitorDownloadActivity clipMonitorDownloadActivity, View view) {
        cr3.f(clipMonitorDownloadActivity, "this$0");
        clipMonitorDownloadActivity.T0("close");
        clipMonitorDownloadActivity.finish();
    }

    public final ClipboardLinkViewModel G0() {
        return (ClipboardLinkViewModel) this.c.getValue();
    }

    public final boolean Q0() {
        String str;
        Intent intent = getIntent();
        if (intent != null) {
            str = intent.getStringExtra("url");
        } else {
            str = null;
        }
        if (str != null && str.length() > 0) {
            this.b = str;
            return true;
        }
        return false;
    }

    public final void T0(String str) {
        new ReportPropertyBuilder().setEventName("Dialog").setAction(str).setProperty("type", "outside_clipboard_download_pop_up").reportEvent();
    }

    @Override // com.snaptube.base.BaseActivity
    public boolean enableTransparentStatusBar() {
        return false;
    }

    @Override // com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!Q0()) {
            finish();
            return;
        }
        r5 c = r5.c(getLayoutInflater());
        cr3.e(c, "inflate(layoutInflater)");
        this.d = c;
        if (c == null) {
            cr3.w("binding");
            c = null;
        }
        setContentView(c.b());
        H0();
        T0("show");
    }

    @Override // com.snaptube.base.BaseActivity
    public boolean useThemeColor() {
        return false;
    }
}
