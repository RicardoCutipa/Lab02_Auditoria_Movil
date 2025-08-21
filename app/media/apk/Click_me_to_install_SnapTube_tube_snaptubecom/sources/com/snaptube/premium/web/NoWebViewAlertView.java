package com.snaptube.premium.web;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.snaptube.premium.web.NoWebViewAlertView;
import com.snaptube.premium.web.a;
import com.wandoujia.base.R$string;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.q48;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/snaptube/premium/web/NoWebViewAlertView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lo/dd8;", "onFinishInflate", "()V", "Lcom/snaptube/premium/web/a$a;", "action", "setReloadAction", "(Lcom/snaptube/premium/web/a$a;)V", "Landroid/view/View;", "a", "Landroid/view/View;", "installWebView", "b", "reloadBtn", "base_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class NoWebViewAlertView extends LinearLayout {
    public View a;
    public View b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoWebViewAlertView(@NotNull Context context) {
        super(context);
        cr3.f(context, "context");
    }

    public static final void c(View view) {
        List<ResolveInfo> list;
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("market://details?id=com.google.android.webview"));
        PackageManager packageManager = view.getContext().getPackageManager();
        if (packageManager != null) {
            list = packageManager.queryIntentActivities(intent, 0);
        } else {
            list = null;
        }
        if (list != null && list.size() > 0) {
            view.getContext().startActivity(intent);
        } else {
            q48.l(view.getContext(), R$string.vip_fail_launch_google_play);
        }
    }

    public static final void d(NoWebViewAlertView noWebViewAlertView, View view) {
        cr3.f(noWebViewAlertView, "this$0");
        noWebViewAlertView.getClass();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        View findViewById = findViewById(com.wandoujia.base.R$id.install_google_play_webview_btn);
        this.a = findViewById;
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: o.e55
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NoWebViewAlertView.c(view);
                }
            });
        }
        View findViewById2 = findViewById(com.wandoujia.base.R$id.reload_webview_btn);
        this.b = findViewById2;
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(new View.OnClickListener() { // from class: o.f55
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NoWebViewAlertView.d(NoWebViewAlertView.this, view);
                }
            });
        }
    }

    public final void setReloadAction(@Nullable a.InterfaceC0444a interfaceC0444a) {
        int i;
        View view = this.b;
        if (view != null) {
            if (interfaceC0444a == null) {
                i = 8;
            } else {
                i = 0;
            }
            view.setVisibility(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoWebViewAlertView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoWebViewAlertView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
    }
}
