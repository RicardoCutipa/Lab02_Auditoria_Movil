package com.snaptube.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.snaptube.premium.base.ui.R$color;
import com.snaptube.premium.base.ui.R$drawable;
import com.wandoujia.base.R$id;
import com.wandoujia.base.R$layout;
import com.wandoujia.base.R$string;
import com.wandoujia.base.R$styleable;
/* loaded from: classes4.dex */
public class SubscribeView extends FrameLayout {
    public ImageView a;
    public ImageView b;
    public TextView c;
    public TextView d;
    public a e;
    public a f;
    public a g;
    public int h;
    public boolean i;
    public a j;
    public a k;

    /* loaded from: classes4.dex */
    public static class a {
        public boolean a;
        public String b;
        public int c;

        public a(boolean z, String str, int i) {
            this.a = z;
            this.b = str;
            this.c = i;
        }
    }

    public SubscribeView(@NonNull Context context) {
        super(context);
        this.j = new a(true, getResources().getString(R$string.subscribed), R$drawable.ic_subscribed);
        this.k = new a(false, getResources().getString(R$string.subscribe), R$drawable.ic_subscribe);
        c(context, null);
    }

    public static int b(Context context, int i) {
        return (int) TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    private ImageView getCurImageView() {
        if (this.g == this.e) {
            return this.a;
        }
        return this.b;
    }

    private TextView getCurTextView() {
        if (this.g == this.e) {
            return this.c;
        }
        return this.d;
    }

    private a getNextData() {
        a aVar = this.g;
        a aVar2 = this.e;
        if (aVar == aVar2) {
            return this.f;
        }
        return aVar2;
    }

    private ImageView getNextImageView() {
        if (this.g == this.e) {
            return this.b;
        }
        return this.a;
    }

    private TextView getNextTextView() {
        if (this.g == this.e) {
            return this.d;
        }
        return this.c;
    }

    public void a() {
        this.g = getNextData();
        TextView curTextView = getCurTextView();
        TextView nextTextView = getNextTextView();
        curTextView.setVisibility(8);
        nextTextView.setText(this.g.b);
        nextTextView.setVisibility(0);
    }

    public final void c(Context context, AttributeSet attributeSet) {
        setPadding(b(context, 12), 0, b(context, 12), 0);
        View.inflate(context, R$layout.base_subscribe_view, this);
        this.a = (ImageView) findViewById(R$id.image_0);
        this.b = (ImageView) findViewById(R$id.image_1);
        this.c = (TextView) findViewById(R$id.text_0);
        this.d = (TextView) findViewById(R$id.text_1);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SubscribeView);
            try {
                this.h = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.SubscribeView_subscribeTextSize, 0);
                this.i = obtainStyledAttributes.getBoolean(R$styleable.SubscribeView_subscribeTextBold, true);
            } catch (Exception unused) {
            } catch (Throwable th) {
                obtainStyledAttributes.recycle();
                throw th;
            }
            obtainStyledAttributes.recycle();
        }
        if (this.i) {
            this.c.setTypeface(Typeface.defaultFromStyle(1));
            this.d.setTypeface(Typeface.defaultFromStyle(1));
        } else {
            this.c.setTypeface(Typeface.defaultFromStyle(0));
            this.d.setTypeface(Typeface.defaultFromStyle(0));
        }
        int i = this.h;
        if (i != 0) {
            this.c.setTextSize(i);
            this.d.setTextSize(this.h);
        }
    }

    public void d(int i, int i2) {
        this.c.setTextColor(ContextCompat.getColor(getContext(), i2));
        this.d.setTextColor(ContextCompat.getColor(getContext(), i2));
    }

    public void e(boolean z) {
        if (z) {
            setData(this.j, this.k);
            d(R$drawable.bg_subscribed_round_corner_12_selector, R$color.v5_text_tertiary_color);
            return;
        }
        setData(this.k, this.j);
        d(R$drawable.bg_unsubscribe_round_corner_12_selector, R$color.text_primary_color);
    }

    public void setData(a aVar, a aVar2) {
        if (this.e != null && this.f != null) {
            if (this.g != aVar) {
                a();
                return;
            }
            return;
        }
        this.e = aVar;
        this.f = aVar2;
        this.g = aVar;
        this.a.setImageResource(aVar.c);
        this.c.setText(aVar.b);
        this.b.setImageResource(aVar2.c);
        this.d.setText(aVar2.b);
        this.a.setVisibility(8);
        this.c.setVisibility(0);
        this.b.setVisibility(8);
        this.d.setVisibility(8);
    }

    public SubscribeView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.j = new a(true, getResources().getString(R$string.subscribed), R$drawable.ic_subscribed);
        this.k = new a(false, getResources().getString(R$string.subscribe), R$drawable.ic_subscribe);
        c(context, attributeSet);
    }

    public SubscribeView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.j = new a(true, getResources().getString(R$string.subscribed), R$drawable.ic_subscribed);
        this.k = new a(false, getResources().getString(R$string.subscribe), R$drawable.ic_subscribe);
        c(context, attributeSet);
    }
}
