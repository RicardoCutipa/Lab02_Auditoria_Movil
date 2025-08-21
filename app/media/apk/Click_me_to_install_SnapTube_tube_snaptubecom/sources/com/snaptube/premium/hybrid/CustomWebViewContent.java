package com.snaptube.premium.hybrid;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.snaptube.premium.R;
import com.snaptube.premium.web.NoCrashWebView;
import com.snaptube.premium.web.a;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/snaptube/premium/hybrid/CustomWebViewContent;", "Lcom/snaptube/premium/hybrid/BaseWebViewCompatContent;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/webkit/WebView;", "b", "()Landroid/webkit/WebView;", "Landroid/view/View;", "a", "()Landroid/view/View;", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class CustomWebViewContent extends BaseWebViewCompatContent {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CustomWebViewContent(@NotNull Context context) {
        this(context, null, 0, 6, null);
        cr3.f(context, "context");
    }

    @Override // com.snaptube.premium.hybrid.BaseWebViewCompatContent
    public View a() {
        return LayoutInflater.from(getContext()).inflate(R.layout.webview_error_view, (ViewGroup) null);
    }

    @Override // com.snaptube.premium.hybrid.BaseWebViewCompatContent
    public WebView b() {
        try {
            return a.d(getContext(), NoCrashWebView.class);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CustomWebViewContent(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        cr3.f(context, "context");
    }

    public /* synthetic */ CustomWebViewContent(Context context, AttributeSet attributeSet, int i, int i2, nf1 nf1Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CustomWebViewContent(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
    }
}
