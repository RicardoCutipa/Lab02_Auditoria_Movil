package com.snaptube.plugin.extension.ins.view;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.plugin.extension.ins.view.CircularProgressBar;
import com.snaptube.premium.R;
import com.snaptube.premium.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.nf1;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bL\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 ®\u00012\u00020\u0001:\u0005?¯\u0001°\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\nJ/\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ;\u0010%\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010 H\u0007¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\bH\u0002¢\u0006\u0004\b'\u0010\nJ!\u0010(\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b(\u0010\u0007J\u000f\u0010)\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\nJ'\u0010/\u001a\u00020.2\u0006\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020\f2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b/\u00100J\u0013\u00101\u001a\u00020\u001e*\u00020\u001eH\u0002¢\u0006\u0004\b1\u00102J\u0013\u00103\u001a\u00020\u001e*\u00020\u001eH\u0002¢\u0006\u0004\b3\u00102J\u0013\u00105\u001a\u000204*\u00020\fH\u0002¢\u0006\u0004\b5\u00106J\u0013\u00107\u001a\u000204*\u000204H\u0002¢\u0006\u0004\b7\u00108J\u0013\u0010:\u001a\u000209*\u000204H\u0002¢\u0006\u0004\b:\u0010;J\u0013\u0010<\u001a\u00020,*\u00020\fH\u0002¢\u0006\u0004\b<\u0010=R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010H\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010GR\u0016\u0010K\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010JR\u0016\u0010M\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010JR*\u0010\u001f\u001a\u00020\u001e2\u0006\u0010N\u001a\u00020\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR*\u0010V\u001a\u00020\u001e2\u0006\u0010N\u001a\u00020\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010O\u001a\u0004\bT\u0010Q\"\u0004\bU\u0010SR*\u0010Y\u001a\u00020\u001e2\u0006\u0010N\u001a\u00020\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010O\u001a\u0004\bW\u0010Q\"\u0004\bX\u0010SR*\u0010\\\u001a\u00020\u001e2\u0006\u0010N\u001a\u00020\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010O\u001a\u0004\bZ\u0010Q\"\u0004\b[\u0010SR*\u0010a\u001a\u00020\f2\u0006\u0010N\u001a\u00020\f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010\u0019R.\u0010g\u001a\u0004\u0018\u00010\f2\b\u0010N\u001a\u0004\u0018\u00010\f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR.\u0010j\u001a\u0004\u0018\u00010\f2\b\u0010N\u001a\u0004\u0018\u00010\f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010b\u001a\u0004\bh\u0010d\"\u0004\bi\u0010fR*\u0010q\u001a\u00020,2\u0006\u0010N\u001a\u00020,8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR*\u0010t\u001a\u00020\f2\u0006\u0010N\u001a\u00020\f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010]\u001a\u0004\br\u0010_\"\u0004\bs\u0010\u0019R.\u0010w\u001a\u0004\u0018\u00010\f2\b\u0010N\u001a\u0004\u0018\u00010\f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010b\u001a\u0004\bu\u0010d\"\u0004\bv\u0010fR.\u0010{\u001a\u0004\u0018\u00010\f2\b\u0010N\u001a\u0004\u0018\u00010\f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010b\u001a\u0004\by\u0010d\"\u0004\bz\u0010fR*\u0010\u007f\u001a\u00020,2\u0006\u0010N\u001a\u00020,8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b|\u0010l\u001a\u0004\b}\u0010n\"\u0004\b~\u0010pR1\u0010\u0086\u0001\u001a\u0002092\u0006\u0010N\u001a\u0002098\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R.\u0010\u008a\u0001\u001a\u00020\u001e2\u0006\u0010N\u001a\u00020\u001e8\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010O\u001a\u0005\b\u0088\u0001\u0010Q\"\u0005\b\u0089\u0001\u0010SR1\u0010\u0091\u0001\u001a\u0002042\u0006\u0010N\u001a\u0002048\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R1\u0010\u0095\u0001\u001a\u0002092\u0006\u0010N\u001a\u0002098\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b\u0092\u0001\u0010\u0081\u0001\u001a\u0006\b\u0093\u0001\u0010\u0083\u0001\"\u0006\b\u0094\u0001\u0010\u0085\u0001R8\u0010\u009d\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b\u0018\u00010\u0096\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R7\u0010 \u0001\u001a\u0011\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\b\u0018\u00010\u0096\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\r\u0010\u0098\u0001\u001a\u0006\b\u009e\u0001\u0010\u009a\u0001\"\u0006\b\u009f\u0001\u0010\u009c\u0001R'\u0010£\u0001\u001a\u00020\u001e2\u0006\u0010N\u001a\u00020\u001e8\u0002@BX\u0082\u000e¢\u0006\u000e\n\u0005\b¡\u0001\u0010O\"\u0005\b¢\u0001\u0010SR)\u0010¦\u0001\u001a\u0002042\u0006\u0010N\u001a\u0002048\u0002@BX\u0082\u000e¢\u0006\u0010\n\u0006\b¤\u0001\u0010\u008c\u0001\"\u0006\b¥\u0001\u0010\u0090\u0001R'\u0010©\u0001\u001a\u00020\u001e2\u0006\u0010N\u001a\u00020\u001e8\u0002@BX\u0082\u000e¢\u0006\u000e\n\u0005\b§\u0001\u0010O\"\u0005\b¨\u0001\u0010SR\u0018\u0010\u00ad\u0001\u001a\u00030ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001¨\u0006±\u0001"}, d2 = {"Lcom/snaptube/plugin/extension/ins/view/CircularProgressBar;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lo/dd8;", "onAttachedToWindow", "()V", "onDetachedFromWindow", "", "w", h.a, "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "setBackgroundColor", "(I)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", NotificationCompat.CATEGORY_PROGRESS, "", IntentUtil.DURATION, "Landroid/animation/TimeInterpolator;", "interpolator", "startDelay", "setProgressWithAnimation", "(FLjava/lang/Long;Landroid/animation/TimeInterpolator;Ljava/lang/Long;)V", "j", f.c, "i", "startColor", "endColor", "Lcom/snaptube/plugin/extension/ins/view/CircularProgressBar$GradientDirection;", "gradientDirection", "Landroid/graphics/LinearGradient;", c.a, "(IILcom/snaptube/plugin/extension/ins/view/CircularProgressBar$GradientDirection;)Landroid/graphics/LinearGradient;", "d", "(F)F", CampaignEx.JSON_KEY_AD_K, "Lcom/snaptube/plugin/extension/ins/view/CircularProgressBar$ProgressDirection;", o.a, "(I)Lcom/snaptube/plugin/extension/ins/view/CircularProgressBar$ProgressDirection;", "l", "(Lcom/snaptube/plugin/extension/ins/view/CircularProgressBar$ProgressDirection;)Lcom/snaptube/plugin/extension/ins/view/CircularProgressBar$ProgressDirection;", "", "g", "(Lcom/snaptube/plugin/extension/ins/view/CircularProgressBar$ProgressDirection;)Z", "n", "(I)Lcom/snaptube/plugin/extension/ins/view/CircularProgressBar$GradientDirection;", "Landroid/animation/ValueAnimator;", "a", "Landroid/animation/ValueAnimator;", "progressAnimator", "Landroid/os/Handler;", "b", "Landroid/os/Handler;", "indeterminateModeHandler", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "rectF", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "backgroundPaint", "e", "foregroundPaint", "value", "F", "getProgress", "()F", "setProgress", "(F)V", "getProgressMax", "setProgressMax", "progressMax", "getProgressBarWidth", "setProgressBarWidth", "progressBarWidth", "getBackgroundProgressBarWidth", "setBackgroundProgressBarWidth", "backgroundProgressBarWidth", "I", "getProgressBarColor", "()I", "setProgressBarColor", "progressBarColor", "Ljava/lang/Integer;", "getProgressBarColorStart", "()Ljava/lang/Integer;", "setProgressBarColorStart", "(Ljava/lang/Integer;)V", "progressBarColorStart", "getProgressBarColorEnd", "setProgressBarColorEnd", "progressBarColorEnd", "m", "Lcom/snaptube/plugin/extension/ins/view/CircularProgressBar$GradientDirection;", "getProgressBarColorDirection", "()Lcom/snaptube/plugin/extension/ins/view/CircularProgressBar$GradientDirection;", "setProgressBarColorDirection", "(Lcom/snaptube/plugin/extension/ins/view/CircularProgressBar$GradientDirection;)V", "progressBarColorDirection", "getBackgroundProgressBarColor", "setBackgroundProgressBarColor", "backgroundProgressBarColor", "getBackgroundProgressBarColorStart", "setBackgroundProgressBarColorStart", "backgroundProgressBarColorStart", TtmlNode.TAG_P, "getBackgroundProgressBarColorEnd", "setBackgroundProgressBarColorEnd", "backgroundProgressBarColorEnd", "q", "getBackgroundProgressBarColorDirection", "setBackgroundProgressBarColorDirection", "backgroundProgressBarColorDirection", CampaignEx.JSON_KEY_AD_R, "Z", "getRoundBorder", "()Z", "setRoundBorder", "(Z)V", "roundBorder", "s", "getStartAngle", "setStartAngle", "startAngle", "t", "Lcom/snaptube/plugin/extension/ins/view/CircularProgressBar$ProgressDirection;", "getProgressDirection", "()Lcom/snaptube/plugin/extension/ins/view/CircularProgressBar$ProgressDirection;", "setProgressDirection", "(Lcom/snaptube/plugin/extension/ins/view/CircularProgressBar$ProgressDirection;)V", "progressDirection", "u", "getIndeterminateMode", "setIndeterminateMode", "indeterminateMode", "Lkotlin/Function1;", "v", "Lo/vu2;", "getOnProgressChangeListener", "()Lo/vu2;", "setOnProgressChangeListener", "(Lo/vu2;)V", "onProgressChangeListener", "getOnIndeterminateModeChangeListener", "setOnIndeterminateModeChangeListener", "onIndeterminateModeChangeListener", SnapAdConstants.KEY_X, "setProgressIndeterminateMode", "progressIndeterminateMode", SnapAdConstants.KEY_Y, "setProgressDirectionIndeterminateMode", "progressDirectionIndeterminateMode", "z", "setStartAngleIndeterminateMode", "startAngleIndeterminateMode", "Ljava/lang/Runnable;", "A", "Ljava/lang/Runnable;", "indeterminateModeRunnable", "B", "GradientDirection", "ProgressDirection", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nCircularProgressBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CircularProgressBar.kt\ncom/snaptube/plugin/extension/ins/view/CircularProgressBar\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,390:1\n1#2:391\n*E\n"})
/* loaded from: classes3.dex */
public final class CircularProgressBar extends View {
    public static final a B = new a(null);
    public final Runnable A;
    public ValueAnimator a;
    public Handler b;
    public RectF c;
    public Paint d;
    public Paint e;
    public float f;
    public float g;
    public float h;
    public float i;
    public int j;
    public Integer k;
    public Integer l;
    public GradientDirection m;
    public int n;

    /* renamed from: o  reason: collision with root package name */
    public Integer f397o;
    public Integer p;
    public GradientDirection q;
    public boolean r;
    public float s;
    public ProgressDirection t;
    public boolean u;
    public vu2 v;
    public vu2 w;
    public float x;
    public ProgressDirection y;
    public float z;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/snaptube/plugin/extension/ins/view/CircularProgressBar$GradientDirection;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "LEFT_TO_RIGHT", "RIGHT_TO_LEFT", "TOP_TO_BOTTOM", "BOTTOM_TO_END", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public enum GradientDirection {
        LEFT_TO_RIGHT(1),
        RIGHT_TO_LEFT(2),
        TOP_TO_BOTTOM(3),
        BOTTOM_TO_END(4);
        
        private final int value;

        GradientDirection(int i) {
            this.value = i;
        }

        public final int getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/snaptube/plugin/extension/ins/view/CircularProgressBar$ProgressDirection;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "TO_RIGHT", "TO_LEFT", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public enum ProgressDirection {
        TO_RIGHT(1),
        TO_LEFT(2);
        
        private final int value;

        ProgressDirection(int i) {
            this.value = i;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[GradientDirection.values().length];
            try {
                iArr[GradientDirection.LEFT_TO_RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GradientDirection.RIGHT_TO_LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GradientDirection.TOP_TO_BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[GradientDirection.BOTTOM_TO_END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircularProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        this.c = new RectF();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.d = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(style);
        this.e = paint2;
        this.g = 100.0f;
        this.h = getResources().getDimension(R.dimen.default_circle_progress_stroke_width);
        this.i = getResources().getDimension(R.dimen.default_circle_progress__background_stroke_width);
        this.j = ViewCompat.MEASURED_STATE_MASK;
        GradientDirection gradientDirection = GradientDirection.LEFT_TO_RIGHT;
        this.m = gradientDirection;
        this.n = -7829368;
        this.q = gradientDirection;
        this.s = 270.0f;
        ProgressDirection progressDirection = ProgressDirection.TO_RIGHT;
        this.t = progressDirection;
        this.y = progressDirection;
        this.z = 270.0f;
        this.A = new Runnable() { // from class: o.xo0
            @Override // java.lang.Runnable
            public final void run() {
                CircularProgressBar.e(CircularProgressBar.this);
            }
        };
        f(context, attributeSet);
    }

    public static final void e(CircularProgressBar circularProgressBar) {
        cr3.f(circularProgressBar, "this$0");
        if (circularProgressBar.u && ViewCompat.isAttachedToWindow(circularProgressBar)) {
            circularProgressBar.j();
            circularProgressBar.setProgressDirectionIndeterminateMode(circularProgressBar.l(circularProgressBar.y));
            if (circularProgressBar.g(circularProgressBar.y)) {
                setProgressWithAnimation$default(circularProgressBar, 0.0f, 1500L, null, null, 12, null);
            } else {
                setProgressWithAnimation$default(circularProgressBar, circularProgressBar.g, 1500L, null, null, 12, null);
            }
        }
    }

    public static final void m(CircularProgressBar circularProgressBar, ValueAnimator valueAnimator) {
        Float f;
        cr3.f(circularProgressBar, "this$0");
        cr3.f(valueAnimator, "animation");
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue instanceof Float) {
            f = (Float) animatedValue;
        } else {
            f = null;
        }
        if (f != null) {
            float floatValue = f.floatValue();
            if (circularProgressBar.u) {
                circularProgressBar.setProgressIndeterminateMode(floatValue);
            } else {
                circularProgressBar.setProgress(floatValue);
            }
            if (circularProgressBar.u) {
                float f2 = (floatValue * 360) / 100;
                if (!circularProgressBar.g(circularProgressBar.y)) {
                    f2 = -f2;
                }
                circularProgressBar.setStartAngleIndeterminateMode(f2 + 270.0f);
            }
        }
    }

    private final void setProgressDirectionIndeterminateMode(ProgressDirection progressDirection) {
        this.y = progressDirection;
        invalidate();
    }

    private final void setProgressIndeterminateMode(float f) {
        this.x = f;
        invalidate();
    }

    public static /* synthetic */ void setProgressWithAnimation$default(CircularProgressBar circularProgressBar, float f, Long l, TimeInterpolator timeInterpolator, Long l2, int i, Object obj) {
        if ((i & 2) != 0) {
            l = null;
        }
        if ((i & 4) != 0) {
            timeInterpolator = null;
        }
        if ((i & 8) != 0) {
            l2 = null;
        }
        circularProgressBar.setProgressWithAnimation(f, l, timeInterpolator, l2);
    }

    private final void setStartAngleIndeterminateMode(float f) {
        this.z = f;
        invalidate();
    }

    public final LinearGradient c(int i, int i2, GradientDirection gradientDirection) {
        float width;
        float f;
        float f2;
        float f3;
        int i3 = b.a[gradientDirection.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        f = 0.0f;
                    } else {
                        f2 = getHeight();
                        f = 0.0f;
                        width = 0.0f;
                    }
                } else {
                    f3 = getHeight();
                    f = 0.0f;
                    f2 = 0.0f;
                    width = 0.0f;
                    return new LinearGradient(f, f2, width, f3, i, i2, Shader.TileMode.CLAMP);
                }
            } else {
                f = getWidth();
            }
            f2 = 0.0f;
            width = 0.0f;
        } else {
            width = getWidth();
            f = 0.0f;
            f2 = 0.0f;
        }
        f3 = 0.0f;
        return new LinearGradient(f, f2, width, f3, i, i2, Shader.TileMode.CLAMP);
    }

    public final float d(float f) {
        return f * Resources.getSystem().getDisplayMetrics().density;
    }

    public final void f(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.CircularProgressBar, 0, 0);
        cr3.e(obtainStyledAttributes, "context.theme.obtainStyl…ircularProgressBar, 0, 0)");
        setProgress(obtainStyledAttributes.getFloat(6, this.f));
        setProgressMax(obtainStyledAttributes.getFloat(8, this.g));
        setProgressBarWidth(k(obtainStyledAttributes.getDimension(13, this.h)));
        setBackgroundProgressBarWidth(k(obtainStyledAttributes.getDimension(4, this.i)));
        setProgressBarColor(obtainStyledAttributes.getInt(9, this.j));
        int color = obtainStyledAttributes.getColor(12, 0);
        if (color != 0) {
            setProgressBarColorStart(Integer.valueOf(color));
        }
        int color2 = obtainStyledAttributes.getColor(11, 0);
        if (color2 != 0) {
            setProgressBarColorEnd(Integer.valueOf(color2));
        }
        setProgressBarColorDirection(n(obtainStyledAttributes.getInteger(10, this.m.getValue())));
        setBackgroundProgressBarColor(obtainStyledAttributes.getInt(0, this.n));
        int color3 = obtainStyledAttributes.getColor(3, 0);
        if (color3 != 0) {
            setBackgroundProgressBarColorStart(Integer.valueOf(color3));
        }
        int color4 = obtainStyledAttributes.getColor(2, 0);
        if (color4 != 0) {
            setBackgroundProgressBarColorEnd(Integer.valueOf(color4));
        }
        setBackgroundProgressBarColorDirection(n(obtainStyledAttributes.getInteger(1, this.q.getValue())));
        setProgressDirection(o(obtainStyledAttributes.getInteger(7, this.t.getValue())));
        setRoundBorder(obtainStyledAttributes.getBoolean(14, this.r));
        setStartAngle(obtainStyledAttributes.getFloat(15, 0.0f));
        setIndeterminateMode(obtainStyledAttributes.getBoolean(5, this.u));
        obtainStyledAttributes.recycle();
    }

    public final boolean g(ProgressDirection progressDirection) {
        if (progressDirection == ProgressDirection.TO_RIGHT) {
            return true;
        }
        return false;
    }

    public final int getBackgroundProgressBarColor() {
        return this.n;
    }

    @NotNull
    public final GradientDirection getBackgroundProgressBarColorDirection() {
        return this.q;
    }

    @Nullable
    public final Integer getBackgroundProgressBarColorEnd() {
        return this.p;
    }

    @Nullable
    public final Integer getBackgroundProgressBarColorStart() {
        return this.f397o;
    }

    public final float getBackgroundProgressBarWidth() {
        return this.i;
    }

    public final boolean getIndeterminateMode() {
        return this.u;
    }

    @Nullable
    public final vu2 getOnIndeterminateModeChangeListener() {
        return this.w;
    }

    @Nullable
    public final vu2 getOnProgressChangeListener() {
        return this.v;
    }

    public final float getProgress() {
        return this.f;
    }

    public final int getProgressBarColor() {
        return this.j;
    }

    @NotNull
    public final GradientDirection getProgressBarColorDirection() {
        return this.m;
    }

    @Nullable
    public final Integer getProgressBarColorEnd() {
        return this.l;
    }

    @Nullable
    public final Integer getProgressBarColorStart() {
        return this.k;
    }

    public final float getProgressBarWidth() {
        return this.h;
    }

    @NotNull
    public final ProgressDirection getProgressDirection() {
        return this.t;
    }

    public final float getProgressMax() {
        return this.g;
    }

    public final boolean getRoundBorder() {
        return this.r;
    }

    public final float getStartAngle() {
        return this.s;
    }

    public final void h() {
        int i;
        int i2;
        Paint paint = this.d;
        Integer num = this.f397o;
        if (num != null) {
            i = num.intValue();
        } else {
            i = this.n;
        }
        Integer num2 = this.p;
        if (num2 != null) {
            i2 = num2.intValue();
        } else {
            i2 = this.n;
        }
        paint.setShader(c(i, i2, this.q));
    }

    public final void i() {
        int i;
        int i2;
        Paint paint = this.e;
        Integer num = this.k;
        if (num != null) {
            i = num.intValue();
        } else {
            i = this.j;
        }
        Integer num2 = this.l;
        if (num2 != null) {
            i2 = num2.intValue();
        } else {
            i2 = this.j;
        }
        paint.setShader(c(i, i2, this.m));
    }

    public final void j() {
        Handler handler = this.b;
        if (handler != null) {
            handler.postDelayed(this.A, 1500L);
        }
    }

    public final float k(float f) {
        return f / Resources.getSystem().getDisplayMetrics().density;
    }

    public final ProgressDirection l(ProgressDirection progressDirection) {
        if (g(progressDirection)) {
            return ProgressDirection.TO_LEFT;
        }
        return ProgressDirection.TO_RIGHT;
    }

    public final GradientDirection n(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return GradientDirection.BOTTOM_TO_END;
                    }
                    throw new IllegalArgumentException("This value is not supported for GradientDirection: " + i);
                }
                return GradientDirection.TOP_TO_BOTTOM;
            }
            return GradientDirection.RIGHT_TO_LEFT;
        }
        return GradientDirection.LEFT_TO_RIGHT;
    }

    public final ProgressDirection o(int i) {
        if (i != 1) {
            if (i == 2) {
                return ProgressDirection.TO_LEFT;
            }
            throw new IllegalArgumentException("This value is not supported for ProgressDirection: " + i);
        }
        return ProgressDirection.TO_RIGHT;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setIndeterminateMode(this.u);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.a;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = this.a;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        Handler handler = this.b;
        if (handler != null) {
            handler.removeCallbacks(this.A);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f;
        boolean z;
        int i;
        float f2;
        cr3.f(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawOval(this.c, this.d);
        boolean z2 = this.u;
        if (z2) {
            f = this.x;
        } else {
            f = this.f;
        }
        float f3 = (f * 100.0f) / this.g;
        boolean z3 = false;
        if (z2 && g(this.y)) {
            z = true;
        } else {
            z = false;
        }
        if (!this.u && g(this.t)) {
            z3 = true;
        }
        if (!z && !z3) {
            i = -360;
        } else {
            i = 360;
        }
        float f4 = (i * f3) / 100;
        RectF rectF = this.c;
        if (this.u) {
            f2 = this.z;
        } else {
            f2 = this.s;
        }
        canvas.drawArc(rectF, f2, f4, false, this.e);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int min = Math.min(View.getDefaultSize(getSuggestedMinimumWidth(), i), View.getDefaultSize(getSuggestedMinimumHeight(), i2));
        setMeasuredDimension(min, min);
        float f = this.h;
        float f2 = this.i;
        if (f <= f2) {
            f = f2;
        }
        float f3 = f / 2;
        float f4 = 0 + f3;
        float f5 = min - f3;
        this.c.set(f4, f4, f5, f5);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        i();
        h();
        invalidate();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        setBackgroundProgressBarColor(i);
    }

    public final void setBackgroundProgressBarColor(int i) {
        this.n = i;
        h();
        invalidate();
    }

    public final void setBackgroundProgressBarColorDirection(@NotNull GradientDirection gradientDirection) {
        cr3.f(gradientDirection, "value");
        this.q = gradientDirection;
        h();
        invalidate();
    }

    public final void setBackgroundProgressBarColorEnd(@Nullable Integer num) {
        this.p = num;
        h();
        invalidate();
    }

    public final void setBackgroundProgressBarColorStart(@Nullable Integer num) {
        this.f397o = num;
        h();
        invalidate();
    }

    public final void setBackgroundProgressBarWidth(float f) {
        float d = d(f);
        this.i = d;
        this.d.setStrokeWidth(d);
        requestLayout();
        invalidate();
    }

    public final void setIndeterminateMode(boolean z) {
        this.u = z;
        vu2 vu2Var = this.w;
        if (vu2Var != null) {
            vu2Var.invoke(Boolean.valueOf(z));
        }
        setProgressIndeterminateMode(0.0f);
        setProgressDirectionIndeterminateMode(ProgressDirection.TO_RIGHT);
        setStartAngleIndeterminateMode(270.0f);
        Handler handler = this.b;
        if (handler != null) {
            handler.removeCallbacks(this.A);
        }
        ValueAnimator valueAnimator = this.a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Handler handler2 = new Handler();
        this.b = handler2;
        if (this.u) {
            handler2.post(this.A);
        }
    }

    public final void setOnIndeterminateModeChangeListener(@Nullable vu2 vu2Var) {
        this.w = vu2Var;
    }

    public final void setOnProgressChangeListener(@Nullable vu2 vu2Var) {
        this.v = vu2Var;
    }

    public final void setProgress(float f) {
        float f2 = this.f;
        float f3 = this.g;
        if (f2 > f3) {
            f = f3;
        }
        this.f = f;
        vu2 vu2Var = this.v;
        if (vu2Var != null) {
            vu2Var.invoke(Float.valueOf(f));
        }
        invalidate();
    }

    public final void setProgressBarColor(int i) {
        this.j = i;
        i();
        invalidate();
    }

    public final void setProgressBarColorDirection(@NotNull GradientDirection gradientDirection) {
        cr3.f(gradientDirection, "value");
        this.m = gradientDirection;
        i();
        invalidate();
    }

    public final void setProgressBarColorEnd(@Nullable Integer num) {
        this.l = num;
        i();
        invalidate();
    }

    public final void setProgressBarColorStart(@Nullable Integer num) {
        this.k = num;
        i();
        invalidate();
    }

    public final void setProgressBarWidth(float f) {
        float d = d(f);
        this.h = d;
        this.e.setStrokeWidth(d);
        requestLayout();
        invalidate();
    }

    public final void setProgressDirection(@NotNull ProgressDirection progressDirection) {
        cr3.f(progressDirection, "value");
        this.t = progressDirection;
        invalidate();
    }

    public final void setProgressMax(float f) {
        if (this.g < 0.0f) {
            f = 100.0f;
        }
        this.g = f;
        invalidate();
    }

    @JvmOverloads
    public final void setProgressWithAnimation(float f) {
        setProgressWithAnimation$default(this, f, null, null, null, 14, null);
    }

    public final void setRoundBorder(boolean z) {
        Paint.Cap cap;
        this.r = z;
        Paint paint = this.e;
        if (z) {
            cap = Paint.Cap.ROUND;
        } else {
            cap = Paint.Cap.BUTT;
        }
        paint.setStrokeCap(cap);
        invalidate();
    }

    public final void setStartAngle(float f) {
        int i;
        float f2 = f + 270.0f;
        while (true) {
            i = (f2 > 360.0f ? 1 : (f2 == 360.0f ? 0 : -1));
            if (i <= 0) {
                break;
            }
            f2 -= 360;
        }
        if (f2 < 0.0f) {
            f2 = 0.0f;
        } else if (i > 0) {
            f2 = 360.0f;
        }
        this.s = f2;
        invalidate();
    }

    @JvmOverloads
    public final void setProgressWithAnimation(float f, @Nullable Long l) {
        setProgressWithAnimation$default(this, f, l, null, null, 12, null);
    }

    @JvmOverloads
    public final void setProgressWithAnimation(float f, @Nullable Long l, @Nullable TimeInterpolator timeInterpolator) {
        setProgressWithAnimation$default(this, f, l, timeInterpolator, null, 8, null);
    }

    @JvmOverloads
    public final void setProgressWithAnimation(float f, @Nullable Long l, @Nullable TimeInterpolator timeInterpolator, @Nullable Long l2) {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.a;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.a = ValueAnimator.ofFloat(this.u ? this.x : this.f, f);
        if (l != null) {
            long longValue = l.longValue();
            ValueAnimator valueAnimator3 = this.a;
            if (valueAnimator3 != null) {
                valueAnimator3.setDuration(longValue);
            }
        }
        if (timeInterpolator != null && (valueAnimator = this.a) != null) {
            valueAnimator.setInterpolator(timeInterpolator);
        }
        if (l2 != null) {
            long longValue2 = l2.longValue();
            ValueAnimator valueAnimator4 = this.a;
            if (valueAnimator4 != null) {
                valueAnimator4.setStartDelay(longValue2);
            }
        }
        ValueAnimator valueAnimator5 = this.a;
        if (valueAnimator5 != null) {
            valueAnimator5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.zo0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator6) {
                    CircularProgressBar.m(CircularProgressBar.this, valueAnimator6);
                }
            });
        }
        ValueAnimator valueAnimator6 = this.a;
        if (valueAnimator6 != null) {
            valueAnimator6.start();
        }
    }
}
