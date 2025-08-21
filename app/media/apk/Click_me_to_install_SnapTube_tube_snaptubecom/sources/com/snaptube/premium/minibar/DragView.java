package com.snaptube.premium.minibar;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.c.h;
import com.snaptube.player_guide.f;
import com.snaptube.premium.minibar.DragView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import o.bw1;
import o.cr3;
import o.nf1;
import o.tu2;
import o.wv6;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0016\u0010\u0016\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u000fR$\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u000fR*\u0010&\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010.\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, d2 = {"Lcom/snaptube/premium/minibar/DragView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "", "a", "I", "lastX", "b", "lastY", com.snaptube.player_guide.c.a, "screenWidth", "d", "screenHeight", "<set-?>", "e", "Z", "isDragging", "()Z", f.c, "touchSlop", "Lkotlin/Function0;", "Lo/dd8;", "g", "Lo/tu2;", "getLongTouchListener", "()Lo/tu2;", "setLongTouchListener", "(Lo/tu2;)V", "longTouchListener", "Lo/bw1;", h.a, "Lo/bw1;", "getOnDragListener", "()Lo/bw1;", "setOnDragListener", "(Lo/bw1;)V", "onDragListener", "Landroid/os/Handler;", "i", "Landroid/os/Handler;", "longClickHandler", "Ljava/lang/Runnable;", "j", "Ljava/lang/Runnable;", "longClickRunnable", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public class DragView extends FrameLayout {
    public int a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public int f;
    public tu2 g;
    public bw1 h;
    public final Handler i;
    public final Runnable j;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DragView(@NotNull Context context) {
        this(context, null, 2, null);
        cr3.f(context, "context");
    }

    public static final void b(DragView dragView) {
        cr3.f(dragView, "this$0");
        tu2 tu2Var = dragView.g;
        if (tu2Var != null) {
            tu2Var.invoke();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        cr3.f(motionEvent, NotificationCompat.CATEGORY_EVENT);
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    this.i.removeCallbacks(this.j);
                } else {
                    int i = rawX - this.a;
                    int i2 = rawY - this.b;
                    this.a = rawX;
                    this.b = rawY;
                    if (Math.abs(i) > this.f || (Math.abs(i2) > this.f && this.g != null)) {
                        this.i.removeCallbacks(this.j);
                    }
                    bw1 bw1Var = this.h;
                    if (bw1Var != null) {
                        if (!this.e && (Math.abs(i) > 5 || Math.abs(i2) > 5)) {
                            this.e = true;
                            this.i.removeCallbacks(this.j);
                            bw1Var.b(i, i2, getWidth(), this.c);
                        }
                        if (this.e) {
                            bw1Var.a(i, i2, getWidth(), this.c);
                            return true;
                        }
                    }
                }
            } else {
                if (this.g != null) {
                    this.i.removeCallbacks(this.j);
                }
                if (this.e) {
                    bw1 bw1Var2 = this.h;
                    if (bw1Var2 != null) {
                        bw1Var2.c(getWidth(), this.c);
                    }
                    this.e = false;
                    return true;
                }
            }
        } else {
            this.a = rawX;
            this.b = rawY;
            if (this.g != null) {
                this.i.postDelayed(this.j, ViewConfiguration.getLongPressTimeout());
            }
            if (!super.dispatchTouchEvent(motionEvent)) {
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Nullable
    public final tu2 getLongTouchListener() {
        return this.g;
    }

    @Nullable
    public final bw1 getOnDragListener() {
        return this.h;
    }

    public final void setLongTouchListener(@Nullable tu2 tu2Var) {
        this.g = tu2Var;
    }

    public final void setOnDragListener(@Nullable bw1 bw1Var) {
        this.h = bw1Var;
    }

    public /* synthetic */ DragView(Context context, AttributeSet attributeSet, int i, nf1 nf1Var) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DragView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        this.i = new Handler(Looper.getMainLooper());
        this.j = new Runnable() { // from class: o.cw1
            @Override // java.lang.Runnable
            public final void run() {
                DragView.b(DragView.this);
            }
        };
        Pair e = wv6.e(getContext());
        Object obj = e.first;
        cr3.e(obj, "screenParams.first");
        this.c = ((Number) obj).intValue();
        Object obj2 = e.second;
        cr3.e(obj2, "screenParams.second");
        this.d = ((Number) obj2).intValue();
        this.f = ViewConfiguration.get(context).getScaledTouchSlop();
    }
}
