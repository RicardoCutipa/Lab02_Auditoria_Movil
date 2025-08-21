package com.dayuwuxian.clean.ui.large;

import android.os.Bundle;
import android.view.View;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.ui.base.BaseCleanFragment;
import com.dayuwuxian.clean.ui.large.ScanLargeFileEndFragment;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.R$string;
import com.wandoujia.base.utils.RxBus;
import java.util.List;
import kotlin.Metadata;
import kotlin.b;
import o.cr3;
import o.dd8;
import o.i14;
import o.nf1;
import o.pu6;
import o.qr7;
import o.tu2;
import o.vu2;
import o.w3;
import o.yh;
import o.zr7;
import org.jetbrains.annotations.NotNull;
import rx.c;
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0003R\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/dayuwuxian/clean/ui/large/ScanLargeFileEndFragment;", "Lcom/dayuwuxian/clean/ui/base/BaseCleanFragment;", "<init>", "()V", "", "Lsnap/clean/boost/fast/security/master/data/JunkInfo;", "list", "Lo/dd8;", "C3", "(Ljava/util/List;)V", "", "Q2", "()I", "Y2", "onDestroyView", "x3", "", "n", "Lo/i14;", "y3", "()Ljava/lang/String;", "mFrom", o.a, "Ljava/util/List;", "junkInfoList", "Lo/qr7;", TtmlNode.TAG_P, "Lo/qr7;", "mDataChangeSubscription", "q", "a", "clean_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public final class ScanLargeFileEndFragment extends BaseCleanFragment {
    public static final a q = new a(null);
    public final i14 n = b.b(new tu2() { // from class: com.dayuwuxian.clean.ui.large.ScanLargeFileEndFragment$mFrom$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final String invoke() {
            String string;
            Bundle arguments = ScanLargeFileEndFragment.this.getArguments();
            return (arguments == null || (string = arguments.getString("from")) == null) ? "" : string;
        }
    });

    /* renamed from: o  reason: collision with root package name */
    public List f98o;
    public qr7 p;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public final ScanLargeFileEndFragment a(String str, List list) {
            cr3.f(list, "list");
            ScanLargeFileEndFragment scanLargeFileEndFragment = new ScanLargeFileEndFragment();
            Bundle arguments = scanLargeFileEndFragment.getArguments();
            if (arguments != null) {
                arguments.putString("from", str);
            }
            scanLargeFileEndFragment.C3(list);
            return scanLargeFileEndFragment;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A3(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void B3(Throwable th) {
        ProductionEnv.throwExceptForDebugging(th);
    }

    public static final void z3(ScanLargeFileEndFragment scanLargeFileEndFragment, View view) {
        cr3.f(scanLargeFileEndFragment, "this$0");
        scanLargeFileEndFragment.onBackPressed();
    }

    public final void C3(List list) {
        cr3.f(list, "list");
        this.f98o = list;
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public int Q2() {
        return R$layout.fragment_large_file_empty;
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public void Y2() {
        p3(R$string.large_files);
        O2(R$id.tv_large_file_finish).setOnClickListener(new View.OnClickListener() { // from class: o.bt6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScanLargeFileEndFragment.z3(ScanLargeFileEndFragment.this, view);
            }
        });
        c W = RxBus.d().c(1219).x0(pu6.d()).W(yh.c());
        final vu2 vu2Var = new vu2() { // from class: com.dayuwuxian.clean.ui.large.ScanLargeFileEndFragment$init$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                ScanLargeFileEndFragment.this.x3();
            }
        };
        this.p = W.s0(new w3() { // from class: o.ct6
            @Override // o.w3
            public final void call(Object obj) {
                ScanLargeFileEndFragment.A3(vu2.this, obj);
            }
        }, new w3() { // from class: o.dt6
            @Override // o.w3
            public final void call(Object obj) {
                ScanLargeFileEndFragment.B3((Throwable) obj);
            }
        });
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        zr7.a(this.p);
        super.onDestroyView();
    }

    public final void x3() {
        List list = this.f98o;
        List list2 = null;
        if (list == null) {
            cr3.w("junkInfoList");
            list = null;
        }
        if (!list.isEmpty()) {
            List list3 = this.f98o;
            if (list3 == null) {
                cr3.w("junkInfoList");
            } else {
                list2 = list3;
            }
            I2(ScanLargeFileFragment.F5(list2, y3()), false);
        }
    }

    public final String y3() {
        return (String) this.n.getValue();
    }
}
