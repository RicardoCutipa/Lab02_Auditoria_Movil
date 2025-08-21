package com.snaptube.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import com.airbnb.lottie.LottieDrawable;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.ui.LikeView;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.R$styleable;
import kotlin.Metadata;
import o.cr3;
import o.ik3;
import o.pc4;
import o.sd4;
import o.yc4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001:\u0001(B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ!\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001d\u0010\u0013J\u0015\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010\u0013J\u000f\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010\u0013J\u000f\u0010$\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010\u0013J\u000f\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010\u0013J\u0017\u0010&\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0018H\u0002¢\u0006\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00100\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010-R\u0016\u00103\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00102R\u0016\u00106\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u00102R\u0016\u00107\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00102R\u0016\u00108\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u00102R\u0016\u0010:\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00102R\u0016\u0010<\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00102R\u0016\u0010=\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u00102¨\u0006>"}, d2 = {"Lcom/snaptube/ui/LikeView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lo/dd8;", h.a, "", "throwable", f.c, "(Ljava/lang/Throwable;)V", "m", "()V", "Landroid/view/ViewGroup$LayoutParams;", SnapAdConstants.KEY_PARAMS, "setLayoutParams", "(Landroid/view/ViewGroup$LayoutParams;)V", "", "like", "animate", "setLiked", "(ZZ)V", "onDetachedFromWindow", "Lcom/snaptube/ui/LikeView$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnLikeStatusChangedListener", "(Lcom/snaptube/ui/LikeView$a;)V", o.a, "n", "l", CampaignEx.JSON_KEY_AD_K, "g", "(Z)V", "a", "Z", "mIsLiked", "Lcom/airbnb/lottie/LottieDrawable;", "b", "Lcom/airbnb/lottie/LottieDrawable;", "mLikeLottieDrawable", c.a, "mDislikeLottieDrawable", "d", "I", "mLikeDrawableRes", "e", "mDislikeDrawableRes", "mLikeDrawableColor", "mDislikeDrawableColor", "iconWidth", "i", "iconHeight", "j", "mHorizontalPadding", "mVerticalPadding", "base_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class LikeView extends AppCompatImageView {
    public boolean a;
    public final LottieDrawable b;
    public final LottieDrawable c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;

    /* loaded from: classes4.dex */
    public interface a {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LikeView(@NotNull Context context) {
        super(context);
        cr3.f(context, "context");
        this.b = new LottieDrawable();
        this.c = new LottieDrawable();
        h(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(Throwable th) {
        ProductionEnv.throwExceptForDebugging("LottieException", th);
    }

    private final void h(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.LikeView, 0, 0);
        cr3.e(obtainStyledAttributes, "context.obtainStyledAttr…styleable.LikeView, 0, 0)");
        this.d = obtainStyledAttributes.getResourceId(R$styleable.LikeView_like_drawable, 0);
        this.e = obtainStyledAttributes.getResourceId(R$styleable.LikeView_dislike_drawable, 0);
        this.f = obtainStyledAttributes.getColor(R$styleable.LikeView_like_drawable_color, 0);
        this.g = obtainStyledAttributes.getColor(R$styleable.LikeView_dislike_drawable_color, 0);
        int resourceId = obtainStyledAttributes.getResourceId(R$styleable.LikeView_like_rawRes, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(R$styleable.LikeView_dislike_rawRes, 0);
        this.a = obtainStyledAttributes.getBoolean(R$styleable.LikeView_isLiked, false);
        this.h = obtainStyledAttributes.getDimensionPixelSize(R$styleable.LikeView_icon_width, 0);
        this.i = obtainStyledAttributes.getDimensionPixelSize(R$styleable.LikeView_icon_height, 0);
        obtainStyledAttributes.recycle();
        if (resourceId != 0 && resourceId2 != 0 && this.d != 0 && this.e != 0) {
            yc4.s(context, resourceId).d(new sd4() { // from class: o.p24
                @Override // o.sd4
                public final void a(Object obj) {
                    LikeView.i(LikeView.this, (pc4) obj);
                }
            }).c(new sd4() { // from class: o.q24
                @Override // o.sd4
                public final void a(Object obj) {
                    LikeView.this.f((Throwable) obj);
                }
            });
            yc4.s(getContext(), resourceId2).d(new sd4() { // from class: o.r24
                @Override // o.sd4
                public final void a(Object obj) {
                    LikeView.j(LikeView.this, (pc4) obj);
                }
            }).c(new sd4() { // from class: o.q24
                @Override // o.sd4
                public final void a(Object obj) {
                    LikeView.this.f((Throwable) obj);
                }
            });
            o();
            return;
        }
        throw new IllegalArgumentException("like_drawable、dislike_drawable、like_rawRes and dislike_rawRes must be defined in xml");
    }

    public static final void i(LikeView likeView, pc4 pc4Var) {
        cr3.f(likeView, "this$0");
        likeView.b.D0(pc4Var);
    }

    public static final void j(LikeView likeView, pc4 pc4Var) {
        cr3.f(likeView, "this$0");
        likeView.c.D0(pc4Var);
    }

    private final void m() {
        this.b.w();
        this.c.w();
        o();
    }

    public static /* synthetic */ void setLiked$default(LikeView likeView, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        likeView.setLiked(z, z2);
    }

    public final void g(boolean z) {
        if (z) {
            setPadding(0, 0, 0, 0);
            return;
        }
        int i = this.j;
        int i2 = this.k;
        setPadding(i, i2, i, i2);
    }

    public final void k() {
        m();
        n();
        this.c.v0();
    }

    public final void l() {
        m();
        n();
        this.b.v0();
    }

    public final void n() {
        g(true);
        if (this.a) {
            setImageDrawable(this.b);
        } else {
            setImageDrawable(this.c);
        }
    }

    public final void o() {
        g(false);
        if (this.a) {
            int i = this.f;
            if (i != 0) {
                ik3.a(this, this.d, i);
                return;
            } else {
                setImageResource(this.d);
                return;
            }
        }
        int i2 = this.g;
        if (i2 != 0) {
            ik3.a(this, this.e, i2);
        } else {
            setImageResource(this.e);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m();
    }

    @Override // android.view.View
    public void setLayoutParams(@Nullable ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        this.j = (getLayoutParams().width - this.h) / 2;
        this.k = (getLayoutParams().height - this.i) / 2;
    }

    public final void setLiked(boolean z, boolean z2) {
        this.a = z;
        if (!z2) {
            o();
        } else if (z) {
            l();
        } else {
            k();
        }
    }

    public final void setOnLikeStatusChangedListener(@NotNull a aVar) {
        cr3.f(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LikeView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        this.b = new LottieDrawable();
        this.c = new LottieDrawable();
        h(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LikeView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
        this.b = new LottieDrawable();
        this.c = new LottieDrawable();
        h(context, attributeSet);
    }
}
