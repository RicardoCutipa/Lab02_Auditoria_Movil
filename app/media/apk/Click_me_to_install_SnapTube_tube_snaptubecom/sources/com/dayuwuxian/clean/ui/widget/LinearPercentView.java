package com.dayuwuxian.clean.ui.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import com.mbridge.msdk.c.h;
import com.snaptube.player_guide.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u0019B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0014\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\n\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR\u0016\u0010\u000b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001bR\u001e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/dayuwuxian/clean/ui/widget/LinearPercentView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "w", h.a, "oldw", "oldh", "Lo/dd8;", "onSizeChanged", "(IIII)V", "", "Lcom/dayuwuxian/clean/ui/widget/LinearPercentView$a;", "array", "setItemResources", "([Lcom/dayuwuxian/clean/ui/widget/LinearPercentView$a;)V", "Landroid/graphics/drawable/Drawable;", "b", "(II)Landroid/graphics/drawable/Drawable;", "a", "()V", "I", c.a, "[Lcom/dayuwuxian/clean/ui/widget/LinearPercentView$a;", "source", "clean_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nLinearPercentView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinearPercentView.kt\ncom/dayuwuxian/clean/ui/widget/LinearPercentView\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n11155#2:78\n11266#2,4:79\n37#3,2:83\n1#4:85\n*S KotlinDebug\n*F\n+ 1 LinearPercentView.kt\ncom/dayuwuxian/clean/ui/widget/LinearPercentView\n*L\n49#1:78\n49#1:79,4\n57#1:83,2\n*E\n"})
/* loaded from: classes2.dex */
public final class LinearPercentView extends View {
    public int a;
    public int b;
    public a[] c;

    /* loaded from: classes2.dex */
    public static final class a {
        public final int a;
        public final float b;

        public a(int i, float f) {
            this.a = i;
            this.b = f;
        }

        public final int a() {
            return this.a;
        }

        public final float b() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof a) {
                a aVar = (a) obj;
                return this.a == aVar.a && Float.compare(this.b, aVar.b) == 0;
            }
            return false;
        }

        public int hashCode() {
            return (this.a * 31) + Float.floatToIntBits(this.b);
        }

        public String toString() {
            int i = this.a;
            float f = this.b;
            return "PercentItem(color=" + i + ", percent=" + f + ")";
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LinearPercentView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        cr3.f(context, "context");
    }

    public final void a() {
        Drawable b = b(this.a, this.b);
        if (b != null) {
            setBackground(b);
        }
    }

    public final Drawable b(int i, int i2) {
        a[] aVarArr = this.c;
        if (aVarArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        float f = 0.0f;
        for (a aVar : aVarArr) {
            f += aVar.b();
            arrayList.add(Float.valueOf(f));
        }
        ArrayList arrayList2 = new ArrayList(aVarArr.length);
        int length = aVarArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            a aVar2 = aVarArr[i3];
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(aVar2.a());
            gradientDrawable.setSize((int) (i * ((Number) arrayList.get(i4)).floatValue()), i2);
            gradientDrawable.setCornerRadius((float) (i / 2.0d));
            arrayList2.add(gradientDrawable);
            i3++;
            i4++;
        }
        List u0 = CollectionsKt___CollectionsKt.u0(arrayList2);
        LayerDrawable layerDrawable = new LayerDrawable((Drawable[]) u0.toArray(new GradientDrawable[0]));
        int size = u0.size();
        for (int i5 = 0; i5 < size; i5++) {
            layerDrawable.setLayerInset(i5, 0, 0, i - layerDrawable.getDrawable(i5).getIntrinsicWidth(), 0);
        }
        return layerDrawable;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a = i;
        this.b = i2;
        a();
    }

    public final void setItemResources(@NotNull a[] aVarArr) {
        cr3.f(aVarArr, "array");
        this.c = aVarArr;
        a();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LinearPercentView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        cr3.f(context, "context");
    }

    public /* synthetic */ LinearPercentView(Context context, AttributeSet attributeSet, int i, int i2, nf1 nf1Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LinearPercentView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
    }
}
