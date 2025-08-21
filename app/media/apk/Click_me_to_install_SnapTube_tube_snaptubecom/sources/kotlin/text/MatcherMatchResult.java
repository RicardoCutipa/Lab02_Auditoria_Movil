package kotlin.text;

import io.intercom.android.sdk.metrics.MetricTracker;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import kotlin.collections.b;
import o.cr3;
import o.kf6;
import o.pi4;
import o.pp3;
import o.qi4;
/* loaded from: classes5.dex */
public final class MatcherMatchResult implements qi4 {
    public final Matcher a;
    public final CharSequence b;
    public final pi4 c;
    public List d;

    /* loaded from: classes5.dex */
    public static final class a extends b {
        public a() {
        }

        public /* bridge */ boolean a(String str) {
            return super.contains(str);
        }

        @Override // kotlin.collections.b, java.util.List
        /* renamed from: b */
        public String get(int i) {
            String group = MatcherMatchResult.this.d().group(i);
            if (group == null) {
                return "";
            }
            return group;
        }

        @Override // kotlin.collections.AbstractCollection, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (!(obj instanceof String)) {
                return false;
            }
            return a((String) obj);
        }

        public /* bridge */ int d(String str) {
            return super.indexOf(str);
        }

        public /* bridge */ int e(String str) {
            return super.lastIndexOf(str);
        }

        @Override // kotlin.collections.AbstractCollection
        public int getSize() {
            return MatcherMatchResult.this.d().groupCount() + 1;
        }

        @Override // kotlin.collections.b, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (!(obj instanceof String)) {
                return -1;
            }
            return d((String) obj);
        }

        @Override // kotlin.collections.b, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (!(obj instanceof String)) {
                return -1;
            }
            return e((String) obj);
        }
    }

    public MatcherMatchResult(Matcher matcher, CharSequence charSequence) {
        cr3.f(matcher, "matcher");
        cr3.f(charSequence, MetricTracker.Object.INPUT);
        this.a = matcher;
        this.b = charSequence;
        this.c = new MatcherMatchResult$groups$1(this);
    }

    @Override // o.qi4
    public List a() {
        if (this.d == null) {
            this.d = new a();
        }
        List list = this.d;
        cr3.c(list);
        return list;
    }

    @Override // o.qi4
    public pp3 b() {
        pp3 h;
        h = kf6.h(d());
        return h;
    }

    public final MatchResult d() {
        return this.a;
    }

    @Override // o.qi4
    public String getValue() {
        String group = d().group();
        cr3.e(group, "group(...)");
        return group;
    }

    @Override // o.qi4
    public qi4 next() {
        int i;
        qi4 f;
        int end = d().end();
        if (d().end() == d().start()) {
            i = 1;
        } else {
            i = 0;
        }
        int i2 = end + i;
        if (i2 <= this.b.length()) {
            Matcher matcher = this.a.pattern().matcher(this.b);
            cr3.e(matcher, "matcher(...)");
            f = kf6.f(matcher, i2, this.b);
            return f;
        }
        return null;
    }
}
