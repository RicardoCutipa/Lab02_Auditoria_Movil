package com.snaptube.premium.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.ad.test.suit.MediationTestSuitActivity;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.dialog.TestSuitFragment;
import com.snaptube.premium.fragment.BaseDialogFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.jk1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/snaptube/premium/dialog/TestSuitFragment;", "Lcom/snaptube/premium/fragment/BaseDialogFragment;", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lo/dd8;", "K2", "(Landroid/view/View;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "C2", "()I", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nTestSuitFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TestSuitFragment.kt\ncom/snaptube/premium/dialog/TestSuitFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,50:1\n1#2:51\n*E\n"})
/* loaded from: classes4.dex */
public final class TestSuitFragment extends BaseDialogFragment {
    private final void K2(View view) {
        TextView textView = (TextView) view.findViewById(R.id.mediation_test_title);
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: o.fz7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TestSuitFragment.L2(TestSuitFragment.this, view2);
                }
            });
        }
        TextView textView2 = (TextView) view.findViewById(R.id.cancel);
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: o.gz7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TestSuitFragment.M2(TestSuitFragment.this, view2);
                }
            });
        }
    }

    public static final void L2(TestSuitFragment testSuitFragment, View view) {
        cr3.f(testSuitFragment, "this$0");
        Context requireContext = testSuitFragment.requireContext();
        Intent intent = new Intent();
        intent.setClass(testSuitFragment.requireContext(), MediationTestSuitActivity.class);
        NavigationManager.q1(requireContext, intent);
        testSuitFragment.dismiss();
    }

    public static final void M2(TestSuitFragment testSuitFragment, View view) {
        cr3.f(testSuitFragment, "this$0");
        testSuitFragment.dismiss();
    }

    @Override // com.snaptube.premium.fragment.BaseDialogFragment
    public int C2() {
        return jk1.b(requireContext(), 260);
    }

    @Override // com.snaptube.premium.fragment.BaseDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_test_suit, viewGroup, false);
        cr3.e(inflate, "it");
        K2(inflate);
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Window window;
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }
}
