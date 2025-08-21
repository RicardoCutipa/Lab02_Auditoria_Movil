package com.snaptube.premium.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.search.SearchConst$SearchFrom;
import com.snaptube.premium.search.SearchConst$SearchType;
import com.snaptube.premium.views.DownloadEmptyView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.nf1;
import o.qr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 #2\u00020\u0001:\u0002$%B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006&"}, d2 = {"Lcom/snaptube/premium/views/DownloadEmptyView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lo/dd8;", "p0", "()V", "", "visible", "o0", "(Z)Lcom/snaptube/premium/views/DownloadEmptyView;", "Lcom/snaptube/premium/views/DownloadEmptyView$b;", "options", "r0", "(Lcom/snaptube/premium/views/DownloadEmptyView$b;)Lcom/snaptube/premium/views/DownloadEmptyView;", "", "resId", "q0", "(I)Lcom/snaptube/premium/views/DownloadEmptyView;", "Landroid/view/View;", "z", "Landroid/view/View;", "searchView", "Landroid/view/View$OnClickListener;", "A", "Landroid/view/View$OnClickListener;", "searchClickListener", "Lo/qr3;", "B", "Lo/qr3;", "binding", "C", "a", "b", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nDownloadEmptyView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadEmptyView.kt\ncom/snaptube/premium/views/DownloadEmptyView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,104:1\n262#2,2:105\n*S KotlinDebug\n*F\n+ 1 DownloadEmptyView.kt\ncom/snaptube/premium/views/DownloadEmptyView\n*L\n54#1:105,2\n*E\n"})
/* loaded from: classes4.dex */
public final class DownloadEmptyView extends ConstraintLayout {
    public static final a C = new a(null);
    public View.OnClickListener A;
    public final qr3 B;
    public final View z;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public static /* synthetic */ DownloadEmptyView b(a aVar, Context context, int i, boolean z, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                z = false;
            }
            return aVar.a(context, i, z);
        }

        public final DownloadEmptyView a(Context context, int i, boolean z) {
            cr3.f(context, "context");
            DownloadEmptyView downloadEmptyView = new DownloadEmptyView(context, null, 2, null);
            downloadEmptyView.o0(z);
            downloadEmptyView.q0(i);
            return downloadEmptyView;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {
        public Integer a;
        public Integer b;
        public Integer c;
        public Integer d;
        public View.OnClickListener e;

        public final View.OnClickListener a() {
            return this.e;
        }

        public final Integer b() {
            return this.d;
        }

        public final Integer c() {
            return this.c;
        }

        public final Integer d() {
            return this.b;
        }

        public final Integer e() {
            return this.a;
        }

        public final void f(View.OnClickListener onClickListener) {
            this.e = onClickListener;
        }

        public final void g(Integer num) {
            this.d = num;
        }

        public final void h(Integer num) {
            this.c = num;
        }

        public final void i(Integer num) {
            this.b = num;
        }

        public final void j(Integer num) {
            this.a = num;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DownloadEmptyView(@NotNull Context context) {
        this(context, null, 2, null);
        cr3.f(context, "context");
    }

    public static final void n0(DownloadEmptyView downloadEmptyView, View view) {
        cr3.f(downloadEmptyView, "this$0");
        downloadEmptyView.p0();
        View.OnClickListener onClickListener = downloadEmptyView.A;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public final DownloadEmptyView o0(boolean z) {
        int i;
        View view = this.z;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        return this;
    }

    public final void p0() {
        NavigationManager.j0(getContext(), SearchConst$SearchType.VIDEO, "", SearchConst$SearchFrom.MY_FILES_WITH_NO_FILE.getFromKey(), true);
        ReportPropertyBuilder.e().setEventName("Click").setAction("click_myfiles_download_no_file_search").reportEvent();
    }

    public final DownloadEmptyView q0(int i) {
        this.B.e.setText(getContext().getString(i));
        return this;
    }

    public final DownloadEmptyView r0(b bVar) {
        cr3.f(bVar, "options");
        Integer e = bVar.e();
        if (e != null) {
            this.B.e.setText(e.intValue());
        }
        Integer d = bVar.d();
        if (d != null) {
            this.B.c.setImageResource(d.intValue());
        }
        Integer c = bVar.c();
        if (c != null) {
            this.B.f.setText(c.intValue());
        }
        Integer b2 = bVar.b();
        if (b2 != null) {
            this.B.b.setImageResource(b2.intValue());
        }
        View.OnClickListener a2 = bVar.a();
        if (a2 != null) {
            this.z.setOnClickListener(a2);
        }
        return this;
    }

    public /* synthetic */ DownloadEmptyView(Context context, AttributeSet attributeSet, int i, nf1 nf1Var) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DownloadEmptyView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        qr3 b2 = qr3.b(LayoutInflater.from(context), this);
        cr3.e(b2, "inflate(LayoutInflater.from(context),this)");
        this.B = b2;
        View findViewById = findViewById(R.id.ll_download_empty_search);
        cr3.e(findViewById, "findViewById(R.id.ll_download_empty_search)");
        this.z = findViewById;
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: o.bq1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DownloadEmptyView.n0(DownloadEmptyView.this, view);
            }
        });
    }
}
