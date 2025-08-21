package org.jsoup.select;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Element;
/* loaded from: classes5.dex */
public abstract class CombiningEvaluator extends Evaluator {
    public final ArrayList a;
    public int b;

    /* loaded from: classes5.dex */
    public static final class And extends CombiningEvaluator {
        public And(Collection collection) {
            super(collection);
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!((Evaluator) this.a.get(i)).matches(element, element2)) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return StringUtil.join(this.a, "");
        }

        public And(Evaluator... evaluatorArr) {
            this(Arrays.asList(evaluatorArr));
        }
    }

    public CombiningEvaluator() {
        this.b = 0;
        this.a = new ArrayList();
    }

    public void a(Evaluator evaluator) {
        this.a.set(this.b - 1, evaluator);
    }

    public Evaluator b() {
        int i = this.b;
        if (i > 0) {
            return (Evaluator) this.a.get(i - 1);
        }
        return null;
    }

    public void c() {
        this.b = this.a.size();
    }

    public CombiningEvaluator(Collection collection) {
        this();
        this.a.addAll(collection);
        c();
    }

    /* loaded from: classes5.dex */
    public static final class Or extends CombiningEvaluator {
        public Or(Collection collection) {
            if (this.b > 1) {
                this.a.add(new And(collection));
            } else {
                this.a.addAll(collection);
            }
            c();
        }

        public void add(Evaluator evaluator) {
            this.a.add(evaluator);
            c();
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            for (int i = 0; i < this.b; i++) {
                if (((Evaluator) this.a.get(i)).matches(element, element2)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return StringUtil.join(this.a, ", ");
        }

        public Or(Evaluator... evaluatorArr) {
            this(Arrays.asList(evaluatorArr));
        }

        public Or() {
        }
    }
}
