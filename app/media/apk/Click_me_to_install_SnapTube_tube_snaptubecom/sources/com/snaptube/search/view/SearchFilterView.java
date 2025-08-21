package com.snaptube.search.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.R$styleable;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.search.view.SearchFilterView;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import o.cr3;
import o.ex6;
import o.hj2;
import o.i14;
import o.ib8;
import o.jk1;
import o.nf1;
import o.tu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0010\u0018\u0000 D2\u00020\u0001:\u0002(,B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u0010J\u001b\u0010\u0014\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\fH\u0002¢\u0006\u0004\b&\u0010$R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00104\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u00103R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u0012058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00106R\u0018\u00108\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00107R\u001b\u0010=\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0014\u0010?\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010>R\u0014\u0010A\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010>R\u0014\u0010C\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010>¨\u0006E"}, d2 = {"Lcom/snaptube/search/view/SearchFilterView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "text", "Lo/dd8;", "setText", "(Ljava/lang/String;)V", "textId", "(I)V", "", "Lo/hj2;", "filters", "setFilters", "(Ljava/util/List;)V", "Lcom/snaptube/search/view/SearchFilterView$b;", "onClickListener", "setOnItemClickListener", "(Lcom/snaptube/search/view/SearchFilterView$b;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/view/View;", "contentView", "", "d", "(Landroid/view/View;)[I", h.a, "()V", "e", f.c, "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "textView", "Landroid/widget/ImageView;", "b", "Landroid/widget/ImageView;", "iconView", com.snaptube.player_guide.c.a, "Lo/hj2;", "curSelected", "Landroid/widget/PopupWindow;", "Landroid/widget/PopupWindow;", "filterPopupWindow", "", "Ljava/util/List;", "Lcom/snaptube/search/view/SearchFilterView$b;", "onItemClickListener", "g", "Lo/i14;", "getViewWidth", "()I", "viewWidth", "I", "paddingHorizontal", "i", "paddingVertical", "j", "iconSize", CampaignEx.JSON_KEY_AD_K, "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class SearchFilterView extends FrameLayout {
    public static final a k = new a(null);
    public TextView a;
    public ImageView b;
    public hj2 c;
    public PopupWindow d;
    public final List e;
    public b f;
    public final i14 g;
    public final int h;
    public final int i;
    public final int j;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public interface b {
        void a(hj2 hj2Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchFilterView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        cr3.f(context, "context");
    }

    public static final void c(SearchFilterView searchFilterView, View view) {
        cr3.f(searchFilterView, "this$0");
        searchFilterView.f();
        PopupWindow popupWindow = searchFilterView.d;
        if (popupWindow != null && !popupWindow.isShowing()) {
            PopupWindow popupWindow2 = searchFilterView.d;
            cr3.c(popupWindow2);
            View contentView = popupWindow2.getContentView();
            cr3.e(contentView, "filterPopupWindow!!.contentView");
            int[] d = searchFilterView.d(contentView);
            PopupWindow popupWindow3 = searchFilterView.d;
            if (popupWindow3 != null) {
                ViewParent parent = searchFilterView.getParent();
                cr3.d(parent, "null cannot be cast to non-null type android.view.View");
                popupWindow3.showAtLocation((View) parent, 8388659, d[0], d[1]);
            }
        }
    }

    public static final void g(SearchFilterView searchFilterView, RecyclerView recyclerView, View view) {
        PopupWindow popupWindow;
        cr3.f(searchFilterView, "this$0");
        cr3.f(recyclerView, "$recyclerView");
        PopupWindow popupWindow2 = searchFilterView.d;
        if (popupWindow2 != null && popupWindow2.isShowing() && (popupWindow = searchFilterView.d) != null) {
            popupWindow.dismiss();
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        cr3.d(adapter, "null cannot be cast to non-null type com.snaptube.search.view.SearchFilterAdapter");
        searchFilterView.c = ((ex6) adapter).l();
        TextView textView = searchFilterView.a;
        if (textView == null) {
            cr3.w("textView");
            textView = null;
        }
        hj2 hj2Var = searchFilterView.c;
        cr3.c(hj2Var);
        textView.setText(hj2Var.d);
        b bVar = searchFilterView.f;
        if (bVar != null) {
            hj2 hj2Var2 = searchFilterView.c;
            cr3.c(hj2Var2);
            bVar.a(hj2Var2);
        }
    }

    private final int getViewWidth() {
        return ((Number) this.g.getValue()).intValue();
    }

    public final int[] d(View view) {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        getLocationOnScreen(iArr);
        view.measure(0, 0);
        if (iArr[0] + view.getMeasuredWidth() > ib8.d(getContext())) {
            iArr2[0] = (iArr[0] + getWidth()) - view.getMeasuredWidth();
        } else {
            iArr2[0] = iArr[0];
        }
        if (iArr[1] + view.getMeasuredHeight() > ib8.c(getContext())) {
            iArr2[1] = (iArr[1] - view.getMeasuredHeight()) - 1;
        } else {
            iArr2[1] = iArr[1] + getHeight() + 1;
        }
        return iArr2;
    }

    public final void e() {
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_filter_arrow_dropdown);
        int i = this.j;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i, 8388629);
        ImageView imageView2 = this.b;
        if (imageView2 == null) {
            cr3.w("iconView");
            imageView2 = null;
        }
        addView(imageView2, layoutParams);
    }

    public final void f() {
        if (this.d != null) {
            return;
        }
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.filter_recycler, (ViewGroup) null);
        cr3.d(inflate, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        final RecyclerView recyclerView = (RecyclerView) inflate;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(new ex6(this.e, new View.OnClickListener() { // from class: o.hx6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchFilterView.g(SearchFilterView.this, recyclerView, view);
            }
        }));
        PopupWindow popupWindow = new PopupWindow((View) recyclerView, -2, -2, true);
        this.d = popupWindow;
        cr3.c(popupWindow);
        popupWindow.setBackgroundDrawable(ContextCompat.getDrawable(getContext(), R.color.background_primary_color));
        PopupWindow popupWindow2 = this.d;
        cr3.c(popupWindow2);
        popupWindow2.setOutsideTouchable(true);
        PopupWindow popupWindow3 = this.d;
        cr3.c(popupWindow3);
        popupWindow3.setElevation(jk1.b(PhoenixApplication.y(), 5));
    }

    public final void h() {
        TextView textView = new TextView(getContext());
        this.a = textView;
        textView.setTextSize(2, 14.0f);
        TextView textView2 = this.a;
        TextView textView3 = null;
        if (textView2 == null) {
            cr3.w("textView");
            textView2 = null;
        }
        textView2.setTextColor(ContextCompat.getColor(getContext(), R.color.text_primary_color));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388627);
        TextView textView4 = this.a;
        if (textView4 == null) {
            cr3.w("textView");
        } else {
            textView3 = textView4;
        }
        addView(textView3, layoutParams);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(getViewWidth(), i2);
    }

    public final void setFilters(@NotNull List<? extends hj2> list) {
        cr3.f(list, "filters");
        this.e.clear();
        this.e.addAll(list);
    }

    public final void setOnItemClickListener(@NotNull b bVar) {
        cr3.f(bVar, "onClickListener");
        this.f = bVar;
    }

    public final void setText(@NotNull String str) {
        cr3.f(str, "text");
        TextView textView = this.a;
        if (textView == null) {
            cr3.w("textView");
            textView = null;
        }
        textView.setText(str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchFilterView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        cr3.f(context, "context");
    }

    public final void setText(int i) {
        TextView textView = this.a;
        if (textView == null) {
            cr3.w("textView");
            textView = null;
        }
        textView.setText(i);
    }

    public /* synthetic */ SearchFilterView(Context context, AttributeSet attributeSet, int i, int i2, nf1 nf1Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchFilterView(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
        this.e = new ArrayList();
        this.g = kotlin.b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.search.view.SearchFilterView$viewWidth$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf((ib8.d(context) - jk1.b(context, 24)) / 3);
            }
        });
        int b2 = jk1.b(context, 8);
        this.h = b2;
        int b3 = jk1.b(context, 6);
        this.i = b3;
        this.j = jk1.b(context, 24);
        setPadding(b2, b3, 0, b3);
        setBackgroundColor(ContextCompat.getColor(context, R.color.background_search_filter));
        h();
        e();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SearchFilterView);
        cr3.e(obtainStyledAttributes, "context.obtainStyledAttr…yleable.SearchFilterView)");
        String string = obtainStyledAttributes.getString(0);
        TextView textView = this.a;
        if (textView == null) {
            cr3.w("textView");
            textView = null;
        }
        textView.setText(string);
        obtainStyledAttributes.recycle();
        setOnClickListener(new View.OnClickListener() { // from class: o.gx6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchFilterView.c(SearchFilterView.this, view);
            }
        });
    }
}
