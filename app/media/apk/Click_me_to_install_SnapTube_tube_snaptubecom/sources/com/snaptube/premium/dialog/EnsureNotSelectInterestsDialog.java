package com.snaptube.premium.dialog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import com.snaptube.premium.R;
import com.snaptube.premium.dialog.EnsureNotSelectInterestsDialog;
import o.wl1;
/* loaded from: classes4.dex */
public class EnsureNotSelectInterestsDialog extends DialogFragment {
    public wl1 b;

    public void A2() {
        dismissAllowingStateLoss();
    }

    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.continue_select) {
            if (id == R.id.not_now_btn) {
                A2();
                return;
            }
            return;
        }
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        getDialog().getWindow().requestFeature(1);
        wl1 c = wl1.c(layoutInflater);
        this.b = c;
        return c.b();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.b.b.setOnClickListener(new View.OnClickListener() { // from class: o.y32
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                EnsureNotSelectInterestsDialog.this.onClick(view2);
            }
        });
        this.b.d.setOnClickListener(new View.OnClickListener() { // from class: o.y32
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                EnsureNotSelectInterestsDialog.this.onClick(view2);
            }
        });
    }
}
