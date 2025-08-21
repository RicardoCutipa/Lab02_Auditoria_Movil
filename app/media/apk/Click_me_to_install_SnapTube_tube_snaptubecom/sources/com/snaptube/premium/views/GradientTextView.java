package com.snaptube.premium.views;

import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import androidx.appcompat.widget.DyAppCompatTextView;
import com.mbridge.msdk.c.h;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R$styleable;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.mozilla.javascript.Context;
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0001$B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/snaptube/premium/views/GradientTextView;", "Landroidx/appcompat/widget/DyAppCompatTextView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "attributeSet", "Lo/dd8;", f.c, "", "colors", "setGradientColor", "([I)V", "w", h.a, "oldw", "oldh", "onSizeChanged", "(IIII)V", "g", "(II)V", "d", "(II)[I", "a", "[I", "mColors", "Lcom/snaptube/premium/views/GradientTextView$DIRECTION;", "b", "Lcom/snaptube/premium/views/GradientTextView$DIRECTION;", "mDIRECTION", "DIRECTION", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public class GradientTextView extends DyAppCompatTextView {
    public int[] a;
    public DIRECTION b;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/snaptube/premium/views/GradientTextView$DIRECTION;", "", "angle", "", "(Ljava/lang/String;II)V", "getAngle", "()I", "setAngle", "(I)V", "LEFT", "TOP", "RIGHT", "BOTTOM", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public enum DIRECTION {
        LEFT(0),
        TOP(90),
        RIGHT(Context.VERSION_1_8),
        BOTTOM(270);
        
        private int angle;

        DIRECTION(int i) {
            this.angle = i;
        }

        public final int getAngle() {
            return this.angle;
        }

        public final void setAngle(int i) {
            this.angle = i;
        }
    }

    /* loaded from: classes4.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[DIRECTION.values().length];
            try {
                iArr[DIRECTION.BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DIRECTION.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DIRECTION.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DIRECTION.RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GradientTextView(@NotNull android.content.Context context) {
        super(context, null, 0, 6, null);
        cr3.f(context, "context");
        this.b = DIRECTION.LEFT;
        f(context, null);
    }

    private final void f(android.content.Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.GradientTextView);
        cr3.e(obtainStyledAttributes, "context.obtainStyledAttr…yleable.GradientTextView)");
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            this.a = getResources().getIntArray(resourceId);
        }
        if (obtainStyledAttributes.hasValue(1)) {
            this.b = DIRECTION.values()[obtainStyledAttributes.getInt(1, 0)];
        }
        obtainStyledAttributes.recycle();
    }

    public final int[] d(int i, int i2) {
        int i3;
        int[] iArr;
        DIRECTION direction = this.b;
        if (direction != null) {
            if (direction == null) {
                i3 = -1;
            } else {
                i3 = a.a[direction.ordinal()];
            }
            if (i3 == 1) {
                iArr = new int[]{0, i2, 0, 0};
            } else if (i3 == 2) {
                return new int[]{0, 0, i, 0};
            } else {
                if (i3 != 3) {
                    return i3 != 4 ? new int[]{i, 0, 0, 0} : new int[]{i, 0, 0, 0};
                }
                iArr = new int[]{0, 0, 0, i2};
            }
            return iArr;
        }
        return new int[]{0, 0, 0, 0};
    }

    public final void g(int i, int i2) {
        int[] iArr = this.a;
        if (iArr != null) {
            int[] d = d(i, i2);
            getPaint().setShader(new LinearGradient(d[0], d[1], d[2], d[3], iArr, (float[]) null, Shader.TileMode.CLAMP));
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        g(i, i2);
    }

    public final void setGradientColor(@NotNull int[] iArr) {
        cr3.f(iArr, "colors");
        this.a = iArr;
        g(getMeasuredWidth(), getMeasuredHeight());
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GradientTextView(@NotNull android.content.Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet, 0, 4, null);
        cr3.f(context, "context");
        cr3.f(attributeSet, "attrs");
        this.b = DIRECTION.LEFT;
        f(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GradientTextView(@NotNull android.content.Context context, @NotNull AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
        cr3.f(attributeSet, "attrs");
        this.b = DIRECTION.LEFT;
        f(context, attributeSet);
    }
}
