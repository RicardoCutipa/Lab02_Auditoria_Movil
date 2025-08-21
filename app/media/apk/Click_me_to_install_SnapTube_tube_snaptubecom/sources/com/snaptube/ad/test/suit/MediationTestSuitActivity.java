package com.snaptube.ad.test.suit;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.ad.test.suit.MediationTestSuitActivity;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.base.BaseActivity;
import com.snaptube.premium.base.ktx.CommonRecyclerAdapter;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
import net.pubnative.mediation.config.PubnativeConfigManager;
import net.pubnative.mediation.config.model.PubnativePlacementModel;
import o.be1;
import o.cj1;
import o.cr3;
import o.dd8;
import o.dr3;
import o.ec6;
import o.jh0;
import o.k24;
import o.kd5;
import o.kh0;
import o.nf1;
import o.pv2;
import o.rx3;
import o.tu2;
import o.ve6;
import o.vu0;
import o.vu2;
import o.zw0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001e\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000b\u0010\u0003J\u0015\u0010\r\u001a\u0004\u0018\u00010\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R7\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001f"}, d2 = {"Lcom/snaptube/ad/test/suit/MediationTestSuitActivity;", "Lcom/snaptube/base/BaseActivity;", "<init>", "()V", "Lo/dd8;", "L0", "H0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "Lnet/pubnative/mediation/config/model/PubnativeConfigModel;", "G0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/recyclerview/widget/RecyclerView;", "b", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "Lcom/snaptube/ad/test/suit/MediationTestSuitActivity$b;", "<set-?>", com.snaptube.player_guide.c.a, "Lo/ec6;", "E0", "()Ljava/util/List;", "P0", "(Ljava/util/List;)V", "data", "d", "a", "test_suit_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nMediationTestSuitActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediationTestSuitActivity.kt\ncom/snaptube/ad/test/suit/MediationTestSuitActivity\n+ 2 Delegates.kt\nkotlin/properties/Delegates\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,92:1\n33#2,3:93\n314#3,11:96\n*S KotlinDebug\n*F\n+ 1 MediationTestSuitActivity.kt\ncom/snaptube/ad/test/suit/MediationTestSuitActivity\n*L\n22#1:93,3\n47#1:96,11\n*E\n"})
/* loaded from: classes3.dex */
public final class MediationTestSuitActivity extends BaseActivity {
    public RecyclerView b;
    public final ec6 c;
    public static final /* synthetic */ rx3[] e = {ve6.g(new MutablePropertyReference1Impl(MediationTestSuitActivity.class, "data", "getData()Ljava/util/List;", 0))};
    public static final a d = new a(null);

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public static final class b {
        public final String a;
        public final PubnativePlacementModel b;

        public b(String str, PubnativePlacementModel pubnativePlacementModel) {
            cr3.f(str, AdFbPostKey.AD_POS);
            cr3.f(pubnativePlacementModel, "config");
            this.a = str;
            this.b = pubnativePlacementModel;
        }

        public final String a() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                return cr3.a(this.a, bVar.a) && cr3.a(this.b, bVar.b);
            }
            return false;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        public String toString() {
            String str = this.a;
            PubnativePlacementModel pubnativePlacementModel = this.b;
            return "PlacementUnit(adPos=" + str + ", config=" + pubnativePlacementModel + ")";
        }
    }

    /* loaded from: classes3.dex */
    public static final class c implements PubnativeConfigManager.Listener {
        public final /* synthetic */ jh0 a;

        public c(jh0 jh0Var) {
            this.a = jh0Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
        /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
        @Override // net.pubnative.mediation.config.PubnativeConfigManager.Listener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onConfigLoaded(net.pubnative.mediation.config.model.PubnativeConfigModel r3) {
            /*
                r2 = this;
                r0 = 0
                if (r3 == 0) goto L1b
                boolean r1 = r3.isNullOrEmpty()
                r1 = r1 ^ 1
                if (r1 == 0) goto Lc
                goto Ld
            Lc:
                r3 = r0
            Ld:
                if (r3 == 0) goto L1b
                o.jh0 r1 = r2.a
                java.lang.Object r3 = kotlin.Result.m508constructorimpl(r3)
                r1.resumeWith(r3)
                o.dd8 r3 = o.dd8.a
                goto L1c
            L1b:
                r3 = r0
            L1c:
                if (r3 != 0) goto L27
                o.jh0 r3 = r2.a
                java.lang.Object r0 = kotlin.Result.m508constructorimpl(r0)
                r3.resumeWith(r0)
            L27:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.snaptube.ad.test.suit.MediationTestSuitActivity.c.onConfigLoaded(net.pubnative.mediation.config.model.PubnativeConfigModel):void");
        }
    }

    /* loaded from: classes3.dex */
    public static final class d extends kd5 {
        public final /* synthetic */ MediationTestSuitActivity b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Object obj, MediationTestSuitActivity mediationTestSuitActivity) {
            super(obj);
            this.b = mediationTestSuitActivity;
        }

        @Override // o.kd5
        public void c(rx3 rx3Var, Object obj, Object obj2) {
            cr3.f(rx3Var, "property");
            List list = (List) obj2;
            List list2 = (List) obj;
            RecyclerView recyclerView = this.b.b;
            if (recyclerView == null) {
                cr3.w("recyclerView");
                recyclerView = null;
            }
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        }
    }

    public MediationTestSuitActivity() {
        cj1 cj1Var = cj1.a;
        this.c = new d(vu0.j(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List E0() {
        return (List) this.c.a(this, e[0]);
    }

    private final void H0() {
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.recycler_view);
        if (recyclerView != null) {
            this.b = recyclerView;
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(new CommonRecyclerAdapter(new vu2() { // from class: com.snaptube.ad.test.suit.MediationTestSuitActivity$initRecyclerView$1$1

                @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u000e\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\n¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Landroid/view/View;", "Lo/zw0;", "holder", "", "<anonymous parameter 1>", "<anonymous parameter 2>", "Lcom/snaptube/ad/test/suit/MediationTestSuitActivity$b;", "item", "", "", "<anonymous parameter 4>", "Lo/dd8;", "invoke", "(Landroid/view/View;Lo/zw0;IILcom/snaptube/ad/test/suit/MediationTestSuitActivity$b;Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                /* renamed from: com.snaptube.ad.test.suit.MediationTestSuitActivity$initRecyclerView$1$1$4  reason: invalid class name */
                /* loaded from: classes3.dex */
                public static final class AnonymousClass4 extends Lambda implements pv2 {
                    final /* synthetic */ MediationTestSuitActivity this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass4(MediationTestSuitActivity mediationTestSuitActivity) {
                        super(6);
                        this.this$0 = mediationTestSuitActivity;
                    }

                    public static final void b(MediationTestSuitActivity mediationTestSuitActivity, MediationTestSuitActivity.b bVar, View view) {
                        cr3.f(mediationTestSuitActivity, "this$0");
                        cr3.f(bVar, "$item");
                        Intent intent = new Intent(mediationTestSuitActivity, WaterfallEditActivity.class);
                        intent.putExtra(SnaptubeNetworkAdapter.AD_POS, bVar.a());
                        mediationTestSuitActivity.startActivity(intent);
                    }

                    @Override // o.pv2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                        invoke((View) obj, (zw0) obj2, ((Number) obj3).intValue(), ((Number) obj4).intValue(), (MediationTestSuitActivity.b) obj5, (List) obj6);
                        return dd8.a;
                    }

                    public final void invoke(@NotNull View view, @NotNull zw0 zw0Var, int i, int i2, @NotNull final MediationTestSuitActivity.b bVar, @Nullable List<? extends Object> list) {
                        cr3.f(view, "$this$onBind");
                        cr3.f(zw0Var, "holder");
                        cr3.f(bVar, "item");
                        View view2 = zw0Var.itemView;
                        final MediationTestSuitActivity mediationTestSuitActivity = this.this$0;
                        TextView textView = (TextView) view2.findViewById(R$id.ad_pos_name);
                        if (textView != null) {
                            textView.setText(bVar.a());
                        }
                        view2.setOnClickListener(
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x002a: INVOKE  
                              (r1v3 'view2' android.view.View)
                              (wrap: android.view.View$OnClickListener : 0x0027: CONSTRUCTOR  (r3v5 android.view.View$OnClickListener A[REMOVE]) = 
                              (r2v1 'mediationTestSuitActivity' com.snaptube.ad.test.suit.MediationTestSuitActivity A[DONT_INLINE])
                              (r5v0 'bVar' com.snaptube.ad.test.suit.MediationTestSuitActivity$b A[DONT_INLINE])
                             call: com.snaptube.ad.test.suit.a.<init>(com.snaptube.ad.test.suit.MediationTestSuitActivity, com.snaptube.ad.test.suit.MediationTestSuitActivity$b):void type: CONSTRUCTOR)
                             type: VIRTUAL call: android.view.View.setOnClickListener(android.view.View$OnClickListener):void in method: com.snaptube.ad.test.suit.MediationTestSuitActivity$initRecyclerView$1$1.4.invoke(android.view.View, o.zw0, int, int, com.snaptube.ad.test.suit.MediationTestSuitActivity$b, java.util.List<? extends java.lang.Object>):void, file: classes3.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:309)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:272)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:91)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:63)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:63)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:296)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:275)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:377)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:306)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:272)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.snaptube.ad.test.suit.a, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:302)
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:769)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:718)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:417)
                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:144)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:107)
                            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1097)
                            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:872)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:421)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:302)
                            	... 15 more
                            */
                        /*
                            this = this;
                            java.lang.String r3 = "$this$onBind"
                            o.cr3.f(r1, r3)
                            java.lang.String r1 = "holder"
                            o.cr3.f(r2, r1)
                            java.lang.String r1 = "item"
                            o.cr3.f(r5, r1)
                            android.view.View r1 = r2.itemView
                            com.snaptube.ad.test.suit.MediationTestSuitActivity r2 = r0.this$0
                            int r3 = com.snaptube.ad.test.suit.R$id.ad_pos_name
                            android.view.View r3 = r1.findViewById(r3)
                            android.widget.TextView r3 = (android.widget.TextView) r3
                            if (r3 != 0) goto L1e
                            goto L25
                        L1e:
                            java.lang.String r4 = r5.a()
                            r3.setText(r4)
                        L25:
                            com.snaptube.ad.test.suit.a r3 = new com.snaptube.ad.test.suit.a
                            r3.<init>(r2, r5)
                            r1.setOnClickListener(r3)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.ad.test.suit.MediationTestSuitActivity$initRecyclerView$1$1.AnonymousClass4.invoke(android.view.View, o.zw0, int, int, com.snaptube.ad.test.suit.MediationTestSuitActivity$b, java.util.List):void");
                    }
                }

                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CommonRecyclerAdapter) obj);
                    return dd8.a;
                }

                public final void invoke(@NotNull CommonRecyclerAdapter commonRecyclerAdapter) {
                    cr3.f(commonRecyclerAdapter, "$this$$receiver");
                    final MediationTestSuitActivity mediationTestSuitActivity = MediationTestSuitActivity.this;
                    commonRecyclerAdapter.n(new vu2() { // from class: com.snaptube.ad.test.suit.MediationTestSuitActivity$initRecyclerView$1$1.1
                        {
                            super(1);
                        }

                        @NotNull
                        public final MediationTestSuitActivity.b invoke(int i) {
                            List E0;
                            E0 = MediationTestSuitActivity.this.E0();
                            return (MediationTestSuitActivity.b) E0.get(i);
                        }

                        @Override // o.vu2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return invoke(((Number) obj).intValue());
                        }
                    });
                    final MediationTestSuitActivity mediationTestSuitActivity2 = MediationTestSuitActivity.this;
                    commonRecyclerAdapter.l(new tu2() { // from class: com.snaptube.ad.test.suit.MediationTestSuitActivity$initRecyclerView$1$1.2
                        {
                            super(0);
                        }

                        @Override // o.tu2
                        @NotNull
                        public final Integer invoke() {
                            List E0;
                            E0 = MediationTestSuitActivity.this.E0();
                            return Integer.valueOf(E0.size());
                        }
                    });
                    commonRecyclerAdapter.o(new vu2() { // from class: com.snaptube.ad.test.suit.MediationTestSuitActivity$initRecyclerView$1$1.3
                        @NotNull
                        public final Integer invoke(int i) {
                            return Integer.valueOf(R$layout.item_ad_pos);
                        }

                        @Override // o.vu2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return invoke(((Number) obj).intValue());
                        }
                    });
                    commonRecyclerAdapter.i(new AnonymousClass4(MediationTestSuitActivity.this));
                }
            }));
        }
    }

    private final void L0() {
        Toolbar toolbar = (Toolbar) findViewById(R$id.toolbar);
        if (toolbar != null) {
            toolbar.inflateMenu(R$menu.mediation_test_suit);
            setSupportActionBar(toolbar);
            toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: o.vp4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MediationTestSuitActivity.N0(MediationTestSuitActivity.this, view);
                }
            });
        }
        ImageView imageView = (ImageView) findViewById(R$id.more_settings);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: o.wp4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MediationTestSuitActivity.O0(MediationTestSuitActivity.this, view);
                }
            });
        }
    }

    public static final void N0(MediationTestSuitActivity mediationTestSuitActivity, View view) {
        cr3.f(mediationTestSuitActivity, "this$0");
        mediationTestSuitActivity.finish();
    }

    public static final void O0(MediationTestSuitActivity mediationTestSuitActivity, View view) {
        cr3.f(mediationTestSuitActivity, "this$0");
        new MoreSettingsFragment().show(mediationTestSuitActivity.getSupportFragmentManager(), ve6.b(MoreSettingsFragment.class).d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P0(List list) {
        this.c.b(this, e[0], list);
    }

    public final Object G0(Continuation continuation) {
        kh0 kh0Var = new kh0(IntrinsicsKt__IntrinsicsJvmKt.d(continuation), 1);
        kh0Var.y();
        PubnativeConfigManager.getInstance(this).getConfig(this, "7ea75bf2a9aedf2f86ae351283c1910cf273643bbf7bc1d9bc490c4f6e5bd0f5", new HashMap(), new c(kh0Var));
        Object u = kh0Var.u();
        if (u == dr3.f()) {
            be1.c(continuation);
        }
        return u;
    }

    @Override // com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.activity_mediation_test_suit);
        L0();
        H0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        k24.a(this).f(new MediationTestSuitActivity$onStart$1(this, null));
    }
}
