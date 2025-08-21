package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.e;
import androidx.constraintlayout.core.widgets.i;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R$styleable;
import androidx.constraintlayout.widget.VirtualLayout;
import androidx.constraintlayout.widget.a;
import o.u23;
/* loaded from: classes.dex */
public class Flow extends VirtualLayout {
    public e l;

    public Flow(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    public void k(AttributeSet attributeSet) {
        super.k(attributeSet);
        this.l = new e();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == R$styleable.ConstraintLayout_Layout_android_orientation) {
                    this.l.z2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_android_padding) {
                    this.l.F1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingStart) {
                    this.l.K1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingEnd) {
                    this.l.H1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingLeft) {
                    this.l.I1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingTop) {
                    this.l.L1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingRight) {
                    this.l.J1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingBottom) {
                    this.l.G1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_wrapMode) {
                    this.l.E2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_horizontalStyle) {
                    this.l.t2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_verticalStyle) {
                    this.l.D2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_firstHorizontalStyle) {
                    this.l.n2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_lastHorizontalStyle) {
                    this.l.v2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_firstVerticalStyle) {
                    this.l.p2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_lastVerticalStyle) {
                    this.l.x2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_horizontalBias) {
                    this.l.r2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_firstHorizontalBias) {
                    this.l.m2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_lastHorizontalBias) {
                    this.l.u2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_firstVerticalBias) {
                    this.l.o2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_lastVerticalBias) {
                    this.l.w2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_verticalBias) {
                    this.l.B2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_horizontalAlign) {
                    this.l.q2(obtainStyledAttributes.getInt(index, 2));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_verticalAlign) {
                    this.l.A2(obtainStyledAttributes.getInt(index, 2));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_horizontalGap) {
                    this.l.s2(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_verticalGap) {
                    this.l.C2(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_maxElementsWrap) {
                    this.l.y2(obtainStyledAttributes.getInt(index, -1));
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.d = this.l;
        s();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void l(a.C0008a c0008a, u23 u23Var, ConstraintLayout.b bVar, SparseArray sparseArray) {
        super.l(c0008a, u23Var, bVar, sparseArray);
        if (u23Var instanceof e) {
            e eVar = (e) u23Var;
            int i = bVar.Y;
            if (i != -1) {
                eVar.z2(i);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void m(ConstraintWidget constraintWidget, boolean z) {
        this.l.q1(z);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onMeasure(int i, int i2) {
        t(this.l, i, i2);
    }

    public void setFirstHorizontalBias(float f) {
        this.l.m2(f);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i) {
        this.l.n2(i);
        requestLayout();
    }

    public void setFirstVerticalBias(float f) {
        this.l.o2(f);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i) {
        this.l.p2(i);
        requestLayout();
    }

    public void setHorizontalAlign(int i) {
        this.l.q2(i);
        requestLayout();
    }

    public void setHorizontalBias(float f) {
        this.l.r2(f);
        requestLayout();
    }

    public void setHorizontalGap(int i) {
        this.l.s2(i);
        requestLayout();
    }

    public void setHorizontalStyle(int i) {
        this.l.t2(i);
        requestLayout();
    }

    public void setLastHorizontalBias(float f) {
        this.l.u2(f);
        requestLayout();
    }

    public void setLastHorizontalStyle(int i) {
        this.l.v2(i);
        requestLayout();
    }

    public void setLastVerticalBias(float f) {
        this.l.w2(f);
        requestLayout();
    }

    public void setLastVerticalStyle(int i) {
        this.l.x2(i);
        requestLayout();
    }

    public void setMaxElementsWrap(int i) {
        this.l.y2(i);
        requestLayout();
    }

    public void setOrientation(int i) {
        this.l.z2(i);
        requestLayout();
    }

    public void setPadding(int i) {
        this.l.F1(i);
        requestLayout();
    }

    public void setPaddingBottom(int i) {
        this.l.G1(i);
        requestLayout();
    }

    public void setPaddingLeft(int i) {
        this.l.I1(i);
        requestLayout();
    }

    public void setPaddingRight(int i) {
        this.l.J1(i);
        requestLayout();
    }

    public void setPaddingTop(int i) {
        this.l.L1(i);
        requestLayout();
    }

    public void setVerticalAlign(int i) {
        this.l.A2(i);
        requestLayout();
    }

    public void setVerticalBias(float f) {
        this.l.B2(f);
        requestLayout();
    }

    public void setVerticalGap(int i) {
        this.l.C2(i);
        requestLayout();
    }

    public void setVerticalStyle(int i) {
        this.l.D2(i);
        requestLayout();
    }

    public void setWrapMode(int i) {
        this.l.E2(i);
        requestLayout();
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    public void t(i iVar, int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (iVar != null) {
            iVar.z1(mode, size, mode2, size2);
            setMeasuredDimension(iVar.u1(), iVar.t1());
            return;
        }
        setMeasuredDimension(0, 0);
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Flow(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
