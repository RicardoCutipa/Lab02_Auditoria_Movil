package com.snaptube.plugin.extension.ins.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.snaptube.plugin.extension.ins.view.YoutubeSignInView;
import com.snaptube.premium.R;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R$\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/snaptube/plugin/extension/ins/view/YoutubeSignInView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/View$OnClickListener;", "a", "Landroid/view/View$OnClickListener;", "getOnSignInClickListener", "()Landroid/view/View$OnClickListener;", "setOnSignInClickListener", "(Landroid/view/View$OnClickListener;)V", "onSignInClickListener", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class YoutubeSignInView extends FrameLayout {
    public View.OnClickListener a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public YoutubeSignInView(@NotNull Context context) {
        this(context, null, 2, null);
        cr3.f(context, "context");
    }

    public static final void b(YoutubeSignInView youtubeSignInView, View view) {
        cr3.f(youtubeSignInView, "this$0");
        View.OnClickListener onClickListener = youtubeSignInView.a;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Nullable
    public final View.OnClickListener getOnSignInClickListener() {
        return this.a;
    }

    public final void setOnSignInClickListener(@Nullable View.OnClickListener onClickListener) {
        this.a = onClickListener;
    }

    public /* synthetic */ YoutubeSignInView(Context context, AttributeSet attributeSet, int i, nf1 nf1Var) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public YoutubeSignInView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        View.inflate(context, R.layout.youtube_sign_in_view, this);
        ((TextView) findViewById(R.id.sign_in)).setOnClickListener(new View.OnClickListener() { // from class: o.xa9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YoutubeSignInView.b(YoutubeSignInView.this, view);
            }
        });
    }
}
