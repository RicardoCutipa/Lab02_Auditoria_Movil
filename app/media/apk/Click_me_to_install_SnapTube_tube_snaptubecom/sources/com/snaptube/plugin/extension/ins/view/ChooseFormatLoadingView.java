package com.snaptube.plugin.extension.ins.view;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.plugin.extension.ins.view.ChooseFormatLoadingView;
import com.snaptube.premium.R;
import io.intercom.android.sdk.metrics.MetricTracker;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.cr3;
import o.dd8;
import o.i14;
import o.in0;
import o.nf1;
import o.o54;
import o.rn0;
import o.tu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00152\u00020\u0001:\u0002\u001e$B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0014\u0010\u0012J\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0018\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\n2\b\b\u0002\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\fR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010+R\u0016\u0010/\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00106\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010E\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR*\u0010M\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010F8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010L¨\u0006N"}, d2 = {"Lcom/snaptube/plugin/extension/ins/view/ChooseFormatLoadingView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "isSkeleton", "Lo/dd8;", "i", "(Z)V", "", "text", "setLoadingText", "(Ljava/lang/String;)V", "m", "()V", "d", "onDetachedFromWindow", CampaignEx.JSON_KEY_AD_K, "Lo/o54$b;", MetricTracker.Action.FAILED, "g", "(Lo/o54$b;)V", o.a, "fadeout", "e", "Lo/rn0;", "a", "Lo/i14;", "getLoadingHelper", "()Lo/rn0;", "loadingHelper", "Lo/in0;", "b", "Lo/in0;", "extractErrorViewHelper", c.a, "Lo/o54$b;", "lastFailed", "Landroid/view/View;", "Landroid/view/View;", "retryLayout", "", "I", "status", "Ljava/lang/Runnable;", f.c, "Ljava/lang/Runnable;", "timeoutRunnable", "Landroid/os/Handler;", "Landroid/os/Handler;", "timeoutHandler", "", h.a, "J", "getTimeout", "()J", "setTimeout", "(J)V", PubnativeInsightCrashModel.ERROR_TIMEOUT, "Lcom/snaptube/plugin/extension/ins/view/ChooseFormatLoadingView$b;", "Lcom/snaptube/plugin/extension/ins/view/ChooseFormatLoadingView$b;", "getOnRetryClickListener", "()Lcom/snaptube/plugin/extension/ins/view/ChooseFormatLoadingView$b;", "setOnRetryClickListener", "(Lcom/snaptube/plugin/extension/ins/view/ChooseFormatLoadingView$b;)V", "onRetryClickListener", "Lkotlin/Function0;", "j", "Lo/tu2;", "getTimeoutCallback", "()Lo/tu2;", "setTimeoutCallback", "(Lo/tu2;)V", "timeoutCallback", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class ChooseFormatLoadingView extends FrameLayout {
    public static final a k = new a(null);
    public final i14 a;
    public in0 b;
    public o54.b c;
    public View d;
    public int e;
    public final Runnable f;
    public Handler g;
    public long h;
    public b i;
    public tu2 j;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void a(o54.b bVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ChooseFormatLoadingView(@NotNull Context context) {
        this(context, null, 2, null);
        cr3.f(context, "context");
    }

    public static /* synthetic */ void f(ChooseFormatLoadingView chooseFormatLoadingView, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        chooseFormatLoadingView.e(z);
    }

    private final rn0 getLoadingHelper() {
        return (rn0) this.a.getValue();
    }

    public static final void h(ChooseFormatLoadingView chooseFormatLoadingView, View view) {
        cr3.f(chooseFormatLoadingView, "this$0");
        b bVar = chooseFormatLoadingView.i;
        if (bVar != null) {
            bVar.a(chooseFormatLoadingView.c);
        }
    }

    public static /* synthetic */ void j(ChooseFormatLoadingView chooseFormatLoadingView, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        chooseFormatLoadingView.i(z);
    }

    public static final void l(ChooseFormatLoadingView chooseFormatLoadingView, View view) {
        cr3.f(chooseFormatLoadingView, "this$0");
        b bVar = chooseFormatLoadingView.i;
        if (bVar != null) {
            bVar.a(chooseFormatLoadingView.c);
        }
    }

    public static final void n(ChooseFormatLoadingView chooseFormatLoadingView) {
        dd8 dd8Var;
        cr3.f(chooseFormatLoadingView, "this$0");
        tu2 tu2Var = chooseFormatLoadingView.j;
        if (tu2Var != null) {
            tu2Var.invoke();
            dd8Var = dd8.a;
        } else {
            dd8Var = null;
        }
        if (dd8Var == null) {
            chooseFormatLoadingView.k();
        }
    }

    public final void d() {
        this.g.removeCallbacks(this.f);
    }

    public final void e(boolean z) {
        if (!z) {
            setVisibility(8);
        }
        this.e = 1;
        getLoadingHelper().b(z);
        d();
    }

    public final void g(o54.b bVar) {
        int i = this.e;
        if (i != 3 && i != 4) {
            if (this.b == null) {
                in0 a2 = new in0().a(this);
                this.b = a2;
                if (a2 != null) {
                    a2.d(new View.OnClickListener() { // from class: o.un0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ChooseFormatLoadingView.h(ChooseFormatLoadingView.this, view);
                        }
                    });
                }
            }
            o(bVar);
            in0 in0Var = this.b;
            cr3.c(in0Var);
            if (!in0Var.e(bVar)) {
                k();
                return;
            }
            this.e = 4;
            View view = this.d;
            if (view != null) {
                view.setVisibility(8);
            }
            getLoadingHelper().b(false);
        }
    }

    @Nullable
    public final b getOnRetryClickListener() {
        return this.i;
    }

    public final long getTimeout() {
        return this.h;
    }

    @Nullable
    public final tu2 getTimeoutCallback() {
        return this.j;
    }

    public final void i(boolean z) {
        if (this.e == 2) {
            return;
        }
        setVisibility(0);
        getLoadingHelper().e(z);
        View view = this.d;
        if (view != null) {
            view.setVisibility(8);
        }
        this.e = 2;
        m();
    }

    public final void k() {
        int i = this.e;
        if (i != 3 && i != 4) {
            setVisibility(0);
            if (this.d == null) {
                View inflate = LayoutInflater.from(getContext()).inflate(R.layout.choose_format_retry, (ViewGroup) this, false);
                this.d = inflate;
                addView(inflate);
                View view = this.d;
                if (view != null) {
                    view.setOnClickListener(new View.OnClickListener() { // from class: o.tn0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ChooseFormatLoadingView.l(ChooseFormatLoadingView.this, view2);
                        }
                    });
                }
            }
            View view2 = this.d;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            getLoadingHelper().b(false);
            in0 in0Var = this.b;
            if (in0Var != null) {
                in0Var.b();
            }
            this.e = 3;
            d();
        }
    }

    public final void m() {
        long j = this.h;
        if (j != Long.MAX_VALUE) {
            this.g.postDelayed(this.f, j);
        }
    }

    public final void o(o54.b bVar) {
        this.c = bVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        d();
        super.onDetachedFromWindow();
    }

    public final void setLoadingText(@NotNull String str) {
        cr3.f(str, "text");
        getLoadingHelper().d(str);
    }

    public final void setOnRetryClickListener(@Nullable b bVar) {
        this.i = bVar;
    }

    public final void setTimeout(long j) {
        this.h = j;
    }

    public final void setTimeoutCallback(@Nullable tu2 tu2Var) {
        this.j = tu2Var;
    }

    public /* synthetic */ ChooseFormatLoadingView(Context context, AttributeSet attributeSet, int i, nf1 nf1Var) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ChooseFormatLoadingView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        this.a = kotlin.b.b(new tu2() { // from class: com.snaptube.plugin.extension.ins.view.ChooseFormatLoadingView$loadingHelper$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final rn0 invoke() {
                return new rn0(ChooseFormatLoadingView.this);
            }
        });
        this.e = 1;
        this.f = new Runnable() { // from class: o.sn0
            @Override // java.lang.Runnable
            public final void run() {
                ChooseFormatLoadingView.n(ChooseFormatLoadingView.this);
            }
        };
        this.g = new Handler(Looper.getMainLooper());
        this.h = TimeUnit.SECONDS.toMillis(30L);
    }
}
