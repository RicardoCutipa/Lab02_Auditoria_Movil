package com.snaptube.mixed_list;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.player_guide.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.tb6;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001:\u0001#B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u0018J\u001b\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001d\u0010 J\u0019\u0010!\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0014¢\u0006\u0004\b!\u0010\"R\u0016\u0010%\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010$R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\n0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010)R\u0016\u0010.\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010$¨\u0006/"}, d2 = {"Lcom/snaptube/mixed_list/WidthFixedLayout;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "changed", "", "l", "t", CampaignEx.JSON_KEY_AD_R, "b", "Lo/dd8;", "onLayout", "(ZIIII)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "childSpacing", "setChildSpacing", "(I)V", "rowSpacing", "setRowSpacing", "Landroid/view/ViewGroup$LayoutParams;", TtmlNode.TAG_P, "generateLayoutParams", "(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;", "attrs", "(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;", "checkLayoutParams", "(Landroid/view/ViewGroup$LayoutParams;)Z", "a", "I", "mChildSpacing", "mRowSpacing", "", c.a, "Ljava/util/List;", "itemLineWidth", "d", "itemLineNum", "e", "mRowTotalCount", "mixed_list_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public class WidthFixedLayout extends ViewGroup {
    public int a;
    public int b;
    public final List c;
    public final List d;
    public int e;

    /* loaded from: classes3.dex */
    public static final class a extends ViewGroup.MarginLayoutParams {
        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidthFixedLayout(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        cr3.f(attributeSet, "attributeSet");
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int measuredWidth = (getMeasuredWidth() - getPaddingRight()) - paddingLeft;
        int i8 = this.e;
        int i9 = 0;
        int i10 = 0;
        while (i9 < i8) {
            int intValue = ((Number) this.d.get(i9)).intValue();
            int intValue2 = ((measuredWidth - ((Number) this.c.get(i9)).intValue()) / 2) + paddingLeft;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            while (i11 < intValue) {
                int i14 = i10 + 1;
                View childAt = getChildAt(i10);
                if (childAt.getVisibility() == 8) {
                    i5 = paddingLeft;
                    i6 = measuredWidth;
                } else {
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    i5 = paddingLeft;
                    cr3.d(layoutParams, "null cannot be cast to non-null type com.snaptube.mixed_list.WidthFixedLayout.WidthFixedLayoutParams");
                    a aVar = (a) layoutParams;
                    if (aVar instanceof ViewGroup.MarginLayoutParams) {
                        int i15 = ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
                        int i16 = ((ViewGroup.MarginLayoutParams) aVar).topMargin;
                        int i17 = ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
                        i6 = measuredWidth;
                        if (intValue > 1 && i11 == 0) {
                            i13 = i16 + i17;
                        }
                        i7 = i15;
                    } else {
                        i6 = measuredWidth;
                        i7 = 0;
                    }
                    childAt.layout(intValue2, paddingTop, intValue2 + measuredWidth2, paddingTop + measuredHeight);
                    if (i12 < measuredHeight) {
                        i12 = measuredHeight;
                    }
                    intValue2 += measuredWidth2 + this.a + i7;
                }
                i11++;
                paddingLeft = i5;
                measuredWidth = i6;
                i10 = i14;
            }
            paddingTop += i12 + this.b + i13;
            i9++;
            paddingLeft = paddingLeft;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        String str;
        int i3;
        int i4;
        View view;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        super.onMeasure(i, i2);
        this.d.clear();
        this.c.clear();
        this.e = 0;
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int childCount = getChildCount();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (true) {
            str = "null cannot be cast to non-null type com.snaptube.mixed_list.WidthFixedLayout.WidthFixedLayoutParams";
            if (i13 >= childCount) {
                break;
            }
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() == 8) {
                i7 = i13;
            } else {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                cr3.d(layoutParams, "null cannot be cast to non-null type com.snaptube.mixed_list.WidthFixedLayout.WidthFixedLayoutParams");
                a aVar = (a) layoutParams;
                if (aVar instanceof ViewGroup.MarginLayoutParams) {
                    i5 = i11;
                    i6 = i12;
                    i7 = i13;
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                    int i20 = ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
                    int i21 = ((ViewGroup.MarginLayoutParams) aVar).topMargin;
                    i10 = ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
                    i9 = i21;
                    i8 = i20;
                    view = childAt;
                } else {
                    view = childAt;
                    i5 = i11;
                    i6 = i12;
                    i7 = i13;
                    measureChild(view, i, i2);
                    i8 = 0;
                    i9 = 0;
                    i10 = 0;
                }
                int measuredWidth = view.getMeasuredWidth() + this.a + i8;
                int measuredHeight = view.getMeasuredHeight() + this.b + i10 + i9;
                i16 += measuredWidth;
                int i22 = i6;
                int c = tb6.c(i22, measuredWidth) + i22;
                int i23 = i17 + measuredWidth;
                if (i23 > paddingLeft) {
                    this.c.add(Integer.valueOf(((i16 - measuredWidth) - this.a) - i8));
                    i18++;
                    i11 = i5 + measuredHeight;
                    this.d.add(Integer.valueOf(i19));
                    i15 += i19;
                    i16 = measuredWidth;
                    i17 = i16;
                    i14 = i7;
                    i19 = 1;
                    i12 = c;
                } else {
                    i19++;
                    i12 = c;
                    i17 = i23;
                    i11 = Math.max(i5, measuredHeight);
                }
            }
            i13 = i7 + 1;
        }
        int i24 = i11;
        int i25 = i12;
        int i26 = i14;
        int i27 = 0;
        int i28 = 0;
        while (i26 < childCount) {
            View childAt2 = getChildAt(i26);
            ViewGroup.LayoutParams layoutParams2 = childAt2.getLayoutParams();
            cr3.d(layoutParams2, str);
            a aVar2 = (a) layoutParams2;
            String str2 = str;
            if (aVar2 instanceof ViewGroup.MarginLayoutParams) {
                i4 = ((ViewGroup.MarginLayoutParams) aVar2).rightMargin;
                i3 = i4;
            } else {
                i3 = i28;
                i4 = 0;
            }
            i27 += childAt2.getMeasuredWidth() + this.a + i4;
            i26++;
            i28 = i3;
            str = str2;
        }
        int i29 = childCount - i15;
        int i30 = this.a;
        if (i30 != 0) {
            i28 = i30;
        }
        this.c.add(Integer.valueOf(i27 - i28));
        this.d.add(Integer.valueOf(i29));
        this.e = i18 + 1;
        int c2 = tb6.c(i25, getSuggestedMinimumWidth()) + getPaddingRight() + getPaddingLeft();
        int c3 = tb6.c(i24, getSuggestedMinimumHeight()) + getPaddingTop() + getPaddingBottom();
        if (mode != 1073741824) {
            size = c2;
        }
        if (mode2 != 1073741824) {
            size2 = c3;
        }
        setMeasuredDimension(View.resolveSize(size, i), View.resolveSize(size2, i2));
    }

    public final void setChildSpacing(int i) {
        this.a = i;
        requestLayout();
    }

    public final void setRowSpacing(int i) {
        this.b = i;
        requestLayout();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }
}
