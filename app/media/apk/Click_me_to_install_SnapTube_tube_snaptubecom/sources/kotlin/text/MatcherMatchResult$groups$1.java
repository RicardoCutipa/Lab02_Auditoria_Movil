package kotlin.text;

import java.util.Iterator;
import kotlin.collections.AbstractCollection;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import o.cr3;
import o.kf6;
import o.oi4;
import o.pi4;
import o.pp3;
import o.vu0;
import o.vu2;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes5.dex */
public final class MatcherMatchResult$groups$1 extends AbstractCollection implements pi4 {
    public final /* synthetic */ MatcherMatchResult a;

    public MatcherMatchResult$groups$1(MatcherMatchResult matcherMatchResult) {
        this.a = matcherMatchResult;
    }

    public /* bridge */ boolean a(oi4 oi4Var) {
        return super.contains(oi4Var);
    }

    public oi4 b(int i) {
        pp3 i2;
        i2 = kf6.i(this.a.d(), i);
        if (i2.a().intValue() >= 0) {
            String group = this.a.d().group(i);
            cr3.e(group, "group(...)");
            return new oi4(group, i2);
        }
        return null;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        boolean z;
        if (obj == null) {
            z = true;
        } else {
            z = obj instanceof oi4;
        }
        if (!z) {
            return false;
        }
        return a((oi4) obj);
    }

    @Override // kotlin.collections.AbstractCollection
    public int getSize() {
        return this.a.d().groupCount() + 1;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return SequencesKt___SequencesKt.x(CollectionsKt___CollectionsKt.N(vu0.k(this)), new vu2() { // from class: kotlin.text.MatcherMatchResult$groups$1$iterator$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            @Nullable
            public final oi4 invoke(int i) {
                return MatcherMatchResult$groups$1.this.b(i);
            }
        }).iterator();
    }
}
