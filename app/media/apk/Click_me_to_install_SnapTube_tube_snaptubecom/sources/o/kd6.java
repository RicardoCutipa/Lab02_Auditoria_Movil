package o;

import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.search.view.SearchResultListFragment;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.em.common.protomodel.Card;
import java.util.List;
import javax.inject.Inject;
/* loaded from: classes4.dex */
public class kd6 {
    @Inject
    p34 a;
    public final int b;
    public final String c;
    public final SearchResultListFragment d;
    public Card e;
    public boolean f;

    /* loaded from: classes4.dex */
    public interface a {
        void K(kd6 kd6Var);
    }

    public kd6(SearchResultListFragment searchResultListFragment, String str, int i) {
        this.d = searchResultListFragment;
        this.c = str;
        this.b = i;
        ((a) fb1.a(searchResultListFragment.getContext())).K(this);
    }

    public static kd6 a(SearchResultListFragment searchResultListFragment, int i, String str) {
        int i2;
        String str2;
        SharedPreferences sharedPreferences = PhoenixApplication.y().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0);
        if (i != 0) {
            if (i == 1) {
                i2 = sharedPreferences.getInt("key.search_recommend_position_playlist", 3);
                str2 = "/list/recommend?tab=PLAYLIST";
            } else {
                throw new IllegalArgumentException("Unknown type: " + i);
            }
        } else {
            i2 = sharedPreferences.getInt("key.search_recommend_position_youtube", 3);
            str2 = "/list/recommend?tab=YOUTUBE";
        }
        if (!TextUtils.isEmpty(str)) {
            str2 = Uri.parse(str2).buildUpon().appendQueryParameter("q", str).build().toString();
        }
        return new kd6(searchResultListFragment, str2, i2);
    }

    public final void b(Card card) {
        if (!this.d.isAdded() || this.d.isDetached() || this.f) {
            return;
        }
        this.e = card;
        gu4 o3 = this.d.o3();
        if (o3.t() != null && !o3.t().isEmpty()) {
            int i = this.b;
            if (o3.s(0).cardId.intValue() == 12) {
                i++;
            }
            if (o3.t().size() < i) {
                return;
            }
            if (this.d.q3() != null) {
                card = this.d.q3().b(card);
            }
            if (card != null) {
                o3.k(i, card);
                this.f = true;
            }
        }
    }

    public void c(List list, boolean z, boolean z2, int i) {
        Card card;
        if (!z2 || (card = this.e) == null) {
            return;
        }
        b(card);
    }
}
