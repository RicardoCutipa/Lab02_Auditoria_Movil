package o;

import android.net.Uri;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mopub.mraid.ImpressionData;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.premium.search.SearchConst$SearchFrom;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import io.intercom.android.sdk.models.Part;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.text.StringsKt__StringsKt;
import net.pubnative.mediation.adapter.model.GuideNativeAdModel;
import net.pubnative.mediation.config.AdBlockRuleConfigKt;
/* loaded from: classes4.dex */
public final class ts7 {
    public static final a a = new a(null);
    public static final Pattern b = Pattern.compile("^(?=^.{3,255}$)[a-zA-Z0-9][-a-zA-Z0-9]{0,62}(\\.[a-zA-Z0-9][-a-zA-Z0-9]{0,62})+$");
    public static final HashSet c = h57.f("ac", "academy", "accountant", "accountants", "actor", "adult", "ag", "agency", "ai", "airforce", "am", "amsterdam", "apartments", MBridgeConstans.DYNAMIC_VIEW_WX_APP, "archi", "army", "art", "asia", "associates", "at", "attorney", "au", "auction", "auto", "autos", "baby", "band", "bar", "barcelona", "bargains", "basketball", "bayern", "be", "beauty", "beer", "berlin", "best", "bet", BidResponsed.KEY_BID_ID, "bike", "bingo", "bio", "biz", "biz.pl", "black", "blog", "blue", "boats", "boston", "boutique", "broker", "build", "builders", "business", "buzz", "bz", DownloadCommon.DOWNLOAD_REPORT_CANCEL, "cab", "cafe", "camera", "camp", "capital", "car", "cards", "care", "careers", "cars", "casa", "cash", "casino", "catering", "cc", "center", "ceo", "ch", "charity", Part.CHAT_MESSAGE_STYLE, "cheap", "church", "city", "cl", "claims", "cleaning", "clinic", "clothing", "cloud", "club", "cn", "co", "co.in", "co.jp", "co.kr", "co.nz", "co.uk", "co.za", "coach", "codes", "coffee", "college", "com", "com.ag", "com.au", "com.br", "com.bz", "com.cn", "com.co", "com.es", "com.ky", "com.mx", "com.pe", "com.ph", "com.pl", "com.ru", "com.tw", "community", "company", "computer", "condos", "construction", "consulting", "contact", "contractors", "cooking", "cool", ImpressionData.COUNTRY, "coupons", "courses", "credit", "creditcard", "cricket", "cruises", "cymru", "cz", "dance", AttributeType.DATE, "dating", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "deals", "degree", "delivery", "democrat", "dental", "dentist", "design", "dev", "diamonds", "digital", DevicePublicKeyStringDef.DIRECT, "directory", "discount", "dk", "doctor", "dog", "domains", NativeAdPresenter.DOWNLOAD, "earth", "education", "email", "energy", "engineer", "engineering", "enterprises", "equipment", "es", "estate", "eu", DbParams.TABLE_EVENTS, "exchange", "expert", "exposed", "express", "fail", "faith", "family", "fan", "fans", "farm", "fashion", "film", "finance", "financial", "firm.in", "fish", "fishing", "fit", "fitness", "flights", "florist", "fm", "football", "forsale", "foundation", "fr", "fun", "fund", "furniture", "futbol", "fyi", "gallery", "games", "garden", "gay", "gen.in", "gg", "gifts", "gives", "glass", AdBlockRuleConfigKt.DEFAULT_ALL_REGION, "gmbh", "gold", "golf", "graphics", "gratis", "green", "gripe", "group", "gs", GuideNativeAdModel.NETWORK_NAME, "guru", "hair", "haus", "health", "healthcare", "hockey", "holdings", "holiday", "homes", "horse", "hospital", SiteExtractLog.INFO_HOST, "house", "idv.tw", "immo", "immobilien", "in", "inc", "ind.in", "industries", "info", "info.pl", "ink", "institute", "insure", "international", "investments", "io", "irish", "ist", "istanbul", "it", "jetzt", "jewelry", "jobs", "jp", "kaufen", "kim", "kitchen", "kiwi", "kr", "ky", "la", "land", "law", "lawyer", "lease", "legal", "lgbt", "life", "lighting", "limited", "limo", "live", "llc", "llp", "loan", "loans", "london", "love", "ltd", "ltda", "luxury", "maison", "makeup", "management", "market", "marketing", "mba", "me", "me.uk", "media", "melbourne", "memorial", "men", "menu", "miami", "mobi", "moda", "moe", "money", "monster", "mortgage", "motorcycles", "movie", "ms", "music", "mx", "nagoya", "name", "navy", "ne.kr", "net", "net.ag", "net.au", "net.br", "net.bz", "net.cn", "net.co", "net.in", "net.ky", "net.nz", "net.pe", "net.ph", "net.pl", "net.ru", "network", "news", "ninja", "nl", "no", "nom.co", "nom.es", "nom.pe", "nrw", "nyc", "okinawa", "one", "onl", CustomTabsCallback.ONLINE_EXTRAS_KEY, "org", "org.ag", "org.au", "org.cn", "org.es", "org.in", "org.ky", "org.nz", "org.pe", "org.ph", "org.pl", "org.ru", "org.uk", "organic", "page", "paris", "partners", "parts", "party", "pe", "pet", "ph", "photography", "photos", "pictures", "pink", "pizza", "pl", "place", "plumbing", "plus", "poker", "porn", "press", "pro", "productions", NotificationCompat.CATEGORY_PROMO, "properties", "protection", "pub", "pw", "quebec", "quest", "racing", "re.kr", "realestate", "recipes", "red", "rehab", "reise", "reisen", "rent", "rentals", "repair", "report", "republican", "rest", "restaurant", "review", "reviews", "rich", "rip", "rocks", "rodeo", "rugby", "run", "ryukyu", "sale", "salon", "sarl", "school", "schule", "science", "se", "security", "services", "sex", "sg", com.mbridge.msdk.foundation.entity.b.JSON_KEY_SH, "shiksha", "shoes", "shop", "shopping", "show", "singles", "site", "ski", "skin", "soccer", NotificationCompat.CATEGORY_SOCIAL, "software", "solar", "solutions", "space", "storage", "store", "stream", "studio", "study", TtmlNode.TAG_STYLE, "supplies", "supply", "support", "surf", "surgery", "sydney", "systems", "tax", "taxi", "team", "tech", "technology", SnapAdConstants.VALUE_FEATURE_TEL, "tennis", "theater", "theatre", "tickets", "tienda", "tips", "tires", "today", "tokyo", "tools", "tours", "town", "toys", "trade", "trading", "training", "travel", "tube", "tv", "tw", "uk", "university", "uno", "us", "vacations", "vegas", "ventures", "vet", "viajes", "video", "villas", "vin", "vip", "vision", "vodka", "vote", "voto", "voyage", "wales", "watch", "web", "webcam", "website", "wedding", "wiki", "win", "wine", "work", "works", "world", "ws", "wtf", "xxx", "xyz", "yachts", "yoga", "yokohama", "zone");

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final SearchConst$SearchFrom a(int i) {
            if (i != 0) {
                if (i != 1) {
                    return SearchConst$SearchFrom.SUGGESTION;
                }
                return SearchConst$SearchFrom.HISTORY_SUGGESTION;
            }
            return SearchConst$SearchFrom.SITE_SUGGESTION;
        }

        public final boolean b(String str) {
            return cr3.a(SearchConst$SearchFrom.SITE_SUGGESTION.getFromKey(), str);
        }

        public final boolean c(String str, String str2) {
            String host;
            cr3.f(str2, "keyword");
            if (str == null || str.length() == 0 || str2.length() == 0 || str2.length() < 3 || !og8.l(str)) {
                return false;
            }
            try {
                Uri parse = Uri.parse(str);
                if (parse != null && (host = parse.getHost()) != null) {
                    Locale locale = Locale.getDefault();
                    cr3.e(locale, "getDefault()");
                    String lowerCase = host.toLowerCase(locale);
                    cr3.e(lowerCase, "toLowerCase(...)");
                    if (lowerCase != null) {
                        Locale locale2 = Locale.getDefault();
                        cr3.e(locale2, "getDefault()");
                        String lowerCase2 = str2.toLowerCase(locale2);
                        cr3.e(lowerCase2, "toLowerCase(...)");
                        if (!wq7.M(lowerCase, lowerCase2, false, 2, null)) {
                            if (!StringsKt__StringsKt.R(lowerCase, "." + lowerCase2, false, 2, null)) {
                                return false;
                            }
                        }
                        return true;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return false;
        }

        public final rg3 d(String str) {
            cr3.f(str, "query");
            int h0 = StringsKt__StringsKt.h0(str, ".", 0, false, 6, null);
            if (h0 < 0 || !ts7.b.matcher(str).matches()) {
                return null;
            }
            String substring = str.substring(h0 + 1);
            cr3.e(substring, "substring(...)");
            if (!ts7.c.contains(substring)) {
                return null;
            }
            return new ld7(str, str, null);
        }

        public final String e(String str) {
            String obj;
            if (str == null || (obj = StringsKt__StringsKt.a1(str).toString()) == null) {
                return null;
            }
            if (!wq7.M(obj, Format.DOWNLOAD_HTTP, false, 2, null) && !wq7.M(obj, Format.DOWNLOAD_HTTPS, false, 2, null)) {
                if (d(obj) == null) {
                    return null;
                }
                return Format.DOWNLOAD_HTTP + obj;
            }
            return obj;
        }

        public final List f(List list) {
            cr3.f(list, "items");
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(new c43((String) it2.next()));
            }
            return arrayList;
        }

        public final List g(List list) {
            cr3.f(list, "items");
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(new uz6((String) it2.next()));
            }
            return arrayList;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final SearchConst$SearchFrom c(int i) {
        return a.a(i);
    }

    public static final String d(String str) {
        return a.e(str);
    }
}
