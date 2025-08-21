package com.snaptube.premium.search;

import android.content.Context;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.snaptube.premium.R;
import o.ik3;
/* loaded from: classes4.dex */
public class ActionBarSearchNewView extends ActionBarSearchView {
    public ViewGroup j;
    public ImageView k;
    public View l;
    public LinearLayout m;
    public LinearLayout n;

    public ActionBarSearchNewView(@NonNull Context context) {
        super(context);
    }

    public String getEditTextHint() {
        return getSearchTextView().getHint().toString();
    }

    @Override // com.snaptube.premium.search.ActionBarSearchView
    public int getLayoutId() {
        return R.layout.actionbar_search_layout;
    }

    public ViewGroup getSearchContainer() {
        return this.j;
    }

    @Override // com.snaptube.premium.search.ActionBarSearchView
    public void l() {
        super.l();
        this.j = (ViewGroup) findViewById(R.id.search_container);
        this.k = (ImageView) findViewById(R.id.ic_left_icon);
        this.l = findViewById(R.id.button_divider);
        this.m = (LinearLayout) findViewById(R.id.search_right_actions);
        this.n = (LinearLayout) findViewById(R.id.search_left_actions);
        this.l.setVisibility(8);
    }

    @Override // com.snaptube.premium.search.ActionBarSearchView
    public void n() {
        super.n();
        w();
    }

    @Override // com.snaptube.premium.search.ActionBarSearchView
    public void o() {
        super.o();
        x();
    }

    public void p(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new LinearLayout.LayoutParams(0, 0);
            layoutParams.width = getResources().getDimensionPixelOffset(R.dimen.search_action_bar_item_width);
            layoutParams.height = getResources().getDimensionPixelOffset(R.dimen.search_action_bar_item_height);
        }
        this.n.setVisibility(0);
        this.n.addView(view, layoutParams);
    }

    public final boolean q() {
        boolean u = u();
        boolean v = v();
        if (u && v) {
            return true;
        }
        return false;
    }

    public void r() {
        this.n.removeAllViews();
        this.m.removeAllViews();
        this.n.setVisibility(8);
        this.m.setVisibility(8);
        this.l.setVisibility(8);
    }

    public void s() {
        getSearchTextView().clearFocus();
    }

    public void setEditTextEnable(boolean z) {
        getSearchTextView().setEnabled(z);
        getSearchTextView().setClickable(z);
        getSearchTextView().setLongClickable(z);
        if (Build.VERSION.SDK_INT >= 23) {
            getSearchTextView().setContextClickable(z);
        }
    }

    public void setEditTextHint(CharSequence charSequence) {
        getSearchTextView().setHint(charSequence);
    }

    public void setEditTextMaxInput(int i) {
        getSearchTextView().setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
    }

    public void setRightButtonVisible(boolean z, boolean z2) {
        int i = 8;
        if (z) {
            this.m.setVisibility(0);
            View view = this.l;
            if (z2) {
                i = 0;
            }
            view.setVisibility(i);
            return;
        }
        this.m.setVisibility(8);
        this.l.setVisibility(8);
    }

    public void setSearchClickListener(View.OnClickListener onClickListener) {
        setOnClickListener(onClickListener);
    }

    public void setupLeftButton(int i, View.OnClickListener onClickListener, int i2) {
        boolean z;
        ik3.b(this.k, i, i2);
        this.k.setOnClickListener(onClickListener);
        ImageView imageView = this.k;
        boolean z2 = false;
        if (onClickListener != null) {
            z = true;
        } else {
            z = false;
        }
        imageView.setEnabled(z);
        ImageView imageView2 = this.k;
        if (onClickListener != null) {
            z2 = true;
        }
        imageView2.setClickable(z2);
    }

    public final boolean t(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        if (viewGroup.getVisibility() == 0 && childCount > 0) {
            for (int i = 0; i < childCount; i++) {
                if (viewGroup.getChildAt(i).getVisibility() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean u() {
        if (this.b.getVisibility() == 0) {
            return true;
        }
        return t(this.n);
    }

    public final boolean v() {
        return t(this.m);
    }

    public void w() {
        this.l.setVisibility(8);
    }

    public void x() {
        if (q()) {
            this.l.setVisibility(0);
        } else {
            this.l.setVisibility(8);
        }
    }

    public ActionBarSearchNewView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ActionBarSearchNewView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
