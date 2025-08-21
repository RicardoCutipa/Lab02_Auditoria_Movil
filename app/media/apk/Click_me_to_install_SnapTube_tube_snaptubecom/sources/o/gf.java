package o;

import com.snaptube.premium.R;
import com.snaptube.search.view.provider.SearchResultCardBuilder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes4.dex */
public final class gf {
    public static final gf a = new gf();
    public static final List b;
    public static final Set c;

    static {
        ArrayList<SearchResultCardBuilder.AdultSite> arrayList = new ArrayList();
        b = arrayList;
        Set g = h57.g("mrpopat", "Vogliopornp", "beeg", "Sex.com", "Xtube", "Reyanime", "Onlinemoviewatchs");
        c = g;
        arrayList.add(new SearchResultCardBuilder.AdultSite("Xvideos", "https://www.xvideos.com/", R.drawable.ic_adult_site_xvideos));
        arrayList.add(new SearchResultCardBuilder.AdultSite("XNXX", "https://www.xnxx.com/", R.drawable.ic_adult_site_xnxx));
        arrayList.add(new SearchResultCardBuilder.AdultSite("Pornhub", "https://www.pornhub.com/", R.drawable.ic_adult_site_pornhub));
        arrayList.add(new SearchResultCardBuilder.AdultSite("RedTube", "https://www.redtube.com/", R.drawable.ic_adult_site_redtube));
        arrayList.add(new SearchResultCardBuilder.AdultSite("Youporn", "https://www.youporn.com/", R.drawable.ic_adult_site_youporn));
        arrayList.add(new SearchResultCardBuilder.AdultSite("Porn", "https://www.porn.com/", R.drawable.ic_adult_site_porn));
        arrayList.add(new SearchResultCardBuilder.AdultSite("XHamster", "https://xhamster.com/", R.drawable.ic_adult_site_xhamster));
        arrayList.add(new SearchResultCardBuilder.AdultSite("Thumbzilla", "https://www.thumbzilla.com/", R.drawable.ic_adult_site_thumbzilla));
        ArrayList arrayList2 = new ArrayList(wu0.t(arrayList, 10));
        for (SearchResultCardBuilder.AdultSite adultSite : arrayList) {
            arrayList2.add(adultSite.getTitle());
        }
        g.addAll(arrayList2);
    }

    public final List a() {
        return b;
    }

    public final boolean b(String str) {
        cr3.f(str, "siteUrl");
        Set<String> set = c;
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        for (String str2 : set) {
            if (StringsKt__StringsKt.P(str, str2, true)) {
                return true;
            }
        }
        return false;
    }
}
