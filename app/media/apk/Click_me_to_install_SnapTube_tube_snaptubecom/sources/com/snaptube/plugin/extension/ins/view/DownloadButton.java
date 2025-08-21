package com.snaptube.plugin.extension.ins.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.snaptube.player_guide.c;
import com.snaptube.plugin.extension.ins.view.DownloadButton;
import com.snaptube.premium.R;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.gn0;
import o.jv2;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 &2\u00020\u0001:\u0002\u0016'B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0014R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR6\u0010#\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0016\u0010%\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010$¨\u0006("}, d2 = {"Lcom/snaptube/plugin/extension/ins/view/DownloadButton;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/snaptube/plugin/extension/ins/view/DownloadButton$Status;", "status", "Lo/dd8;", "d", "(Lcom/snaptube/plugin/extension/ins/view/DownloadButton$Status;)V", "", "resId", "setText", "(I)V", "", "enabled", "setEnabled", "(Z)V", c.a, "a", "Lcom/snaptube/plugin/extension/ins/view/DownloadButton$Status;", "Lo/gn0;", "b", "Lo/gn0;", "rootBinding", "Lkotlin/Function2;", "Landroid/view/View;", "Lo/jv2;", "getOnClick", "()Lo/jv2;", "setOnClick", "(Lo/jv2;)V", "onClick", "Z", "enableWhenNormal", "e", "Status", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nDownloadButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadButton.kt\ncom/snaptube/plugin/extension/ins/view/DownloadButton\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,93:1\n262#2,2:94\n262#2,2:96\n262#2,2:98\n262#2,2:100\n262#2,2:102\n262#2,2:104\n*S KotlinDebug\n*F\n+ 1 DownloadButton.kt\ncom/snaptube/plugin/extension/ins/view/DownloadButton\n*L\n56#1:94,2\n57#1:96,2\n61#1:98,2\n63#1:100,2\n67#1:102,2\n69#1:104,2\n*E\n"})
/* loaded from: classes3.dex */
public final class DownloadButton extends FrameLayout {
    public static final a e = new a(null);
    public Status a;
    public final gn0 b;
    public jv2 c;
    public boolean d;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/snaptube/plugin/extension/ins/view/DownloadButton$Status;", "", "(Ljava/lang/String;I)V", "NORMAL", "LOADING", "RETRY", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public enum Status {
        NORMAL,
        LOADING,
        RETRY
    }

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Status.values().length];
            try {
                iArr[Status.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Status.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Status.RETRY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DownloadButton(@NotNull Context context) {
        this(context, null, 2, null);
        cr3.f(context, "context");
    }

    public static final void b(DownloadButton downloadButton, View view) {
        cr3.f(downloadButton, "this$0");
        jv2 jv2Var = downloadButton.c;
        if (jv2Var != null) {
            cr3.e(view, "it");
            jv2Var.invoke(view, downloadButton.a);
        }
    }

    public final void c(boolean z) {
        setSelected(z);
        super.setEnabled(z);
    }

    public final void d(Status status) {
        cr3.f(status, "status");
        this.a = status;
        int i = b.a[status.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    c(this.d);
                    LinearLayout linearLayout = this.b.b;
                    cr3.e(linearLayout, "rootBinding.llLoadingView");
                    linearLayout.setVisibility(8);
                    TextView textView = this.b.d;
                    cr3.e(textView, "switchStatus$lambda$1");
                    textView.setVisibility(0);
                    textView.setText(R.string.Retry);
                    return;
                }
                return;
            }
            c(false);
            LinearLayout linearLayout2 = this.b.b;
            cr3.e(linearLayout2, "rootBinding.llLoadingView");
            linearLayout2.setVisibility(0);
            this.b.c.setIndeterminateMode(true);
            TextView textView2 = this.b.d;
            cr3.e(textView2, "rootBinding.tvDownload");
            textView2.setVisibility(8);
            return;
        }
        c(this.d);
        LinearLayout linearLayout3 = this.b.b;
        cr3.e(linearLayout3, "rootBinding.llLoadingView");
        linearLayout3.setVisibility(8);
        TextView textView3 = this.b.d;
        cr3.e(textView3, "rootBinding.tvDownload");
        textView3.setVisibility(0);
    }

    @Nullable
    public final jv2 getOnClick() {
        return this.c;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        this.d = z;
        Status status = this.a;
        if (status == Status.NORMAL || status == Status.RETRY) {
            d(status);
        }
    }

    public final void setOnClick(@Nullable jv2 jv2Var) {
        this.c = jv2Var;
    }

    public final void setText(int i) {
        this.b.d.setText(i);
    }

    public /* synthetic */ DownloadButton(Context context, AttributeSet attributeSet, int i, nf1 nf1Var) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DownloadButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        Status status = Status.NORMAL;
        this.a = status;
        gn0 b2 = gn0.b(LayoutInflater.from(context), this, true);
        cr3.e(b2, "inflate(LayoutInflater.from(context), this, true)");
        this.b = b2;
        this.d = true;
        setBackgroundResource(R.drawable.bg_button_download);
        d(status);
        setOnClickListener(new View.OnClickListener() { // from class: o.tp1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DownloadButton.b(DownloadButton.this, view);
            }
        });
    }
}
