package com.snaptube.premium.minibar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.c.h;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.base.OutlineProviderReceiver;
import com.snaptube.premium.minibar.MiniBarControlView;
import com.snaptube.premium.minibar.OnlinePlaylistFragment;
import com.snaptube.premium.views.CircularProgressBar;
import com.wandoujia.base.utils.RxBus;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
import o.cr3;
import o.ik3;
import o.nf1;
import o.qt4;
import o.tu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0019\u0010\u0016J\u0017\u0010\u001c\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010 \u001a\u00020\n2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\u001e¢\u0006\u0004\b \u0010!J\u001b\u0010#\u001a\u00020\n2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u001e¢\u0006\u0004\b#\u0010!J\u000f\u0010$\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010\u0016J\u000f\u0010%\u001a\u00020\nH\u0002¢\u0006\u0004\b%\u0010\u0016R$\u0010,\u001a\u00020&2\u0006\u0010'\u001a\u00020&8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R$\u00102\u001a\u00020-2\u0006\u0010'\u001a\u00020-8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0016\u00104\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010)R$\u0010:\u001a\u0002052\u0006\u0010'\u001a\u0002058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0016\u0010<\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00107R\u0016\u0010?\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010>R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010>R\u0016\u0010B\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u00107R\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010D¨\u0006F"}, d2 = {"Lcom/snaptube/premium/minibar/MiniBarControlView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", NotificationCompat.CATEGORY_PROGRESS, "Lo/dd8;", "setProgress", "(F)V", "", SnaptubeNetworkAdapter.MODE, "setIndeterminateMode", "(Z)V", "", GuardianManager.COUNT, "n", "(I)V", "l", "()V", "m", "onAttachedToWindow", "onDetachedFromWindow", "", "titleStr", "setTile", "(Ljava/lang/String;)V", "Lkotlin/Function0;", "onPlaylistClickBlock", "setOnPlaylistClickBlock", "(Lo/tu2;)V", "onCloseClickBlock", "setOnCloseClickBlock", "g", f.c, "Landroid/widget/TextView;", "<set-?>", "a", "Landroid/widget/TextView;", "getTvTitle", "()Landroid/widget/TextView;", "tvTitle", "Lcom/snaptube/premium/views/CircularProgressBar;", "b", "Lcom/snaptube/premium/views/CircularProgressBar;", "getProcessView", "()Lcom/snaptube/premium/views/CircularProgressBar;", "processView", com.snaptube.player_guide.c.a, "tvAddCount", "Landroid/widget/ImageView;", "d", "Landroid/widget/ImageView;", "getIvPlaylist", "()Landroid/widget/ImageView;", "ivPlaylist", "e", "ivPlay", "Landroid/view/View;", "Landroid/view/View;", "flPlay", "flPlaylist", h.a, "ivCancel", "i", "Lo/tu2;", "j", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nMiniBarControlView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MiniBarControlView.kt\ncom/snaptube/premium/minibar/MiniBarControlView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,186:1\n262#2,2:187\n262#2,2:189\n*S KotlinDebug\n*F\n+ 1 MiniBarControlView.kt\ncom/snaptube/premium/minibar/MiniBarControlView\n*L\n103#1:187,2\n104#1:189,2\n*E\n"})
/* loaded from: classes4.dex */
public final class MiniBarControlView extends FrameLayout {
    public TextView a;
    public CircularProgressBar b;
    public TextView c;
    public ImageView d;
    public ImageView e;
    public View f;
    public View g;
    public ImageView h;
    public tu2 i;
    public tu2 j;

    /* loaded from: classes4.dex */
    public static final class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animation");
            MiniBarControlView.this.c.setVisibility(8);
            MiniBarControlView.this.c.setTranslationY(0.0f);
            MiniBarControlView.this.getIvPlaylist().setVisibility(0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MiniBarControlView(@NotNull Context context) {
        this(context, null, 2, null);
        cr3.f(context, "context");
    }

    public static final void h(View view) {
        OnlineMusicPlaybackController onlineMusicPlaybackController = OnlineMusicPlaybackController.a;
        if (onlineMusicPlaybackController.v()) {
            onlineMusicPlaybackController.w();
            MiniBarReportUtilsKt.o();
            return;
        }
        onlineMusicPlaybackController.x();
        MiniBarReportUtilsKt.p();
    }

    public static final void i(MiniBarControlView miniBarControlView, View view) {
        cr3.f(miniBarControlView, "this$0");
        OnlinePlaylistFragment.a aVar = OnlinePlaylistFragment.B;
        Context context = view.getContext();
        cr3.e(context, "it.context");
        aVar.e(context);
        tu2 tu2Var = miniBarControlView.i;
        if (tu2Var == null) {
            cr3.w("onPlaylistClickBlock");
            tu2Var = null;
        }
        tu2Var.invoke();
        MiniBarReportUtilsKt.q();
    }

    public static final void j(MiniBarControlView miniBarControlView, View view) {
        cr3.f(miniBarControlView, "this$0");
        miniBarControlView.f();
        MiniBarReportUtilsKt.k();
        tu2 tu2Var = miniBarControlView.j;
        if (tu2Var == null) {
            cr3.w("onCloseClickBlock");
            tu2Var = null;
        }
        tu2Var.invoke();
    }

    public static final void k(View view) {
    }

    public final void f() {
        c.v(c.a, false, 1, null);
        RxBus.d().f(1236);
        qt4.i(getContext());
    }

    public final void g() {
        this.f.setOnClickListener(new View.OnClickListener() { // from class: o.bt4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MiniBarControlView.h(view);
            }
        });
        this.g.setOnClickListener(new View.OnClickListener() { // from class: o.ct4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MiniBarControlView.i(MiniBarControlView.this, view);
            }
        });
        this.h.setOnClickListener(new View.OnClickListener() { // from class: o.dt4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MiniBarControlView.j(MiniBarControlView.this, view);
            }
        });
        this.a.setOnClickListener(new View.OnClickListener() { // from class: o.et4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MiniBarControlView.k(view);
            }
        });
    }

    @NotNull
    public final ImageView getIvPlaylist() {
        return this.d;
    }

    @NotNull
    public final CircularProgressBar getProcessView() {
        return this.b;
    }

    @NotNull
    public final TextView getTvTitle() {
        return this.a;
    }

    public final void l() {
        ik3.b(this.e, R.drawable.ic_play_filled, R.color.content_main);
        if (this.b.getIndeterminateMode()) {
            this.b.setIndeterminateMode(false);
        }
    }

    public final void m() {
        ik3.b(this.e, R.drawable.ic_pause_filled, R.color.content_main);
        if (this.b.getIndeterminateMode()) {
            this.b.setIndeterminateMode(false);
        }
    }

    public final void n(int i) {
        if (i > 99) {
            this.c.setText("99+");
        } else {
            TextView textView = this.c;
            textView.setText("+" + i);
        }
        this.c.setVisibility(0);
        this.d.setVisibility(8);
        this.c.setScaleX(0.5f);
        this.c.setScaleY(0.5f);
        this.c.setAlpha(1.0f);
        TextView textView2 = this.c;
        textView2.setPivotX(textView2.getWidth() / 2);
        TextView textView3 = this.c;
        textView3.setPivotY(textView3.getHeight() / 2);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.c, "scaleX", 0.5f, 1.3f, 1.0f);
        ofFloat.setDuration(500L);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.c, "scaleY", 0.5f, 1.3f, 1.0f);
        ofFloat2.setDuration(500L);
        TextView textView4 = this.c;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textView4, "translationY", 0.0f, (-textView4.getHeight()) / 2.0f);
        ofFloat3.setDuration(500L);
        ofFloat3.setStartDelay(800L);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.c, "alpha", 1.0f, 0.0f);
        ofFloat4.setDuration(500L);
        ofFloat4.setStartDelay(800L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
        animatorSet.start();
        animatorSet.addListener(new a());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        this.a.setSelected(true);
        this.a.setFocusable(true);
        this.a.setFocusableInTouchMode(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public final void setIndeterminateMode(boolean z) {
        if (this.b.getIndeterminateMode() != z) {
            this.b.setIndeterminateMode(z);
        }
    }

    public final void setOnCloseClickBlock(@NotNull tu2 tu2Var) {
        cr3.f(tu2Var, "onCloseClickBlock");
        this.j = tu2Var;
    }

    public final void setOnPlaylistClickBlock(@NotNull tu2 tu2Var) {
        cr3.f(tu2Var, "onPlaylistClickBlock");
        this.i = tu2Var;
    }

    public final void setProgress(float f) {
        this.b.setProgress(f);
    }

    public final void setTile(@Nullable String str) {
        if (str != null) {
            this.a.setText(str);
        }
    }

    public /* synthetic */ MiniBarControlView(Context context, AttributeSet attributeSet, int i, nf1 nf1Var) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MiniBarControlView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        View.inflate(getContext(), R.layout.minibar_control_layout, this);
        View findViewById = findViewById(R.id.cpb);
        cr3.e(findViewById, "findViewById(R.id.cpb)");
        this.b = (CircularProgressBar) findViewById;
        View findViewById2 = findViewById(R.id.tv_title);
        cr3.e(findViewById2, "findViewById(R.id.tv_title)");
        this.a = (TextView) findViewById2;
        View findViewById3 = findViewById(R.id.tv_add_count);
        cr3.e(findViewById3, "findViewById(R.id.tv_add_count)");
        this.c = (TextView) findViewById3;
        View findViewById4 = findViewById(R.id.iv_playlist);
        cr3.e(findViewById4, "findViewById(R.id.iv_playlist)");
        this.d = (ImageView) findViewById4;
        View findViewById5 = findViewById(R.id.iv_play);
        cr3.e(findViewById5, "findViewById(R.id.iv_play)");
        this.e = (ImageView) findViewById5;
        View findViewById6 = findViewById(R.id.fl_play);
        cr3.e(findViewById6, "findViewById(R.id.fl_play)");
        this.f = findViewById6;
        View findViewById7 = findViewById(R.id.fl_playlist);
        cr3.e(findViewById7, "findViewById(R.id.fl_playlist)");
        this.g = findViewById7;
        View findViewById8 = findViewById(R.id.iv_cancel);
        cr3.e(findViewById8, "findViewById(R.id.iv_cancel)");
        this.h = (ImageView) findViewById8;
        ((CardView) findViewById(R.id.cardView)).setOutlineProvider(OutlineProviderReceiver.a.a());
        setProgress(OnlineMusicPlaybackController.a.u());
        g();
    }
}
