package com.snaptube.premium.whatsapp;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.mixed_list.recyclerview.ExposureGridLayoutManager;
import com.snaptube.player_guide.view.BaseSnaptubeFragment;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.batch_download.BatchVideoSelectManager;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.whatsapp.WhatsAppStatusFragment;
import com.snaptube.premium.whatsapp.WhatsAppStatusHelper;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.List;
import java.util.concurrent.Callable;
import o.iu4;
import o.j19;
import o.jk1;
import o.pu2;
import o.q18;
import o.qr7;
import o.ru0;
import o.uq8;
import o.vv7;
import o.w3;
import o.xp0;
import o.z19;
/* loaded from: classes4.dex */
public class WhatsAppStatusFragment extends BaseSnaptubeFragment {
    public GridLayoutManager.c Z;
    public ViewGroup f0;
    public qr7 v0;
    public View w0;
    public TextView x0;
    public boolean y0 = false;
    public boolean z0 = false;
    public String A0 = "wa_settings";

    /* loaded from: classes4.dex */
    public class a extends RecyclerView.l {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ int b;

        public a(boolean z, int i) {
            this.a = z;
            this.b = i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.x xVar) {
            int i;
            int i2;
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            int itemViewType = recyclerView.getChildViewHolder(view).getItemViewType();
            if (itemViewType == 1200 || itemViewType == 1201) {
                int D5 = WhatsAppStatusFragment.D5(WhatsAppStatusFragment.this.Z, childAdapterPosition, 2);
                int i3 = 0;
                if (this.a) {
                    int i4 = D5 % 2;
                    if (i4 == 0) {
                        i2 = 0;
                    } else {
                        i2 = this.b;
                    }
                    rect.right = i2;
                    if (i4 == 0) {
                        i3 = this.b;
                    }
                    rect.left = i3;
                    return;
                }
                int i5 = D5 % 2;
                if (i5 == 0) {
                    i = this.b;
                } else {
                    i = 0;
                }
                rect.left = i;
                if (i5 != 0) {
                    i3 = this.b;
                }
                rect.right = i3;
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b extends GridLayoutManager.c {
        public b() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int getSpanSize(int i) {
            if (WhatsAppStatusFragment.this.o3().getItemViewType(i) != 1) {
                return 1;
            }
            return 2;
        }
    }

    /* loaded from: classes4.dex */
    public class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(WhatsAppStatusFragment.this.x0, "alpha", 1.0f, 0.0f);
            ofFloat.setStartDelay(AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
            ofFloat.setDuration(300L);
            ofFloat.start();
        }
    }

    /* loaded from: classes4.dex */
    public class d implements w3 {
        public d() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(RxBus.d dVar) {
            int i = dVar.a;
            if (i == 1061) {
                WhatsAppStatusFragment.this.q4(true);
            } else if (i == 1273) {
                WhatsAppStatusFragment.this.y0 = true;
                WhatsAppStatusFragment.this.q4(true);
            } else {
                switch (i) {
                    case 1085:
                        Object obj = dVar.d;
                        if ((obj instanceof uq8) && !WhatsAppStatusFragment.this.F5()) {
                            WhatsAppStatusFragment.this.C5((uq8) obj);
                            return;
                        }
                        return;
                    case 1086:
                        WhatsAppStatusFragment.this.o3().notifyDataSetChanged();
                        return;
                    case 1087:
                        if ((dVar.d instanceof Card) && (dVar.e instanceof Card)) {
                            if (dVar.b > 0) {
                                WhatsAppStatusFragment.this.o3().L(z19.g((Card) dVar.d), (Card) dVar.e);
                                return;
                            } else {
                                WhatsAppStatusFragment.this.o3().M((Card) dVar.d, (Card) dVar.e);
                                return;
                            }
                        }
                        return;
                    default:
                        return;
                }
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

    /* loaded from: classes4.dex */
    public class f implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ ImageView a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;
        public final /* synthetic */ FrameLayout f;

        public f(ImageView imageView, int i, int i2, int i3, int i4, FrameLayout frameLayout) {
            this.a = imageView;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
            this.f = frameLayout;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            ImageView imageView = this.a;
            int i = this.b;
            imageView.setTranslationX((int) (i + ((this.c - i) * animatedFraction)));
            ImageView imageView2 = this.a;
            int i2 = this.d;
            imageView2.setTranslationY((int) (i2 + ((this.e - i2) * animatedFraction)));
            float f = 1.0f - animatedFraction;
            this.a.setScaleX(f);
            this.a.setScaleY(f);
            this.a.setPivotX(0.5f);
            this.a.setPivotY(0.5f);
            this.a.setAlpha(f);
            if (animatedFraction >= 1.0f) {
                this.f.removeView(this.a);
            }
        }
    }

    public static int D5(GridLayoutManager.c cVar, int i, int i2) {
        int i3 = -1;
        int i4 = 0;
        for (int i5 = 0; i5 <= i; i5++) {
            int spanSize = cVar.getSpanSize(i5);
            i4 += spanSize;
            if (i4 <= i2) {
                i3++;
            } else {
                i4 = spanSize;
                i3 = 0;
            }
        }
        return i3;
    }

    private void L5() {
        if (ru0.c(this.w.t())) {
            N5(true);
        } else {
            M5();
        }
        if (!this.z0) {
            this.z0 = true;
            j19.d(this.A0, this.w.getItemCount());
        }
    }

    private void Q5() {
        qr7 qr7Var = this.v0;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
            this.v0 = null;
        }
    }

    private void t4() {
        Q5();
        this.v0 = RxBus.d().c(1085, 1087, 1061, 1086, 1273).g(RxBus.f).s0(new d(), new e());
    }

    public final void C5(uq8 uq8Var) {
        FragmentActivity activity = getActivity();
        if (this.w0 != null && activity != null && !activity.isFinishing()) {
            try {
                FrameLayout frameLayout = (FrameLayout) activity.getWindow().getDecorView();
                if (frameLayout == null) {
                    return;
                }
                int[] iArr = new int[2];
                this.w0.getLocationOnScreen(iArr);
                ImageView imageView = new ImageView(activity);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.width = uq8Var.e();
                layoutParams.height = uq8Var.c();
                layoutParams.gravity = 3;
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                imageView.setLayoutParams(layoutParams);
                frameLayout.addView(imageView);
                imageView.setImageBitmap(uq8Var.a());
                int f2 = uq8Var.f();
                int g = uq8Var.g();
                int i = iArr[0];
                int i2 = iArr[1];
                imageView.setTranslationX(f2);
                imageView.setTranslationY(g);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new f(imageView, f2, i, g, i2, frameLayout));
                ofFloat.setDuration(200L);
                ofFloat.start();
                ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.2f, 1.0f, 1.2f, 1, 1.0f, 1, 1.0f);
                scaleAnimation.setDuration(200L);
                scaleAnimation.setRepeatCount(1);
                scaleAnimation.setRepeatMode(2);
                scaleAnimation.setFillBefore(true);
                scaleAnimation.setFillAfter(true);
                this.w0.startAnimation(scaleAnimation);
            } catch (Exception e2) {
                ProductionEnv.throwExceptForDebugging(e2);
            }
        }
    }

    public final void E5() {
        this.x0 = (TextView) this.f0.findViewById(R.id.tv_added);
        this.f0.findViewById(R.id.fl_close).setOnClickListener(new View.OnClickListener() { // from class: o.p19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WhatsAppStatusFragment.this.H5(view);
            }
        });
        View findViewById = this.f0.findViewById(R.id.iv_download);
        this.w0 = findViewById;
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: o.q19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WhatsAppStatusFragment.this.I5(view);
            }
        });
        this.f0.findViewById(R.id.iv_how_to_use).setOnClickListener(new View.OnClickListener() { // from class: o.r19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WhatsAppStatusFragment.this.J5(view);
            }
        });
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment
    public int F2() {
        return R.layout.fragment_wa_mixed_list;
    }

    public boolean F5() {
        return false;
    }

    public final /* synthetic */ ListPageResponse G5(List list) {
        if (list != null && list.size() != 0) {
            return new ListPageResponse.Builder().card(WhatsAppStatusHelper.d(list, F5())).nextOffset(null).clear(Boolean.FALSE).build();
        }
        return new ListPageResponse.Builder().clear(Boolean.FALSE).build();
    }

    public final /* synthetic */ void H5(View view) {
        getActivity().onBackPressed();
    }

    public final /* synthetic */ void I5(View view) {
        NavigationManager.h0(vv7.i(getContext()));
        new ReportPropertyBuilder().setEventName("Click").setAction("whatsapp_page").setProperty("extra_info", "enter mythings page").setProperty("card_id", 3002).reportEvent();
    }

    public final /* synthetic */ void J5(View view) {
        N5(false);
    }

    public final void K5(int i) {
        TextView textView = this.x0;
        Resources resources = getResources();
        textView.setText(resources.getString(R.string.wa_status_updated, i + ""));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.x0, "alpha", 0.0f, 1.0f);
        ofFloat.setDuration(300L);
        ofFloat.start();
        ofFloat.addListener(new c());
    }

    public final void M5() {
        Fragment findFragmentByTag = getParentFragmentManager().findFragmentByTag(WhatsAppHowToUseFragment.class.getSimpleName());
        if (findFragmentByTag != null) {
            FragmentTransaction beginTransaction = getParentFragmentManager().beginTransaction();
            beginTransaction.remove(findFragmentByTag);
            beginTransaction.commit();
        }
    }

    public final void N5(boolean z) {
        O5(z);
        j19.e(this.A0, !z);
    }

    public void O5(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_empty_page", z);
        WhatsAppHowToUseFragment whatsAppHowToUseFragment = new WhatsAppHowToUseFragment();
        whatsAppHowToUseFragment.setArguments(bundle);
        FragmentTransaction beginTransaction = getParentFragmentManager().beginTransaction();
        if (z) {
            beginTransaction.replace(R.id.container, whatsAppHowToUseFragment, WhatsAppHowToUseFragment.class.getSimpleName());
        } else {
            beginTransaction.setCustomAnimations(R.anim.activity_open_enter, R.anim.activity_open_exit, R.anim.activity_close_enter, R.anim.activity_close_exit);
            beginTransaction.add(R.id.container, whatsAppHowToUseFragment, WhatsAppHowToUseFragment.class.getSimpleName());
            beginTransaction.addToBackStack(null);
        }
        beginTransaction.commit();
    }

    public final void P5(List list) {
        int i;
        iu4 iu4Var = this.w;
        if (iu4Var != null && list != null && iu4Var.t() != null) {
            int size = list.size() - this.w.t().size();
            if (size > 0) {
                K5(size);
            }
            i = this.w.t().size();
        } else {
            i = 0;
        }
        boolean z = this.y0;
        if (z) {
            j19.f(i, z);
        }
        this.y0 = false;
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public rx.c S4(boolean z, int i) {
        return rx.c.K(new Callable() { // from class: o.s19
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return WhatsAppStatusHelper.o();
            }
        }).x0(q18.b).S(new pu2() { // from class: o.t19
            @Override // o.pu2
            public final Object call(Object obj) {
                ListPageResponse G5;
                G5 = WhatsAppStatusFragment.this.G5((List) obj);
                return G5;
            }
        });
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public RecyclerView.LayoutManager U3(Context context) {
        ExposureGridLayoutManager exposureGridLayoutManager = new ExposureGridLayoutManager(context, 2);
        b bVar = new b();
        this.Z = bVar;
        exposureGridLayoutManager.setSpanSizeLookup(bVar);
        return exposureGridLayoutManager;
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void X3(List list, boolean z, boolean z2, int i) {
        P5(list);
        super.X3(list, z, z2, i);
        L5();
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.A0 = getArguments().getString(IntentUtil.POS, "wa_settings");
        }
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        BatchVideoSelectManager batchVideoSelectManager = this.W;
        if (batchVideoSelectManager != null) {
            batchVideoSelectManager.C();
        }
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Q5();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        xp0.a.m();
        super.onPause();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        E0();
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f0 = (ViewGroup) view;
        view.setBackgroundResource(R.color.background_primary_color);
        int b2 = jk1.b(view.getContext(), 4);
        boolean z = view.getContext().getResources().getBoolean(R.bool.is_right_to_left);
        w3().setItemAnimator(null);
        w3().addItemDecoration(new a(z, b2));
        E5();
        t4();
        p4(false);
    }
}
