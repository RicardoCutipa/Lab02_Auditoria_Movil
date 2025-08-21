package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.view.ViewCompat;
import com.google.android.material.R$id;
import java.util.Calendar;
import o.cv8;
import o.e3;
import o.hg0;
import o.ql5;
import o.xh8;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class MaterialCalendarGridView extends GridView {
    public final Calendar a;
    public final boolean b;

    /* loaded from: classes2.dex */
    public class a extends androidx.core.view.a {
        public a() {
        }

        @Override // androidx.core.view.a
        public void g(View view, e3 e3Var) {
            super.g(view, e3Var);
            e3Var.g0(null);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static int c(View view) {
        return view.getLeft() + (view.getWidth() / 2);
    }

    public static boolean d(Long l, Long l2, Long l3, Long l4) {
        if (l == null || l2 == null || l3 == null || l4 == null || l3.longValue() > l2.longValue() || l4.longValue() < l.longValue()) {
            return true;
        }
        return false;
    }

    public final void a(int i, Rect rect) {
        if (i == 33) {
            setSelection(getAdapter2().k());
        } else if (i == 130) {
            setSelection(getAdapter2().d());
        } else {
            super.onFocusChanged(true, i, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    /* renamed from: b */
    public b getAdapter2() {
        return (b) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter2().notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int a2;
        int c;
        int a3;
        int c2;
        int i;
        int i2;
        int i3;
        int i4;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        b adapter2 = getAdapter2();
        DateSelector dateSelector = adapter2.b;
        hg0 hg0Var = adapter2.d;
        Long item = adapter2.getItem(adapter2.d());
        Long item2 = adapter2.getItem(adapter2.k());
        for (ql5 ql5Var : dateSelector.Z()) {
            Object obj = ql5Var.a;
            if (obj != null) {
                if (ql5Var.b != null) {
                    Long l = (Long) obj;
                    long longValue = l.longValue();
                    Long l2 = (Long) ql5Var.b;
                    long longValue2 = l2.longValue();
                    if (!d(item, item2, l, l2)) {
                        boolean h = cv8.h(this);
                        if (longValue < item.longValue()) {
                            a2 = adapter2.d();
                            if (adapter2.h(a2)) {
                                c = 0;
                            } else if (!h) {
                                c = materialCalendarGridView.getChildAt(a2 - 1).getRight();
                            } else {
                                c = materialCalendarGridView.getChildAt(a2 - 1).getLeft();
                            }
                        } else {
                            materialCalendarGridView.a.setTimeInMillis(longValue);
                            a2 = adapter2.a(materialCalendarGridView.a.get(5));
                            c = c(materialCalendarGridView.getChildAt(a2));
                        }
                        if (longValue2 > item2.longValue()) {
                            a3 = Math.min(adapter2.k(), getChildCount() - 1);
                            if (adapter2.i(a3)) {
                                c2 = getWidth();
                            } else if (!h) {
                                c2 = materialCalendarGridView.getChildAt(a3).getRight();
                            } else {
                                c2 = materialCalendarGridView.getChildAt(a3).getLeft();
                            }
                        } else {
                            materialCalendarGridView.a.setTimeInMillis(longValue2);
                            a3 = adapter2.a(materialCalendarGridView.a.get(5));
                            c2 = c(materialCalendarGridView.getChildAt(a3));
                        }
                        int itemId = (int) adapter2.getItemId(a2);
                        int itemId2 = (int) adapter2.getItemId(a3);
                        while (itemId <= itemId2) {
                            int numColumns = getNumColumns() * itemId;
                            int numColumns2 = (getNumColumns() + numColumns) - 1;
                            View childAt = materialCalendarGridView.getChildAt(numColumns);
                            int top = childAt.getTop() + hg0Var.a.c();
                            int bottom = childAt.getBottom() - hg0Var.a.b();
                            if (!h) {
                                if (numColumns > a2) {
                                    i4 = 0;
                                } else {
                                    i4 = c;
                                }
                                if (a3 > numColumns2) {
                                    i3 = getWidth();
                                } else {
                                    i3 = c2;
                                }
                            } else {
                                if (a3 > numColumns2) {
                                    i = 0;
                                } else {
                                    i = c2;
                                }
                                if (numColumns > a2) {
                                    i2 = getWidth();
                                } else {
                                    i2 = c;
                                }
                                int i5 = i;
                                i3 = i2;
                                i4 = i5;
                            }
                            canvas.drawRect(i4, top, i3, bottom, hg0Var.h);
                            itemId++;
                            materialCalendarGridView = this;
                            adapter2 = adapter2;
                        }
                    }
                }
            }
            materialCalendarGridView = this;
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        if (z) {
            a(i, rect);
        } else {
            super.onFocusChanged(false, i, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!super.onKeyDown(i, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= getAdapter2().d()) {
            return true;
        }
        if (19 != i) {
            return false;
        }
        setSelection(getAdapter2().d());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.b) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ViewCompat.MEASURED_SIZE_MASK, Integer.MIN_VALUE));
            getLayoutParams().height = getMeasuredHeight();
            return;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i) {
        if (i < getAdapter2().d()) {
            super.setSelection(getAdapter2().d());
        } else {
            super.setSelection(i);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = xh8.q();
        if (MaterialDatePicker.P2(getContext())) {
            setNextFocusLeftId(R$id.cancel_button);
            setNextFocusRightId(R$id.confirm_button);
        }
        this.b = MaterialDatePicker.Q2(getContext());
        ViewCompat.setAccessibilityDelegate(this, new a());
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (listAdapter instanceof b) {
            super.setAdapter(listAdapter);
            return;
        }
        throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), b.class.getCanonicalName()));
    }
}
