package com.snaptube.premium.views;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.DyTextView;
import androidx.core.view.ViewCompat;
/* loaded from: classes4.dex */
public class MarqueeTextView extends DyTextView {
    public Runnable a;

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!ViewCompat.isAttachedToWindow(MarqueeTextView.this)) {
                return;
            }
            MarqueeTextView.this.setMarqueeRepeatLimit(-1);
            MarqueeTextView.this.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        }
    }

    public MarqueeTextView(Context context) {
        this(context, null, 0);
    }

    public void a() {
        removeCallbacks(this.a);
        setEllipsize(null);
        postDelayed(this.a, 3000L);
    }

    public void b() {
        setSelected(true);
        removeCallbacks(this.a);
        post(this.a);
    }

    public void c() {
        removeCallbacks(this.a);
        setEllipsize(null);
    }

    @Override // android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            setSelected(true);
            removeCallbacks(this.a);
            postDelayed(this.a, 3000L);
        }
    }

    public MarqueeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MarqueeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new a();
        setSingleLine();
    }
}
