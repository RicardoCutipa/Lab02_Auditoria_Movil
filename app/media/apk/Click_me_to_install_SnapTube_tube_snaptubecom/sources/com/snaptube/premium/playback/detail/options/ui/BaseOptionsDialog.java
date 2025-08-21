package com.snaptube.premium.playback.detail.options.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.player_guide.c;
import com.snaptube.premium.R;
import com.snaptube.premium.playback.detail.options.ui.BaseOptionsDialog;
import com.wandoujia.base.view.EventDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.e7;
import o.io7;
import o.th7;
import o.v45;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0014\u001a\u00020\r8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/snaptube/premium/playback/detail/options/ui/BaseOptionsDialog;", "Lcom/wandoujia/base/view/EventDialog;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "show", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "a", "Landroidx/recyclerview/widget/RecyclerView;", c.a, "()Landroidx/recyclerview/widget/RecyclerView;", "d", "(Landroidx/recyclerview/widget/RecyclerView;)V", "rvItems", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nBaseOptionsDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseOptionsDialog.kt\ncom/snaptube/premium/playback/detail/options/ui/BaseOptionsDialog\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,82:1\n162#2,8:83\n*S KotlinDebug\n*F\n+ 1 BaseOptionsDialog.kt\ncom/snaptube/premium/playback/detail/options/ui/BaseOptionsDialog\n*L\n75#1:83,8\n*E\n"})
/* loaded from: classes4.dex */
public abstract class BaseOptionsDialog extends EventDialog {
    public RecyclerView a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BaseOptionsDialog(android.content.Context r2) {
        /*
            r1 = this;
            java.lang.String r0 = "context"
            o.cr3.f(r2, r0)
            boolean r0 = o.e7.l(r2)
            if (r0 == 0) goto Lf
            r0 = 2131886394(0x7f12013a, float:1.9407366E38)
            goto L12
        Lf:
            r0 = 2131886392(0x7f120138, float:1.9407362E38)
        L12:
            r1.<init>(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.playback.detail.options.ui.BaseOptionsDialog.<init>(android.content.Context):void");
    }

    public static final void e(BaseOptionsDialog baseOptionsDialog, DialogInterface dialogInterface) {
        cr3.f(baseOptionsDialog, "this$0");
        View findViewById = baseOptionsDialog.findViewById(R.id.rv_items);
        cr3.e(findViewById, "findViewById(com.snaptub…mixed_list.R.id.rv_items)");
        findViewById.setPadding(findViewById.getPaddingLeft(), findViewById.getPaddingTop(), findViewById.getPaddingRight(), th7.d(baseOptionsDialog.getContext()));
    }

    public final RecyclerView c() {
        RecyclerView recyclerView = this.a;
        if (recyclerView != null) {
            return recyclerView;
        }
        cr3.w("rvItems");
        return null;
    }

    public final void d(RecyclerView recyclerView) {
        cr3.f(recyclerView, "<set-?>");
        this.a = recyclerView;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        View view;
        super.onCreate(bundle);
        setContentView(R.layout.dialog_playback_options);
        View findViewById = findViewById(R.id.rv_items);
        cr3.e(findViewById, "findViewById(com.snaptub…mixed_list.R.id.rv_items)");
        d((RecyclerView) findViewById);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (e7.l(window.getContext())) {
                attributes.width = -2;
                attributes.height = -1;
                attributes.gravity = 8388613;
                Window window2 = getWindow();
                if (window2 != null) {
                    view = window2.getDecorView();
                } else {
                    view = null;
                }
                if (view != null) {
                    view.setSystemUiVisibility(5638);
                }
            } else {
                attributes.width = -1;
                attributes.height = -2;
                attributes.gravity = 80;
                window.setFlags(67108864, 67108864);
                window.setFlags(134217728, 134217728);
                Context context = window.getContext();
                cr3.e(context, "context");
                io7.r(window, window.getContext().getResources().getColor(R.color.bg), window.getContext().getResources().getColor(R.color.blue50), !v45.b(context), false, 8, null);
            }
            window.setAttributes(attributes);
        }
    }

    @Override // com.wandoujia.base.view.EventDialog, android.app.Dialog
    public void show() {
        Window window = getWindow();
        if (window != null) {
            window.setFlags(8, 8);
        }
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: o.u50
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                BaseOptionsDialog.e(BaseOptionsDialog.this, dialogInterface);
            }
        });
        super.show();
        Window window2 = getWindow();
        if (window2 != null) {
            window2.clearFlags(8);
        }
    }
}
