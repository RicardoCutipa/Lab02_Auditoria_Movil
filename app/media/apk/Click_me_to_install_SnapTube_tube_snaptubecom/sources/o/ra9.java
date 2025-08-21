package o;

import com.snaptube.dataadapter.model.ContentCollection;
import com.snaptube.dataadapter.model.Continuation;
import com.snaptube.dataadapter.model.PagedList;
import com.snaptube.dataadapter.model.Playlist;
import com.snaptube.dataadapter.model.Video;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* loaded from: classes3.dex */
public abstract class ra9 {

    /* loaded from: classes3.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ContentCollection.ContentType.values().length];
            try {
                iArr[ContentCollection.ContentType.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ContentCollection.ContentType.SHORTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ContentCollection.ContentType.SHELF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static final Card a(ContentCollection contentCollection, String str) {
        Card g;
        cr3.f(contentCollection, com.snaptube.player_guide.c.a);
        cr3.f(str, IntentUtil.POS);
        List<Video> contents = contentCollection.getContents(Video.class);
        ArrayList arrayList = new ArrayList();
        for (Video video : contents) {
            if (video != null && (g = gm8.g(video, str)) != null) {
                arrayList.add(g);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return ei0.x().w(2044).B(arrayList).k();
    }

    public static final List b(ContentCollection contentCollection, String str) {
        cr3.f(contentCollection, com.snaptube.player_guide.c.a);
        cr3.f(str, IntentUtil.POS);
        return c(contentCollection, str, false);
    }

    public static final List c(ContentCollection contentCollection, String str, boolean z) {
        cr3.f(contentCollection, com.snaptube.player_guide.c.a);
        cr3.f(str, IntentUtil.POS);
        List<Video> contents = contentCollection.getContents(Video.class);
        cr3.e(contents, "c.getContents(Video::class.java)");
        ArrayList arrayList = new ArrayList();
        for (Video video : contents) {
            if (!d79.X0(video)) {
                Card a0 = d79.a0(video, str, true, z);
                cr3.e(a0, "card");
                arrayList.add(a0);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public static final List d(ContentCollection contentCollection, String str) {
        Card card;
        cr3.f(contentCollection, com.snaptube.player_guide.c.a);
        cr3.f(str, IntentUtil.POS);
        List h = h(contentCollection);
        ArrayList arrayList = new ArrayList();
        for (Object obj : h) {
            if (obj instanceof Video) {
                card = d79.Z((Video) obj, str, true).newBuilder().cardId(1547).build();
            } else if (obj instanceof Playlist) {
                card = d79.S0((Playlist) obj, str).newBuilder().cardId(1547).build();
            } else {
                card = null;
            }
            if (card != null) {
                arrayList.add(card);
            }
        }
        return vu0.f(ei0.x().w(1546).g(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, contentCollection.getTitle()).B(arrayList).k());
    }

    public static final List e(ContentCollection contentCollection, String str) {
        Card card;
        cr3.f(contentCollection, com.snaptube.player_guide.c.a);
        cr3.f(str, IntentUtil.POS);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : h(contentCollection)) {
            if (obj instanceof Video) {
                card = d79.q0((Video) obj, str).newBuilder().cardId(1545).build();
            } else {
                card = null;
            }
            if (card != null) {
                if (arrayList2.size() < 4) {
                    arrayList2.add(card);
                } else {
                    arrayList3.add(card);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return vu0.j();
        }
        String title = contentCollection.getTitle();
        if (title != null && title.length() != 0) {
            arrayList.add(ei0.x().w(2024).g(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, contentCollection.getTitle()).k());
        }
        arrayList.addAll(arrayList2);
        if (!arrayList3.isEmpty()) {
            arrayList.add(g(4, arrayList3));
        }
        return arrayList;
    }

    public static final List f(ContentCollection contentCollection, String str) {
        Object obj;
        cr3.f(contentCollection, com.snaptube.player_guide.c.a);
        cr3.f(str, IntentUtil.POS);
        Iterator it2 = h(contentCollection).iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (obj instanceof Playlist) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        if (obj != null) {
            return d(contentCollection, str);
        }
        return e(contentCollection, str);
    }

    public static final Card g(int i, List list) {
        cr3.f(list, "subCard");
        ei0 B = ei0.x().w(2025).a("phoenix.intent.action.video.list_expand").B(list);
        Integer num = ((Card) list.get(0)).cardId;
        cr3.e(num, "subCard[0].cardId");
        Card k = B.e(20072, num.intValue()).i(20071, false).e(20070, i).f(20074, System.nanoTime()).i(40005, false).k();
        cr3.e(k, "newBuilder()\n    .cardId…IDER, false)\n    .build()");
        return k;
    }

    public static final List h(ContentCollection contentCollection) {
        List<Object> contents = contentCollection.getContents();
        if (contents != null && !contents.isEmpty()) {
            List<Object> contents2 = contentCollection.getContents();
            cr3.e(contents2, "contents");
            ArrayList arrayList = new ArrayList();
            for (Object obj : contents2) {
                cr3.e(obj, "it");
                Object j = j(obj);
                if (j != null) {
                    arrayList.add(j);
                }
            }
            return arrayList;
        }
        return vu0.j();
    }

    public static final ListPageResponse i(PagedList pagedList, String str) {
        String str2;
        int i;
        cr3.f(pagedList, "<this>");
        cr3.f(str, IntentUtil.POS);
        List items = pagedList.getItems();
        if (items != null && !items.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (ContentCollection contentCollection : pagedList.getItems()) {
                if (!d79.C0(contentCollection)) {
                    ContentCollection.ContentType type = contentCollection.getType();
                    if (type == null) {
                        i = -1;
                    } else {
                        i = a.a[type.ordinal()];
                    }
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                ContentCollection.ContentType type2 = contentCollection.getType();
                                ProductionEnv.errorLog("YoutubeResponseConvertor", "Unsupported ContentCollection type " + type2);
                            } else {
                                cr3.e(contentCollection, "item");
                                arrayList.addAll(f(contentCollection, str));
                            }
                        } else {
                            cr3.e(contentCollection, "item");
                            Card a2 = a(contentCollection, str);
                            if (a2 != null) {
                                arrayList.add(a2);
                            }
                        }
                    } else {
                        cr3.e(contentCollection, "item");
                        List b = b(contentCollection, str);
                        if (b != null) {
                            arrayList.addAll(b);
                        }
                    }
                }
            }
            ListPageResponse.Builder card = new ListPageResponse.Builder().card(arrayList);
            Continuation continuation = pagedList.getContinuation();
            if (continuation != null) {
                str2 = d03.h(continuation);
            } else {
                str2 = null;
            }
            ListPageResponse build = card.nextOffset(str2).build();
            cr3.e(build, "Builder()\n    .card(card…oJson(it) })\n    .build()");
            return build;
        }
        ListPageResponse listPageResponse = ListPageResponse.EMPTY;
        cr3.e(listPageResponse, "EMPTY");
        return listPageResponse;
    }

    public static final Object j(Object obj) {
        if (!(obj instanceof Playlist) && !(obj instanceof Video)) {
            if (!(obj instanceof Map)) {
                return null;
            }
            if (((Map) obj).get(IntentUtil.KEY_SNAPTUBE_VIDEO_ID) != null) {
                return d03.g().k(d03.g().x(obj), Video.class);
            }
            if (((Map) obj).get("playlistId") != null) {
                return d03.g().k(d03.g().x(obj), Playlist.class);
            }
            return null;
        }
        return obj;
    }
}
