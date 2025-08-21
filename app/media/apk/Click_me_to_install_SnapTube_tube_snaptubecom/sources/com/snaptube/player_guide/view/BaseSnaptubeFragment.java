package com.snaptube.player_guide.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.snaptube.mixed_list.fragment.NetworkMixedListFragment;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.YtbVideoDetailsFragment;
import com.snaptube.premium.batch_download.BatchVideoSelectManager;
import java.util.List;
import o.a83;
import o.ga9;
import o.ju4;
import o.k3;
import o.xe5;
import o.yf3;
/* loaded from: classes3.dex */
public class BaseSnaptubeFragment extends NetworkMixedListFragment implements yf3, com.snaptube.premium.batch_download.a, xe5 {
    public BatchVideoSelectManager W = new BatchVideoSelectManager();
    public ju4 X = new ju4();
    public boolean Y = false;

    /* loaded from: classes3.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseSnaptubeFragment.this.p5();
        }
    }

    private String o5() {
        if (this instanceof YtbVideoDetailsFragment) {
            return "video_detail_429_exception_login_entrance";
        }
        return "other_429_scene";
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void A3(Throwable th) {
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, o.xe5
    public void M(boolean z, Intent intent) {
        super.M(z, intent);
        if (this.W.f0() <= 0) {
            i4(true);
        }
    }

    @Override // com.snaptube.premium.batch_download.a
    public BatchVideoSelectManager V1() {
        return this.W;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void X3(List list, boolean z, boolean z2, int i) {
        super.X3(list, z, z2, i);
        m5();
    }

    @Override // o.yf3
    public void b1() {
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void d4() {
        super.d4();
        this.Y = false;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void e4() {
        super.e4();
        o4(false);
        m5();
    }

    public void l5(com.snaptube.premium.batch_download.a aVar) {
        this.W.y(getActivity(), aVar);
    }

    public final void m5() {
        this.Y = true;
    }

    public View n5() {
        View l3 = l3(R.id.extract_error_hint_sign_in, R.layout.card_subscription_empty_item);
        if (l3 == null) {
            return null;
        }
        l3.setVisibility(8);
        View findViewById = l3.findViewById(R.id.sign_in);
        if (findViewById != null) {
            findViewById.setOnClickListener(new a());
        }
        return l3;
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if ((this.B && getUserVisibleHint()) || !this.B) {
            l5(this);
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.X.a(w3());
        super.onDestroyView();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        l5(this);
        if (o3() != null) {
            this.X.c(w3(), o3());
        }
    }

    public final void p5() {
        if (getActivity() == null) {
            return;
        }
        ga9.d(getActivity(), o5());
    }

    public final boolean q5() {
        return this instanceof a83;
    }

    public final boolean r5() {
        return !ga9.a.g();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        com.snaptube.premium.batch_download.a aVar;
        super.setUserVisibleHint(z);
        if (z) {
            aVar = this;
        } else {
            aVar = null;
        }
        l5(aVar);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean z3() {
        boolean z;
        if (q5() && r5()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            n5();
            r4(true, R.id.extract_error_hint_sign_in);
            k3.c(o5());
        }
        return z;
    }
}
