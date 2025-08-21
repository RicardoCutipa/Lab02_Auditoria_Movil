package com.snaptube.premium.batch_download;

import com.snaptube.extractor.pluginlib.models.Format;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.mvc.BaseModel;
/* loaded from: classes4.dex */
public class b implements BaseModel {
    public Card a;
    public Format b;
    public String c;
    public int d;

    /* loaded from: classes4.dex */
    public static final class a {
        public Card a;
        public Format b;
        public String c;
        public int d;

        public b e() {
            return new b(this);
        }

        public a f(Card card) {
            this.a = card;
            return this;
        }

        public a g(Format format) {
            this.b = format;
            return this;
        }

        public a h(int i) {
            this.d = i;
            return this;
        }

        public a i(String str) {
            this.c = str;
            return this;
        }

        public a() {
        }
    }

    public static a m() {
        return new a();
    }

    private void t(int i) {
        this.d = i;
    }

    public Card g() {
        return this.a;
    }

    public int k() {
        return this.d;
    }

    public String l() {
        return this.c;
    }

    public void o(Card card) {
        this.a = card;
    }

    public void r(Format format) {
        this.b = format;
    }

    public final void u(String str) {
        this.c = str;
    }

    public b(a aVar) {
        o(aVar.a);
        r(aVar.b);
        u(aVar.c);
        t(aVar.d);
    }
}
