package o;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.ttml.TtmlStyle;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
/* loaded from: classes2.dex */
public final class w98 {
    public final String a;
    public final String b;
    public final boolean c;
    public final long d;
    public final long e;
    public final TtmlStyle f;
    public final String[] g;
    public final String h;
    public final String i;
    public final HashMap j;
    public final HashMap k;
    public List l;

    public w98(String str, String str2, long j, long j2, TtmlStyle ttmlStyle, String[] strArr, String str3, String str4) {
        boolean z;
        this.a = str;
        this.b = str2;
        this.i = str4;
        this.f = ttmlStyle;
        this.g = strArr;
        if (str2 != null) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        this.d = j;
        this.e = j2;
        this.h = (String) ju.e(str3);
        this.j = new HashMap();
        this.k = new HashMap();
    }

    public static w98 c(String str, long j, long j2, TtmlStyle ttmlStyle, String[] strArr, String str2, String str3) {
        return new w98(str, null, j, j2, ttmlStyle, strArr, str2, str3);
    }

    public static w98 d(String str) {
        return new w98(null, y98.b(str), C.TIME_UNSET, C.TIME_UNSET, null, null, "", null);
    }

    public static SpannableStringBuilder k(String str, Map map) {
        if (!map.containsKey(str)) {
            map.put(str, new SpannableStringBuilder());
        }
        return (SpannableStringBuilder) map.get(str);
    }

    public void a(w98 w98Var) {
        if (this.l == null) {
            this.l = new ArrayList();
        }
        this.l.add(w98Var);
    }

    public final void b(Map map, SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        TtmlStyle d = y98.d(this.f, this.g, map);
        if (d != null) {
            y98.a(spannableStringBuilder, i, i2, d);
        }
    }

    public final SpannableStringBuilder e(SpannableStringBuilder spannableStringBuilder) {
        int i;
        int i2;
        int length = spannableStringBuilder.length();
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            if (spannableStringBuilder.charAt(i4) == ' ') {
                int i5 = i4 + 1;
                int i6 = i5;
                while (i6 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i6) == ' ') {
                    i6++;
                }
                int i7 = i6 - i5;
                if (i7 > 0) {
                    spannableStringBuilder.delete(i4, i4 + i7);
                    length -= i7;
                }
            }
        }
        if (length > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
            length--;
        }
        int i8 = 0;
        while (true) {
            i = length - 1;
            if (i8 >= i) {
                break;
            }
            if (spannableStringBuilder.charAt(i8) == '\n') {
                int i9 = i8 + 1;
                if (spannableStringBuilder.charAt(i9) == ' ') {
                    spannableStringBuilder.delete(i9, i8 + 2);
                    length--;
                }
            }
            i8++;
        }
        if (length > 0 && spannableStringBuilder.charAt(i) == ' ') {
            spannableStringBuilder.delete(i, length);
            length--;
        }
        while (true) {
            i2 = length - 1;
            if (i3 >= i2) {
                break;
            }
            if (spannableStringBuilder.charAt(i3) == ' ') {
                int i10 = i3 + 1;
                if (spannableStringBuilder.charAt(i10) == '\n') {
                    spannableStringBuilder.delete(i3, i10);
                    length--;
                }
            }
            i3++;
        }
        if (length > 0 && spannableStringBuilder.charAt(i2) == '\n') {
            spannableStringBuilder.delete(i2, length);
        }
        return spannableStringBuilder;
    }

    public w98 f(int i) {
        List list = this.l;
        if (list != null) {
            return (w98) list.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    public int g() {
        List list = this.l;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List h(long j, Map map, Map map2, Map map3) {
        List<Pair> arrayList = new ArrayList();
        m(j, this.h, arrayList);
        TreeMap treeMap = new TreeMap();
        o(j, false, this.h, treeMap);
        n(j, map, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] decode = Base64.decode(str, 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                x98 x98Var = (x98) map2.get(pair.first);
                arrayList2.add(new Cue(decodeByteArray, x98Var.b, 0, x98Var.c, x98Var.e, x98Var.f, x98Var.g));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            x98 x98Var2 = (x98) map2.get(entry.getKey());
            arrayList2.add(new Cue(e((SpannableStringBuilder) entry.getValue()), (Layout.Alignment) null, x98Var2.c, x98Var2.d, x98Var2.e, x98Var2.b, Integer.MIN_VALUE, x98Var2.f, x98Var2.h, x98Var2.i));
        }
        return arrayList2;
    }

    public final void i(TreeSet treeSet, boolean z) {
        boolean z2;
        boolean equals = TtmlNode.TAG_P.equals(this.a);
        boolean equals2 = TtmlNode.TAG_DIV.equals(this.a);
        if (z || equals || (equals2 && this.i != null)) {
            long j = this.d;
            if (j != C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.e;
            if (j2 != C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.l == null) {
            return;
        }
        for (int i = 0; i < this.l.size(); i++) {
            w98 w98Var = (w98) this.l.get(i);
            if (!z && !equals) {
                z2 = false;
            } else {
                z2 = true;
            }
            w98Var.i(treeSet, z2);
        }
    }

    public long[] j() {
        TreeSet treeSet = new TreeSet();
        int i = 0;
        i(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it2 = treeSet.iterator();
        while (it2.hasNext()) {
            jArr[i] = ((Long) it2.next()).longValue();
            i++;
        }
        return jArr;
    }

    public boolean l(long j) {
        long j2 = this.d;
        if ((j2 == C.TIME_UNSET && this.e == C.TIME_UNSET) || ((j2 <= j && this.e == C.TIME_UNSET) || ((j2 == C.TIME_UNSET && j < this.e) || (j2 <= j && j < this.e)))) {
            return true;
        }
        return false;
    }

    public final void m(long j, String str, List list) {
        if (!"".equals(this.h)) {
            str = this.h;
        }
        if (l(j) && TtmlNode.TAG_DIV.equals(this.a) && this.i != null) {
            list.add(new Pair(str, this.i));
            return;
        }
        for (int i = 0; i < g(); i++) {
            f(i).m(j, str, list);
        }
    }

    public final void n(long j, Map map, Map map2) {
        int i;
        if (!l(j)) {
            return;
        }
        Iterator it2 = this.k.entrySet().iterator();
        while (true) {
            i = 0;
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it2.next();
            String str = (String) entry.getKey();
            if (this.j.containsKey(str)) {
                i = ((Integer) this.j.get(str)).intValue();
            }
            int intValue = ((Integer) entry.getValue()).intValue();
            if (i != intValue) {
                b(map, (SpannableStringBuilder) map2.get(str), i, intValue);
            }
        }
        while (i < g()) {
            f(i).n(j, map, map2);
            i++;
        }
    }

    public final void o(long j, boolean z, String str, Map map) {
        boolean z2;
        this.j.clear();
        this.k.clear();
        if (TtmlNode.TAG_METADATA.equals(this.a)) {
            return;
        }
        if (!"".equals(this.h)) {
            str = this.h;
        }
        if (this.c && z) {
            k(str, map).append((CharSequence) this.b);
        } else if (TtmlNode.TAG_BR.equals(this.a) && z) {
            k(str, map).append('\n');
        } else if (l(j)) {
            for (Map.Entry entry : map.entrySet()) {
                this.j.put((String) entry.getKey(), Integer.valueOf(((SpannableStringBuilder) entry.getValue()).length()));
            }
            boolean equals = TtmlNode.TAG_P.equals(this.a);
            for (int i = 0; i < g(); i++) {
                w98 f = f(i);
                if (!z && !equals) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                f.o(j, z2, str, map);
            }
            if (equals) {
                y98.c(k(str, map));
            }
            for (Map.Entry entry2 : map.entrySet()) {
                this.k.put((String) entry2.getKey(), Integer.valueOf(((SpannableStringBuilder) entry2.getValue()).length()));
            }
        }
    }
}
