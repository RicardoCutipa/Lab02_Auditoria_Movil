package o;

import com.snaptube.premium.lyric.model.LyricsInfo;
import com.snaptube.premium.lyric.view.AbsLyricsView;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
/* loaded from: classes4.dex */
public abstract class tf4 {
    public static final List a(LyricsInfo lyricsInfo, ee4 ee4Var) {
        cr3.f(lyricsInfo, "<this>");
        cr3.f(ee4Var, "lrcLyricsPageDelegate");
        List<sf4> c = lyricsInfo.c();
        if (c != null) {
            ArrayList arrayList = new ArrayList(wu0.t(c, 10));
            int i = 0;
            for (sf4 sf4Var : c) {
                arrayList.add(new de4(sf4Var, i, ee4Var));
                i++;
            }
            return arrayList;
        }
        return null;
    }

    public static final int b(AbsLyricsView absLyricsView, float f, List list) {
        int i;
        cr3.f(absLyricsView, "<this>");
        cr3.f(list, "absLyricsLine");
        float firstItemOffset = absLyricsView.getFirstItemOffset();
        int firstVisibleItem = absLyricsView.getFirstVisibleItem();
        int lastVisibleItem = absLyricsView.getLastVisibleItem();
        if (firstVisibleItem <= lastVisibleItem) {
            while (true) {
                s sVar = (s) CollectionsKt___CollectionsKt.b0(list, firstVisibleItem);
                if (sVar != null) {
                    i = sVar.getHeight();
                } else {
                    i = 0;
                }
                firstItemOffset += i;
                if (firstItemOffset < f) {
                    if (firstVisibleItem == lastVisibleItem) {
                        break;
                    }
                    firstVisibleItem++;
                } else {
                    return firstVisibleItem;
                }
            }
        }
        return -1;
    }

    public static final int c(List list, long j, int i) {
        long j2;
        int i2;
        cr3.f(list, "<this>");
        if (list.isEmpty()) {
            return 0;
        }
        r rVar = (r) CollectionsKt___CollectionsKt.b0(list, i);
        if (rVar != null) {
            j2 = rVar.a();
        } else {
            j2 = 0;
        }
        if (j < j2) {
            if (i != 0) {
                while (true) {
                    i2 = i;
                    i--;
                    if (-1 >= i) {
                        break;
                    } else if (j >= ((r) list.get(i)).a()) {
                        return i;
                    }
                }
            } else {
                return i;
            }
        } else if (i == list.size() - 1) {
            return i;
        } else {
            int i3 = i + 1;
            int size = list.size();
            while (true) {
                int i4 = i3;
                i2 = i;
                i = i4;
                if (i >= size || j < ((r) list.get(i)).a()) {
                    break;
                }
                i3 = i + 1;
            }
        }
        return i2;
    }
}
