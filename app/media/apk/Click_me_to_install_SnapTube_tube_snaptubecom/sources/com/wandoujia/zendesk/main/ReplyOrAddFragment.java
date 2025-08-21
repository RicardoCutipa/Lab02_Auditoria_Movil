package com.wandoujia.zendesk.main;

import android.app.Dialog;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.n;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.base.aseventbus.ActivityScopeEventBus;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.premium.base.ui.R$anim;
import com.wandoujia.base.R$string;
import com.wandoujia.base.R$style;
import com.wandoujia.feedback.R$id;
import com.wandoujia.zendesk.FeedbackViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.dd8;
import o.eg2;
import o.hf8;
import o.i14;
import o.ld2;
import o.mt8;
import o.nf1;
import o.tu2;
import o.ve6;
import o.wq7;
import o.yf2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ?2\u00020\u0001:\u0001@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\rJ!\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001b\u0010\u0003J\u001d\u0010\u001e\u001a\u00020\u00042\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0014H\u0016¢\u0006\u0004\b \u0010\u0016J\u000f\u0010!\u001a\u00020\u0014H\u0002¢\u0006\u0004\b!\u0010\u0016J\u000f\u0010\"\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\"\u0010\u0016J\u000f\u0010#\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010\u0003R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001b\u0010,\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b+\u0010\rR\u001b\u00101\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010&\u001a\u0004\b/\u00100R\u001b\u00104\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010&\u001a\u0004\b3\u00100R\u001b\u00107\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010&\u001a\u0004\b6\u00100R\u001b\u0010:\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u0010&\u001a\u0004\b9\u0010\u0018R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006A"}, d2 = {"Lcom/wandoujia/zendesk/main/ReplyOrAddFragment;", "Lcom/wandoujia/zendesk/main/ZendeskMainFragment;", "<init>", "()V", "Lo/dd8;", "e4", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "I2", "(Landroid/view/View;)V", "y3", "", "l3", "()I", "m3", "", "contentDetail", "contract", "L3", "(Ljava/lang/String;Ljava/lang/String;)V", "", "g3", "()Z", "k3", "()Ljava/lang/String;", "p3", "f3", "C3", "Lkotlin/Function0;", "onComplete", "N3", "(Lo/tu2;)V", "onBackPressed", "b4", "c4", "d4", "Lcom/wandoujia/zendesk/FeedbackViewModel;", "s", "Lo/i14;", "j3", "()Lcom/wandoujia/zendesk/FeedbackViewModel;", "feedbackViewModel", "t", "Z3", "type", "", "u", "Y3", "()J", "ticketId", "v", "W3", "authorId", "w", "a4", "zid", SnapAdConstants.KEY_X, "X3", "email", "Landroid/app/Dialog;", SnapAdConstants.KEY_Y, "Landroid/app/Dialog;", "keepDialog", "z", "a", "feedback_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nReplyOrAddFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReplyOrAddFragment.kt\ncom/wandoujia/zendesk/main/ReplyOrAddFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,212:1\n84#2,6:213\n262#3,2:219\n262#3,2:221\n*S KotlinDebug\n*F\n+ 1 ReplyOrAddFragment.kt\ncom/wandoujia/zendesk/main/ReplyOrAddFragment\n*L\n25#1:213,6\n56#1:219,2\n57#1:221,2\n*E\n"})
/* loaded from: classes4.dex */
public final class ReplyOrAddFragment extends ZendeskMainFragment {
    public static final a z = new a(null);
    public final i14 s = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(FeedbackViewModel.class), new tu2() { // from class: com.wandoujia.zendesk.main.ReplyOrAddFragment$special$$inlined$activityViewModels$default$1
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
    }, new tu2() { // from class: com.wandoujia.zendesk.main.ReplyOrAddFragment$special$$inlined$activityViewModels$default$2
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
    public final i14 t = kotlin.b.b(new tu2() { // from class: com.wandoujia.zendesk.main.ReplyOrAddFragment$type$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final Integer invoke() {
            Bundle arguments = ReplyOrAddFragment.this.getArguments();
            return Integer.valueOf(arguments != null ? arguments.getInt("type") : 1);
        }
    });
    public final i14 u = kotlin.b.b(new tu2() { // from class: com.wandoujia.zendesk.main.ReplyOrAddFragment$ticketId$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final Long invoke() {
            Bundle arguments = ReplyOrAddFragment.this.getArguments();
            return Long.valueOf(arguments != null ? arguments.getLong("ticketId") : 0L);
        }
    });
    public final i14 v = kotlin.b.b(new tu2() { // from class: com.wandoujia.zendesk.main.ReplyOrAddFragment$authorId$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final Long invoke() {
            Bundle arguments = ReplyOrAddFragment.this.getArguments();
            return Long.valueOf(arguments != null ? arguments.getLong("authorId") : 0L);
        }
    });
    public final i14 w = kotlin.b.b(new tu2() { // from class: com.wandoujia.zendesk.main.ReplyOrAddFragment$zid$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final Long invoke() {
            Bundle arguments = ReplyOrAddFragment.this.getArguments();
            return Long.valueOf(arguments != null ? arguments.getLong("zid") : 0L);
        }
    });
    public final i14 x = kotlin.b.b(new tu2() { // from class: com.wandoujia.zendesk.main.ReplyOrAddFragment$email$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final String invoke() {
            Bundle arguments = ReplyOrAddFragment.this.getArguments();
            String string = arguments != null ? arguments.getString("email", "") : null;
            return string == null ? "" : string;
        }
    });
    public Dialog y;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public static /* synthetic */ void b(a aVar, FragmentManager fragmentManager, int i, Long l, Long l2, String str, Long l3, int i2, Object obj) {
            if ((i2 & 16) != 0) {
                str = null;
            }
            aVar.a(fragmentManager, i, l, l2, str, l3);
        }

        public final void a(FragmentManager fragmentManager, int i, Long l, Long l2, String str, Long l3) {
            cr3.f(fragmentManager, "fm");
            if (fragmentManager.findFragmentByTag("ReplyOrAddFragment") != null) {
                return;
            }
            ReplyOrAddFragment replyOrAddFragment = new ReplyOrAddFragment();
            FragmentKt.b(replyOrAddFragment).putInt("type", i);
            if (l != null) {
                FragmentKt.b(replyOrAddFragment).putLong("ticketId", l.longValue());
            }
            if (l2 != null) {
                FragmentKt.b(replyOrAddFragment).putLong("authorId", l2.longValue());
            }
            if (l3 != null) {
                FragmentKt.b(replyOrAddFragment).putLong("zid", l3.longValue());
            }
            FragmentKt.b(replyOrAddFragment).putString("email", str);
            fragmentManager.beginTransaction().setCustomAnimations(R$anim.activity_open_enter, 0, 0, R$anim.activity_close_exit).add(R$id.content, replyOrAddFragment, "ReplyOrAddFragment").addToBackStack("ReplyOrAddFragment").commitAllowingStateLoss();
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    private final long W3() {
        return ((Number) this.v.getValue()).longValue();
    }

    private final int Z3() {
        return ((Number) this.t.getValue()).intValue();
    }

    private final void e4() {
        String string;
        AppCompatImageView appCompatImageView = i3().h;
        cr3.e(appCompatImageView, "binding.ivMessage");
        appCompatImageView.setVisibility(8);
        TextView textView = i3().n;
        cr3.e(textView, "binding.tvMessageCount");
        textView.setVisibility(8);
        i3().b.setText(X3());
        AppCompatTextView appCompatTextView = i3().p;
        int Z3 = Z3();
        if (Z3 != 1) {
            if (Z3 != 2) {
                string = getString(R$string.add_more_detail);
            } else {
                string = getString(R$string.send_feedback);
            }
        } else {
            string = getString(R$string.reply_feedback);
        }
        appCompatTextView.setText(string);
        if (Z3() == 1) {
            i3().f588o.setText(getString(R$string.reply));
        }
    }

    private final FeedbackViewModel j3() {
        return (FeedbackViewModel) this.s.getValue();
    }

    @Override // com.wandoujia.zendesk.main.ZendeskMainFragment
    public void C3() {
        super.C3();
        getParentFragmentManager().popBackStack();
        ld2 b0 = o3().b0();
        if (b0 != null) {
            j3().T(b0);
        }
        ActivityScopeEventBus.a(this, 1000);
    }

    @Override // com.wandoujia.zendesk.main.ZendeskMainFragment, com.snaptube.base.BaseFragment
    public void I2(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.I2(view);
        e4();
    }

    @Override // com.wandoujia.zendesk.main.ZendeskMainFragment
    public void L3(String str, String str2) {
        cr3.f(str, "contentDetail");
        if (Z3() == 2) {
            super.L3(str, str2);
        } else {
            o3().l0(str, str2, Y3(), W3(), a4());
        }
    }

    @Override // com.wandoujia.zendesk.main.ZendeskMainFragment
    public void N3(tu2 tu2Var) {
        cr3.f(tu2Var, "onComplete");
        hf8 n3 = n3();
        if (n3 != null) {
            n3.dismiss();
        }
        tu2Var.invoke();
    }

    public final String X3() {
        return (String) this.x.getValue();
    }

    public final long Y3() {
        return ((Number) this.u.getValue()).longValue();
    }

    public final long a4() {
        return ((Number) this.w.getValue()).longValue();
    }

    public final boolean b4() {
        ChoiceFileAdapter h3;
        List data;
        Editable text = i3().c.getText();
        if ((text == null || wq7.A(text)) && (h3 = h3()) != null && (data = h3.getData()) != null && data.isEmpty() && c4()) {
            return true;
        }
        return false;
    }

    public final boolean c4() {
        Editable text = i3().b.getText();
        if (text != null && !wq7.A(text)) {
            return cr3.a(text.toString(), X3());
        }
        return true;
    }

    public final void d4() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (this.y == null) {
                this.y = new yf2(activity, R$style.feedback_dialog_no_frame, new tu2() { // from class: com.wandoujia.zendesk.main.ReplyOrAddFragment$showKeepDialog$1$1
                    {
                        super(0);
                    }

                    @Override // o.tu2
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m373invoke();
                        return dd8.a;
                    }

                    /* renamed from: invoke  reason: collision with other method in class */
                    public final void m373invoke() {
                        ReplyOrAddFragment.this.getParentFragmentManager().popBackStack();
                    }
                });
            }
            Dialog dialog = this.y;
            if (dialog != null) {
                dialog.show();
            }
        }
    }

    @Override // com.wandoujia.zendesk.main.ZendeskMainFragment
    public void f3() {
        onBackPressed();
    }

    @Override // com.wandoujia.zendesk.main.ZendeskMainFragment
    public boolean g3() {
        return false;
    }

    @Override // com.wandoujia.zendesk.main.ZendeskMainFragment
    public String k3() {
        int Z3 = Z3();
        if (Z3 != 1) {
            if (Z3 != 2) {
                return "add_feedback";
            }
            return "new_feedback";
        }
        return "reply_feedback";
    }

    @Override // com.wandoujia.zendesk.main.ZendeskMainFragment
    public int l3() {
        int Z3 = Z3();
        if (Z3 != 1) {
            if (Z3 != 2) {
                return R$string.add_more_detail_ask;
            }
            return R$string.send_feedback_ask;
        }
        return R$string.send_reply_ask;
    }

    @Override // com.wandoujia.zendesk.main.ZendeskMainFragment
    public int m3() {
        int Z3 = Z3();
        if (Z3 != 1 && Z3 != 2) {
            return R$string.action_add;
        }
        return super.m3();
    }

    @Override // com.wandoujia.zendesk.main.ZendeskMainFragment, o.ef5
    public boolean onBackPressed() {
        if (b4()) {
            getParentFragmentManager().popBackStack();
        } else {
            d4();
        }
        eg2.a.k("feedback_back", k3(), p3());
        return true;
    }

    @Override // com.wandoujia.zendesk.main.ZendeskMainFragment
    public String p3() {
        return String.valueOf(a4());
    }

    @Override // com.wandoujia.zendesk.main.ZendeskMainFragment
    public void y3() {
    }
}
