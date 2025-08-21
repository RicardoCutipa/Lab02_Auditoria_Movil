package com.snaptube.search.view;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.fragment.app.Fragment;
import com.snaptube.player_guide.view.BaseSnaptubeFragment;
import com.wandoujia.em.common.protomodel.Card;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.i14;
import o.k24;
import o.nh7;
import o.nn1;
import o.py6;
import o.tu2;
import o.zd0;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0004¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J7\u0010\u001e\u001a\u00020\t2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001aH\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\fH\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010\u0006R\u0016\u0010*\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010)R\u001d\u00100\u001a\u0004\u0018\u00010+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R$\u00106\u001a\u0004\u0018\u00010\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u0006\"\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R$\u0010>\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010@\u001a\u00020\f8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b?\u0010'¨\u0006B"}, d2 = {"Lcom/snaptube/search/view/SearchSocialBaseFragment;", "Lcom/snaptube/player_guide/view/BaseSnaptubeFragment;", "<init>", "()V", "", "x5", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "", "useCache", "", "direction", "e5", "(ZI)V", "E5", "c4", "(Z)V", "", "e", "Z3", "(Ljava/lang/Throwable;)V", "", "Lcom/wandoujia/em/common/protomodel/Card;", "cards", "hasNext", "swap", "X3", "(Ljava/util/List;ZZI)V", "card", "D5", "(Lcom/wandoujia/em/common/protomodel/Card;)Z", "nextOffset", "y5", "(Ljava/lang/String;)I", "F5", "()Z", "A5", "Z", "firstLoad", "Lo/nh7;", "f0", "Lo/i14;", "C5", "()Lo/nh7;", "socialSite", "v0", "Ljava/lang/String;", "B5", "setQuery", "(Ljava/lang/String;)V", "query", "Lo/py6;", "w0", "Lo/py6;", "searchLogReport", "Landroid/util/Pair;", "x0", "Landroid/util/Pair;", "pagePair", "z5", "customUserVisibleHint", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSearchSocialBaseFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchSocialBaseFragment.kt\ncom/snaptube/search/view/SearchSocialBaseFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,188:1\n1855#2,2:189\n*S KotlinDebug\n*F\n+ 1 SearchSocialBaseFragment.kt\ncom/snaptube/search/view/SearchSocialBaseFragment\n*L\n119#1:189,2\n*E\n"})
/* loaded from: classes4.dex */
public class SearchSocialBaseFragment extends BaseSnaptubeFragment {
    public boolean Z = true;
    public final i14 f0 = kotlin.b.b(new tu2() { // from class: com.snaptube.search.view.SearchSocialBaseFragment$socialSite$2
        {
            super(0);
        }

        @Override // o.tu2
        @Nullable
        public final nh7 invoke() {
            String string;
            Bundle arguments = SearchSocialBaseFragment.this.getArguments();
            if (arguments == null || (string = arguments.getString("search_site")) == null) {
                return null;
            }
            return nh7.g.b(string);
        }
    });
    public String v0;
    public py6 w0;
    public Pair x0;

    /* loaded from: classes4.dex */
    public interface a {

        /* renamed from: com.snaptube.search.view.SearchSocialBaseFragment$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C0454a {
            public static void a(a aVar) {
            }
        }

        void q1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String x5() {
        nh7 C5 = C5();
        if (cr3.a(C5, nh7.c.h)) {
            return "instagram_search";
        }
        if (cr3.a(C5, nh7.b.h)) {
            return "facebook_search";
        }
        if (cr3.a(C5, nh7.d.h)) {
            return "tiktok_search";
        }
        return "";
    }

    public final String A5() {
        nh7 C5 = C5();
        if (cr3.a(C5, nh7.c.h)) {
            return "search_instagram";
        }
        if (cr3.a(C5, nh7.b.h)) {
            return "search_facebook";
        }
        if (cr3.a(C5, nh7.d.h)) {
            return "search_tiktok";
        }
        return "";
    }

    public final String B5() {
        return this.v0;
    }

    public final nh7 C5() {
        return (nh7) this.f0.getValue();
    }

    public boolean D5(Card card) {
        cr3.f(card, "card");
        return false;
    }

    public final void E5() {
        py6 py6Var = new py6();
        this.w0 = py6Var;
        py6Var.b();
    }

    public final boolean F5() {
        nh7 C5 = C5();
        if (C5 != null) {
            return C5.g();
        }
        return false;
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void X3(List list, boolean z, boolean z2, int i) {
        int i2;
        int i3;
        int i4;
        super.X3(list, z, z2, i);
        py6 py6Var = this.w0;
        int i5 = 0;
        if (py6Var != null) {
            String x5 = x5();
            String A5 = A5();
            String str = this.v0;
            String A52 = A5();
            if (list != null) {
                i4 = list.size();
            } else {
                i4 = 0;
            }
            py6Var.a(x5, A5, str, A52, i4, y5(U4()), "", true);
        }
        if (this.Z) {
            this.Z = false;
            if (list != null) {
                Iterator it2 = list.iterator();
                int i6 = 0;
                while (it2.hasNext()) {
                    if (D5((Card) it2.next())) {
                        i5++;
                    } else {
                        i6++;
                    }
                }
                i2 = i5;
                i3 = i6;
            } else {
                i2 = 0;
                i3 = 0;
            }
            py6.b.a(x5(), A5(), this.v0, F5(), i2, i3);
        }
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void Z3(Throwable th) {
        super.Z3(th);
        zd0.d(k24.a(this), nn1.a(), null, new SearchSocialBaseFragment$onLoadError$1(th, this, null), 2, null);
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void c4(boolean z) {
        super.c4(z);
        if (getParentFragment() instanceof a) {
            Fragment parentFragment = getParentFragment();
            cr3.d(parentFragment, "null cannot be cast to non-null type com.snaptube.search.view.SearchSocialBaseFragment.SearchLoad");
            ((a) parentFragment).q1();
        }
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public void e5(boolean z, int i) {
        E5();
        super.e5(z, i);
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("phoenix.intent.extra.SEARCH_QUERY");
        } else {
            str = null;
        }
        this.v0 = str;
    }

    public final int y5(String str) {
        Pair pair;
        String str2;
        Integer num = null;
        if (!TextUtils.isEmpty(str) && (pair = this.x0) != null) {
            if (pair != null) {
                str2 = (String) pair.first;
            } else {
                str2 = null;
            }
            if (!TextUtils.equals(str, str2)) {
                Pair pair2 = this.x0;
                cr3.c(pair2);
                this.x0 = new Pair(str, Integer.valueOf(((Number) pair2.second).intValue() + 1));
            }
        } else {
            this.x0 = new Pair(str, 1);
        }
        Pair pair3 = this.x0;
        if (pair3 != null) {
            num = (Integer) pair3.second;
        }
        if (num == null) {
            return 1;
        }
        return num.intValue();
    }

    public final boolean z5() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            return parentFragment.getUserVisibleHint();
        }
        return false;
    }
}
