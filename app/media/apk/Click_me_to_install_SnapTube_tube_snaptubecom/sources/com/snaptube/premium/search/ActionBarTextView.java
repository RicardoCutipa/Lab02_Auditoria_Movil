package com.snaptube.premium.search;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.snaptube.premium.R;
import o.q48;
import o.z35;
/* loaded from: classes4.dex */
public abstract class ActionBarTextView extends FrameLayout {
    public TextView a;

    public ActionBarTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) this, true);
        c();
    }

    public final CharSequence a(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        spannableStringBuilder.append(charSequence);
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.search_hint_icon);
        int textSize = (int) (this.a.getTextSize() * 1.2f);
        drawable.setBounds(0, 0, textSize, textSize);
        spannableStringBuilder.setSpan(new ImageSpan(drawable), 0, 1, 33);
        return spannableStringBuilder;
    }

    public final void b(SearchConst$SearchFrom searchConst$SearchFrom) {
        if (!z35.B(getContext())) {
            q48.l(getContext(), R.string.no_network_tips2);
        }
    }

    public void c() {
        TextView textView = (TextView) findViewById(R.id.search_box_edit);
        this.a = textView;
        textView.setText(a(getContext().getString(R.string.search_to_download)));
    }

    public abstract int getLayoutId();

    public TextView getSearchTextView() {
        return this.a;
    }

    public void setHitText(String str) {
        this.a.setHint(a(str));
    }

    public void setQuery(String str) {
        this.a.setText(str);
        b(null);
    }

    public ActionBarTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) this, true);
        c();
    }

    public ActionBarTextView(Context context) {
        super(context);
        LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) this, true);
        c();
    }
}
