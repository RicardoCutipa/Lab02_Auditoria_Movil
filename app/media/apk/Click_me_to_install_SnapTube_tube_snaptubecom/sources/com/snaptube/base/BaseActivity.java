package com.snaptube.base;

import android.os.Bundle;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.n;
import com.dywx.dyframework.base.DyAppCompatActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.viewmodel.UiDarkConfig;
import com.snaptube.util.ProductionEnv;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.a84;
import o.cr3;
import o.dd8;
import o.i14;
import o.io7;
import o.mc8;
import o.mt8;
import o.mv2;
import o.nf1;
import o.qh;
import o.rd5;
import o.tu2;
import o.uv2;
import o.ve6;
import o.vu2;
import o.x71;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 42\u00020\u00012\u00020\u0002:\u0001/B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0013\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0013\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\u001b\u0010\tJ\u000f\u0010\u001c\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u0017J\u000f\u0010\u001d\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u0017J\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010\u0010J\u000f\u0010 \u001a\u00020\u0015H\u0016¢\u0006\u0004\b \u0010\u0017J\u0011\u0010!\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b!\u0010\rJ\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0007H\u0002¢\u0006\u0004\b)\u0010\u0004J\u001f\u0010+\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u0015H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0007H\u0002¢\u0006\u0004\b-\u0010\u0004R\u001b\u00103\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00065"}, d2 = {"Lcom/snaptube/base/BaseActivity;", "Lcom/dywx/dyframework/base/DyAppCompatActivity;", "Lcom/snaptube/premium/viewmodel/UiDarkConfig$b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "v0", "Lcom/snaptube/premium/viewmodel/UiDarkConfig;", "o0", "()Lcom/snaptube/premium/viewmodel/UiDarkConfig;", "uiDarkConfig", "s0", "(Lcom/snaptube/premium/viewmodel/UiDarkConfig;)V", "", "layoutResID", "setContentView", "(I)V", "", "fitsSystemWindowForRoot", "()Z", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "(Landroid/view/View;)V", "onPostCreate", "useThemeColor", "enableTransparentStatusBar", "config", "setUiDarkConfig", "forceUseNightMode", "restoreUiDarkConfigure", "Ljava/util/Locale;", "getCurrentLocale", "()Ljava/util/Locale;", "", "e", "onCreateViewError", "(Ljava/lang/Throwable;)V", "x0", "isTransparent", "u0", "(Lcom/snaptube/premium/viewmodel/UiDarkConfig;Z)V", "q0", "Lo/mc8;", "a", "Lo/i14;", "p0", "()Lo/mc8;", "uiDarkModeViewModel", "Companion", "base_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nBaseActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseActivity.kt\ncom/snaptube/base/BaseActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n*L\n1#1,152:1\n75#2,13:153\n*S KotlinDebug\n*F\n+ 1 BaseActivity.kt\ncom/snaptube/base/BaseActivity\n*L\n29#1:153,13\n*E\n"})
/* loaded from: classes3.dex */
public class BaseActivity extends DyAppCompatActivity implements UiDarkConfig.b {
    @NotNull
    public static final a Companion = new a(null);
    public final i14 a = new ViewModelLazy(ve6.b(mc8.class), new tu2() { // from class: com.snaptube.base.BaseActivity$special$$inlined$viewModels$default$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final mt8 invoke() {
            return ComponentActivity.this.getViewModelStore();
        }
    }, new tu2() { // from class: com.snaptube.base.BaseActivity$special$$inlined$viewModels$default$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final n.b invoke() {
            return ComponentActivity.this.getDefaultViewModelProviderFactory();
        }
    }, new tu2() { // from class: com.snaptube.base.BaseActivity$special$$inlined$viewModels$default$3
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

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public static final class b implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public b(vu2 vu2Var) {
            cr3.f(vu2Var, "function");
            this.a = vu2Var;
        }

        @Override // o.uv2
        public final mv2 a() {
            return this.a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof rd5) && (obj instanceof uv2)) {
                return cr3.a(a(), ((uv2) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }

        @Override // o.rd5
        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    private final mc8 p0() {
        return (mc8) this.a.getValue();
    }

    public boolean enableTransparentStatusBar() {
        return true;
    }

    public boolean fitsSystemWindowForRoot() {
        return true;
    }

    public boolean forceUseNightMode() {
        return false;
    }

    @Override // o.qb3
    @NotNull
    public Locale getCurrentLocale() {
        return a84.a();
    }

    public UiDarkConfig o0() {
        if (forceUseNightMode()) {
            return UiDarkConfig.e.b();
        }
        return UiDarkConfig.e.a();
    }

    @Override // com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        qh.a.a(this);
        super.onCreate(bundle);
        x0();
        v0();
    }

    @Override // o.ub3
    public void onCreateViewError(@NotNull Throwable th) {
        cr3.f(th, "e");
        ProductionEnv.throwExceptForDebugging("LangSwitch", th);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        v0();
    }

    public final void q0() {
        if (enableTransparentStatusBar() && fitsSystemWindowForRoot()) {
            View findViewById = findViewById(16908290);
            cr3.e(findViewById, "findViewById<ViewGroup>(android.R.id.content)");
            io7.f(findViewById, true, true, false, 4, null);
        }
    }

    @Override // com.snaptube.premium.viewmodel.UiDarkConfig.b
    @Nullable
    public UiDarkConfig restoreUiDarkConfigure() {
        return (UiDarkConfig) p0().s().f();
    }

    public final void s0(UiDarkConfig uiDarkConfig) {
        cr3.f(uiDarkConfig, "uiDarkConfig");
        u0(uiDarkConfig, !useThemeColor());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i) {
        super.setContentView(i);
        q0();
    }

    public void setUiDarkConfig(@NotNull UiDarkConfig uiDarkConfig) {
        cr3.f(uiDarkConfig, "config");
        p0().t(uiDarkConfig);
    }

    public final void u0(UiDarkConfig uiDarkConfig, boolean z) {
        io7.i(this, ((Boolean) uiDarkConfig.g().invoke()).booleanValue(), ((Boolean) uiDarkConfig.f().invoke()).booleanValue(), ((Number) uiDarkConfig.e().invoke()).intValue(), ((Number) uiDarkConfig.d().invoke()).intValue(), false, false, 48, null);
    }

    public boolean useThemeColor() {
        return true;
    }

    public void v0() {
        p0().t(o0());
    }

    public final void x0() {
        if (enableTransparentStatusBar()) {
            p0().s().i(this, new b(new vu2() { // from class: com.snaptube.base.BaseActivity$observeUiDarkMode$1
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((UiDarkConfig) obj);
                    return dd8.a;
                }

                public final void invoke(UiDarkConfig uiDarkConfig) {
                    BaseActivity baseActivity = BaseActivity.this;
                    cr3.e(uiDarkConfig, "uiDarkConfig");
                    baseActivity.s0(uiDarkConfig);
                }
            }));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(@Nullable View view) {
        super.setContentView(view);
        q0();
    }
}
