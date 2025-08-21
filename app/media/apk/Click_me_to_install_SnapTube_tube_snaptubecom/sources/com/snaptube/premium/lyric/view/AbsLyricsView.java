package com.snaptube.premium.lyric.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.lyric.model.LyricsInfo;
import com.snaptube.premium.lyric.view.AbsLyricsView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.b;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmOverloads;
import o.cr3;
import o.i14;
import o.mp3;
import o.nf1;
import o.s;
import o.tb6;
import o.tf4;
import o.tu2;
import o.uf4;
import o.vf4;
import o.wr5;
import o.yr5;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u0004B'\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u00102\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u0014J\u000f\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u0019J\u000f\u0010\u001d\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u0019J\u0019\u0010 \u001a\u00020\u00102\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH&¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\u00102\u0006\u0010%\u001a\u00028\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0004¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\u00102\u0006\u0010)\u001a\u00020(2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u000e¢\u0006\u0004\b,\u0010\u0019J\u0017\u0010.\u001a\u00020\t2\u0006\u0010-\u001a\u00020\tH\u0014¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u000eH\u0014¢\u0006\u0004\b0\u0010\u0019J\u0015\u00103\u001a\u0002022\u0006\u00101\u001a\u00020\t¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0010H\u0016¢\u0006\u0004\b5\u0010\u0014J\u0015\u00107\u001a\u00020\u000e2\u0006\u00106\u001a\u000202¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\u00020\u00102\u0006\u00106\u001a\u000202¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\u00102\u0006\u0010<\u001a\u00020;H\u0014¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0010H\u0014¢\u0006\u0004\b?\u0010\u0014J\u001f\u0010B\u001a\u00020\u000e2\u0006\u0010@\u001a\u0002022\u0006\u0010A\u001a\u00020\tH\u0014¢\u0006\u0004\bB\u0010CJ'\u0010D\u001a\u00020\u00102\u0006\u0010<\u001a\u00020;2\u0006\u0010A\u001a\u00020\t2\u0006\u0010%\u001a\u00028\u0000H&¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u0010H\u0014¢\u0006\u0004\bF\u0010\u0014J\u000f\u0010G\u001a\u00020\u0010H\u0014¢\u0006\u0004\bG\u0010\u0014J\u0019\u0010J\u001a\u00020\u00102\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u000202H\u0014¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u000202H\u0014¢\u0006\u0004\bN\u0010MJ\u000f\u0010O\u001a\u000202H\u0014¢\u0006\u0004\bO\u0010MJ\u000f\u0010P\u001a\u000202H\u0014¢\u0006\u0004\bP\u0010MR\u0014\u0010R\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010QR\u001b\u0010X\u001a\u00020S8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u001b\u0010\\\u001a\u00020Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010U\u001a\u0004\bZ\u0010[R*\u0010b\u001a\u0012\u0012\u0004\u0012\u00028\u00000]j\b\u0012\u0004\u0012\u00028\u0000`^8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001d\u0010_\u001a\u0004\b`\u0010aR\u0018\u0010e\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010dR\"\u0010k\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010f\u001a\u0004\bl\u0010h\"\u0004\bm\u0010jR\"\u0010-\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010f\u001a\u0004\bo\u0010h\"\u0004\bp\u0010jR\"\u0010s\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010f\u001a\u0004\bq\u0010h\"\u0004\br\u0010jR\"\u0010v\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010f\u001a\u0004\bt\u0010h\"\u0004\bu\u0010jR\"\u0010y\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010Q\u001a\u0004\bw\u0010M\"\u0004\bx\u0010:R\"\u0010|\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010f\u001a\u0004\bz\u0010h\"\u0004\b{\u0010j¨\u0006}"}, d2 = {"Lcom/snaptube/premium/lyric/view/AbsLyricsView;", "Lo/s;", "T", "Landroid/view/View;", "Lo/uf4;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "selectLine", "", "immediately", "Lo/dd8;", "w", "(IZ)V", "s", "()V", "u", "v", "(Z)V", "e", "()Z", "n", "m", c.a, "d", "Lcom/snaptube/premium/lyric/model/LyricsInfo;", "lyricsInfo", "z", "(Lcom/snaptube/premium/lyric/model/LyricsInfo;)V", "", "g", "(Lcom/snaptube/premium/lyric/model/LyricsInfo;)Ljava/util/List;", "lyricsLine", SnapAdConstants.KEY_X, "(Lo/s;Z)V", "", SiteExtractLog.INFO_TIME, "a", "(JZ)V", CampaignEx.JSON_KEY_AD_R, "selectIndex", "q", "(I)I", "i", "position", "", f.c, "(I)F", "computeScroll", "distanceY", o.a, "(F)Z", TtmlNode.TAG_P, "(F)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "j", "topOffset", GuardianManager.COUNT, CampaignEx.JSON_KEY_AD_K, "(FI)Z", h.a, "(Landroid/graphics/Canvas;ILo/s;)V", "l", "onDetachedFromWindow", "Lo/yr5;", "playState", "setPlayState", "(Lo/yr5;)V", "getTopFadingEdgeStrength", "()F", "getBottomFadingEdgeStrength", "getTopOffset", "getBottomOffset", "F", "defaultTopOffset", "Lo/vf4;", "b", "Lo/i14;", "getMScroller", "()Lo/vf4;", "mScroller", "Lo/wr5;", "getPlayServerQuickCheck", "()Lo/wr5;", "playServerQuickCheck", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "getMLineList", "()Ljava/util/ArrayList;", "mLineList", "Landroid/animation/ValueAnimator;", "Landroid/animation/ValueAnimator;", "valueAnimator", "I", "getSizeProgress", "()I", "setSizeProgress", "(I)V", "sizeProgress", "getLastVisibleItem", "setLastVisibleItem", "lastVisibleItem", "getSelectIndex", "setSelectIndex", "getLastSelectIndex", "setLastSelectIndex", "lastSelectIndex", "getFirstVisibleItem", "setFirstVisibleItem", "firstVisibleItem", "getFirstItemOffset", "setFirstItemOffset", "firstItemOffset", "getCenterVisibleItem", "setCenterVisibleItem", "centerVisibleItem", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public abstract class AbsLyricsView<T extends s> extends View implements uf4 {
    public final float a;
    public final i14 b;
    public final i14 c;
    public final ArrayList d;
    public ValueAnimator e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public float k;
    public int l;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AbsLyricsView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        cr3.f(context, "context");
    }

    private final wr5 getPlayServerQuickCheck() {
        return (wr5) this.c.getValue();
    }

    public static final void t(AbsLyricsView absLyricsView, ValueAnimator valueAnimator) {
        cr3.f(absLyricsView, "this$0");
        cr3.f(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        cr3.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        absLyricsView.f = ((Integer) animatedValue).intValue();
        absLyricsView.invalidate();
    }

    public static /* synthetic */ void y(AbsLyricsView absLyricsView, s sVar, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            absLyricsView.x(sVar, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateProgress");
    }

    @Override // o.uf4
    public void a(long j, boolean z) {
        if (this.d.isEmpty()) {
            return;
        }
        w(tf4.c(this.d, j, this.j), z);
    }

    public final boolean c() {
        if (this.j == 0 && this.k >= getTopOffset()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public void computeScroll() {
        getMScroller().a();
    }

    public final boolean d() {
        if (this.j == 0 && this.g == this.d.size() - 1) {
            int i = this.g;
            int i2 = 0;
            for (int i3 = this.j; i3 < i; i3++) {
                i2 += ((s) this.d.get(i3)).getHeight();
                if (i2 <= getHeight() - getBottomOffset()) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean e() {
        if (this.k > getTopOffset()) {
            this.j = 0;
            this.k = getTopOffset();
            invalidate();
            return true;
        }
        return n();
    }

    public final float f(int i) {
        if (CollectionsKt___CollectionsKt.b0(this.d, this.j) == null) {
            return 0.0f;
        }
        int i2 = this.j;
        if (i == i2) {
            return this.k;
        }
        if (i > i2) {
            return ((i - i2) * ((s) this.d.get(i2)).getHeight()) + this.k;
        }
        return ((i2 - i) * ((s) this.d.get(i2)).getHeight()) - this.k;
    }

    public abstract List g(LyricsInfo lyricsInfo);

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        return 1.0f;
    }

    public float getBottomOffset() {
        return getHeight() / 2.0f;
    }

    public final int getCenterVisibleItem() {
        return this.l;
    }

    public final float getFirstItemOffset() {
        return this.k;
    }

    public final int getFirstVisibleItem() {
        return this.j;
    }

    public final int getLastSelectIndex() {
        return this.i;
    }

    public final int getLastVisibleItem() {
        return this.g;
    }

    @NotNull
    public final ArrayList<T> getMLineList() {
        return this.d;
    }

    @NotNull
    public final vf4 getMScroller() {
        return (vf4) this.b.getValue();
    }

    public final int getSelectIndex() {
        return this.h;
    }

    public final int getSizeProgress() {
        return this.f;
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        return 1.0f;
    }

    public float getTopOffset() {
        return this.a;
    }

    public abstract void h(Canvas canvas, int i, s sVar);

    public boolean i() {
        return true;
    }

    public void j() {
    }

    public boolean k(float f, int i) {
        if (f > getHeight()) {
            return true;
        }
        return false;
    }

    public void l() {
        this.f = 0;
        this.h = 0;
        this.i = -1;
        this.j = 0;
        this.g = 0;
        this.k = getTopOffset();
        this.d.clear();
    }

    public final void m() {
        int i = 0;
        for (int size = this.d.size() - 1; -1 < size; size--) {
            i += ((s) this.d.get(size)).getHeight();
            if (i > getHeight() - getBottomOffset()) {
                this.j = size;
                this.k = (getHeight() - i) - getBottomOffset();
                invalidate();
                return;
            }
        }
    }

    public final boolean n() {
        float f = this.k;
        int i = this.j;
        int size = this.d.size();
        int i2 = -1;
        while (true) {
            if (i < size) {
                f += ((s) this.d.get(i)).getHeight();
                if (f > getHeight()) {
                    break;
                }
                i2 = i;
                i++;
            } else {
                i = i2;
                break;
            }
        }
        if (i == this.d.size() - 1 && getHeight() - f >= getBottomOffset()) {
            m();
            return true;
        }
        return false;
    }

    public final boolean o(float f) {
        if (!this.d.isEmpty()) {
            if (f >= 0.0f || c()) {
                if (f <= 0.0f || d()) {
                    float f2 = this.k - f;
                    if (f2 > 0.0f) {
                        int i = this.j;
                        while (true) {
                            if (-1 >= i) {
                                break;
                            } else if (i == 0) {
                                this.k = f2;
                                break;
                            } else {
                                int i2 = i - 1;
                                f2 -= ((s) this.d.get(i2)).getHeight();
                                if (f2 <= 0.0f) {
                                    this.j = i2;
                                    this.k = f2;
                                    break;
                                }
                                i--;
                            }
                        }
                    } else {
                        int i3 = this.j;
                        int size = this.d.size();
                        while (true) {
                            if (i3 >= size) {
                                break;
                            } else if (this.j == this.d.size() - 1) {
                                this.k = 0.0f;
                                break;
                            } else {
                                float height = ((s) this.d.get(i3)).getHeight();
                                f2 += height;
                                if (f2 >= 0.0f) {
                                    this.j = i3;
                                    this.k = f2 - height;
                                    break;
                                }
                                i3++;
                            }
                        }
                    }
                    return !e();
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getPlayServerQuickCheck().d();
        u();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        cr3.f(canvas, "canvas");
        super.onDraw(canvas);
        if (getWidth() == 0 || this.d.isEmpty()) {
            return;
        }
        float f = this.k;
        int i = this.l;
        this.l = -1;
        int i2 = this.j;
        int size = this.d.size();
        int i3 = 0;
        while (i2 < size) {
            int i4 = i3 + 1;
            if (k(f, i3)) {
                return;
            }
            Object obj = this.d.get(i2);
            cr3.e(obj, "mLineList[index]");
            s sVar = (s) obj;
            if (this.l == -1 && f <= getHeight() / 2 && sVar.getHeight() + f >= getHeight() / 2) {
                this.l = i2;
                if (i2 != i) {
                    j();
                }
            }
            canvas.save();
            canvas.translate(0.0f, f);
            h(canvas, i3, sVar);
            canvas.restore();
            this.g = i2;
            f += sVar.getHeight();
            i2++;
            i3 = i4;
        }
    }

    public final void p(float f) {
        if (o(f)) {
            invalidate();
        } else {
            getMScroller().e();
        }
    }

    public int q(int i) {
        return tb6.c(0, i - 1);
    }

    public final boolean r() {
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            return valueAnimator.isRunning();
        }
        return false;
    }

    public final void s() {
        u();
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 100);
        ofInt.setDuration(300L);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.t
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AbsLyricsView.t(AbsLyricsView.this, valueAnimator);
            }
        });
        this.e = ofInt;
        ofInt.start();
    }

    public final void setCenterVisibleItem(int i) {
        this.l = i;
    }

    public final void setFirstItemOffset(float f) {
        this.k = f;
    }

    public final void setFirstVisibleItem(int i) {
        this.j = i;
    }

    public final void setLastSelectIndex(int i) {
        this.i = i;
    }

    public final void setLastVisibleItem(int i) {
        this.g = i;
    }

    public void setPlayState(@Nullable yr5 yr5Var) {
        getPlayServerQuickCheck().b(yr5Var);
    }

    public final void setSelectIndex(int i) {
        this.h = i;
    }

    public final void setSizeProgress(int i) {
        this.f = i;
    }

    public final void u() {
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f = 0;
    }

    public final void v(boolean z) {
        if (i()) {
            if (!z) {
                getMScroller().c(q(this.h));
                return;
            }
            this.j = q(this.h);
            this.k = 0.0f;
            e();
            invalidate();
            return;
        }
        e();
        invalidate();
    }

    public final void w(int i, boolean z) {
        getPlayServerQuickCheck().a();
        int i2 = this.h;
        if (i != i2) {
            this.i = i2;
            this.h = i;
            if (!z && i2 != i) {
                int i3 = this.j;
                int i4 = this.g;
                if ((i3 <= i2 && i2 <= i4) || i3 <= i4) {
                    s();
                    v(z);
                }
            }
            u();
            v(z);
        }
        if (!this.d.isEmpty()) {
            getPlayServerQuickCheck().c();
        } else {
            getPlayServerQuickCheck().d();
        }
    }

    public final void x(s sVar, boolean z) {
        cr3.f(sVar, "lyricsLine");
        w(this.d.indexOf(sVar), z);
    }

    public void z(LyricsInfo lyricsInfo) {
        l();
        this.d.addAll(g(lyricsInfo));
        getPlayServerQuickCheck().a();
        if (0 != 0) {
            int c = tf4.c(this.d, 0L, 0);
            this.j = q(this.h);
            this.k = 0.0f;
            w(c, true);
            invalidate();
        } else {
            invalidate();
        }
        if (true ^ this.d.isEmpty()) {
            getPlayServerQuickCheck().c();
            u();
            return;
        }
        getPlayServerQuickCheck().d();
        u();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AbsLyricsView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        cr3.f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AbsLyricsView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
        this.a = mp3.a(10);
        this.b = b.b(new tu2(this) { // from class: com.snaptube.premium.lyric.view.AbsLyricsView$mScroller$2
            final /* synthetic */ AbsLyricsView<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // o.tu2
            @NotNull
            public final vf4 invoke() {
                return new vf4(this.this$0);
            }
        });
        this.c = b.b(new tu2(this) { // from class: com.snaptube.premium.lyric.view.AbsLyricsView$playServerQuickCheck$2
            final /* synthetic */ AbsLyricsView<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // o.tu2
            @NotNull
            public final wr5 invoke() {
                return new wr5(this.this$0);
            }
        });
        this.d = new ArrayList();
        this.i = -1;
        this.l = -1;
    }

    public /* synthetic */ AbsLyricsView(Context context, AttributeSet attributeSet, int i, int i2, nf1 nf1Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
