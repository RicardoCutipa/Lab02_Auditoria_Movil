package com.wandoujia.zendesk.main;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.OnBackPressedDispatcher;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.n;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.base.BaseFragment;
import com.snaptube.permission.PermissionHelper;
import com.snaptube.permission.a;
import com.snaptube.ui.anim.ViewAnimator;
import com.snaptube.ui.library.R$drawable;
import com.snaptube.util.ViewExtKt;
import com.wandoujia.base.R$string;
import com.wandoujia.zendesk.FeedbackViewModel;
import com.wandoujia.zendesk.history.HistoryFeedbackFragment;
import com.wandoujia.zendesk.imagechoice.ZendeskFileChooseActivity;
import com.wandoujia.zendesk.main.ChoiceFileAdapter;
import com.wandoujia.zendesk.main.ZendeskDraftManager;
import com.wandoujia.zendesk.main.ZendeskMainFragment;
import com.wandoujia.zendesk.main.ZendeskMainViewModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.cr3;
import o.dd8;
import o.ef5;
import o.eg2;
import o.hf8;
import o.i14;
import o.j24;
import o.jt2;
import o.k24;
import o.mt8;
import o.mv2;
import o.nf1;
import o.no5;
import o.nt8;
import o.pn2;
import o.q48;
import o.rd5;
import o.sq5;
import o.tu2;
import o.um3;
import o.us8;
import o.uv2;
import o.ve6;
import o.vu2;
import o.wq7;
import o.xm3;
import o.z35;
import o.zd0;
import o.zp7;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0013\b\u0016\u0018\u0000 \u007f2\u00020\u00012\u00020\u0002:\u0002\u0080\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u001d\u0010\u0013\u001a\u00020\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u0017\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\fJ\u0017\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\fJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u0019\u0010\"\u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J+\u0010+\u001a\u00020*2\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00052\u0006\u0010-\u001a\u00020*H\u0014¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0005H\u0014¢\u0006\u0004\b0\u0010\u0004J\u000f\u00101\u001a\u00020\u0005H\u0014¢\u0006\u0004\b1\u0010\u0004J\u000f\u00102\u001a\u00020\u0005H\u0014¢\u0006\u0004\b2\u0010\u0004J\u000f\u00103\u001a\u00020 H\u0014¢\u0006\u0004\b3\u00104J!\u00108\u001a\u00020\u00052\u0006\u00106\u001a\u0002052\b\u00107\u001a\u0004\u0018\u000105H\u0014¢\u0006\u0004\b8\u00109J\u001d\u0010;\u001a\u00020\u00052\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011H\u0014¢\u0006\u0004\b;\u0010\u0014J\u0011\u0010<\u001a\u0004\u0018\u000105H\u0014¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u000205H\u0014¢\u0006\u0004\b>\u0010=J\u000f\u0010?\u001a\u00020\tH\u0014¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\tH\u0014¢\u0006\u0004\bA\u0010@J\u000f\u0010B\u001a\u00020\u0005H\u0016¢\u0006\u0004\bB\u0010\u0004J)\u0010G\u001a\u00020\u00052\u0006\u0010C\u001a\u00020\t2\u0006\u0010D\u001a\u00020\t2\b\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020 H\u0016¢\u0006\u0004\bI\u00104R\u001b\u0010O\u001a\u00020J8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u001b\u0010T\u001a\u00020P8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010L\u001a\u0004\bR\u0010SR\u0018\u0010X\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR$\u0010`\u001a\u0004\u0018\u00010Y8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R$\u0010h\u001a\u0004\u0018\u00010a8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u001b\u0010m\u001a\u00020i8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bj\u0010L\u001a\u0004\bk\u0010lR\u0016\u0010q\u001a\u00020n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010t\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010v\u001a\u00020n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010pR\u0016\u0010y\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0018\u0010|\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010~\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010s¨\u0006\u0081\u0001"}, d2 = {"Lcom/wandoujia/zendesk/main/ZendeskMainFragment;", "Lcom/snaptube/base/BaseFragment;", "Lo/ef5;", "<init>", "()V", "Lo/dd8;", "x3", "D3", "r3", "", "scrollY", "Q3", "(I)V", "z3", "U3", "H3", "E3", "Lkotlin/Function0;", "onNavigate", "F3", "(Lo/tu2;)V", "K3", "P3", "O3", "q3", "M3", "R3", "V3", GuardianManager.COUNT, "S3", "T3", "G3", "", "clear", "I3", "(Z)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "I2", "(Landroid/view/View;)V", "C3", "y3", "f3", "g3", "()Z", "", "contentDetail", "contract", "L3", "(Ljava/lang/String;Ljava/lang/String;)V", "onComplete", "N3", "p3", "()Ljava/lang/String;", "k3", "l3", "()I", "m3", "onDestroy", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onBackPressed", "Lo/jt2;", com.snaptube.player_guide.f.c, "Lo/i14;", "i3", "()Lo/jt2;", "binding", "Lcom/wandoujia/zendesk/main/ZendeskMainViewModel;", "g", "o3", "()Lcom/wandoujia/zendesk/main/ZendeskMainViewModel;", "viewModel", "Landroid/app/Dialog;", h.a, "Landroid/app/Dialog;", "sendConfirmDialog", "Lo/hf8;", "i", "Lo/hf8;", "n3", "()Lo/hf8;", "setUploadingDialog", "(Lo/hf8;)V", "uploadingDialog", "Lcom/wandoujia/zendesk/main/ChoiceFileAdapter;", "j", "Lcom/wandoujia/zendesk/main/ChoiceFileAdapter;", "h3", "()Lcom/wandoujia/zendesk/main/ChoiceFileAdapter;", "setAdapter", "(Lcom/wandoujia/zendesk/main/ChoiceFileAdapter;)V", PubnativeInsightCrashModel.ERROR_ADAPTER, "Lcom/wandoujia/zendesk/FeedbackViewModel;", CampaignEx.JSON_KEY_AD_K, "j3", "()Lcom/wandoujia/zendesk/FeedbackViewModel;", "feedbackViewModel", "", "l", "J", "startTime", "m", "I", "uploadMediaCount", "n", "uploadMediaFileSize", o.a, "Z", "updateSendBtnLayout", TtmlNode.TAG_P, "Ljava/lang/Boolean;", "needTranslateSendBtn", "q", "maxTranslationY", CampaignEx.JSON_KEY_AD_R, "a", "feedback_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nZendeskMainFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZendeskMainFragment.kt\ncom/wandoujia/zendesk/main/ZendeskMainFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 TextView.kt\nandroidx/core/widget/TextViewKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,513:1\n24#2:514\n56#3,10:515\n84#3,6:525\n65#4,16:531\n93#4,3:547\n329#5,4:550\n329#5,4:554\n*S KotlinDebug\n*F\n+ 1 ZendeskMainFragment.kt\ncom/wandoujia/zendesk/main/ZendeskMainFragment\n*L\n61#1:514\n62#1:515,10\n68#1:525,6\n189#1:531,16\n189#1:547,3\n231#1:550,4\n251#1:554,4\n*E\n"})
/* loaded from: classes4.dex */
public class ZendeskMainFragment extends BaseFragment implements ef5 {
    public static final a r = new a(null);
    public final i14 f = kotlin.b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.wandoujia.zendesk.main.ZendeskMainFragment$special$$inlined$viewBinding$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final jt2 invoke() {
            Object invoke = jt2.class.getDeclaredMethod(com.snaptube.player_guide.c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
            if (invoke != null) {
                return (jt2) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.wandoujia.feedback.databinding.FragmentZendeskMainBinding");
        }
    });
    public final i14 g;
    public Dialog h;
    public hf8 i;
    public ChoiceFileAdapter j;
    public final i14 k;
    public long l;
    public int m;
    public long n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f513o;
    public Boolean p;
    public int q;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ZendeskMainFragment.this.R3();
            ZendeskMainFragment.this.V3();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends RecyclerView.i {
        public c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void d(int i, int i2) {
            int i3;
            List data;
            super.d(i, i2);
            ZendeskMainFragment zendeskMainFragment = ZendeskMainFragment.this;
            ChoiceFileAdapter h3 = zendeskMainFragment.h3();
            if (h3 != null && (data = h3.getData()) != null) {
                i3 = data.size();
            } else {
                i3 = 0;
            }
            zendeskMainFragment.T3(i3);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void f(int i, int i2) {
            int i3;
            List data;
            super.f(i, i2);
            ZendeskMainFragment zendeskMainFragment = ZendeskMainFragment.this;
            ChoiceFileAdapter h3 = zendeskMainFragment.h3();
            if (h3 != null && (data = h3.getData()) != null) {
                i3 = data.size();
            } else {
                i3 = 0;
            }
            zendeskMainFragment.T3(i3);
        }
    }

    /* loaded from: classes4.dex */
    public static final class d implements PermissionHelper.a {
        public final /* synthetic */ tu2 a;

        public d(tu2 tu2Var) {
            this.a = tu2Var;
        }

        @Override // com.snaptube.permission.PermissionHelper.a
        public void a() {
        }

        @Override // com.snaptube.permission.PermissionHelper.a
        public void b() {
            this.a.invoke();
        }
    }

    /* loaded from: classes4.dex */
    public static final class e implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public e(vu2 vu2Var) {
            cr3.f(vu2Var, "function");
            this.a = vu2Var;
        }

        @Override // o.uv2
        public final mv2 a() {
            return this.a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof rd5) && (obj instanceof uv2)) {
                return cr3.a(a(), ((uv2) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }

        @Override // o.rd5
        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    /* loaded from: classes4.dex */
    public static final class f implements sq5.b {
        public f() {
        }

        @Override // o.sq5.b
        public void a(View view, sq5 sq5Var) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(sq5Var, "dialog");
            sq5.b.a.c(this, view, sq5Var);
            ZendeskMainFragment.this.K3();
            eg2.a.i("feedback_send_popup_confirm", ZendeskMainFragment.this.k3());
        }

        @Override // o.sq5.b
        public void b(View view, sq5 sq5Var) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(sq5Var, "dialog");
            sq5.b.a.b(this, view, sq5Var);
            eg2.a.i("feedback_send_popup_cancel", ZendeskMainFragment.this.k3());
        }

        @Override // o.sq5.b
        public void c(sq5 sq5Var) {
            cr3.f(sq5Var, "dialog");
            sq5.b.a.a(this, sq5Var);
            ZendeskMainFragment.this.h = null;
        }
    }

    public ZendeskMainFragment() {
        final tu2 tu2Var = new tu2() { // from class: com.wandoujia.zendesk.main.ZendeskMainFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.g = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(ZendeskMainViewModel.class), new tu2() { // from class: com.wandoujia.zendesk.main.ZendeskMainFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final mt8 invoke() {
                mt8 viewModelStore = ((nt8) tu2.this.invoke()).getViewModelStore();
                cr3.e(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, new tu2() { // from class: com.wandoujia.zendesk.main.ZendeskMainFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final n.b invoke() {
                Object invoke = tu2.this.invoke();
                androidx.lifecycle.d dVar = invoke instanceof androidx.lifecycle.d ? (androidx.lifecycle.d) invoke : null;
                n.b defaultViewModelProviderFactory = dVar != null ? dVar.getDefaultViewModelProviderFactory() : null;
                if (defaultViewModelProviderFactory == null) {
                    defaultViewModelProviderFactory = this.getDefaultViewModelProviderFactory();
                }
                cr3.e(defaultViewModelProviderFactory, "(ownerProducer() as? Has…tViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
        this.k = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(FeedbackViewModel.class), new tu2() { // from class: com.wandoujia.zendesk.main.ZendeskMainFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final mt8 invoke() {
                mt8 viewModelStore = Fragment.this.requireActivity().getViewModelStore();
                cr3.e(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new tu2() { // from class: com.wandoujia.zendesk.main.ZendeskMainFragment$special$$inlined$activityViewModels$default$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final n.b invoke() {
                n.b defaultViewModelProviderFactory = Fragment.this.requireActivity().getDefaultViewModelProviderFactory();
                cr3.e(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
    }

    public static final void A3(ZendeskMainFragment zendeskMainFragment) {
        cr3.f(zendeskMainFragment, "this$0");
        NestedScrollView nestedScrollView = zendeskMainFragment.i3().j;
        cr3.e(nestedScrollView, "binding.scrollView");
        zendeskMainFragment.q = us8.a(nestedScrollView, 0).getHeight() - zendeskMainFragment.i3().j.getHeight();
    }

    public static final void B3(ZendeskMainFragment zendeskMainFragment) {
        cr3.f(zendeskMainFragment, "this$0");
        zendeskMainFragment.U3();
        zendeskMainFragment.z3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G3() {
        i3().c.setText("");
        i3().b.setText("");
        T3(0);
        ChoiceFileAdapter choiceFileAdapter = this.j;
        if (choiceFileAdapter != null) {
            choiceFileAdapter.setList(null);
        }
        o3().n0();
        ViewAnimator.i(i3().b()).b(0.0f, 1.0f).f(800L).r();
    }

    public static /* synthetic */ void J3(ZendeskMainFragment zendeskMainFragment, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            zendeskMainFragment.I3(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: saveDraft");
    }

    private final FeedbackViewModel j3() {
        return (FeedbackViewModel) this.k.getValue();
    }

    private final void r3() {
        i3().g.setOnClickListener(new View.OnClickListener() { // from class: o.qd9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ZendeskMainFragment.s3(ZendeskMainFragment.this, view);
            }
        });
        i3().d.setOnClickListener(new View.OnClickListener() { // from class: o.rd9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ZendeskMainFragment.t3(ZendeskMainFragment.this, view);
            }
        });
        AppCompatEditText appCompatEditText = i3().c;
        cr3.e(appCompatEditText, "binding.editTextDetails");
        appCompatEditText.addTextChangedListener(new b());
        i3().j.setOnScrollChangeListener(new NestedScrollView.c() { // from class: o.sd9
            @Override // androidx.core.widget.NestedScrollView.c
            public final void a(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                ZendeskMainFragment.u3(ZendeskMainFragment.this, nestedScrollView, i, i2, i3, i4);
            }
        });
        i3().f588o.setOnClickListener(new View.OnClickListener() { // from class: o.td9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ZendeskMainFragment.v3(ZendeskMainFragment.this, view);
            }
        });
        i3().h.setOnClickListener(new View.OnClickListener() { // from class: o.ud9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ZendeskMainFragment.w3(ZendeskMainFragment.this, view);
            }
        });
    }

    public static final void s3(ZendeskMainFragment zendeskMainFragment, View view) {
        cr3.f(zendeskMainFragment, "this$0");
        zendeskMainFragment.f3();
    }

    public static final void t3(ZendeskMainFragment zendeskMainFragment, View view) {
        cr3.f(zendeskMainFragment, "this$0");
        zendeskMainFragment.E3();
    }

    public static final void u3(ZendeskMainFragment zendeskMainFragment, NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        cr3.f(zendeskMainFragment, "this$0");
        cr3.f(nestedScrollView, "v");
        zendeskMainFragment.Q3(i2);
    }

    public static final void v3(ZendeskMainFragment zendeskMainFragment, View view) {
        View currentFocus;
        cr3.f(zendeskMainFragment, "this$0");
        FragmentActivity activity = zendeskMainFragment.getActivity();
        if (activity != null && (currentFocus = activity.getCurrentFocus()) != null) {
            currentFocus.clearFocus();
        }
        zendeskMainFragment.M3();
        eg2.a.k("feedback_send", zendeskMainFragment.k3(), zendeskMainFragment.p3());
    }

    public static final void w3(ZendeskMainFragment zendeskMainFragment, View view) {
        View view2;
        int i;
        cr3.f(zendeskMainFragment, "this$0");
        FragmentActivity activity = zendeskMainFragment.getActivity();
        if (activity != null) {
            view2 = activity.getCurrentFocus();
        } else {
            view2 = null;
        }
        xm3.c(view2);
        zendeskMainFragment.q3();
        eg2 eg2Var = eg2.a;
        Integer num = (Integer) zendeskMainFragment.j3().i0().f();
        boolean z = false;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        if (i > 0) {
            z = true;
        }
        eg2Var.p("me", Boolean.valueOf(z));
    }

    public void C3() {
        N3(new tu2() { // from class: com.wandoujia.zendesk.main.ZendeskMainFragment$onUploadComplete$1
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m374invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m374invoke() {
                ZendeskMainFragment.this.G3();
            }
        });
        I3(true);
        j3().y0();
        eg2.m(eg2.a, "feedback_send_success", k3(), this.m, System.currentTimeMillis() - this.l, p3(), null, Long.valueOf(this.n), 32, null);
    }

    public final void D3() {
        this.l = System.currentTimeMillis();
        P3();
        J3(this, false, 1, null);
        eg2.m(eg2.a, "feedback_send_start", k3(), this.m, System.currentTimeMillis() - this.l, p3(), null, null, 96, null);
    }

    public final void E3() {
        F3(new tu2() { // from class: com.wandoujia.zendesk.main.ZendeskMainFragment$openFileChoice$1
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m375invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m375invoke() {
                List data;
                ChoiceFileAdapter h3 = ZendeskMainFragment.this.h3();
                int size = (h3 == null || (data = h3.getData()) == null) ? 0 : data.size();
                if (size >= 9) {
                    q48.l(ZendeskMainFragment.this.getContext(), R$string.exceeds_limit_tip);
                } else {
                    ZendeskFileChooseActivity.x.b(ZendeskMainFragment.this, 9 - size);
                }
            }
        });
    }

    public final void F3(tu2 tu2Var) {
        if (!no5.g()) {
            com.snaptube.permission.a a2 = new a.C0382a().g(no5.e()).d(1).b(true).i(k3()).a();
            cr3.e(a2, "Builder()\n        .setPe…etPos())\n        .build()");
            PermissionHelper.a.j(this, a2, new d(tu2Var));
            return;
        }
        tu2Var.invoke();
    }

    public final void H3() {
        LifecycleCoroutineScope lifecycleCoroutineScope;
        if (!g3()) {
            return;
        }
        ZendeskDraftManager zendeskDraftManager = ZendeskDraftManager.a;
        j24 K2 = K2();
        if (K2 != null) {
            lifecycleCoroutineScope = k24.a(K2);
        } else {
            lifecycleCoroutineScope = null;
        }
        zendeskDraftManager.e(lifecycleCoroutineScope, new ZendeskMainFragment$restoreFromDraft$1(this));
    }

    @Override // com.snaptube.base.BaseFragment
    public void I2(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.I2(view);
        AppCompatEditText appCompatEditText = i3().b;
        zp7 zp7Var = zp7.a;
        String string = getString(R$string.whatsapp_number_or_email);
        cr3.e(string, "getString(com.wandoujia.…whatsapp_number_or_email)");
        String format = String.format(string, Arrays.copyOf(new Object[]{getString(R$string.whatsapp)}, 1));
        cr3.e(format, "format(format, *args)");
        appCompatEditText.setHint(format);
        T3(0);
        i3().c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(1000)});
        InputFilter.LengthFilter lengthFilter = new InputFilter.LengthFilter(100);
        um3.a a2 = um3.a();
        cr3.e(a2, "emojiFilter()");
        i3().b.setFilters(new InputFilter[]{lengthFilter, a2, new um3.b()});
        ChoiceFileAdapter choiceFileAdapter = new ChoiceFileAdapter();
        this.j = choiceFileAdapter;
        choiceFileAdapter.setAnimationWithDefault(BaseQuickAdapter.AnimationType.ScaleIn);
        ChoiceFileAdapter choiceFileAdapter2 = this.j;
        if (choiceFileAdapter2 != null) {
            choiceFileAdapter2.setAnimationFirstOnly(false);
        }
        i3().i.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        i3().i.setAdapter(this.j);
        ChoiceFileAdapter choiceFileAdapter3 = this.j;
        if (choiceFileAdapter3 != null) {
            choiceFileAdapter3.registerAdapterDataObserver(new c());
        }
        r3();
        x3();
        H3();
        i3().f588o.post(new Runnable() { // from class: o.pd9
            @Override // java.lang.Runnable
            public final void run() {
                ZendeskMainFragment.B3(ZendeskMainFragment.this);
            }
        });
    }

    public final void I3(boolean z) {
        String str;
        String str2;
        if (!g3()) {
            return;
        }
        List<ChoiceFileAdapter.ChoiceFile> list = null;
        if (z) {
            ZendeskDraftManager.a.f(null);
            return;
        }
        ZendeskDraftManager.Draft draft = new ZendeskDraftManager.Draft(null, null, null, 7, null);
        Editable text = i3().c.getText();
        if (text != null) {
            str = text.toString();
        } else {
            str = null;
        }
        draft.setDetailContent(str);
        Editable text2 = i3().b.getText();
        if (text2 != null) {
            str2 = text2.toString();
        } else {
            str2 = null;
        }
        draft.setContract(str2);
        ChoiceFileAdapter choiceFileAdapter = this.j;
        if (choiceFileAdapter != null) {
            list = choiceFileAdapter.getData();
        }
        draft.setChoiceFilesList(list);
        ZendeskDraftManager.a.f(draft);
    }

    public final void K3() {
        final String str;
        final String str2;
        List list;
        int i;
        Editable text = i3().c.getText();
        if (text != null) {
            str = text.toString();
        } else {
            str = null;
        }
        Editable text2 = i3().b.getText();
        if (text2 != null) {
            str2 = text2.toString();
        } else {
            str2 = null;
        }
        if (str != null && str.length() > 0) {
            if (!z35.B(getContext())) {
                q48.e(getContext(), R$string.network_check_tips);
                eg2.m(eg2.a, "network_issue", k3(), this.m, System.currentTimeMillis() - this.l, p3(), null, null, 96, null);
                return;
            }
            ChoiceFileAdapter choiceFileAdapter = this.j;
            if (choiceFileAdapter != null) {
                list = choiceFileAdapter.getData();
            } else {
                list = null;
            }
            if (o3().Z(list)) {
                if (list != null) {
                    i = list.size();
                } else {
                    i = 0;
                }
                this.m = i;
                zd0.d(k24.a(this), null, null, new ZendeskMainFragment$sendFeedback$1(this, list, null), 3, null);
                o3().o0(list, new tu2() { // from class: com.wandoujia.zendesk.main.ZendeskMainFragment$sendFeedback$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // o.tu2
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m376invoke();
                        return dd8.a;
                    }

                    /* renamed from: invoke  reason: collision with other method in class */
                    public final void m376invoke() {
                        ZendeskMainFragment.this.L3(str, str2);
                    }
                });
                return;
            }
            q48.e(getContext(), R$string.the_file_you_selected_does_not_exist);
            eg2.a.j(k3(), p3());
        }
    }

    public void L3(String str, String str2) {
        cr3.f(str, "contentDetail");
        o3().f0(str, str2);
    }

    public final void M3() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (this.h == null) {
                this.h = sq5.a.f654o.a(activity).c(true).E(l3()).A(m3()).t(R$drawable.pic_email).a(true).w(R$string.not_now).e(new f()).b();
            }
            Dialog dialog = this.h;
            if (dialog != null) {
                dialog.show();
            }
        }
    }

    public void N3(tu2 tu2Var) {
        hf8 hf8Var;
        cr3.f(tu2Var, "onComplete");
        if (getActivity() != null && !requireActivity().isFinishing() && (hf8Var = this.i) != null) {
            FragmentActivity requireActivity = requireActivity();
            cr3.e(requireActivity, "requireActivity()");
            AppCompatImageView appCompatImageView = i3().h;
            cr3.e(appCompatImageView, "binding.ivMessage");
            hf8Var.W(requireActivity, appCompatImageView, tu2Var);
        }
    }

    public final void O3() {
        hf8 hf8Var = this.i;
        if (hf8Var != null) {
            hf8Var.dismiss();
        }
        q48.e(getContext(), R$string.send_feedback_fail_toast);
    }

    public final void P3() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (this.i == null) {
                this.i = new hf8(activity);
            }
            hf8 hf8Var = this.i;
            if (hf8Var != null) {
                hf8Var.show();
            }
        }
    }

    public final void Q3(int i) {
        Boolean bool = this.p;
        if (bool != null && !cr3.a(bool, Boolean.FALSE)) {
            int i2 = this.q;
            if (i > i2) {
                i = i2;
            }
            i3().e.setTranslationY(i);
        }
    }

    public final void R3() {
        int i;
        Editable text = i3().c.getText();
        if (text != null) {
            i = text.length();
        } else {
            i = 0;
        }
        AppCompatTextView appCompatTextView = i3().m;
        appCompatTextView.setText(i + "/1000");
    }

    public final void S3(int i) {
        boolean z;
        TextView textView = i3().n;
        cr3.e(textView, "binding.tvMessageCount");
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        ViewExtKt.g(textView, z);
        i3().n.setText(String.valueOf(i));
    }

    public final void T3(int i) {
        AppCompatTextView appCompatTextView = i3().t;
        appCompatTextView.setText(" (" + i + "/9)");
    }

    public final void U3() {
        if (!this.f513o) {
            this.f513o = true;
            int top = i3().e.getTop() - i3().k.getBottom();
            FrameLayout frameLayout = i3().e;
            cr3.e(frameLayout, "binding.flSend");
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (layoutParams != null) {
                ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                bVar.i = i3().k.getId();
                bVar.k = 0;
                ((ViewGroup.MarginLayoutParams) bVar).topMargin = top;
                frameLayout.setLayoutParams(bVar);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
    }

    public final void V3() {
        AppCompatTextView appCompatTextView = i3().f588o;
        Editable text = i3().c.getText();
        boolean z = false;
        if (text != null && (!wq7.A(text))) {
            z = true;
        }
        appCompatTextView.setEnabled(z);
    }

    public void f3() {
        onBackPressed();
    }

    public boolean g3() {
        return true;
    }

    public final ChoiceFileAdapter h3() {
        return this.j;
    }

    public final jt2 i3() {
        return (jt2) this.f.getValue();
    }

    public String k3() {
        return "new_feedback";
    }

    public int l3() {
        return R$string.send_feedback_ask;
    }

    public int m3() {
        return R$string.send;
    }

    public final hf8 n3() {
        return this.i;
    }

    public final ZendeskMainViewModel o3() {
        return (ZendeskMainViewModel) this.g.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        ArrayList<String> arrayList;
        super.onActivityResult(i, i2, intent);
        if (i2 == 1001) {
            if (intent != null) {
                arrayList = intent.getStringArrayListExtra("path_list");
            } else {
                arrayList = null;
            }
            List a2 = ChoiceFileAdapter.a.a(arrayList);
            ChoiceFileAdapter choiceFileAdapter = this.j;
            if (choiceFileAdapter != null) {
                choiceFileAdapter.addData(0, (Collection) a2);
            }
            i3().i.scrollToPosition(0);
        }
    }

    public boolean onBackPressed() {
        OnBackPressedDispatcher onBackPressedDispatcher;
        FragmentActivity activity = getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.l();
        }
        eg2.a.k("feedback_back", k3(), p3());
        return true;
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        LinearLayout b2 = i3().b();
        cr3.e(b2, "binding.root");
        return b2;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        J3(this, false, 1, null);
        super.onDestroy();
    }

    public String p3() {
        return null;
    }

    public final void q3() {
        HistoryFeedbackFragment.a aVar = HistoryFeedbackFragment.Y;
        FragmentManager parentFragmentManager = getParentFragmentManager();
        cr3.e(parentFragmentManager, "parentFragmentManager");
        aVar.b(parentFragmentManager);
    }

    public final void x3() {
        Integer num = (Integer) j3().i0().f();
        if (num == null) {
            num = 0;
        }
        S3(num.intValue());
        y3();
        o3().e0().i(this, new e(new vu2() { // from class: com.wandoujia.zendesk.main.ZendeskMainFragment$initLiveData$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ZendeskMainViewModel.b) obj);
                return dd8.a;
            }

            public final void invoke(ZendeskMainViewModel.b bVar) {
                int i;
                long j;
                long j2;
                if (bVar instanceof ZendeskMainViewModel.b.d) {
                    ZendeskMainFragment.this.D3();
                } else if (bVar instanceof ZendeskMainViewModel.b.a) {
                    ZendeskMainFragment.this.C3();
                } else if (bVar instanceof ZendeskMainViewModel.b.C0488b) {
                    ZendeskMainFragment.this.O3();
                    eg2 eg2Var = eg2.a;
                    String k3 = ZendeskMainFragment.this.k3();
                    i = ZendeskMainFragment.this.m;
                    long currentTimeMillis = System.currentTimeMillis();
                    j = ZendeskMainFragment.this.l;
                    long j3 = currentTimeMillis - j;
                    String p3 = ZendeskMainFragment.this.p3();
                    String a2 = ((ZendeskMainViewModel.b.C0488b) bVar).a();
                    j2 = ZendeskMainFragment.this.n;
                    eg2Var.l("feedback_send_fail", k3, i, j3, p3, a2, Long.valueOf(j2));
                }
            }
        }));
    }

    public void y3() {
        j3().i0().i(this, new e(new vu2() { // from class: com.wandoujia.zendesk.main.ZendeskMainFragment$initMessageCountLiveData$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Integer) obj);
                return dd8.a;
            }

            public final void invoke(Integer num) {
                ZendeskMainFragment zendeskMainFragment = ZendeskMainFragment.this;
                cr3.e(num, "it");
                zendeskMainFragment.S3(num.intValue());
            }
        }));
    }

    public final void z3() {
        boolean z;
        if (this.p == null) {
            if (i3().e.getTop() <= i3().d.getBottom()) {
                z = true;
            } else {
                z = false;
            }
            this.p = Boolean.valueOf(z);
        }
        if (cr3.a(this.p, Boolean.TRUE)) {
            View view = i3().u;
            cr3.e(view, "binding.viewBottomSpace");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                ((ViewGroup.MarginLayoutParams) bVar).height = pn2.a(60.0f);
                view.setLayoutParams(bVar);
                if (this.q == 0) {
                    i3().j.post(new Runnable() { // from class: o.vd9
                        @Override // java.lang.Runnable
                        public final void run() {
                            ZendeskMainFragment.A3(ZendeskMainFragment.this);
                        }
                    });
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
    }
}
