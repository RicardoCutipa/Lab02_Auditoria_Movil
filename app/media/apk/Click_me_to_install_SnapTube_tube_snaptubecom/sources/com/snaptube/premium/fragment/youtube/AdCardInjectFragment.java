package com.snaptube.premium.fragment.youtube;

import com.snaptube.ads.base.AdsPos;
import com.snaptube.player_guide.view.BaseSnaptubeFragment;
import com.snaptube.util.ProductionEnv;
import java.util.List;
import java.util.regex.Pattern;
import o.a83;
import o.gu4;
import o.pz0;
import o.s7;
import o.v7;
import o.yv0;
/* loaded from: classes4.dex */
public class AdCardInjectFragment extends BaseSnaptubeFragment implements a83 {
    public static final Pattern f0 = Pattern.compile("/list/youtube/home");
    public s7 Z = null;

    /* loaded from: classes4.dex */
    public enum AdCardInjectorFactory {
        INSTANCE;
        
        public static final s7 DUMMY_INJECTOR = new a(null);

        /* loaded from: classes4.dex */
        public class a extends s7 {
            public a(gu4 gu4Var) {
                super(gu4Var);
            }

            @Override // o.s7
            public boolean a() {
                return false;
            }

            @Override // o.s7
            public boolean b() {
                return false;
            }
        }

        public s7 getInjector(gu4 gu4Var, String str) {
            ProductionEnv.d("AdCardInjectFragment", "getInjector() called with: pageUrl = [" + str + "]");
            if (AdCardInjectFragment.f0.matcher(str).matches()) {
                pz0 pz0Var = new pz0(gu4Var);
                pz0Var.d(new yv0(gu4Var, AdsPos.NATIVE_YOUTUBE_FEEDSTREAM));
                return pz0Var;
            }
            ProductionEnv.d("AdCardInjectFragment", "getInjector() null");
            return DUMMY_INJECTOR;
        }
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void X3(List list, boolean z, boolean z2, int i) {
        super.X3(list, z, z2, i);
        t5(this.w);
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void c4(boolean z) {
        super.c4(z);
        s7 s7Var = this.Z;
        if (s7Var != null) {
            s7Var.c();
        }
    }

    public void t5(gu4 gu4Var) {
        if (this.Z == null) {
            this.Z = AdCardInjectorFactory.INSTANCE.getInjector(gu4Var, this.S);
        }
        if (this.Z.a() && this.Z.b()) {
            s4(o3(), v7.a, 3);
        }
    }
}
