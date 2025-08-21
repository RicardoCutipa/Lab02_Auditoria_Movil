package o;

import java.util.Iterator;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import kotlin.text.MatcherMatchResult;
/* loaded from: classes5.dex */
public abstract class kf6 {
    public static final /* synthetic */ qi4 a(Matcher matcher, int i, CharSequence charSequence) {
        return f(matcher, i, charSequence);
    }

    public static final /* synthetic */ qi4 b(Matcher matcher, CharSequence charSequence) {
        return g(matcher, charSequence);
    }

    public static final /* synthetic */ int e(Iterable iterable) {
        return j(iterable);
    }

    public static final qi4 f(Matcher matcher, int i, CharSequence charSequence) {
        if (!matcher.find(i)) {
            return null;
        }
        return new MatcherMatchResult(matcher, charSequence);
    }

    public static final qi4 g(Matcher matcher, CharSequence charSequence) {
        if (!matcher.matches()) {
            return null;
        }
        return new MatcherMatchResult(matcher, charSequence);
    }

    public static final pp3 h(MatchResult matchResult) {
        return tb6.p(matchResult.start(), matchResult.end());
    }

    public static final pp3 i(MatchResult matchResult, int i) {
        return tb6.p(matchResult.start(i), matchResult.end(i));
    }

    public static final int j(Iterable iterable) {
        Iterator it2 = iterable.iterator();
        int i = 0;
        while (it2.hasNext()) {
            i |= ((bn2) it2.next()).getValue();
        }
        return i;
    }
}
