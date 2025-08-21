package com.snaptube.mixed_list.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import com.snaptube.player_guide.c;
import kotlin.Metadata;
import kotlin.b;
import o.i14;
import o.nf1;
import o.tu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0015\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/snaptube/mixed_list/widget/StaggeredAspectRatioLayout;", "Lcom/snaptube/mixed_list/widget/FixedAspectRatioFrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "widthMeasureSpec", "heightMeasureSpec", "Lo/dd8;", "onMeasure", "(II)V", c.a, "Lo/i14;", "getMAdjustHeight", "()I", "mAdjustHeight", "d", "a", "mixed_list_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class StaggeredAspectRatioLayout extends FixedAspectRatioFrameLayout {
    public static final a d = new a(null);
    public final i14 c;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public StaggeredAspectRatioLayout(@Nullable Context context) {
        super(context);
        this.c = b.b(new tu2() { // from class: com.snaptube.mixed_list.widget.StaggeredAspectRatioLayout$mAdjustHeight$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf((int) TypedValue.applyDimension(1, 176.0f, StaggeredAspectRatioLayout.this.getResources().getDisplayMetrics()));
            }
        });
    }

    private final int getMAdjustHeight() {
        return ((Number) this.c.getValue()).intValue();
    }

    @Override // com.snaptube.mixed_list.widget.FixedAspectRatioFrameLayout, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getMeasuredHeight() <= getMeasuredWidth() && getMeasuredHeight() < getMAdjustHeight()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMAdjustHeight(), 1073741824));
        }
    }

    public StaggeredAspectRatioLayout(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = b.b(new tu2() { // from class: com.snaptube.mixed_list.widget.StaggeredAspectRatioLayout$mAdjustHeight$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf((int) TypedValue.applyDimension(1, 176.0f, StaggeredAspectRatioLayout.this.getResources().getDisplayMetrics()));
            }
        });
    }

    public StaggeredAspectRatioLayout(@Nullable Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = b.b(new tu2() { // from class: com.snaptube.mixed_list.widget.StaggeredAspectRatioLayout$mAdjustHeight$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf((int) TypedValue.applyDimension(1, 176.0f, StaggeredAspectRatioLayout.this.getResources().getDisplayMetrics()));
            }
        });
    }
}
