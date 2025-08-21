package com.snaptube.premium.search;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import androidx.annotation.StringRes;
import androidx.core.widget.TextViewCompat;
import com.snaptube.ktx.view.ViewKt;
import com.snaptube.premium.R;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.us8;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0016B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\b\b\u0001\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\b\b\u0001\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/snaptube/premium/search/HomeSearchTextViewSwitcher;", "Landroid/widget/TextSwitcher;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/widget/TextView;", "getCurrentTextView", "()Landroid/widget/TextView;", "", "getCurrentText", "()Ljava/lang/CharSequence;", "", "text", "Lo/dd8;", "setText", "(I)V", "setCurrentText", "onAttachedToWindow", "()V", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nHomeSearchTextViewSwitcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeSearchTextViewSwitcher.kt\ncom/snaptube/premium/search/HomeSearchTextViewSwitcher\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,68:1\n1313#2,2:69\n*S KotlinDebug\n*F\n+ 1 HomeSearchTextViewSwitcher.kt\ncom/snaptube/premium/search/HomeSearchTextViewSwitcher\n*L\n44#1:69,2\n*E\n"})
/* loaded from: classes4.dex */
public final class HomeSearchTextViewSwitcher extends TextSwitcher {

    /* loaded from: classes4.dex */
    public static final class a implements ViewSwitcher.ViewFactory {
        public final Context a;

        public a(Context context) {
            cr3.f(context, "context");
            this.a = context;
        }

        @Override // android.widget.ViewSwitcher.ViewFactory
        public View makeView() {
            TextView textView = new TextView(this.a);
            TextViewCompat.o(textView, R.style.TextAppearance_Search);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setSingleLine(true);
            textView.setGravity(8388627);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, textView.getContext().getResources().getDimensionPixelSize(R.dimen.search_hint_textview_height));
            layoutParams.gravity = 16;
            textView.setLayoutParams(layoutParams);
            return textView;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeSearchTextViewSwitcher(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        setInAnimation(AnimationUtils.loadAnimation(context, R.anim.in_animator));
        setOutAnimation(AnimationUtils.loadAnimation(context, R.anim.out_animator));
        setFactory(new a(context));
    }

    private final TextView getCurrentTextView() {
        View currentView = getCurrentView();
        cr3.d(currentView, "null cannot be cast to non-null type android.widget.TextView");
        return (TextView) currentView;
    }

    @Nullable
    public final CharSequence getCurrentText() {
        return getCurrentTextView().getText();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        for (View view : us8.b(this)) {
            View rootView = getRootView();
            if (rootView != null) {
                cr3.e(rootView, "rootView");
                if (ViewKt.h(rootView)) {
                    i = 4;
                    view.setTextDirection(i);
                }
            }
            i = 3;
            view.setTextDirection(i);
        }
    }

    public final void setCurrentText(@StringRes int i) {
        setCurrentText(getContext().getString(i));
    }

    public final void setText(@StringRes int i) {
        setText(getContext().getString(i));
    }
}
