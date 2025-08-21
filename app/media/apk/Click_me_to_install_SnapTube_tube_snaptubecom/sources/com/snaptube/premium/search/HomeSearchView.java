package com.snaptube.premium.search;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.snaptube.premium.R;
import com.snaptube.premium.manager.SearchHistoryManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import o.cr3;
import o.e53;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\fR\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/snaptube/premium/search/HomeSearchView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lo/dd8;", "onFinishInflate", "()V", "", "getHint", "()Ljava/lang/String;", "hint", "setHint", "(Ljava/lang/String;)V", "setDefaultHint", "Lo/e53;", "a", "Lo/e53;", "getBinding", "()Lo/e53;", "binding", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class HomeSearchView extends LinearLayout {
    public final e53 a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HomeSearchView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        cr3.f(context, "context");
    }

    @NotNull
    public final e53 getBinding() {
        return this.a;
    }

    @Nullable
    public final String getHint() {
        CharSequence currentText = this.a.e.getCurrentText();
        if (currentText != null) {
            return currentText.toString();
        }
        return null;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        List f = SearchHistoryManager.d().f();
        if (f == null || f.isEmpty()) {
            setDefaultHint();
        }
    }

    public final void setDefaultHint() {
        this.a.e.setCurrentText(R.string.search_to_download);
    }

    public final void setHint(@NotNull String str) {
        String hint;
        cr3.f(str, "hint");
        if (!TextUtils.equals(getHint(), str) && (hint = getHint()) != null && hint.length() != 0) {
            this.a.e.setText(str);
        } else {
            this.a.e.setCurrentText(str);
        }
    }

    public /* synthetic */ HomeSearchView(Context context, AttributeSet attributeSet, int i, int i2, nf1 nf1Var) {
        this(context, attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HomeSearchView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
        e53 b = e53.b(LayoutInflater.from(context), this);
        cr3.e(b, "inflate(LayoutInflater.from(context), this)");
        this.a = b;
    }
}
