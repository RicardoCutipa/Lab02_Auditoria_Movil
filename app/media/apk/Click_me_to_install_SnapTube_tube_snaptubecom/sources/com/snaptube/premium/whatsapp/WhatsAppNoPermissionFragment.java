package com.snaptube.premium.whatsapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.snaptube.base.BaseFragment;
import com.snaptube.permission.a;
import com.snaptube.premium.R;
import com.snaptube.premium.whatsapp.WhatsAppNoPermissionFragment;
import o.ib7;
import o.j19;
import o.lo5;
import o.no5;
/* loaded from: classes4.dex */
public class WhatsAppNoPermissionFragment extends BaseFragment {

    /* loaded from: classes4.dex */
    public class a extends ib7 {
        public a() {
        }

        @Override // o.ib7
        public void d() {
            WhatsAppNoPermissionFragment.this.Q2();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O2(View view) {
        R2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q2() {
        if (no5.g() && getActivity() != null && (getActivity() instanceof WhatsAppStatusActivity)) {
            ((WhatsAppStatusActivity) getActivity()).Q0();
        }
    }

    private void R2() {
        lo5.a().e(getActivity(), new a.C0382a().g(no5.e()).h(new a()).d(1).b(true).i("wa_status").e(R.string.allow_files_access_to_view_and_download_status).a());
    }

    public final /* synthetic */ void P2(View view) {
        getActivity().onBackPressed();
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        j19.i();
        return layoutInflater.inflate(R.layout.app_no_permission, viewGroup, false);
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        view.findViewById(R.id.tv_request_permission).setOnClickListener(new View.OnClickListener() { // from class: o.h19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WhatsAppNoPermissionFragment.this.O2(view2);
            }
        });
        view.findViewById(R.id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: o.i19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WhatsAppNoPermissionFragment.this.P2(view2);
            }
        });
    }
}
