package com.snaptube.premium.preview.audio.view;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.mbridge.msdk.c.h;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.preview.audio.view.CountDownView;
import com.snaptube.util.ProductionEnv;
import com.snaptube.util.ViewExtKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import o.cr3;
import o.ig1;
import o.j24;
import o.jg1;
import o.nf1;
import o.tu2;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000W\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0006*\u00012\u0018\u0000 62\u00020\u00012\u00020\u0002:\u0001\u001bB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\rJ\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\r\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\rJ\u000f\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\rR\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R*\u0010)\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R0\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000b\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00067"}, d2 = {"Lcom/snaptube/premium/preview/audio/view/CountDownView;", "Landroid/widget/FrameLayout;", "Lo/jg1;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lo/dd8;", "onAttachedToWindow", "()V", "onDetachedFromWindow", "countDownTimeSecond", "setCountDown", "(I)V", "g", "Lo/j24;", "owner", "F", "(Lo/j24;)V", "M", h.a, "n", "Landroid/view/View;", "a", "Landroid/view/View;", "root", "", "b", "J", "currentLeftCount", "Lkotlin/Function0;", c.a, "Lo/tu2;", "getOnCountDownFinished", "()Lo/tu2;", "setOnCountDownFinished", "(Lo/tu2;)V", "onCountDownFinished", "Lkotlin/Function1;", "d", "Lo/vu2;", "getOnClickClose", "()Lo/vu2;", "setOnClickClose", "(Lo/vu2;)V", "onClickClose", "com/snaptube/premium/preview/audio/view/CountDownView$b", "e", "Lcom/snaptube/premium/preview/audio/view/CountDownView$b;", "uiHandler", f.c, "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class CountDownView extends FrameLayout implements jg1 {
    public static final a f = new a(null);
    public final View a;
    public long b;
    public tu2 c;
    public vu2 d;
    public final b e;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String string;
            cr3.f(message, "msg");
            CountDownView.this.b -= 100;
            long j = CountDownView.this.b / 1000;
            long j2 = CountDownView.this.b % 1000;
            ProductionEnv.d("CountDownView", "current left " + CountDownView.this.b + ", leftSecond = " + j);
            TextView textView = (TextView) CountDownView.this.a.findViewById(R.id.auto_close_timer);
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i >= 0) {
                string = CountDownView.this.getResources().getString(R.string.ad_skip, String.valueOf(j));
            } else {
                string = CountDownView.this.getResources().getString(R.string.ad_skip_text);
            }
            textView.setText(string);
            if (i > 0 || (i == 0 && j2 > 0)) {
                CountDownView.this.n();
                return;
            }
            tu2 onCountDownFinished = CountDownView.this.getOnCountDownFinished();
            if (onCountDownFinished != null) {
                onCountDownFinished.invoke();
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CountDownView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        cr3.f(context, "context");
    }

    public static final void i(CountDownView countDownView, View view) {
        cr3.f(countDownView, "this$0");
        vu2 vu2Var = countDownView.d;
        if (vu2Var != null) {
            cr3.e(view, "it");
            vu2Var.invoke(view);
        }
    }

    @Override // o.jg1
    public void F(j24 j24Var) {
        cr3.f(j24Var, "owner");
        g();
        ig1.c(this, j24Var);
    }

    @Override // o.jg1
    public void M(j24 j24Var) {
        cr3.f(j24Var, "owner");
        ig1.d(this, j24Var);
        if (this.b > 0) {
            h();
        }
    }

    public final void g() {
        ProductionEnv.d("CountDownView", "pauseCountDown");
        this.e.removeMessages(17);
    }

    @Nullable
    public final vu2 getOnClickClose() {
        return this.d;
    }

    @Nullable
    public final tu2 getOnCountDownFinished() {
        return this.c;
    }

    public final void h() {
        ProductionEnv.d("CountDownView", "restart");
        n();
    }

    public final void n() {
        this.e.removeMessages(17);
        this.e.sendEmptyMessageDelayed(17, 100L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        Lifecycle lifecycle;
        super.onAttachedToWindow();
        j24 a2 = ViewTreeLifecycleOwner.a(this);
        if (a2 != null && (lifecycle = a2.getLifecycle()) != null) {
            lifecycle.a(this);
        }
    }

    @Override // o.jg1
    public /* synthetic */ void onDestroy(j24 j24Var) {
        ig1.b(this, j24Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        Lifecycle lifecycle;
        super.onDetachedFromWindow();
        j24 a2 = ViewTreeLifecycleOwner.a(this);
        if (a2 != null && (lifecycle = a2.getLifecycle()) != null) {
            lifecycle.d(this);
        }
        this.e.removeCallbacksAndMessages(null);
    }

    @Override // o.jg1
    public /* synthetic */ void onStart(j24 j24Var) {
        ig1.e(this, j24Var);
    }

    @Override // o.jg1
    public /* synthetic */ void onStop(j24 j24Var) {
        ig1.f(this, j24Var);
    }

    public final void setCountDown(int i) {
        this.b = i * 1000;
        TextView textView = (TextView) this.a.findViewById(R.id.auto_close_timer);
        if (textView != null) {
            textView.setText(getResources().getString(R.string.ad_skip, String.valueOf(i - 1)));
        }
    }

    public final void setOnClickClose(@Nullable vu2 vu2Var) {
        this.d = vu2Var;
    }

    public final void setOnCountDownFinished(@Nullable tu2 tu2Var) {
        this.c = tu2Var;
    }

    @Override // o.jg1
    public /* synthetic */ void u(j24 j24Var) {
        ig1.a(this, j24Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CountDownView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        cr3.f(context, "context");
    }

    public /* synthetic */ CountDownView(Context context, AttributeSet attributeSet, int i, int i2, nf1 nf1Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CountDownView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
        View inflate = LayoutInflater.from(context).inflate(R.layout.ad_close_layout_audio_preview, (ViewGroup) this, true);
        View findViewById = inflate.findViewById(R.id.close_layout);
        if (findViewById != null) {
            View findViewById2 = findViewById.findViewById(R.id.auto_close_timer);
            if (findViewById2 != null) {
                cr3.e(findViewById2, "findViewById<View?>(R.id.auto_close_timer)");
                ViewExtKt.g(findViewById2, true);
            }
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: o.g61
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CountDownView.i(CountDownView.this, view);
                }
            });
        }
        cr3.e(inflate, "from(context).inflate(R.…    }\n          }\n      }");
        this.a = inflate;
        this.e = new b(Looper.getMainLooper());
    }
}
