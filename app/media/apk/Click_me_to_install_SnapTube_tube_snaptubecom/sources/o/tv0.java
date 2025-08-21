package o;

import android.content.Intent;
import com.wandoujia.em.common.protomodel.Card;
/* loaded from: classes4.dex */
public final class tv0 {
    public final Card a;
    public final Intent b;

    public tv0(Card card, Intent intent) {
        cr3.f(intent, "intent");
        this.a = card;
        this.b = intent;
    }

    public final Card a() {
        return this.a;
    }

    public final Intent b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tv0)) {
            return false;
        }
        tv0 tv0Var = (tv0) obj;
        if (cr3.a(this.a, tv0Var.a) && cr3.a(this.b, tv0Var.b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        Card card = this.a;
        if (card == null) {
            hashCode = 0;
        } else {
            hashCode = card.hashCode();
        }
        return (hashCode * 31) + this.b.hashCode();
    }

    public String toString() {
        Card card = this.a;
        Intent intent = this.b;
        return "CommentEvent(card=" + card + ", intent=" + intent + ")";
    }
}
