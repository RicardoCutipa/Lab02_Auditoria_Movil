package com.snaptube.premium.minibar;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.google.android.material.imageview.ShapeableImageView;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.base.ktx.ObservableKt;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.views.CircularProgressBar;
import com.wandoujia.base.utils.RxBus;
import kotlin.Metadata;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
import o.cr3;
import o.dd8;
import o.nf1;
import o.qr7;
import o.qt4;
import o.um6;
import o.vu2;
import o.yh;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u000eJ\u0017\u0010\u0016\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\n2\b\b\u0001\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001c\u0010\u000eJ\u000f\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u000eJ\u000f\u0010\u001e\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR$\u0010&\u001a\u00020 2\u0006\u0010!\u001a\u00020 8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R$\u0010,\u001a\u00020'2\u0006\u0010!\u001a\u00020'8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\"\u00104\u001a\u00020-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0016\u00107\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010>\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/snaptube/premium/minibar/FloatBarView;", "Lcom/snaptube/premium/minibar/DragView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", NotificationCompat.CATEGORY_PROGRESS, "Lo/dd8;", "setProgress", "(F)V", "g", "()V", "", SnaptubeNetworkAdapter.MODE, "setIndeterminateMode", "(Z)V", h.a, "", "iconUri", "setCover", "(Ljava/lang/String;)V", "", "imgRes", "e", "(I)V", "onDetachedFromWindow", "i", f.c, "()Z", "Lcom/snaptube/premium/views/CircularProgressBar;", "<set-?>", CampaignEx.JSON_KEY_AD_K, "Lcom/snaptube/premium/views/CircularProgressBar;", "getProcessView", "()Lcom/snaptube/premium/views/CircularProgressBar;", "processView", "Lcom/google/android/material/imageview/ShapeableImageView;", "l", "Lcom/google/android/material/imageview/ShapeableImageView;", "getIvCover", "()Lcom/google/android/material/imageview/ShapeableImageView;", "ivCover", "Landroid/view/View;", "m", "Landroid/view/View;", "getContainer", "()Landroid/view/View;", "setContainer", "(Landroid/view/View;)V", "container", "n", "Z", "animStart", "Lo/qr7;", o.a, "Lo/qr7;", "safeSubscribe", TtmlNode.TAG_P, "Ljava/lang/String;", "currentCoverUrl", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class FloatBarView extends DragView {
    public CircularProgressBar k;
    public ShapeableImageView l;
    public View m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public qr7 f446o;
    public String p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatBarView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        View.inflate(getContext(), R.layout.minibar_float_bar_layout, this);
        View findViewById = findViewById(R.id.cpb);
        cr3.e(findViewById, "findViewById(R.id.cpb)");
        this.k = (CircularProgressBar) findViewById;
        View findViewById2 = findViewById(R.id.iv_cover);
        cr3.e(findViewById2, "findViewById(R.id.iv_cover)");
        this.l = (ShapeableImageView) findViewById2;
        View findViewById3 = findViewById(R.id.container);
        cr3.e(findViewById3, "findViewById(R.id.container)");
        this.m = findViewById3;
        setProgress(OnlineMusicPlaybackController.a.u());
        i();
    }

    public final void e(int i) {
        if (i == -1) {
            this.m.setBackground(null);
        } else {
            this.m.setBackground(getResources().getDrawable(i));
        }
    }

    public final boolean f() {
        return this.n;
    }

    public final void g() {
        if (this.k.getIndeterminateMode()) {
            this.k.setIndeterminateMode(false);
        }
    }

    @NotNull
    public final View getContainer() {
        return this.m;
    }

    @NotNull
    public final ShapeableImageView getIvCover() {
        return this.l;
    }

    @NotNull
    public final CircularProgressBar getProcessView() {
        return this.k;
    }

    public final void h() {
        if (this.k.getIndeterminateMode()) {
            this.k.setIndeterminateMode(false);
        }
    }

    public final void i() {
        rx.c W = RxBus.d().c(1241, 1242).W(yh.c());
        cr3.e(W, "getInstance()\n      .fil…dSchedulers.mainThread())");
        this.f446o = ObservableKt.i(W, new vu2() { // from class: com.snaptube.premium.minibar.FloatBarView$registerCoverSetEvent$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                String str;
                int i = dVar.a;
                if (i == 1241) {
                    FloatBarView.this.n = true;
                } else if (i != 1242) {
                } else {
                    FloatBarView.this.n = false;
                    FloatBarView floatBarView = FloatBarView.this;
                    str = floatBarView.p;
                    floatBarView.setCover(str);
                }
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        qr7 qr7Var = this.f446o;
        if (qr7Var != null) {
            um6.a(qr7Var);
        }
        super.onDetachedFromWindow();
    }

    public final void setContainer(@NotNull View view) {
        cr3.f(view, "<set-?>");
        this.m = view;
    }

    public final void setCover(@Nullable String str) {
        if (!TextUtils.equals(this.p, str)) {
            this.p = str;
        }
        qt4.k(this.l, str, f());
    }

    public final void setIndeterminateMode(boolean z) {
        if (this.k.getIndeterminateMode() != z) {
            this.k.setIndeterminateMode(z);
        }
    }

    public final void setProgress(float f) {
        this.k.setProgress(f);
    }

    public /* synthetic */ FloatBarView(Context context, AttributeSet attributeSet, int i, nf1 nf1Var) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }
}
