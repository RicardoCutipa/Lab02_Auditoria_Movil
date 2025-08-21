package com.snaptube.premium.comment.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.snaptube.player_guide.view.BaseSnaptubeFragment;
import com.snaptube.premium.R;
import com.snaptube.premium.base.ui.StSwipeRefreshLayout;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import java.util.ArrayList;
import java.util.List;
import o.ax0;
import o.ed;
import o.gu4;
import o.hm6;
import o.qa9;
import o.qr7;
import o.ri0;
import o.tv0;
import o.uv0;
import o.vm8;
import o.w3;
import o.wu4;
/* loaded from: classes4.dex */
public class RepliesBottomFragment extends BaseSnaptubeFragment implements hm6 {
    public boolean A0;
    public qr7 C0;
    public Card E0;
    public uv0 F0;
    public ax0 Z;
    public CoordinatorLayout f0;
    public BottomSheetBehavior v0;
    public int x0;
    public ImageView y0;
    public Card z0;
    public boolean w0 = false;
    public boolean B0 = true;
    public int D0 = 0;

    /* loaded from: classes4.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RepliesBottomFragment.this.v0.A0(5);
        }
    }

    /* loaded from: classes4.dex */
    public class b extends BottomSheetBehavior.g {
        public b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void a(View view, float f) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void b(View view, int i) {
            if (5 == i || 4 == i) {
                RepliesBottomFragment.this.x5(true);
            }
            if (3 == i) {
                RepliesBottomFragment.this.A0 = true;
            }
        }
    }

    /* loaded from: classes4.dex */
    public class c implements ViewTreeObserver.OnPreDrawListener {
        public c() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            RepliesBottomFragment.this.f0.getViewTreeObserver().removeOnPreDrawListener(this);
            RepliesBottomFragment.this.v0.A0(3);
            RepliesBottomFragment.this.A0 = true;
            return false;
        }
    }

    /* loaded from: classes4.dex */
    public class d implements w3 {
        public d() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(RxBus.d dVar) {
            if (dVar != null && (dVar.d instanceof Card) && dVar.b != 1 && TextUtils.isEmpty(RepliesBottomFragment.this.U) && dVar.a == 1074 && RepliesBottomFragment.this.o3().t() != null) {
                RepliesBottomFragment.this.o3().l((Card) dVar.d);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class e implements w3 {
        public e() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(new IllegalStateException(th));
        }
    }

    public static RepliesBottomFragment A5(int i, Card card, boolean z) {
        RepliesBottomFragment repliesBottomFragment = new RepliesBottomFragment();
        repliesBottomFragment.C5(card);
        Bundle bundle = new Bundle();
        bundle.putInt("key_height", i);
        bundle.putString("url", "/list/youtube/comment/replies");
        String h = ri0.h(card, 20062);
        if (TextUtils.isEmpty(h)) {
            bundle.putSerializable("comment_card", card);
        }
        bundle.putString("next_offset", h);
        bundle.putInt("key_input_type", z ? 1 : 0);
        repliesBottomFragment.setArguments(bundle);
        return repliesBottomFragment;
    }

    private void D5() {
        F5();
        this.C0 = RxBus.d().c(1074).g(RxBus.f).s0(new d(), new e());
    }

    private void F5() {
        qr7 qr7Var = this.C0;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            this.C0.unsubscribe();
        }
    }

    private int y5(int i) {
        if (i != 1194 && i != 1196) {
            if (i != 1197) {
                return vm8.a(i);
            }
            return R.layout.dialog_ytb_replies_input;
        }
        return R.layout.ytb_card_comment_item;
    }

    @Override // o.hm6
    /* renamed from: B5 */
    public wu4 W1(RxFragment rxFragment, ViewGroup viewGroup, int i, gu4 gu4Var) {
        wu4 qa9Var;
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(y5(i), viewGroup, false);
        if (i == 1197) {
            qa9Var = new ed(rxFragment, inflate, this, this.z0, true);
        } else if (i != 1194 && i != 1196) {
            qa9Var = null;
        } else {
            qa9Var = new qa9(rxFragment, inflate, this);
        }
        if (qa9Var != null) {
            qa9Var.s(i, inflate);
            return qa9Var;
        }
        return z5().W1(this, viewGroup, i, gu4Var);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean C4() {
        return false;
    }

    public void C5(Card card) {
        this.z0 = card;
    }

    public void E5(int i, FragmentManager fragmentManager, String str) {
        FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
        beginTransaction.add(i, this, str);
        beginTransaction.commit();
        this.w0 = false;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment
    public int F2() {
        return R.layout.fragment_ytb_replies_bottom;
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public rx.c S4(boolean z, int i) {
        if (TextUtils.isEmpty(this.U)) {
            ArrayList arrayList = new ArrayList();
            Card card = this.E0;
            if (card != null) {
                arrayList.add(card);
            }
            X3(arrayList, false, false, 0);
            return null;
        }
        return super.S4(z, i);
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void X3(List list, boolean z, boolean z2, int i) {
        int size;
        if (this.A0) {
            this.A0 = false;
            if (this.B0) {
                if (list == null) {
                    size = 1;
                } else {
                    size = list.size() + 1;
                }
                ArrayList arrayList = new ArrayList(size);
                arrayList.add(this.z0);
                arrayList.add(new Card.Builder().cardId(1197).build());
                if (list != null) {
                    arrayList.addAll(list);
                }
                list = arrayList;
            }
            if (this.D0 == 1) {
                this.F0.y(new tv0(this.z0, w5()));
            }
        }
        super.X3(list, z, z2, i);
    }

    public void dismiss() {
        BottomSheetBehavior bottomSheetBehavior = this.v0;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.A0(5);
        }
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.x0 = arguments.getInt("key_height", 0);
            this.U = arguments.getString("next_offset");
            this.D0 = arguments.getInt("key_input_type");
            this.E0 = (Card) arguments.getSerializable("comment_card");
        }
        this.F0 = uv0.s(this);
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        F5();
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.w0 = false;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view.findViewById(R.id.bottom_layout);
        this.f0 = coordinatorLayout;
        if (this.x0 > 0) {
            coordinatorLayout.getLayoutParams().height = this.x0;
        }
        ImageView imageView = (ImageView) view.findViewById(R.id.close_btn);
        this.y0 = imageView;
        imageView.setOnClickListener(new a());
        BottomSheetBehavior c0 = BottomSheetBehavior.c0(this.f0);
        this.v0 = c0;
        c0.o0(new b());
        StSwipeRefreshLayout x3 = x3();
        if (x3 != null) {
            x3.setNestedScrollingEnabled(false);
        }
        this.v0.u0(true);
        this.v0.w0(0);
        this.f0.getViewTreeObserver().addOnPreDrawListener(new c());
        D5();
    }

    public Intent w5() {
        boolean z;
        Intent intent = new Intent("phoenix.intent.action.comment.show_input");
        if (ri0.f(this.z0, 20068) != 0) {
            z = true;
        } else {
            z = false;
        }
        intent.putExtra("intent_show_name", z);
        return intent;
    }

    @Override // o.hm6
    public int x0(int i, Card card) {
        return card.cardId.intValue();
    }

    public void x5(boolean z) {
        if (this.w0) {
            return;
        }
        this.w0 = true;
        FragmentTransaction beginTransaction = getFragmentManager().beginTransaction();
        beginTransaction.remove(this);
        if (z) {
            beginTransaction.commitAllowingStateLoss();
        } else {
            beginTransaction.commit();
        }
    }

    public ax0 z5() {
        if (this.Z == null) {
            this.Z = new vm8(getContext(), this);
        }
        return this.Z;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public hm6 W3(Context context) {
        return this;
    }
}
