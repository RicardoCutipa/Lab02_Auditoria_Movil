package org.jsoup.select;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.pubnative.mediation.config.model.RequestTimeModel;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.StringUtil;
import org.jsoup.parser.TokenQueue;
import org.jsoup.select.CombiningEvaluator;
import org.jsoup.select.Evaluator;
import org.jsoup.select.Selector;
import org.jsoup.select.a;
/* loaded from: classes5.dex */
public class QueryParser {
    public static final String[] d = {RequestTimeModel.DELIMITER, ">", "+", "~", " "};
    public static final String[] e = {"=", "!=", "^=", "$=", "*=", "~="};
    public static final Pattern f = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);
    public static final Pattern g = Pattern.compile("([+-])?(\\d+)");
    public final TokenQueue a;
    public final String b;
    public final List c = new ArrayList();

    public QueryParser(String str) {
        Validate.notEmpty(str);
        String trim = str.trim();
        this.b = trim;
        this.a = new TokenQueue(trim);
    }

    public static Evaluator parse(String str) {
        try {
            return new QueryParser(str).s();
        } catch (IllegalArgumentException e2) {
            throw new Selector.SelectorParseException(e2.getMessage(), new Object[0]);
        }
    }

    public final void a() {
        this.c.add(new Evaluator.AllElements());
    }

    public final void b() {
        TokenQueue tokenQueue = new TokenQueue(this.a.chompBalanced('[', ']'));
        String consumeToAny = tokenQueue.consumeToAny(e);
        Validate.notEmpty(consumeToAny);
        tokenQueue.consumeWhitespace();
        if (tokenQueue.isEmpty()) {
            if (consumeToAny.startsWith("^")) {
                this.c.add(new Evaluator.AttributeStarting(consumeToAny.substring(1)));
            } else {
                this.c.add(new Evaluator.Attribute(consumeToAny));
            }
        } else if (tokenQueue.matchChomp("=")) {
            this.c.add(new Evaluator.AttributeWithValue(consumeToAny, tokenQueue.remainder()));
        } else if (tokenQueue.matchChomp("!=")) {
            this.c.add(new Evaluator.AttributeWithValueNot(consumeToAny, tokenQueue.remainder()));
        } else if (tokenQueue.matchChomp("^=")) {
            this.c.add(new Evaluator.AttributeWithValueStarting(consumeToAny, tokenQueue.remainder()));
        } else if (tokenQueue.matchChomp("$=")) {
            this.c.add(new Evaluator.AttributeWithValueEnding(consumeToAny, tokenQueue.remainder()));
        } else if (tokenQueue.matchChomp("*=")) {
            this.c.add(new Evaluator.AttributeWithValueContaining(consumeToAny, tokenQueue.remainder()));
        } else if (tokenQueue.matchChomp("~=")) {
            this.c.add(new Evaluator.AttributeWithValueMatching(consumeToAny, Pattern.compile(tokenQueue.remainder())));
        } else {
            throw new Selector.SelectorParseException("Could not parse attribute query '%s': unexpected token at '%s'", this.b, tokenQueue.remainder());
        }
    }

    public final void c() {
        String consumeCssIdentifier = this.a.consumeCssIdentifier();
        Validate.notEmpty(consumeCssIdentifier);
        this.c.add(new Evaluator.Class(consumeCssIdentifier.trim()));
    }

    public final void d() {
        String consumeCssIdentifier = this.a.consumeCssIdentifier();
        Validate.notEmpty(consumeCssIdentifier);
        this.c.add(new Evaluator.Id(consumeCssIdentifier));
    }

    public final void e() {
        String normalize = Normalizer.normalize(this.a.consumeElementSelector());
        Validate.notEmpty(normalize);
        if (normalize.startsWith("*|")) {
            this.c.add(new CombiningEvaluator.Or(new Evaluator.Tag(normalize.substring(2)), new Evaluator.TagEndsWith(normalize.replace("*|", ":"))));
            return;
        }
        if (normalize.contains("|")) {
            normalize = normalize.replace("|", ":");
        }
        this.c.add(new Evaluator.Tag(normalize));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(char r11) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.select.QueryParser.f(char):void");
    }

    public final int g() {
        String trim = this.a.chompTo(")").trim();
        Validate.isTrue(StringUtil.isNumeric(trim), "Index must be numeric");
        return Integer.parseInt(trim);
    }

    public final String h() {
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        while (!this.a.isEmpty()) {
            if (this.a.matches("(")) {
                borrowBuilder.append("(");
                borrowBuilder.append(this.a.chompBalanced('(', ')'));
                borrowBuilder.append(")");
            } else if (this.a.matches("[")) {
                borrowBuilder.append("[");
                borrowBuilder.append(this.a.chompBalanced('[', ']'));
                borrowBuilder.append("]");
            } else if (this.a.matchesAny(d)) {
                if (borrowBuilder.length() > 0) {
                    break;
                }
                this.a.consume();
            } else {
                borrowBuilder.append(this.a.consume());
            }
        }
        return StringUtil.releaseBuilder(borrowBuilder);
    }

    public final void i(boolean z) {
        String str;
        TokenQueue tokenQueue = this.a;
        if (z) {
            str = ":containsOwn";
        } else {
            str = ":contains";
        }
        tokenQueue.consume(str);
        String unescape = TokenQueue.unescape(this.a.chompBalanced('(', ')'));
        Validate.notEmpty(unescape, ":contains(text) query must not be empty");
        if (z) {
            this.c.add(new Evaluator.ContainsOwnText(unescape));
        } else {
            this.c.add(new Evaluator.ContainsText(unescape));
        }
    }

    public final void j() {
        this.a.consume(":containsData");
        String unescape = TokenQueue.unescape(this.a.chompBalanced('(', ')'));
        Validate.notEmpty(unescape, ":containsData(text) query must not be empty");
        this.c.add(new Evaluator.ContainsData(unescape));
    }

    public final void k(boolean z, boolean z2) {
        int parseInt;
        int i = 0;
        String normalize = Normalizer.normalize(this.a.chompTo(")"));
        Matcher matcher = f.matcher(normalize);
        Matcher matcher2 = g.matcher(normalize);
        int i2 = 1;
        if ("odd".equals(normalize)) {
            i = 2;
            parseInt = 1;
        } else if ("even".equals(normalize)) {
            i = 2;
            parseInt = 0;
        } else if (matcher.matches()) {
            if (matcher.group(3) != null) {
                i2 = Integer.parseInt(matcher.group(1).replaceFirst("^\\+", ""));
            }
            if (matcher.group(4) != null) {
                i = Integer.parseInt(matcher.group(4).replaceFirst("^\\+", ""));
            }
            parseInt = i;
            i = i2;
        } else if (matcher2.matches()) {
            parseInt = Integer.parseInt(matcher2.group().replaceFirst("^\\+", ""));
        } else {
            throw new Selector.SelectorParseException("Could not parse nth-index '%s': unexpected format", normalize);
        }
        if (z2) {
            if (z) {
                this.c.add(new Evaluator.IsNthLastOfType(i, parseInt));
            } else {
                this.c.add(new Evaluator.IsNthOfType(i, parseInt));
            }
        } else if (z) {
            this.c.add(new Evaluator.IsNthLastChild(i, parseInt));
        } else {
            this.c.add(new Evaluator.IsNthChild(i, parseInt));
        }
    }

    public final void l() {
        if (this.a.matchChomp("#")) {
            d();
        } else if (this.a.matchChomp(".")) {
            c();
        } else if (!this.a.matchesWord() && !this.a.matches("*|")) {
            if (this.a.matches("[")) {
                b();
            } else if (this.a.matchChomp("*")) {
                a();
            } else if (this.a.matchChomp(":lt(")) {
                p();
            } else if (this.a.matchChomp(":gt(")) {
                o();
            } else if (this.a.matchChomp(":eq(")) {
                n();
            } else if (this.a.matches(":has(")) {
                m();
            } else if (this.a.matches(":contains(")) {
                i(false);
            } else if (this.a.matches(":containsOwn(")) {
                i(true);
            } else if (this.a.matches(":containsData(")) {
                j();
            } else if (this.a.matches(":matches(")) {
                q(false);
            } else if (this.a.matches(":matchesOwn(")) {
                q(true);
            } else if (this.a.matches(":not(")) {
                r();
            } else if (this.a.matchChomp(":nth-child(")) {
                k(false, false);
            } else if (this.a.matchChomp(":nth-last-child(")) {
                k(true, false);
            } else if (this.a.matchChomp(":nth-of-type(")) {
                k(false, true);
            } else if (this.a.matchChomp(":nth-last-of-type(")) {
                k(true, true);
            } else if (this.a.matchChomp(":first-child")) {
                this.c.add(new Evaluator.IsFirstChild());
            } else if (this.a.matchChomp(":last-child")) {
                this.c.add(new Evaluator.IsLastChild());
            } else if (this.a.matchChomp(":first-of-type")) {
                this.c.add(new Evaluator.IsFirstOfType());
            } else if (this.a.matchChomp(":last-of-type")) {
                this.c.add(new Evaluator.IsLastOfType());
            } else if (this.a.matchChomp(":only-child")) {
                this.c.add(new Evaluator.IsOnlyChild());
            } else if (this.a.matchChomp(":only-of-type")) {
                this.c.add(new Evaluator.IsOnlyOfType());
            } else if (this.a.matchChomp(":empty")) {
                this.c.add(new Evaluator.IsEmpty());
            } else if (this.a.matchChomp(":root")) {
                this.c.add(new Evaluator.IsRoot());
            } else if (this.a.matchChomp(":matchText")) {
                this.c.add(new Evaluator.MatchText());
            } else {
                throw new Selector.SelectorParseException("Could not parse query '%s': unexpected token at '%s'", this.b, this.a.remainder());
            }
        } else {
            e();
        }
    }

    public final void m() {
        this.a.consume(":has");
        String chompBalanced = this.a.chompBalanced('(', ')');
        Validate.notEmpty(chompBalanced, ":has(selector) subselect must not be empty");
        this.c.add(new a.C0588a(parse(chompBalanced)));
    }

    public final void n() {
        this.c.add(new Evaluator.IndexEquals(g()));
    }

    public final void o() {
        this.c.add(new Evaluator.IndexGreaterThan(g()));
    }

    public final void p() {
        this.c.add(new Evaluator.IndexLessThan(g()));
    }

    public final void q(boolean z) {
        String str;
        TokenQueue tokenQueue = this.a;
        if (z) {
            str = ":matchesOwn";
        } else {
            str = ":matches";
        }
        tokenQueue.consume(str);
        String chompBalanced = this.a.chompBalanced('(', ')');
        Validate.notEmpty(chompBalanced, ":matches(regex) query must not be empty");
        if (z) {
            this.c.add(new Evaluator.MatchesOwn(Pattern.compile(chompBalanced)));
        } else {
            this.c.add(new Evaluator.Matches(Pattern.compile(chompBalanced)));
        }
    }

    public final void r() {
        this.a.consume(":not");
        String chompBalanced = this.a.chompBalanced('(', ')');
        Validate.notEmpty(chompBalanced, ":not(selector) subselect must not be empty");
        this.c.add(new a.d(parse(chompBalanced)));
    }

    public Evaluator s() {
        this.a.consumeWhitespace();
        if (this.a.matchesAny(d)) {
            this.c.add(new a.g());
            f(this.a.consume());
        } else {
            l();
        }
        while (!this.a.isEmpty()) {
            boolean consumeWhitespace = this.a.consumeWhitespace();
            if (this.a.matchesAny(d)) {
                f(this.a.consume());
            } else if (consumeWhitespace) {
                f(' ');
            } else {
                l();
            }
        }
        if (this.c.size() == 1) {
            return (Evaluator) this.c.get(0);
        }
        return new CombiningEvaluator.And(this.c);
    }

    public String toString() {
        return this.b;
    }
}
