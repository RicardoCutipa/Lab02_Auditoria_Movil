package o;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.search.SearchResult;
import com.snaptube.search.view.SearchResultListFragment;
import com.snaptube.search.view.provider.SearchResultCardBuilder;
import com.wandoujia.em.common.protomodel.Card;
import java.util.ArrayList;
import java.util.List;
import o.th3;
import o.wf3;
/* loaded from: classes4.dex */
public final class lw6 implements wf3 {
    public static final a g = new a(null);
    public final SearchResultListFragment a;
    public final String b;
    public final String c;
    public final String d;
    public SearchResultCardBuilder e;
    public final List f;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final wf3 a(SearchResultListFragment searchResultListFragment, String str, String str2, String str3) {
            cr3.f(searchResultListFragment, "fragment");
            cr3.f(str, "query");
            cr3.f(str2, "queryFrom");
            cr3.f(str3, "from");
            return new lw6(searchResultListFragment, str, str2, str3);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public lw6(SearchResultListFragment searchResultListFragment, String str, String str2, String str3) {
        cr3.f(searchResultListFragment, "mFragment");
        cr3.f(str, "mQuery");
        cr3.f(str2, "mQueryFrom");
        cr3.f(str3, "mFrom");
        this.a = searchResultListFragment;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.f = new ArrayList();
        this.e = new SearchResultCardBuilder(searchResultListFragment.getContext(), str, str2, str3);
    }

    public static final wf3 h(SearchResultListFragment searchResultListFragment, String str, String str2, String str3) {
        return g.a(searchResultListFragment, str, str2, str3);
    }

    @Override // o.wf3
    public RecyclerView.LayoutManager a(Context context) {
        return wf3.a.d(this, context);
    }

    @Override // o.wf3
    public Card b(SearchResult.Entity entity) {
        cr3.f(entity, "entity");
        if (entity.isVideo()) {
            return SearchResultCardBuilder.w(this.e, entity.getVideo(), "search_all", null, 0, 12, null);
        }
        if (entity.isChannel()) {
            return this.e.j(entity.getChannel());
        }
        if (entity.isPlaylist()) {
            return this.e.p(entity.getPlayList());
        }
        if (entity.isShelf()) {
            return this.e.t(entity.getShelf(), "search_all");
        }
        if (entity.isReelShelf()) {
            return this.e.s(entity.getReelShelf(), "search_all");
        }
        if (entity.isMix()) {
            return this.e.n(entity.getMix());
        }
        if (entity.isAlumList()) {
            return this.e.f(entity.getAlbumList());
        }
        if (entity.isHeroMix()) {
            return this.e.m(entity.getHeroMix());
        }
        if (entity.isRichHeader()) {
            return this.e.k(entity.getRichHeader());
        }
        if (entity.isHorizontalList()) {
            return this.e.g(entity.getHorizontalList());
        }
        if (entity.isSingleHeroMix()) {
            return this.e.u(entity.getSingleHeroMix());
        }
        if (entity.isPlaylistRichHeader()) {
            return this.e.r(entity.getPlaylistRichHeader());
        }
        Card build = new Card.Builder().cardId(-1).build();
        cr3.e(build, "Builder().cardId(CardId.INVALID_CARD).build()");
        return build;
    }

    @Override // o.wf3
    public void c(View view, RecyclerView recyclerView, RecyclerView.Adapter adapter) {
        wf3.a.a(this, view, recyclerView, adapter);
    }

    @Override // o.wf3
    public void d(boolean z) {
        wf3.a.c(this, z);
    }

    @Override // o.wf3
    public rx.c e(th3 th3Var, String str, String str2, String str3) {
        cr3.f(th3Var, "engine");
        rx.c c = th3.a.c(th3Var, "all", this.b, str2, str, str3, this.d, "search_all");
        cr3.e(c, "query(\n      engine, You…S_SEARCH_RESULT_ALL\n    )");
        return c;
    }

    @Override // o.wf3
    public void f(List list, boolean z, boolean z2, int i) {
        wf3.a.e(this, list, z, z2, i);
    }

    @Override // o.wf3
    public List g(List list, boolean z) {
        List arrayList;
        cr3.f(list, "cards");
        if (!z) {
            return list;
        }
        if (list.isEmpty() && this.f.isEmpty()) {
            return list;
        }
        if (ma8.l(list)) {
            arrayList = list;
        } else {
            arrayList = new ArrayList();
            arrayList.addAll(list);
        }
        if (list.isEmpty()) {
            arrayList.addAll(0, this.f);
            return arrayList;
        }
        Card d = this.e.d(this.b);
        if (d != null) {
            arrayList.add(0, d);
        }
        for (Card card : this.f) {
            j(arrayList, i(card), card);
        }
        return arrayList;
    }

    public final int i(Card card) {
        int f = ri0.f(card, 20034);
        if (f == -1) {
            return 0;
        }
        return f;
    }

    public final void j(List list, int i, Card card) {
        if (i < list.size()) {
            list.add(i, card);
        } else {
            list.add(card);
        }
    }
}
