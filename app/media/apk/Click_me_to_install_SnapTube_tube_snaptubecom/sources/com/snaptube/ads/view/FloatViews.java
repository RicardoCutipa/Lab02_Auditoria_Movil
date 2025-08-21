package com.snaptube.ads.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import com.snaptube.ads.R$id;
import com.snaptube.ads.R$layout;
import com.snaptube.ads.view.FloatViews;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import kotlin.Metadata;
import o.cr3;
import o.wn2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\"\u0010)\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/snaptube/ads/view/FloatViews;", "Landroid/widget/ScrollView;", "Landroid/view/View$OnClickListener;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attributeSet", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/View;", "v", "Lo/dd8;", "onClick", "(Landroid/view/View;)V", "", "content", "d", "(Ljava/lang/String;)V", f.c, "()V", "a", "Landroid/widget/ScrollView;", "mScrollView", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "mLogTv", "Landroid/widget/ImageView;", c.a, "Landroid/widget/ImageView;", "mCloseBtn", "", "Z", "getNeedAttach", "()Z", "setNeedAttach", "(Z)V", "needAttach", "e", "Ljava/lang/String;", "logStr", "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class FloatViews extends ScrollView implements View.OnClickListener {
    public ScrollView a;
    public TextView b;
    public ImageView c;
    public boolean d;
    public String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatViews(@NotNull Context context) {
        super(context);
        cr3.f(context, "context");
        View.inflate(getContext(), R$layout.view_ad_debug, this);
        this.a = (ScrollView) findViewById(R$id.scrollview);
        this.b = (TextView) findViewById(R$id.tv_ad_debug_log);
        ImageView imageView = (ImageView) findViewById(R$id.btn_ad_debug_close);
        this.c = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: o.un2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FloatViews.c(view);
                }
            });
        }
        setOnClickListener(this);
        this.e = "日志: \n";
    }

    public static final void c(View view) {
        wn2.l();
    }

    public static final void e(FloatViews floatViews) {
        cr3.f(floatViews, "this$0");
        ScrollView scrollView = floatViews.a;
        if (scrollView != null) {
            scrollView.fullScroll(130);
        }
    }

    public final void d(String str) {
        String str2 = this.e + str + "\n";
        this.e = str2;
        TextView textView = this.b;
        if (textView != null) {
            textView.setText(str2);
        }
        ScrollView scrollView = this.a;
        if (scrollView != null) {
            scrollView.post(new Runnable() { // from class: o.vn2
                @Override // java.lang.Runnable
                public final void run() {
                    FloatViews.e(FloatViews.this);
                }
            });
        }
    }

    public final void f() {
        this.e = "日志: \n";
    }

    public final boolean getNeedAttach() {
        return this.d;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public final void setNeedAttach(boolean z) {
        this.d = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatViews(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        cr3.f(attributeSet, "attributeSet");
        View.inflate(getContext(), R$layout.view_ad_debug, this);
        this.a = (ScrollView) findViewById(R$id.scrollview);
        this.b = (TextView) findViewById(R$id.tv_ad_debug_log);
        ImageView imageView = (ImageView) findViewById(R$id.btn_ad_debug_close);
        this.c = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: o.un2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FloatViews.c(view);
                }
            });
        }
        setOnClickListener(this);
        this.e = "日志: \n";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatViews(@NotNull Context context, @NotNull AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
        cr3.f(attributeSet, "attributeSet");
        View.inflate(getContext(), R$layout.view_ad_debug, this);
        this.a = (ScrollView) findViewById(R$id.scrollview);
        this.b = (TextView) findViewById(R$id.tv_ad_debug_log);
        ImageView imageView = (ImageView) findViewById(R$id.btn_ad_debug_close);
        this.c = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: o.un2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FloatViews.c(view);
                }
            });
        }
        setOnClickListener(this);
        this.e = "日志: \n";
    }
}
