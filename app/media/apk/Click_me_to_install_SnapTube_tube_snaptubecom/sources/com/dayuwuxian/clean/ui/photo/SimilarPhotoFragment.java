package com.dayuwuxian.clean.ui.photo;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.n;
import androidx.recyclerview.widget.RecyclerView;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.adapter.CustomLinearLayoutManager;
import com.dayuwuxian.clean.adapter.SimilarPhotoAdapter;
import com.dayuwuxian.clean.base.BaseFragment;
import com.dayuwuxian.clean.bean.PhotoHeader;
import com.dayuwuxian.clean.bean.PhotoInfo;
import com.dayuwuxian.clean.photo.dao.PhotoInfoRepository;
import com.dayuwuxian.clean.photo.dao.SCCleanDatabase;
import com.dayuwuxian.clean.ui.photo.SimilarPhotoFragment;
import com.dayuwuxian.clean.util.AppUtil;
import com.dayuwuxian.clean.viewmodel.PhotoScanViewModel;
import com.google.android.material.appbar.AppBarLayout;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.player_guide.f;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.ca8;
import o.cq5;
import o.cr3;
import o.dd8;
import o.ex3;
import o.fr2;
import o.hj1;
import o.io7;
import o.is2;
import o.j24;
import o.jo2;
import o.k24;
import o.mt8;
import o.p91;
import o.r92;
import o.tu2;
import o.ve6;
import o.vu2;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import snap.clean.boost.fast.security.master.data.GarbageType;
@Metadata(d1 = {"\u0000o\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u00012\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\u0004R\u001a\u0010&\u001a\u00020!8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010(R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0011\u0010=\u001a\u00020:8F¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lcom/dayuwuxian/clean/ui/photo/SimilarPhotoFragment;", "Lcom/dayuwuxian/clean/base/BaseFragment;", "Lo/is2;", "<init>", "()V", "", "enable", "Lo/dd8;", "l3", "(Z)V", "k3", "onBackPressed", "()Z", "", "H2", "()I", "Landroidx/appcompat/widget/Toolbar;", "K2", "()Landroidx/appcompat/widget/Toolbar;", "V2", "binding", "i3", "(Lo/is2;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "W2", "Lsnap/clean/boost/fast/security/master/data/GarbageType;", f.c, "Lsnap/clean/boost/fast/security/master/data/GarbageType;", "g3", "()Lsnap/clean/boost/fast/security/master/data/GarbageType;", "garbageType", "g", "Z", "canNavigation", h.a, "isToPreview", "", "i", "Ljava/lang/String;", "from", "j", "isReportExposure", "com/dayuwuxian/clean/ui/photo/SimilarPhotoFragment$callback$1", CampaignEx.JSON_KEY_AD_K, "Lcom/dayuwuxian/clean/ui/photo/SimilarPhotoFragment$callback$1;", "callback", "Lcom/dayuwuxian/clean/adapter/SimilarPhotoAdapter;", "l", "Lcom/dayuwuxian/clean/adapter/SimilarPhotoAdapter;", PubnativeInsightCrashModel.ERROR_ADAPTER, "Lcom/dayuwuxian/clean/viewmodel/PhotoScanViewModel;", "h3", "()Lcom/dayuwuxian/clean/viewmodel/PhotoScanViewModel;", "viewModel", "clean_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSimilarPhotoFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimilarPhotoFragment.kt\ncom/dayuwuxian/clean/ui/photo/SimilarPhotoFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 ExtensionUtil.kt\ncom/dayuwuxian/clean/util/ExtensionUtilKt\n*L\n1#1,227:1\n86#2,4:228\n33#3,10:232\n33#3,10:242\n*S KotlinDebug\n*F\n+ 1 SimilarPhotoFragment.kt\ncom/dayuwuxian/clean/ui/photo/SimilarPhotoFragment\n*L\n44#1:228,4\n194#1:232,10\n213#1:242,10\n*E\n"})
/* loaded from: classes2.dex */
public class SimilarPhotoFragment extends BaseFragment<is2> {
    public final GarbageType f = GarbageType.TYPE_SIMILAR_PHOTO_JUNK;
    public boolean g = true;
    public boolean h;
    public final String i;
    public boolean j;
    public final SimilarPhotoFragment$callback$1 k;
    public final SimilarPhotoAdapter l;

    /* loaded from: classes2.dex */
    public static final class a extends p91 {
        public a() {
        }

        @Override // o.p91
        public void b(float f) {
            if (!SimilarPhotoFragment.this.isAdded()) {
                return;
            }
            SimilarPhotoFragment.Z2(SimilarPhotoFragment.this).A.setAlpha(1.0f - f);
        }

        @Override // o.p91
        public void c(int i) {
        }
    }

    /* loaded from: classes2.dex */
    public static final class b implements jo2 {
        public b() {
        }

        @Override // o.jo2
        /* renamed from: a */
        public final Object emit(Pair pair, Continuation continuation) {
            boolean z;
            boolean z2;
            SimilarPhotoFragment.Z2(SimilarPhotoFragment.this).z.setText(AppUtil.m(new BigDecimal(((Number) pair.getSecond()).longValue())));
            boolean z3 = true;
            SimilarPhotoFragment.Z2(SimilarPhotoFragment.this).H.setText(SimilarPhotoFragment.this.getString(R$string.selected_tips, r92.m(((Number) pair.getFirst()).intValue())));
            TextView textView = SimilarPhotoFragment.Z2(SimilarPhotoFragment.this).z;
            if (((Number) pair.getSecond()).longValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            textView.setEnabled(z);
            LinearLayout linearLayout = SimilarPhotoFragment.Z2(SimilarPhotoFragment.this).D;
            if (((Number) pair.getSecond()).longValue() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            linearLayout.setEnabled(z2);
            AppCompatImageView appCompatImageView = SimilarPhotoFragment.Z2(SimilarPhotoFragment.this).C;
            if (((Number) pair.getSecond()).longValue() <= 0) {
                z3 = false;
            }
            appCompatImageView.setEnabled(z3);
            return dd8.a;
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [com.dayuwuxian.clean.ui.photo.SimilarPhotoFragment$callback$1, com.dayuwuxian.clean.adapter.SimilarPhotoAdapter$a] */
    public SimilarPhotoFragment() {
        String str;
        Bundle bundle;
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString("clean_from")) == null) {
            Bundle arguments2 = getArguments();
            if (arguments2 != null && (bundle = arguments2.getBundle("fragment_args_key")) != null) {
                str = bundle.getString("clean_from");
            } else {
                str = null;
            }
        }
        this.i = str == null ? "" : str;
        ?? r0 = new SimilarPhotoAdapter.a() { // from class: com.dayuwuxian.clean.ui.photo.SimilarPhotoFragment$callback$1
            @Override // com.dayuwuxian.clean.adapter.SimilarPhotoAdapter.a
            public void a(int i, PhotoInfo photoInfo) {
                cr3.f(photoInfo, "photoInfo");
                SimilarPhotoFragment.this.h3().K0(photoInfo, !photoInfo.isChecked());
            }

            @Override // com.dayuwuxian.clean.adapter.SimilarPhotoAdapter.a
            public void b(int i, PhotoInfo photoInfo) {
                boolean z;
                String str2;
                cr3.f(photoInfo, "photoInfo");
                z = SimilarPhotoFragment.this.g;
                if (z) {
                    GarbageType g3 = SimilarPhotoFragment.this.g3();
                    str2 = SimilarPhotoFragment.this.i;
                    cq5.m(g3, str2);
                    SimilarPhotoFragment similarPhotoFragment = SimilarPhotoFragment.this;
                    PhotoDetailActionKt.l(similarPhotoFragment, similarPhotoFragment.h3(), photoInfo, PhotoDetailActionKt.f(SimilarPhotoFragment.this.g3()), 0, null, 48, null);
                    SimilarPhotoFragment.this.h = true;
                }
            }

            @Override // com.dayuwuxian.clean.adapter.SimilarPhotoAdapter.a
            public void c(int i, final PhotoHeader photoHeader) {
                String str2;
                cr3.f(photoHeader, "photoHeader");
                GarbageType g3 = SimilarPhotoFragment.this.g3();
                str2 = SimilarPhotoFragment.this.i;
                cq5.h(g3, str2, ca8.a(Integer.valueOf(photoHeader.getSelectAmount()), Long.valueOf(photoHeader.getSelectedSize())));
                SimilarPhotoFragment similarPhotoFragment = SimilarPhotoFragment.this;
                GarbageType g32 = similarPhotoFragment.g3();
                Pair a2 = ca8.a(Integer.valueOf(photoHeader.getSelectAmount()), Long.valueOf(photoHeader.getSelectedSize()));
                PhotoScanViewModel h3 = SimilarPhotoFragment.this.h3();
                final SimilarPhotoFragment similarPhotoFragment2 = SimilarPhotoFragment.this;
                tu2 tu2Var = new tu2() { // from class: com.dayuwuxian.clean.ui.photo.SimilarPhotoFragment$callback$1$onDeleteClick$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // o.tu2
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m34invoke();
                        return dd8.a;
                    }

                    /* renamed from: invoke  reason: collision with other method in class */
                    public final void m34invoke() {
                        SimilarPhotoFragment.this.h3().s0(photoHeader);
                    }
                };
                final SimilarPhotoFragment similarPhotoFragment3 = SimilarPhotoFragment.this;
                tu2 tu2Var2 = new tu2() { // from class: com.dayuwuxian.clean.ui.photo.SimilarPhotoFragment$callback$1$onDeleteClick$2
                    {
                        super(0);
                    }

                    @Override // o.tu2
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m35invoke();
                        return dd8.a;
                    }

                    /* renamed from: invoke  reason: collision with other method in class */
                    public final void m35invoke() {
                        SimilarPhotoFragment.this.h3().Z0();
                    }
                };
                final SimilarPhotoFragment similarPhotoFragment4 = SimilarPhotoFragment.this;
                tu2 tu2Var3 = new tu2() { // from class: com.dayuwuxian.clean.ui.photo.SimilarPhotoFragment$callback$1$onDeleteClick$3

                    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
                    @DebugMetadata(c = "com.dayuwuxian.clean.ui.photo.SimilarPhotoFragment$callback$1$onDeleteClick$3$1", f = "SimilarPhotoFragment.kt", i = {}, l = {86, 87}, m = "invokeSuspend", n = {}, s = {})
                    /* renamed from: com.dayuwuxian.clean.ui.photo.SimilarPhotoFragment$callback$1$onDeleteClick$3$1  reason: invalid class name */
                    /* loaded from: classes2.dex */
                    public static final class AnonymousClass1 extends SuspendLambda implements vu2 {
                        int label;
                        final /* synthetic */ SimilarPhotoFragment this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(SimilarPhotoFragment similarPhotoFragment, Continuation<? super AnonymousClass1> continuation) {
                            super(1, continuation);
                            this.this$0 = similarPhotoFragment;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @NotNull
                        public final Continuation<dd8> create(@NotNull Continuation<?> continuation) {
                            return new AnonymousClass1(this.this$0, continuation);
                        }

                        /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
                            if (r5 != com.dayuwuxian.clean.viewmodel.PhotoScanViewModel.LoadState.COMPLETE) goto L8;
                         */
                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @org.jetbrains.annotations.Nullable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) {
                            /*
                                r4 = this;
                                java.lang.Object r0 = o.dr3.f()
                                int r1 = r4.label
                                r2 = 2
                                r3 = 1
                                if (r1 == 0) goto L1e
                                if (r1 == r3) goto L1a
                                if (r1 != r2) goto L12
                                kotlin.c.b(r5)
                                goto L51
                            L12:
                                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                r5.<init>(r0)
                                throw r5
                            L1a:
                                kotlin.c.b(r5)
                                goto L34
                            L1e:
                                kotlin.c.b(r5)
                                com.dayuwuxian.clean.ui.photo.SimilarPhotoFragment r5 = r4.this$0
                                com.dayuwuxian.clean.viewmodel.PhotoScanViewModel r5 = r5.h3()
                                o.hz4 r5 = r5.D0()
                                r4.label = r3
                                java.lang.Object r5 = o.mo2.x(r5, r4)
                                if (r5 != r0) goto L34
                                return r0
                            L34:
                                java.util.Collection r5 = (java.util.Collection) r5
                                if (r5 == 0) goto L3e
                                boolean r5 = r5.isEmpty()
                                if (r5 == 0) goto L56
                            L3e:
                                com.dayuwuxian.clean.ui.photo.SimilarPhotoFragment r5 = r4.this$0
                                com.dayuwuxian.clean.viewmodel.PhotoScanViewModel r5 = r5.h3()
                                o.hz4 r5 = r5.C0()
                                r4.label = r2
                                java.lang.Object r5 = o.mo2.v(r5, r4)
                                if (r5 != r0) goto L51
                                return r0
                            L51:
                                com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$LoadState r0 = com.dayuwuxian.clean.viewmodel.PhotoScanViewModel.LoadState.COMPLETE
                                if (r5 != r0) goto L56
                                goto L57
                            L56:
                                r3 = 0
                            L57:
                                java.lang.Boolean r5 = o.nc0.a(r3)
                                return r5
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.dayuwuxian.clean.ui.photo.SimilarPhotoFragment$callback$1$onDeleteClick$3.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                        }

                        @Override // o.vu2
                        @Nullable
                        public final Object invoke(@Nullable Continuation<? super Boolean> continuation) {
                            return ((AnonymousClass1) create(continuation)).invokeSuspend(dd8.a);
                        }
                    }

                    {
                        super(0);
                    }

                    @Override // o.tu2
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m36invoke();
                        return dd8.a;
                    }

                    /* renamed from: invoke  reason: collision with other method in class */
                    public final void m36invoke() {
                        boolean z;
                        z = SimilarPhotoFragment.this.g;
                        SimilarPhotoFragment similarPhotoFragment5 = SimilarPhotoFragment.this;
                        PhotoDetailActionKt.j(z, similarPhotoFragment5, new AnonymousClass1(similarPhotoFragment5, null));
                    }
                };
                final SimilarPhotoFragment similarPhotoFragment5 = SimilarPhotoFragment.this;
                PhotoDetailActionKt.m(similarPhotoFragment, g32, a2, h3, tu2Var, tu2Var2, tu2Var3, new vu2() { // from class: com.dayuwuxian.clean.ui.photo.SimilarPhotoFragment$callback$1$onDeleteClick$4
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke(((Boolean) obj).booleanValue());
                        return dd8.a;
                    }

                    public final void invoke(boolean z) {
                        SimilarPhotoFragment.this.g = z;
                    }
                });
            }

            @Override // com.dayuwuxian.clean.adapter.SimilarPhotoAdapter.a
            public void d(int i, PhotoHeader photoHeader) {
                cr3.f(photoHeader, "photoHeader");
                SimilarPhotoFragment.this.h3().L0(photoHeader);
            }

            @Override // com.dayuwuxian.clean.adapter.SimilarPhotoAdapter.a
            public void e(int i, PhotoHeader photoHeader, int i2) {
                cr3.f(photoHeader, "photoHeader");
                SimilarPhotoFragment.this.h3().O0(photoHeader.getTag(), i2);
            }
        };
        this.k = r0;
        this.l = new SimilarPhotoAdapter(r0);
    }

    public static final /* synthetic */ is2 Z2(SimilarPhotoFragment similarPhotoFragment) {
        return (is2) similarPhotoFragment.G2();
    }

    public static final void j3(SimilarPhotoFragment similarPhotoFragment, View view) {
        cr3.f(similarPhotoFragment, "this$0");
        cq5.n(similarPhotoFragment.g3(), similarPhotoFragment.i);
        BaseFragment.R2(similarPhotoFragment, PhotoDetailActionKt.i(similarPhotoFragment.g3()), PhotoDetailActionKt.f(similarPhotoFragment.g3()), null, null, 12, null);
    }

    private final void k3() {
        ((is2) G2()).y.b(new a());
    }

    private final void l3(boolean z) {
        ViewGroup.LayoutParams layoutParams = ((is2) G2()).G.getLayoutParams();
        cr3.d(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
        AppBarLayout.LayoutParams layoutParams2 = (AppBarLayout.LayoutParams) layoutParams;
        if (z) {
            layoutParams2.d(7);
        } else {
            layoutParams2.d(0);
        }
        ((is2) G2()).G.setLayoutParams(layoutParams2);
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public int H2() {
        return R$layout.fragment_scan_photo_similar;
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public Toolbar K2() {
        Toolbar toolbar = ((is2) G2()).F;
        cr3.e(toolbar, "binding.tbHeader");
        return toolbar;
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public void V2() {
        super.V2();
        h3().V0();
        if (!this.h) {
            h3().U0();
        }
        this.h = false;
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public void W2() {
        Lifecycle.State state = Lifecycle.State.STARTED;
        j24 viewLifecycleOwner = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
        zd0.d(k24.a(viewLifecycleOwner), null, null, new SimilarPhotoFragment$subscribeViewModel$$inlined$launchAndRepeatWithViewLifecycle$default$1(this, state, null, this), 3, null);
        j24 viewLifecycleOwner2 = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner2, "viewLifecycleOwner");
        zd0.d(k24.a(viewLifecycleOwner2), null, null, new SimilarPhotoFragment$subscribeViewModel$$inlined$launchAndRepeatWithViewLifecycle$default$2(this, state, null, this), 3, null);
    }

    public GarbageType g3() {
        return this.f;
    }

    public final PhotoScanViewModel h3() {
        tu2 tu2Var = new tu2() { // from class: com.dayuwuxian.clean.ui.photo.SimilarPhotoFragment$viewModel$1
            @Override // o.tu2
            @NotNull
            public final n.b invoke() {
                PhotoScanViewModel.Companion companion = PhotoScanViewModel.C;
                SCCleanDatabase.a aVar = SCCleanDatabase.a;
                Context appContext = GlobalConfig.getAppContext();
                cr3.e(appContext, "getAppContext()");
                PhotoInfoRepository photoInfoRepository = new PhotoInfoRepository(aVar.b(appContext).k());
                Context appContext2 = GlobalConfig.getAppContext();
                cr3.e(appContext2, "getAppContext()");
                return companion.c(photoInfoRepository, new hj1(appContext2));
            }
        };
        ex3 b2 = ve6.b(PhotoScanViewModel.class);
        tu2 tu2Var2 = new tu2() { // from class: com.dayuwuxian.clean.ui.photo.SimilarPhotoFragment$special$$inlined$activityViewModels$1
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
        };
        if (tu2Var == null) {
            tu2Var = new tu2() { // from class: com.dayuwuxian.clean.ui.photo.SimilarPhotoFragment$special$$inlined$activityViewModels$2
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
            };
        }
        return (PhotoScanViewModel) FragmentViewModelLazyKt.createViewModelLazy(this, b2, tu2Var2, tu2Var).getValue();
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    /* renamed from: i3 */
    public void P2(is2 is2Var) {
        cr3.f(is2Var, "binding");
        is2Var.F.setTitle(getString(R$string.photo_similar));
        View q = is2Var.q();
        cr3.e(q, "binding.root");
        io7.f(q, true, true, false, 4, null);
        RecyclerView recyclerView = is2Var.E;
        RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.x(0L);
        }
        Context context = recyclerView.getContext();
        cr3.e(context, "context");
        recyclerView.setLayoutManager(new CustomLinearLayoutManager(context, null, 0, 0, 14, null));
        recyclerView.setAdapter(this.l);
        K2().setTitle(getString(PhotoDetailActionKt.h(g3())));
        is2Var.D.setOnClickListener(new View.OnClickListener() { // from class: o.ma7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SimilarPhotoFragment.j3(SimilarPhotoFragment.this, view);
            }
        });
        l3(true);
        k3();
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public boolean onBackPressed() {
        boolean z;
        if (!this.g) {
            return true;
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            z = arguments.getBoolean("is_back_to_business_home");
        } else {
            z = false;
        }
        if (!z) {
            return fr2.a(this).O();
        }
        if (!this.g) {
            return false;
        }
        return super.onBackPressed();
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        h3().I0(g3());
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }
}
