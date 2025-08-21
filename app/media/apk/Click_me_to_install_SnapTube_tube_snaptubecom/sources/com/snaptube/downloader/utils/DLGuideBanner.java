package com.snaptube.downloader.utils;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.bumptech.glide.a;
import com.mbridge.msdk.c.h;
import com.snaptube.downloader.utils.DLGuideBanner;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import o.cr3;
import o.j03;
import o.nf1;
import o.tu2;
import o.wq7;
import o.xi6;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\rJ%\u0010\u0013\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0019\u0010\u0018J\u001b\u0010\u001b\u001a\u00020\u00002\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/snaptube/downloader/utils/DLGuideBanner;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "titleStr", h.a, "(Ljava/lang/CharSequence;)Lcom/snaptube/downloader/utils/DLGuideBanner;", "messageStr", "j", "Lkotlin/Function0;", "Lo/dd8;", "launchGP", "d", "(Ljava/lang/CharSequence;Lo/tu2;)Lcom/snaptube/downloader/utils/DLGuideBanner;", "", "url", "i", "(Ljava/lang/String;)Lcom/snaptube/downloader/utils/DLGuideBanner;", c.a, "closeAction", f.c, "(Lo/tu2;)Lcom/snaptube/downloader/utils/DLGuideBanner;", "Lo/j03;", "a", "Lo/j03;", "viewBinding", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class DLGuideBanner extends FrameLayout {
    public final j03 a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DLGuideBanner(@NotNull Context context) {
        this(context, null, 0, 6, null);
        cr3.f(context, "context");
    }

    public static final void e(tu2 tu2Var, View view) {
        cr3.f(tu2Var, "$launchGP");
        tu2Var.invoke();
    }

    public static final void g(tu2 tu2Var, View view) {
        cr3.f(tu2Var, "$closeAction");
        tu2Var.invoke();
    }

    public final DLGuideBanner c(String str) {
        a.v(getContext()).y(str).a(new xi6().e0(R.drawable.pic_browser_banner_bg)).H0(this.a.b);
        return this;
    }

    public final DLGuideBanner d(CharSequence charSequence, final tu2 tu2Var) {
        cr3.f(tu2Var, "launchGP");
        this.a.c.setText(charSequence);
        this.a.c.setOnClickListener(new View.OnClickListener() { // from class: o.ga1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DLGuideBanner.e(tu2.this, view);
            }
        });
        return this;
    }

    public final DLGuideBanner f(final tu2 tu2Var) {
        cr3.f(tu2Var, "closeAction");
        this.a.d.setOnClickListener(new View.OnClickListener() { // from class: o.fa1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DLGuideBanner.g(tu2.this, view);
            }
        });
        return this;
    }

    public final DLGuideBanner h(CharSequence charSequence) {
        if (charSequence != null && !wq7.A(charSequence)) {
            this.a.h.setVisibility(0);
            this.a.h.setText(charSequence);
        } else {
            this.a.h.setVisibility(8);
        }
        return this;
    }

    public final DLGuideBanner i(String str) {
        a.v(getContext()).y(str).a(new xi6().e0(R.drawable.ic_downloaded_popup_larkbrowser)).H0(this.a.f);
        return this;
    }

    public final DLGuideBanner j(CharSequence charSequence) {
        if (charSequence != null && !wq7.A(charSequence)) {
            this.a.g.setVisibility(0);
            this.a.g.setText(charSequence);
        } else {
            this.a.g.setVisibility(8);
        }
        return this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DLGuideBanner(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        cr3.f(context, "context");
    }

    public /* synthetic */ DLGuideBanner(Context context, AttributeSet attributeSet, int i, int i2, nf1 nf1Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DLGuideBanner(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
        j03 b = j03.b(LayoutInflater.from(context), this, true);
        cr3.e(b, "inflate(LayoutInflater.from(context), this, true)");
        this.a = b;
    }
}
