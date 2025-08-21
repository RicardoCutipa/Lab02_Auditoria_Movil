package com.snaptube.premium.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.player_guide.c;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.fw6;
import o.i14;
import o.tu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001dR)\u0010%\u001a\u0010\u0012\f\u0012\n  *\u0004\u0018\u00010\u00000\u00000\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0016\u0010(\u001a\u0004\u0018\u00010\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/snaptube/premium/views/NestedBottomSheetHost;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/MotionEvent;", "e", "", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "", "direction", "canScrollVertically", "(I)Z", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lo/fw6;", "a", "(Landroid/view/View;)Lo/fw6;", "Lo/dd8;", "b", "(Landroid/view/MotionEvent;)V", "I", "touchSlop", "", "F", "initialY", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "kotlin.jvm.PlatformType", c.a, "Lo/i14;", "getBehavior", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "behavior", "getChild", "()Landroid/view/View;", "child", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nNestedBottomSheetHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NestedBottomSheetHost.kt\ncom/snaptube/premium/views/NestedBottomSheetHost\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,108:1\n260#2:109\n*S KotlinDebug\n*F\n+ 1 NestedBottomSheetHost.kt\ncom/snaptube/premium/views/NestedBottomSheetHost\n*L\n74#1:109\n*E\n"})
/* loaded from: classes4.dex */
public final class NestedBottomSheetHost extends FrameLayout {
    public int a;
    public float b;
    public final i14 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedBottomSheetHost(@NotNull Context context) {
        super(context);
        cr3.f(context, "context");
        this.c = b.b(new tu2() { // from class: com.snaptube.premium.views.NestedBottomSheetHost$behavior$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final BottomSheetBehavior<NestedBottomSheetHost> invoke() {
                return BottomSheetBehavior.c0(NestedBottomSheetHost.this);
            }
        });
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    private final BottomSheetBehavior<NestedBottomSheetHost> getBehavior() {
        return (BottomSheetBehavior) this.c.getValue();
    }

    private final View getChild() {
        fw6 a = a(this);
        if (a instanceof View) {
            return (View) a;
        }
        return null;
    }

    public final fw6 a(View view) {
        if (view instanceof fw6) {
            return (fw6) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() > 0) {
                View childAt = viewGroup.getChildAt(0);
                cr3.e(childAt, "view.getChildAt(i)");
                return a(childAt);
            }
            return null;
        }
        return null;
    }

    public final void b(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.b = motionEvent.getY();
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (motionEvent.getAction() == 2) {
            float y = motionEvent.getY() - this.b;
            if (Math.abs(y) > this.a) {
                View child = getChild();
                if (child != null && child.canScrollVertically((int) y)) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                } else if (y < 0.0f && getBehavior().g0() == 4) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                } else if (getBehavior().g0() == 1) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
        }
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        if (getVisibility() != 0 || i >= 0 || getBehavior().g0() >= 4) {
            if (getBehavior().g0() == 4 && i > 0) {
                return true;
            }
            return super.canScrollVertically(i);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        cr3.f(motionEvent, "e");
        b(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedBottomSheetHost(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        this.c = b.b(new tu2() { // from class: com.snaptube.premium.views.NestedBottomSheetHost$behavior$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final BottomSheetBehavior<NestedBottomSheetHost> invoke() {
                return BottomSheetBehavior.c0(NestedBottomSheetHost.this);
            }
        });
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }
}
