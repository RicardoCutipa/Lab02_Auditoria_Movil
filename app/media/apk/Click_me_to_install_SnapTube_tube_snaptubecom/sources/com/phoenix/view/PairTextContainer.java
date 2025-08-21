package com.phoenix.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Pair;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.snaptube.premium.R;
import java.util.ArrayList;
import java.util.List;
import o.bv8;
/* loaded from: classes3.dex */
public class PairTextContainer extends LinearLayout {
    public List a;

    public PairTextContainer(Context context) {
        super(context);
        this.a = new ArrayList();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        LinearLayout linearLayout = (LinearLayout) bv8.c(this, R.layout.p4_pair_text_unit);
        TextView textView = (TextView) linearLayout.findViewById(R.id.left_text);
        TextView textView2 = (TextView) linearLayout.findViewById(R.id.right_text);
        textView.setText(charSequence);
        textView.setSingleLine(z);
        textView2.setText(charSequence2);
        textView2.setSingleLine(z2);
        if (!z) {
            textView.setLineSpacing(0.0f, 1.3f);
        }
        if (!z2) {
            textView2.setLineSpacing(0.0f, 1.3f);
        }
        addView(linearLayout);
        this.a.add(linearLayout);
    }

    public void setData(List<? extends Pair<? extends CharSequence, ? extends CharSequence>> list) {
        removeAllViews();
        this.a.clear();
        for (Pair<? extends CharSequence, ? extends CharSequence> pair : list) {
            a((CharSequence) pair.first, (CharSequence) pair.second, true, true);
        }
    }

    public void setSpannableData(List<Pair<CharSequence, CharSequence>> list) {
        for (Pair<CharSequence, CharSequence> pair : list) {
            a((CharSequence) pair.first, (CharSequence) pair.second, true, true);
        }
    }

    public PairTextContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new ArrayList();
    }

    public void setData(List<? extends Pair<? extends CharSequence, ? extends CharSequence>> list, boolean z, boolean z2) {
        removeAllViews();
        this.a.clear();
        for (Pair<? extends CharSequence, ? extends CharSequence> pair : list) {
            a((CharSequence) pair.first, (CharSequence) pair.second, z, z2);
        }
    }
}
