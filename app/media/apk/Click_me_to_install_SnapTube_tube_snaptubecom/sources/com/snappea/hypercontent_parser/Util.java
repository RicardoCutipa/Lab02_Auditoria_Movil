package com.snappea.hypercontent_parser;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.collections.d;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.qi4;
import o.vu2;
import o.wq7;
import o.wu0;
import o.zy3;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class Util {
    public static final Util a = new Util();

    public final boolean a(String str) {
        cr3.g(str, "source");
        return new Regex("<a[^>]*>.*?</a>").containsMatchIn(str);
    }

    public final Map b(String str) {
        cr3.g(str, "source");
        if (!d(str)) {
            zy3 zy3Var = zy3.b;
            zy3Var.a("Util:getAttrMapFromTagString():\n-->" + str + "\n<--null");
            return null;
        }
        List<String> E = SequencesKt___SequencesKt.E(SequencesKt___SequencesKt.x(Regex.findAll$default(new Regex("[^0-9\\s][A-Za-z_0-9]+=\".*?\""), str, 0, 2, null), new vu2() { // from class: com.snappea.hypercontent_parser.Util$getAttrMapFromTagString$map$1
            @Override // o.vu2
            @NotNull
            public final String invoke(@NotNull qi4 qi4Var) {
                cr3.g(qi4Var, "it");
                return qi4Var.getValue();
            }
        }));
        ArrayList<String> arrayList = new ArrayList(wu0.t(E, 10));
        for (String str2 : E) {
            arrayList.add(wq7.G(str2, "\"", "", false, 4, null));
        }
        ArrayList arrayList2 = new ArrayList(wu0.t(arrayList, 10));
        for (String str3 : arrayList) {
            arrayList2.add(StringsKt__StringsKt.C0(str3, new String[]{"="}, false, 0, 6, null));
        }
        ArrayList<List> arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (((List) obj).size() == 2) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = new ArrayList(wu0.t(arrayList3, 10));
        for (List list : arrayList3) {
            arrayList4.add(new Pair(list.get(0), list.get(1)));
        }
        Map o2 = d.o(arrayList4);
        zy3 zy3Var2 = zy3.b;
        zy3Var2.a("Util:getAttrMapFromTagString():\n-->" + str + "\n<--" + o2);
        return o2;
    }

    public final String c(String str) {
        cr3.g(str, "source");
        String str2 = (String) SequencesKt___SequencesKt.p(SequencesKt___SequencesKt.x(Regex.findAll$default(new Regex("(?<=>).*?(?=</a>)"), str, 0, 2, null), new vu2() { // from class: com.snappea.hypercontent_parser.Util$getEnclosingContentFromTagString$result$1
            @Override // o.vu2
            @NotNull
            public final String invoke(@NotNull qi4 qi4Var) {
                cr3.g(qi4Var, "it");
                return qi4Var.getValue();
            }
        }));
        zy3 zy3Var = zy3.b;
        zy3Var.a("Util:getEnclosingContentFromTagString():\n-->" + str + "\n<--" + str2);
        return str2;
    }

    public final boolean d(String str) {
        cr3.g(str, "source");
        return new Regex("<a[^>]*>.*?</a>").matches(str);
    }

    public final List e(String str) {
        cr3.g(str, "source");
        List E = SequencesKt___SequencesKt.E(SequencesKt___SequencesKt.x(Regex.findAll$default(new Regex("<a[^>]*>.*?</a>|(?<=</a>)(.|\\r|\\n)*?(?=<a)|^(.|\\r|\\n)*?(?=<a)|(?<=</a>)(.|\\r|\\n)*?$"), str, 0, 2, null), new vu2() { // from class: com.snappea.hypercontent_parser.Util$splitSourceString$list$1
            @Override // o.vu2
            @NotNull
            public final String invoke(@NotNull qi4 qi4Var) {
                cr3.g(qi4Var, "it");
                return qi4Var.getValue();
            }
        }));
        zy3 zy3Var = zy3.b;
        StringBuilder sb = new StringBuilder();
        sb.append("Util:splitSourceString():\n-->");
        sb.append(str);
        sb.append("\n<--");
        if (E != null) {
            Object[] array = E.toArray(new String[0]);
            if (array != null) {
                String arrays = Arrays.toString(array);
                cr3.b(arrays, "java.util.Arrays.toString(this)");
                sb.append(arrays);
                zy3Var.a(sb.toString());
                return E;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        throw new TypeCastException("null cannot be cast to non-null type java.util.Collection<T>");
    }
}
