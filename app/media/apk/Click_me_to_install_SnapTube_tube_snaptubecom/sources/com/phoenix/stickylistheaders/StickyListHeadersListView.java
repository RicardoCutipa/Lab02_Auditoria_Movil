package com.phoenix.stickylistheaders;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseBooleanArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import com.phoenix.view.ContentListView;
import java.util.ArrayList;
import o.ro7;
import o.so7;
@SuppressLint({"NewApi"})
/* loaded from: classes3.dex */
public class StickyListHeadersListView extends ContentListView implements AbsListView.OnScrollListener, View.OnClickListener {
    public AbsListView.OnScrollListener d;
    public boolean e;
    public int f;
    public Drawable g;
    public boolean h;
    public boolean i;
    public Long j;
    public so7 k;
    public int l;
    public ArrayList m;
    public StickyListHeadersListViewWrapper n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f354o;
    public boolean p;
    public boolean q;
    public AdapterView.OnItemLongClickListener r;
    public AbsListView.MultiChoiceModeListener s;
    public final DataSetObserver t;
    public final AdapterView.OnItemLongClickListener u;
    public AbsListView.MultiChoiceModeListener v;

    /* loaded from: classes3.dex */
    public class a extends DataSetObserver {
        public a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            StickyListHeadersListView.this.p = true;
            StickyListHeadersListView.this.j = null;
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            StickyListHeadersListView.this.j = null;
            StickyListHeadersListView.this.n.k();
        }
    }

    /* loaded from: classes3.dex */
    public class b implements AdapterView.OnItemLongClickListener {
        public b() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView adapterView, View view, int i, long j) {
            if (StickyListHeadersListView.this.r != null) {
                return StickyListHeadersListView.this.r.onItemLongClick(adapterView, view, StickyListHeadersListView.this.k.l(i), j);
            }
            return false;
        }
    }

    /* loaded from: classes3.dex */
    public class c implements AbsListView.MultiChoiceModeListener {
        public c() {
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            if (StickyListHeadersListView.this.s != null) {
                return StickyListHeadersListView.this.s.onActionItemClicked(actionMode, menuItem);
            }
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            if (StickyListHeadersListView.this.s != null) {
                return StickyListHeadersListView.this.s.onCreateActionMode(actionMode, menu);
            }
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            if (StickyListHeadersListView.this.s != null) {
                StickyListHeadersListView.this.s.onDestroyActionMode(actionMode);
            }
        }

        @Override // android.widget.AbsListView.MultiChoiceModeListener
        public void onItemCheckedStateChanged(ActionMode actionMode, int i, long j, boolean z) {
            if (StickyListHeadersListView.this.s != null) {
                StickyListHeadersListView.this.s.onItemCheckedStateChanged(actionMode, StickyListHeadersListView.this.k.l(i), j, z);
            }
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            if (StickyListHeadersListView.this.s != null) {
                return StickyListHeadersListView.this.s.onPrepareActionMode(actionMode, menu);
            }
            return false;
        }
    }

    /* loaded from: classes3.dex */
    public interface d {
    }

    public StickyListHeadersListView(Context context) {
        this(context, null);
    }

    @Override // android.widget.ListView
    public void addFooterView(View view) {
        super.addFooterView(view);
        if (this.m == null) {
            this.m = new ArrayList();
        }
        this.m.add(view);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!this.f354o) {
            canvas.clipRect(0, Math.max(this.n.getHeaderBottomPosition(), 0), canvas.getWidth(), canvas.getHeight());
        }
        super.dispatchDraw(canvas);
    }

    public boolean getAreHeadersSticky() {
        return this.e;
    }

    @Override // android.widget.AbsListView
    public int getCheckedItemPosition() {
        int checkedItemPosition = super.getCheckedItemPosition();
        if (!q() && checkedItemPosition != -1) {
            return this.k.k(checkedItemPosition);
        }
        return checkedItemPosition;
    }

    @Override // android.widget.AbsListView
    public SparseBooleanArray getCheckedItemPositions() {
        SparseBooleanArray checkedItemPositions = super.getCheckedItemPositions();
        if (!q() && checkedItemPositions != null) {
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray(checkedItemPositions.size());
            for (int i = 0; i < checkedItemPositions.size(); i++) {
                sparseBooleanArray.put(this.k.l(checkedItemPositions.keyAt(i)), checkedItemPositions.valueAt(i));
            }
            return sparseBooleanArray;
        }
        return checkedItemPositions;
    }

    @Override // android.widget.AdapterView
    public Object getItemAtPosition(int i) {
        if (q()) {
            return super.getItemAtPosition(i);
        }
        so7 so7Var = this.k;
        if (so7Var != null && i >= 0) {
            return so7Var.b.getItem(i);
        }
        return null;
    }

    @Override // android.widget.AdapterView
    public long getItemIdAtPosition(int i) {
        if (q()) {
            return super.getItemIdAtPosition(i);
        }
        so7 so7Var = this.k;
        if (so7Var != null && i >= 0) {
            return so7Var.b.getItemId(i);
        }
        return Long.MIN_VALUE;
    }

    public ro7 getWrappedAdapter() {
        so7 so7Var = this.k;
        if (so7Var != null) {
            return so7Var.e();
        }
        return null;
    }

    @Override // android.widget.AbsListView
    public boolean isItemChecked(int i) {
        if (!q()) {
            i = this.k.k(i);
        }
        return super.isItemChecked(i);
    }

    @Override // com.phoenix.view.ContentListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.n == null) {
            ViewGroup viewGroup = (ViewGroup) getParent();
            int indexOfChild = viewGroup.indexOfChild(this);
            viewGroup.removeView(this);
            StickyListHeadersListViewWrapper stickyListHeadersListViewWrapper = new StickyListHeadersListViewWrapper(getContext());
            this.n = stickyListHeadersListViewWrapper;
            stickyListHeadersListViewWrapper.setSelector(getSelector());
            this.n.setDrawSelectorOnTop(this.q);
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (this.h) {
                this.n.setPadding(0, getPaddingTop(), 0, getPaddingBottom());
                setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
            }
            setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.n.addView(this);
            this.n.setBackgroundDrawable(getBackground());
            super.setBackgroundDrawable(null);
            this.n.setLayoutParams(layoutParams);
            viewGroup.addView(this.n, indexOfChild);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.n.j(view);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        AbsListView.OnScrollListener onScrollListener = this.d;
        if (onScrollListener != null) {
            onScrollListener.onScroll(absListView, i, i2, i3);
        }
        r(i);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        AbsListView.OnScrollListener onScrollListener = this.d;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChanged(absListView, i);
        }
    }

    public final int p(int i) {
        return i;
    }

    @Override // android.widget.AbsListView, android.widget.AdapterView
    public boolean performItemClick(View view, int i, long j) {
        AdapterView.OnItemClickListener onItemClickListener = getOnItemClickListener();
        int headerViewsCount = getHeaderViewsCount();
        int i2 = i - headerViewsCount;
        int itemViewType = this.k.getItemViewType(i2);
        so7 so7Var = this.k;
        if (itemViewType == so7Var.h || itemViewType == so7Var.g || onItemClickListener == null) {
            return false;
        }
        if (i >= so7Var.getCount()) {
            i -= this.k.f();
        } else if (i >= headerViewsCount) {
            i = this.k.l(i2) + headerViewsCount;
        }
        onItemClickListener.onItemClick(this, view, i, j);
        return true;
    }

    public final boolean q() {
        return Thread.currentThread().getStackTrace()[5].getClassName().contains("android.widget.AbsListView");
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f3, code lost:
        if (r14 < 0) goto L69;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r(int r14) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.phoenix.stickylistheaders.StickyListHeadersListView.r(int):void");
    }

    @Override // android.widget.ListView
    public boolean removeFooterView(View view) {
        boolean removeFooterView = super.removeFooterView(view);
        if (removeFooterView) {
            this.m.remove(view);
        }
        return removeFooterView;
    }

    public final void s() {
        this.v = new c();
    }

    public void setAreHeadersSticky(boolean z) {
        if (this.e != z) {
            if (z) {
                super.setVerticalFadingEdgeEnabled(false);
            }
            requestLayout();
            this.e = z;
        }
    }

    @Override // android.view.View
    @Deprecated
    public void setBackgroundDrawable(Drawable drawable) {
        StickyListHeadersListViewWrapper stickyListHeadersListViewWrapper = this.n;
        if (stickyListHeadersListViewWrapper != null) {
            stickyListHeadersListViewWrapper.setBackgroundDrawable(drawable);
        } else {
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        super.setClipToPadding(z);
        this.h = z;
        this.i = true;
    }

    @Override // android.widget.ListView
    public void setDivider(Drawable drawable) {
        int intrinsicHeight;
        this.g = drawable;
        if (drawable != null && (intrinsicHeight = drawable.getIntrinsicHeight()) >= 0) {
            setDividerHeight(intrinsicHeight);
        }
        so7 so7Var = this.k;
        if (so7Var != null) {
            so7Var.i(drawable);
            requestLayout();
            invalidate();
        }
    }

    @Override // android.widget.ListView
    public void setDividerHeight(int i) {
        this.f = i;
        so7 so7Var = this.k;
        if (so7Var != null) {
            so7Var.j(i);
            requestLayout();
            invalidate();
        }
    }

    @Override // android.widget.AbsListView
    public void setDrawSelectorOnTop(boolean z) {
        super.setDrawSelectorOnTop(z);
        this.q = z;
        StickyListHeadersListViewWrapper stickyListHeadersListViewWrapper = this.n;
        if (stickyListHeadersListViewWrapper != null) {
            stickyListHeadersListViewWrapper.setDrawSelectorOnTop(z);
        }
    }

    public void setDrawingListUnderStickyHeader(boolean z) {
        this.f354o = z;
    }

    @Override // android.widget.AbsListView
    public void setItemChecked(int i, boolean z) {
        if (!q()) {
            i = this.k.k(i);
        }
        int itemViewType = this.k.getItemViewType(i);
        so7 so7Var = this.k;
        if (itemViewType != so7Var.g && itemViewType != so7Var.h) {
            super.setItemChecked(i, z);
        }
    }

    @Override // android.widget.AbsListView
    public void setMultiChoiceModeListener(AbsListView.MultiChoiceModeListener multiChoiceModeListener) {
        this.s = multiChoiceModeListener;
        if (multiChoiceModeListener == null) {
            super.setMultiChoiceModeListener(null);
        } else {
            super.setMultiChoiceModeListener(this.v);
        }
    }

    public void setOnHeaderClickListener(d dVar) {
    }

    @Override // android.widget.AdapterView
    public void setOnItemLongClickListener(AdapterView.OnItemLongClickListener onItemLongClickListener) {
        this.r = onItemLongClickListener;
        if (onItemLongClickListener == null) {
            super.setOnItemLongClickListener(null);
        } else {
            super.setOnItemLongClickListener(this.u);
        }
    }

    @Override // com.phoenix.view.ContentListView, android.widget.AbsListView
    public void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        this.d = onScrollListener;
    }

    @Override // android.widget.AbsListView
    public void setSelectionFromTop(int i, int i2) {
        StickyListHeadersListViewWrapper stickyListHeadersListViewWrapper;
        if (this.e && (stickyListHeadersListViewWrapper = this.n) != null && stickyListHeadersListViewWrapper.i()) {
            i2 += this.n.getHeaderHeight();
        }
        super.setSelectionFromTop(i, i2);
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        super.setSelector(drawable);
        StickyListHeadersListViewWrapper stickyListHeadersListViewWrapper = this.n;
        if (stickyListHeadersListViewWrapper != null) {
            stickyListHeadersListViewWrapper.setSelector(drawable);
        }
    }

    @Override // android.view.View
    public void setVerticalFadingEdgeEnabled(boolean z) {
        if (this.e) {
            super.setVerticalFadingEdgeEnabled(false);
        } else {
            super.setVerticalFadingEdgeEnabled(z);
        }
    }

    public final void t() {
        int i;
        if (this.h) {
            i = getPaddingTop();
        } else {
            i = 0;
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (this.k.g(childAt)) {
                if (childAt.getTop() < i) {
                    if (childAt.getVisibility() != 4) {
                        childAt.setVisibility(4);
                    }
                } else if (childAt.getVisibility() != 0) {
                    childAt.setVisibility(0);
                }
            }
        }
    }

    public StickyListHeadersListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842868);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter listAdapter) {
        if (!this.i) {
            this.h = true;
        }
        if (listAdapter != null && !(listAdapter instanceof ro7)) {
            throw new IllegalArgumentException("Adapter must implement StickyListHeadersAdapter");
        }
        so7 so7Var = this.k;
        if (so7Var != null) {
            so7Var.unregisterDataSetObserver(this.t);
            this.k = null;
        }
        if (listAdapter != null) {
            so7 so7Var2 = new so7(getContext(), (ro7) listAdapter);
            this.k = so7Var2;
            so7Var2.i(this.g);
            this.k.j(this.f);
            this.k.registerDataSetObserver(this.t);
        }
        this.j = null;
        super.setAdapter((ListAdapter) this.k);
    }

    public StickyListHeadersListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = true;
        this.j = null;
        this.f354o = true;
        this.p = false;
        this.t = new a();
        this.u = new b();
        super.setOnScrollListener(this);
        super.setDivider(null);
        super.setDividerHeight(0);
        setVerticalFadingEdgeEnabled(false);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16843004}, i, 0);
        this.q = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        s();
    }
}
