package com.snaptube.premium.lyric.view;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.premium.lyric.model.LyricsInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmOverloads;
import o.cr3;
import o.de4;
import o.dx2;
import o.ee4;
import o.nf1;
import o.tb6;
import o.tf4;
import o.tu2;
import o.vu0;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u008f\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001Z\u0018\u0000 d2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u001f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001f\u0010 J'\u0010%\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0002H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0019H\u0014¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000bH\u0014¢\u0006\u0004\b)\u0010\rJ\u000f\u0010*\u001a\u00020\u000bH\u0014¢\u0006\u0004\b*\u0010\rJ\u000f\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u000b¢\u0006\u0004\b.\u0010\rR\"\u00106\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00109\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010(\"\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00108R\u0016\u0010?\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00108R0\u0010H\u001a\u0010\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\u000b\u0018\u00010@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR*\u0010P\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010I8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR*\u0010T\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010I8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010K\u001a\u0004\bR\u0010M\"\u0004\bS\u0010OR0\u0010Y\u001a\u0010\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020\u000b\u0018\u00010@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010C\u001a\u0004\bW\u0010E\"\u0004\bX\u0010GR\u0016\u0010]\u001a\u00020Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010_\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010\fR\u0016\u0010c\u001a\u00020`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010b¨\u0006e"}, d2 = {"Lcom/snaptube/premium/lyric/view/LpLyricsDetailView;", "Lcom/snaptube/premium/lyric/view/AbsLyricsView;", "Lo/de4;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lo/dd8;", "J", "()V", "H", "I", "K", "L", "Lcom/snaptube/premium/lyric/model/LyricsInfo;", "lyricsInfo", "", "g", "(Lcom/snaptube/premium/lyric/model/LyricsInfo;)Ljava/util/List;", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "", SiteExtractLog.INFO_TIME, "immediately", "a", "(JZ)V", "Landroid/graphics/Canvas;", "canvas", GuardianManager.COUNT, "lyricsLine", "F", "(Landroid/graphics/Canvas;ILo/de4;)V", "i", "()Z", "j", "l", "", "getSelectedItem", "()Ljava/lang/String;", "G", "Lo/ee4;", "m", "Lo/ee4;", "getLrcLyricsPageDelegate", "()Lo/ee4;", "setLrcLyricsPageDelegate", "(Lo/ee4;)V", "lrcLyricsPageDelegate", "n", "Z", "isInternalTouchEnabled", "setInternalTouchEnabled", "(Z)V", o.a, "isTouching", TtmlNode.TAG_P, "clickItem", "Lkotlin/Function1;", "Lo/sf4;", "q", "Lo/vu2;", "getOnPlayClick", "()Lo/vu2;", "setOnPlayClick", "(Lo/vu2;)V", "onPlayClick", "Lkotlin/Function0;", CampaignEx.JSON_KEY_AD_R, "Lo/tu2;", "getOnTouchFinished", "()Lo/tu2;", "setOnTouchFinished", "(Lo/tu2;)V", "onTouchFinished", "s", "getOnTouchStarted", "setOnTouchStarted", "onTouchStarted", "", "t", "getOnTouchScrolled", "setOnTouchScrolled", "onTouchScrolled", "com/snaptube/premium/lyric/view/LpLyricsDetailView$c", "u", "Lcom/snaptube/premium/lyric/view/LpLyricsDetailView$c;", "myHandler", "v", "lastUpdateTime", "Lo/dx2;", "w", "Lo/dx2;", "gestureDetectorCompat", SnapAdConstants.KEY_X, "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class LpLyricsDetailView extends AbsLyricsView<de4> {
    public static final a x = new a(null);
    public ee4 m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f445o;
    public boolean p;
    public vu2 q;
    public tu2 r;
    public tu2 s;
    public vu2 t;
    public c u;
    public long v;
    public dx2 w;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends GestureDetector.SimpleOnGestureListener {
        public b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            cr3.f(motionEvent, "e");
            LpLyricsDetailView.this.K();
            tu2 onTouchStarted = LpLyricsDetailView.this.getOnTouchStarted();
            if (onTouchStarted != null) {
                onTouchStarted.invoke();
            }
            return super.onDown(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            cr3.f(motionEvent2, "e2");
            LpLyricsDetailView.this.getMScroller().d(f2);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            cr3.f(motionEvent2, "e2");
            LpLyricsDetailView.this.p(f2);
            vu2 onTouchScrolled = LpLyricsDetailView.this.getOnTouchScrolled();
            if (onTouchScrolled != null) {
                onTouchScrolled.invoke(Float.valueOf(f2));
                return true;
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            de4 de4Var;
            cr3.f(motionEvent, "e");
            int b = tf4.b(LpLyricsDetailView.this, motionEvent.getY(), LpLyricsDetailView.this.getMLineList());
            if (b != -1 && (de4Var = (de4) CollectionsKt___CollectionsKt.b0(LpLyricsDetailView.this.getMLineList(), b)) != null) {
                LpLyricsDetailView lpLyricsDetailView = LpLyricsDetailView.this;
                lpLyricsDetailView.L();
                lpLyricsDetailView.p = true;
                lpLyricsDetailView.H();
                AbsLyricsView.y(lpLyricsDetailView, de4Var, false, 2, null);
                lpLyricsDetailView.I();
                vu2 onPlayClick = lpLyricsDetailView.getOnPlayClick();
                if (onPlayClick != null) {
                    onPlayClick.invoke(de4Var.c());
                }
            }
            return true;
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            cr3.f(message, "msg");
            super.handleMessage(message);
            int i = message.what;
            if (i == 0) {
                LpLyricsDetailView.this.L();
                LpLyricsDetailView.this.getMScroller().c(tb6.c(0, LpLyricsDetailView.this.getSelectIndex() - 1));
            } else if (i == 1) {
                LpLyricsDetailView.this.p = false;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LpLyricsDetailView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        cr3.f(context, "context");
    }

    @Override // com.snaptube.premium.lyric.view.AbsLyricsView
    /* renamed from: F */
    public void h(Canvas canvas, int i, de4 de4Var) {
        cr3.f(canvas, "canvas");
        cr3.f(de4Var, "lyricsLine");
        de4Var.b(canvas, !i());
    }

    public final void G() {
        this.q = null;
        this.r = null;
        this.s = null;
        this.t = null;
    }

    public final void H() {
        this.u.removeMessages(0);
    }

    public final void I() {
        this.u.removeMessages(1);
        this.u.sendEmptyMessageDelayed(1, 1000L);
    }

    public final void J() {
        H();
        this.u.sendEmptyMessageDelayed(0, 4000L);
    }

    public final void K() {
        this.f445o = true;
        getMScroller().e();
        H();
    }

    public final void L() {
        this.f445o = false;
    }

    @Override // com.snaptube.premium.lyric.view.AbsLyricsView, o.uf4
    public void a(long j, boolean z) {
        long j2 = j - this.v;
        this.v = j;
        if (this.p && -100 <= j2 && j2 < 1) {
            return;
        }
        super.a(j, z);
    }

    @Override // com.snaptube.premium.lyric.view.AbsLyricsView
    public List g(LyricsInfo lyricsInfo) {
        List a2;
        if (lyricsInfo == null || (a2 = tf4.a(lyricsInfo, this.m)) == null) {
            return vu0.j();
        }
        return a2;
    }

    @NotNull
    public final ee4 getLrcLyricsPageDelegate() {
        return this.m;
    }

    @Nullable
    public final vu2 getOnPlayClick() {
        return this.q;
    }

    @Nullable
    public final tu2 getOnTouchFinished() {
        return this.r;
    }

    @Nullable
    public final vu2 getOnTouchScrolled() {
        return this.t;
    }

    @Nullable
    public final tu2 getOnTouchStarted() {
        return this.s;
    }

    @Nullable
    public final String getSelectedItem() {
        if (getMLineList().size() <= getSelectIndex()) {
            return null;
        }
        return getMLineList().get(getSelectIndex()).c().c();
    }

    @Override // com.snaptube.premium.lyric.view.AbsLyricsView
    public boolean i() {
        return !this.f445o;
    }

    @Override // com.snaptube.premium.lyric.view.AbsLyricsView
    public void j() {
        super.j();
        de4 de4Var = (de4) CollectionsKt___CollectionsKt.b0(getMLineList(), getCenterVisibleItem());
    }

    @Override // com.snaptube.premium.lyric.view.AbsLyricsView
    public void l() {
        super.l();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        tu2 tu2Var;
        cr3.f(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (!this.n) {
            return false;
        }
        this.w.a(motionEvent);
        int action = motionEvent.getAction();
        if (action == 1 || action == 3) {
            J();
            if (this.f445o && (tu2Var = this.r) != null) {
                tu2Var.invoke();
            }
        }
        return true;
    }

    public final void setInternalTouchEnabled(boolean z) {
        this.n = z;
    }

    public final void setLrcLyricsPageDelegate(@NotNull ee4 ee4Var) {
        cr3.f(ee4Var, "<set-?>");
        this.m = ee4Var;
    }

    public final void setOnPlayClick(@Nullable vu2 vu2Var) {
        this.q = vu2Var;
    }

    public final void setOnTouchFinished(@Nullable tu2 tu2Var) {
        this.r = tu2Var;
    }

    public final void setOnTouchScrolled(@Nullable vu2 vu2Var) {
        this.t = vu2Var;
    }

    public final void setOnTouchStarted(@Nullable tu2 tu2Var) {
        this.s = tu2Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LpLyricsDetailView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        cr3.f(context, "context");
    }

    public /* synthetic */ LpLyricsDetailView(Context context, AttributeSet attributeSet, int i, int i2, nf1 nf1Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LpLyricsDetailView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
        this.m = new ee4(this, 0, 0, 10.0f, 6, null);
        this.n = true;
        this.u = new c(Looper.getMainLooper());
        this.w = new dx2(context, new b());
    }
}
