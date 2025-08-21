package o;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import o.jw1;
/* loaded from: classes.dex */
public class in7 extends jw1 {
    private a m;
    private boolean n;

    /* loaded from: classes.dex */
    public static class a extends jw1.d {
        int[][] J;

        public a(a aVar, in7 in7Var, Resources resources) {
            super(aVar, in7Var, resources);
            if (aVar != null) {
                this.J = aVar.J;
            } else {
                this.J = new int[f()];
            }
        }

        public int A(int[] iArr, Drawable drawable) {
            int a = a(drawable);
            this.J[a] = iArr;
            return a;
        }

        public int B(int[] iArr) {
            int[][] iArr2 = this.J;
            int h = h();
            for (int i = 0; i < h; i++) {
                if (StateSet.stateSetMatches(iArr2[i], iArr)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new in7(this, null);
        }

        @Override // o.jw1.d
        public void o(int i, int i2) {
            super.o(i, i2);
            int[][] iArr = new int[i2];
            System.arraycopy(this.J, 0, iArr, 0, i);
            this.J = iArr;
        }

        @Override // o.jw1.d
        public void s() {
            int[] iArr;
            int[][] iArr2 = this.J;
            int[][] iArr3 = new int[iArr2.length];
            for (int length = iArr2.length - 1; length >= 0; length--) {
                int[] iArr4 = this.J[length];
                if (iArr4 != null) {
                    iArr = (int[]) iArr4.clone();
                } else {
                    iArr = null;
                }
                iArr3[length] = iArr;
            }
            this.J = iArr3;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            return new in7(this, resources);
        }
    }

    public in7() {
        this(null, null);
    }

    @Override // o.jw1, android.graphics.drawable.Drawable
    @RequiresApi(21)
    public void applyTheme(@NonNull Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    @Override // o.jw1
    public void h(@NonNull jw1.d dVar) {
        super.h(dVar);
        if (dVar instanceof a) {
            this.m = (a) dVar;
        }
    }

    @Override // o.jw1, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // o.jw1
    /* renamed from: j */
    public a b() {
        return new a(this.m, this, null);
    }

    public int[] k(AttributeSet attributeSet) {
        int attributeCount = attributeSet.getAttributeCount();
        int[] iArr = new int[attributeCount];
        int i = 0;
        for (int i2 = 0; i2 < attributeCount; i2++) {
            int attributeNameResource = attributeSet.getAttributeNameResource(i2);
            if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                int i3 = i + 1;
                if (!attributeSet.getAttributeBooleanValue(i2, false)) {
                    attributeNameResource = -attributeNameResource;
                }
                iArr[i] = attributeNameResource;
                i = i3;
            }
        }
        return StateSet.trimStateSet(iArr, i);
    }

    @Override // o.jw1, android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        if (!this.n && super.mutate() == this) {
            this.m.s();
            this.n = true;
        }
        return this;
    }

    @Override // o.jw1, android.graphics.drawable.Drawable
    public boolean onStateChange(@NonNull int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        int B = this.m.B(iArr);
        if (B < 0) {
            B = this.m.B(StateSet.WILD_CARD);
        }
        if (!g(B) && !onStateChange) {
            return false;
        }
        return true;
    }

    public in7(a aVar, Resources resources) {
        h(new a(aVar, this, resources));
        onStateChange(getState());
    }

    public in7(@Nullable a aVar) {
        if (aVar != null) {
            h(aVar);
        }
    }
}
