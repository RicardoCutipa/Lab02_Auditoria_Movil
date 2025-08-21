package o;

import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import com.wandoujia.em.common.protomodel.CardData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes3.dex */
public class ei0 {
    public final Card.Builder a;
    public final List b;
    public final List c;
    public CardData d;
    public boolean e;
    public boolean f;

    public ei0() {
        this.a = new Card.Builder();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new CardData();
    }

    public static CardAnnotation l(int i, int i2, String str) {
        return new CardAnnotation.Builder().annotationId(Integer.valueOf(i)).intValue(Integer.valueOf(i2)).action(str).build();
    }

    public static CardAnnotation m(int i, String str) {
        return new CardAnnotation.Builder().annotationId(Integer.valueOf(i)).action(str).build();
    }

    public static CardAnnotation n(int i, String str, String str2) {
        return new CardAnnotation.Builder().annotationId(Integer.valueOf(i)).stringValue(str).action(str2).build();
    }

    public static CardAnnotation o(int i, int i2) {
        return p(i, i2, null);
    }

    public static CardAnnotation p(int i, int i2, String str) {
        return new CardAnnotation.Builder().annotationId(Integer.valueOf(i)).intValue(Integer.valueOf(i2)).action(str).build();
    }

    public static CardAnnotation q(int i, long j) {
        return r(i, j, null);
    }

    public static CardAnnotation r(int i, long j, String str) {
        return new CardAnnotation.Builder().annotationId(Integer.valueOf(i)).longValue(Long.valueOf(j)).action(str).build();
    }

    public static CardAnnotation s(int i, String str) {
        return t(i, str, null);
    }

    public static CardAnnotation t(int i, String str, String str2) {
        return new CardAnnotation.Builder().annotationId(Integer.valueOf(i)).stringValue(str).action(str2).build();
    }

    public static Card u(int i, String str, List list) {
        return new Card.Builder().cardId(Integer.valueOf(i)).action(str).subcard(list).build();
    }

    public static Card v(int i, String str, CardAnnotation... cardAnnotationArr) {
        return new Card.Builder().cardId(Integer.valueOf(i)).action(str).annotation(Arrays.asList(cardAnnotationArr)).build();
    }

    public static ei0 x() {
        return new ei0();
    }

    public static ei0 y(Card card) {
        return new ei0(card);
    }

    public ei0 A(Card card) {
        this.b.add(card);
        return this;
    }

    public ei0 B(List list) {
        this.b.clear();
        this.b.addAll(list);
        return this;
    }

    public ei0 a(String str) {
        this.a.action(str);
        return this;
    }

    public ei0 b(int i, int i2, String str) {
        this.c.add(l(i, i2, str));
        return this;
    }

    public ei0 c(int i, String str) {
        this.c.add(m(i, str));
        return this;
    }

    public ei0 d(int i, String str, String str2) {
        this.c.add(n(i, str, str2));
        return this;
    }

    public ei0 e(int i, int i2) {
        this.c.add(o(i, i2));
        return this;
    }

    public ei0 f(int i, long j) {
        this.c.add(q(i, j));
        return this;
    }

    public ei0 g(int i, String str) {
        this.c.add(s(i, str));
        return this;
    }

    public ei0 h(int i, String str, String str2) {
        this.c.add(t(i, str, str2));
        return this;
    }

    public ei0 i(int i, boolean z) {
        this.c.add(o(i, z ? 1 : 0));
        return this;
    }

    public ei0 j(List list) {
        this.c.clear();
        this.c.addAll(list);
        return this;
    }

    public Card k() {
        this.a.subcard(this.b);
        this.a.annotation(this.c);
        this.a.setCardData(this.d);
        this.a.setFixed(this.e);
        this.a.setIndependentContainer(this.f);
        return this.a.build();
    }

    public ei0 w(Integer num) {
        this.a.cardId(num);
        return this;
    }

    public ei0 z(CardData cardData) {
        this.d = cardData;
        return this;
    }

    public ei0(Card card) {
        this.a = card.newBuilder();
        this.b = new ArrayList(card.subcard);
        this.c = new ArrayList(card.annotation);
        this.d = card.data;
        this.f = card.isIndependentContainer;
    }
}
