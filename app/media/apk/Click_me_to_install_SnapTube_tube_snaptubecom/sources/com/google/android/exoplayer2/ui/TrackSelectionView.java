package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import o.ju;
import o.mi1;
import o.w68;
/* loaded from: classes2.dex */
public class TrackSelectionView extends LinearLayout {
    public final int a;
    public final LayoutInflater b;
    public final CheckedTextView c;
    public final CheckedTextView d;
    public final b e;
    public final SparseArray f;
    public boolean g;
    public boolean h;
    public w68 i;
    public CheckedTextView[][] j;
    public b.a k;
    public int l;
    public TrackGroupArray m;
    public boolean n;

    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView.this.d(view);
        }
    }

    public TrackSelectionView(Context context) {
        this(context, null);
    }

    public static int[] b(int[] iArr, int i) {
        int[] copyOf = Arrays.copyOf(iArr, iArr.length + 1);
        copyOf[copyOf.length - 1] = i;
        return copyOf;
    }

    public static int[] c(int[] iArr, int i) {
        int[] iArr2 = new int[iArr.length - 1];
        int i2 = 0;
        for (int i3 : iArr) {
            if (i3 != i) {
                iArr2[i2] = i3;
                i2++;
            }
        }
        return iArr2;
    }

    public final void d(View view) {
        if (view == this.c) {
            f();
        } else if (view == this.d) {
            e();
        } else {
            g(view);
        }
        j();
    }

    public final void e() {
        this.n = false;
        this.f.clear();
    }

    public final void f() {
        this.n = true;
        this.f.clear();
    }

    public final void g(View view) {
        boolean z = false;
        this.n = false;
        Pair pair = (Pair) view.getTag();
        int intValue = ((Integer) pair.first).intValue();
        int intValue2 = ((Integer) pair.second).intValue();
        DefaultTrackSelector.SelectionOverride selectionOverride = (DefaultTrackSelector.SelectionOverride) this.f.get(intValue);
        ju.e(this.k);
        if (selectionOverride == null) {
            if (!this.h && this.f.size() > 0) {
                this.f.clear();
            }
            this.f.put(intValue, new DefaultTrackSelector.SelectionOverride(intValue, intValue2));
            return;
        }
        int i = selectionOverride.c;
        int[] iArr = selectionOverride.b;
        boolean isChecked = ((CheckedTextView) view).isChecked();
        boolean h = h(intValue);
        z = (h || i()) ? true : true;
        if (isChecked && z) {
            if (i == 1) {
                this.f.remove(intValue);
            } else {
                this.f.put(intValue, new DefaultTrackSelector.SelectionOverride(intValue, c(iArr, intValue2)));
            }
        } else if (!isChecked) {
            if (h) {
                this.f.put(intValue, new DefaultTrackSelector.SelectionOverride(intValue, b(iArr, intValue2)));
            } else {
                this.f.put(intValue, new DefaultTrackSelector.SelectionOverride(intValue, intValue2));
            }
        }
    }

    public boolean getIsDisabled() {
        return this.n;
    }

    public List<DefaultTrackSelector.SelectionOverride> getOverrides() {
        ArrayList arrayList = new ArrayList(this.f.size());
        for (int i = 0; i < this.f.size(); i++) {
            arrayList.add(this.f.valueAt(i));
        }
        return arrayList;
    }

    public final boolean h(int i) {
        if (!this.g || this.m.a(i).a <= 1 || this.k.a(this.l, i, false) == 0) {
            return false;
        }
        return true;
    }

    public final boolean i() {
        if (this.h && this.m.a > 1) {
            return true;
        }
        return false;
    }

    public final void j() {
        boolean z;
        boolean z2;
        this.c.setChecked(this.n);
        CheckedTextView checkedTextView = this.d;
        if (!this.n && this.f.size() == 0) {
            z = true;
        } else {
            z = false;
        }
        checkedTextView.setChecked(z);
        for (int i = 0; i < this.j.length; i++) {
            DefaultTrackSelector.SelectionOverride selectionOverride = (DefaultTrackSelector.SelectionOverride) this.f.get(i);
            int i2 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.j[i];
                if (i2 < checkedTextViewArr.length) {
                    CheckedTextView checkedTextView2 = checkedTextViewArr[i2];
                    if (selectionOverride != null && selectionOverride.a(i2)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    checkedTextView2.setChecked(z2);
                    i2++;
                }
            }
        }
    }

    public final void k() {
        int i;
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        if (this.k == null) {
            this.c.setEnabled(false);
            this.d.setEnabled(false);
            return;
        }
        this.c.setEnabled(true);
        this.d.setEnabled(true);
        TrackGroupArray e = this.k.e(this.l);
        this.m = e;
        this.j = new CheckedTextView[e.a];
        boolean i2 = i();
        int i3 = 0;
        while (true) {
            TrackGroupArray trackGroupArray = this.m;
            if (i3 < trackGroupArray.a) {
                TrackGroup a2 = trackGroupArray.a(i3);
                boolean h = h(i3);
                this.j[i3] = new CheckedTextView[a2.a];
                for (int i4 = 0; i4 < a2.a; i4++) {
                    if (i4 == 0) {
                        addView(this.b.inflate(R$layout.exo_list_divider, (ViewGroup) this, false));
                    }
                    if (!h && !i2) {
                        i = 17367055;
                    } else {
                        i = 17367056;
                    }
                    CheckedTextView checkedTextView = (CheckedTextView) this.b.inflate(i, (ViewGroup) this, false);
                    checkedTextView.setBackgroundResource(this.a);
                    checkedTextView.setText(this.i.a(a2.a(i4)));
                    if (this.k.f(this.l, i3, i4) == 4) {
                        checkedTextView.setFocusable(true);
                        checkedTextView.setTag(Pair.create(Integer.valueOf(i3), Integer.valueOf(i4)));
                        checkedTextView.setOnClickListener(this.e);
                    } else {
                        checkedTextView.setFocusable(false);
                        checkedTextView.setEnabled(false);
                    }
                    this.j[i3][i4] = checkedTextView;
                    addView(checkedTextView);
                }
                i3++;
            } else {
                j();
                return;
            }
        }
    }

    public void setAllowAdaptiveSelections(boolean z) {
        if (this.g != z) {
            this.g = z;
            k();
        }
    }

    public void setAllowMultipleOverrides(boolean z) {
        if (this.h != z) {
            this.h = z;
            if (!z && this.f.size() > 1) {
                for (int size = this.f.size() - 1; size > 0; size--) {
                    this.f.remove(size);
                }
            }
            k();
        }
    }

    public void setShowDisableOption(boolean z) {
        int i;
        CheckedTextView checkedTextView = this.c;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        checkedTextView.setVisibility(i);
    }

    public void setTrackNameProvider(w68 w68Var) {
        this.i = (w68) ju.e(w68Var);
        k();
    }

    public TrackSelectionView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TrackSelectionView(Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        setOrientation(1);
        this.f = new SparseArray();
        setSaveFromParentEnabled(false);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{16843534});
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        this.a = resourceId;
        obtainStyledAttributes.recycle();
        LayoutInflater from = LayoutInflater.from(context);
        this.b = from;
        b bVar = new b();
        this.e = bVar;
        this.i = new mi1(getResources());
        this.m = TrackGroupArray.d;
        CheckedTextView checkedTextView = (CheckedTextView) from.inflate(17367055, (ViewGroup) this, false);
        this.c = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(R$string.exo_track_selection_none);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(bVar);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(from.inflate(R$layout.exo_list_divider, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) from.inflate(17367055, (ViewGroup) this, false);
        this.d = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(R$string.exo_track_selection_auto);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(bVar);
        addView(checkedTextView2);
    }
}
