package com.snaptube.premium.lyric.view;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.premium.lyric.model.LyricsInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmOverloads;
import o.cr3;
import o.de4;
import o.ee4;
import o.nf1;
import o.tb6;
import o.tf4;
import o.vu0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010\u001e\u001a\u00020\u0019*\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/snaptube/premium/lyric/view/LpLyricsPlayerView;", "Lcom/snaptube/premium/lyric/view/AbsLyricsView;", "Lo/de4;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/snaptube/premium/lyric/model/LyricsInfo;", "lyricsInfo", "", "g", "(Lcom/snaptube/premium/lyric/model/LyricsInfo;)Ljava/util/List;", "", "topOffset", GuardianManager.COUNT, "", CampaignEx.JSON_KEY_AD_K, "(FI)Z", "Landroid/graphics/Canvas;", "canvas", "lyricsLine", "Lo/dd8;", "B", "(Landroid/graphics/Canvas;ILo/de4;)V", "getBottomOffset", "()F", "A", "(Landroid/graphics/Canvas;Lo/de4;)V", "Lo/ee4;", "m", "Lo/ee4;", "lrcLyricsPageDelegate", "n", "I", "maxDrawCount", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class LpLyricsPlayerView extends AbsLyricsView<de4> {
    public final ee4 m;
    public final int n;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LpLyricsPlayerView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        cr3.f(context, "context");
    }

    public final void A(Canvas canvas, de4 de4Var) {
        int i;
        de4 de4Var2 = (de4) CollectionsKt___CollectionsKt.b0(getMLineList(), getFirstVisibleItem());
        if (de4Var2 != null) {
            i = de4Var2.getHeight();
        } else {
            i = 0;
        }
        int height = de4Var.getHeight();
        if (i != 0) {
            canvas.clipRect(0, 0, canvas.getWidth(), tb6.g((int) Math.abs((getFirstItemOffset() * height) / i), height));
        }
    }

    @Override // com.snaptube.premium.lyric.view.AbsLyricsView
    /* renamed from: B */
    public void h(Canvas canvas, int i, de4 de4Var) {
        cr3.f(canvas, "canvas");
        cr3.f(de4Var, "lyricsLine");
        if (i == this.n) {
            if (getFirstItemOffset() <= 0.0f) {
                A(canvas, de4Var);
                de4Var.b(canvas, false);
                return;
            }
            return;
        }
        de4Var.b(canvas, false);
    }

    @Override // com.snaptube.premium.lyric.view.AbsLyricsView
    public List g(LyricsInfo lyricsInfo) {
        List a;
        if (lyricsInfo == null || (a = tf4.a(lyricsInfo, this.m)) == null) {
            return vu0.j();
        }
        return a;
    }

    @Override // com.snaptube.premium.lyric.view.AbsLyricsView
    public float getBottomOffset() {
        return getHeight();
    }

    @Override // com.snaptube.premium.lyric.view.AbsLyricsView
    public boolean k(float f, int i) {
        if (!super.k(f, i) && i <= this.n) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LpLyricsPlayerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        cr3.f(context, "context");
    }

    public /* synthetic */ LpLyricsPlayerView(Context context, AttributeSet attributeSet, int i, int i2, nf1 nf1Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LpLyricsPlayerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
        this.m = new ee4(this, 0, 0, 0.0f, 14, null);
        this.n = 3;
    }
}
