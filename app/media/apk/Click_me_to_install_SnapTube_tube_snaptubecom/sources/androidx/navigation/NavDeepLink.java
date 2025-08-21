package androidx.navigation;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import o.av0;
import o.cr3;
import o.i14;
import o.nf1;
import o.q15;
import o.tu2;
import o.vu0;
import o.wq7;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes.dex */
public final class NavDeepLink {
    public static final b l = new b(null);
    public static final Pattern m = Pattern.compile("^[a-zA-Z]+[+\\w\\-.]*:");
    public final String a;
    public final String b;
    public final String c;
    public String f;
    public boolean h;
    public String i;
    public boolean k;
    public final List d = new ArrayList();
    public final Map e = new LinkedHashMap();
    public final i14 g = kotlin.b.b(new tu2() { // from class: androidx.navigation.NavDeepLink$pattern$2
        {
            super(0);
        }

        @Override // o.tu2
        @Nullable
        public final Pattern invoke() {
            String str;
            str = NavDeepLink.this.f;
            if (str == null) {
                return null;
            }
            return Pattern.compile(str, 2);
        }
    });
    public final i14 j = kotlin.b.b(new tu2() { // from class: androidx.navigation.NavDeepLink$mimeTypePattern$2
        {
            super(0);
        }

        @Override // o.tu2
        @Nullable
        public final Pattern invoke() {
            String str;
            str = NavDeepLink.this.i;
            if (str == null) {
                return null;
            }
            return Pattern.compile(str);
        }
    });

    /* loaded from: classes.dex */
    public static final class a {
        public static final C0028a d = new C0028a(null);
        public String a;
        public String b;
        public String c;

        /* renamed from: androidx.navigation.NavDeepLink$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0028a {
            public C0028a() {
            }

            public /* synthetic */ C0028a(nf1 nf1Var) {
                this();
            }
        }

        public final NavDeepLink a() {
            return new NavDeepLink(this.a, this.b, this.c);
        }

        public final a b(String str) {
            cr3.f(str, "action");
            if (str.length() > 0) {
                this.b = str;
                return this;
            }
            throw new IllegalArgumentException("The NavDeepLink cannot have an empty action.".toString());
        }

        public final a c(String str) {
            cr3.f(str, "mimeType");
            this.c = str;
            return this;
        }

        public final a d(String str) {
            cr3.f(str, "uriPattern");
            this.a = str;
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public static final class c implements Comparable {
        public String a;
        public String b;

        public c(String str) {
            List j;
            cr3.f(str, "mimeType");
            List<String> split = new Regex("/").split(str, 0);
            if (!split.isEmpty()) {
                ListIterator<String> listIterator = split.listIterator(split.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        j = CollectionsKt___CollectionsKt.C0(split, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            }
            j = vu0.j();
            this.a = (String) j.get(0);
            this.b = (String) j.get(1);
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(c cVar) {
            int i;
            cr3.f(cVar, "other");
            if (cr3.a(this.a, cVar.a)) {
                i = 2;
            } else {
                i = 0;
            }
            if (cr3.a(this.b, cVar.b)) {
                return i + 1;
            }
            return i;
        }

        public final String b() {
            return this.b;
        }

        public final String c() {
            return this.a;
        }
    }

    /* loaded from: classes.dex */
    public static final class d {
        public String a;
        public final List b = new ArrayList();

        public final void a(String str) {
            cr3.f(str, "name");
            this.b.add(str);
        }

        public final String b(int i) {
            return (String) this.b.get(i);
        }

        public final List c() {
            return this.b;
        }

        public final String d() {
            return this.a;
        }

        public final void e(String str) {
            this.a = str;
        }

        public final int f() {
            return this.b.size();
        }
    }

    public NavDeepLink(String str, String str2, String str3) {
        boolean z;
        this.a = str;
        this.b = str2;
        this.c = str3;
        if (str != null) {
            Uri parse = Uri.parse(str);
            if (parse.getQuery() != null) {
                z = true;
            } else {
                z = false;
            }
            this.h = z;
            StringBuilder sb = new StringBuilder("^");
            if (!m.matcher(str).find()) {
                sb.append("http[s]?://");
            }
            Pattern compile = Pattern.compile("\\{(.+?)\\}");
            if (this.h) {
                Matcher matcher = Pattern.compile("(\\?)").matcher(str);
                if (matcher.find()) {
                    String substring = str.substring(0, matcher.start());
                    cr3.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    cr3.e(compile, "fillInPattern");
                    this.k = c(substring, sb, compile);
                }
                for (String str4 : parse.getQueryParameterNames()) {
                    StringBuilder sb2 = new StringBuilder();
                    String queryParameter = parse.getQueryParameter(str4);
                    if (queryParameter != null) {
                        Matcher matcher2 = compile.matcher(queryParameter);
                        d dVar = new d();
                        int i = 0;
                        while (matcher2.find()) {
                            String group = matcher2.group(1);
                            if (group != null) {
                                dVar.a(group);
                                String substring2 = queryParameter.substring(i, matcher2.start());
                                cr3.e(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                sb2.append(Pattern.quote(substring2));
                                sb2.append("(.+?)?");
                                i = matcher2.end();
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                        }
                        if (i < queryParameter.length()) {
                            String substring3 = queryParameter.substring(i);
                            cr3.e(substring3, "this as java.lang.String).substring(startIndex)");
                            sb2.append(Pattern.quote(substring3));
                        }
                        String sb3 = sb2.toString();
                        cr3.e(sb3, "argRegex.toString()");
                        dVar.e(wq7.G(sb3, ".*", "\\E.*\\Q", false, 4, null));
                        Map map = this.e;
                        cr3.e(str4, "paramName");
                        map.put(str4, dVar);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                }
            } else {
                cr3.e(compile, "fillInPattern");
                this.k = c(str, sb, compile);
            }
            String sb4 = sb.toString();
            cr3.e(sb4, "uriRegex.toString()");
            this.f = wq7.G(sb4, ".*", "\\E.*\\Q", false, 4, null);
        }
        if (this.c != null) {
            if (Pattern.compile("^[\\s\\S]+/[\\s\\S]+$").matcher(this.c).matches()) {
                c cVar = new c(this.c);
                this.i = wq7.G("^(" + cVar.c() + "|[*]+)/(" + cVar.b() + "|[*]+)$", "*|[*]", "[\\s\\S]", false, 4, null);
                return;
            }
            throw new IllegalArgumentException(("The given mimeType " + ((Object) g()) + " does not match to required \"type/subtype\" format").toString());
        }
    }

    public final boolean c(String str, StringBuilder sb, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        boolean z = !StringsKt__StringsKt.R(str, ".*", false, 2, null);
        int i = 0;
        while (matcher.find()) {
            String group = matcher.group(1);
            if (group != null) {
                this.d.add(group);
                String substring = str.substring(i, matcher.start());
                cr3.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                sb.append(Pattern.quote(substring));
                sb.append("([^/]+?)");
                i = matcher.end();
                z = false;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
        }
        if (i < str.length()) {
            String substring2 = str.substring(i);
            cr3.e(substring2, "this as java.lang.String).substring(startIndex)");
            sb.append(Pattern.quote(substring2));
        }
        sb.append("($|(\\?(.)*)|(\\#(.)*))");
        return z;
    }

    public final String d() {
        return this.b;
    }

    public final List e() {
        List list = this.d;
        Collection<d> values = this.e.values();
        ArrayList arrayList = new ArrayList();
        for (d dVar : values) {
            av0.x(arrayList, dVar.c());
        }
        return CollectionsKt___CollectionsKt.r0(list, arrayList);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof NavDeepLink)) {
            return false;
        }
        NavDeepLink navDeepLink = (NavDeepLink) obj;
        if (!cr3.a(this.a, navDeepLink.a) || !cr3.a(this.b, navDeepLink.b) || !cr3.a(this.c, navDeepLink.c)) {
            return false;
        }
        return true;
    }

    public final Bundle f(Uri uri, Map map) {
        Matcher matcher;
        Matcher matcher2;
        String str;
        cr3.f(uri, "deepLink");
        cr3.f(map, "arguments");
        Pattern j = j();
        if (j == null) {
            matcher = null;
        } else {
            matcher = j.matcher(uri.toString());
        }
        if (matcher == null || !matcher.matches()) {
            return null;
        }
        Bundle bundle = new Bundle();
        int size = this.d.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            String str2 = (String) this.d.get(i);
            String decode = Uri.decode(matcher.group(i2));
            q15 q15Var = (q15) map.get(str2);
            try {
                cr3.e(decode, "value");
                if (m(bundle, str2, decode, q15Var)) {
                    return null;
                }
                i = i2;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        if (this.h) {
            for (String str3 : this.e.keySet()) {
                d dVar = (d) this.e.get(str3);
                String queryParameter = uri.getQueryParameter(str3);
                if (queryParameter != null) {
                    cr3.c(dVar);
                    matcher2 = Pattern.compile(dVar.d(), 32).matcher(queryParameter);
                    if (!matcher2.matches()) {
                        return null;
                    }
                } else {
                    matcher2 = null;
                }
                Bundle bundle2 = new Bundle();
                try {
                    cr3.c(dVar);
                    int f = dVar.f();
                    int i3 = 0;
                    while (i3 < f) {
                        int i4 = i3 + 1;
                        if (matcher2 != null) {
                            str = matcher2.group(i4);
                            if (str == null) {
                                str = "";
                            }
                        } else {
                            str = null;
                        }
                        String b2 = dVar.b(i3);
                        q15 q15Var2 = (q15) map.get(b2);
                        if (str != null) {
                            if (!cr3.a(str, '{' + b2 + '}') && m(bundle2, b2, str, q15Var2)) {
                                return null;
                            }
                        }
                        i3 = i4;
                    }
                    bundle.putAll(bundle2);
                } catch (IllegalArgumentException unused2) {
                }
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            String str4 = (String) entry.getKey();
            q15 q15Var3 = (q15) entry.getValue();
            if (q15Var3 != null && !q15Var3.c() && !q15Var3.b() && !bundle.containsKey(str4)) {
                return null;
            }
        }
        return bundle;
    }

    public final String g() {
        return this.c;
    }

    public final int h(String str) {
        cr3.f(str, "mimeType");
        if (this.c != null) {
            Pattern i = i();
            cr3.c(i);
            if (i.matcher(str).matches()) {
                return new c(this.c).compareTo(new c(str));
            }
        }
        return -1;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        String str = this.a;
        int i = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i2 = hashCode * 31;
        String str2 = this.b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i3 = (i2 + hashCode2) * 31;
        String str3 = this.c;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return i3 + i;
    }

    public final Pattern i() {
        return (Pattern) this.j.getValue();
    }

    public final Pattern j() {
        return (Pattern) this.g.getValue();
    }

    public final String k() {
        return this.a;
    }

    public final boolean l() {
        return this.k;
    }

    public final boolean m(Bundle bundle, String str, String str2, q15 q15Var) {
        if (q15Var != null) {
            q15Var.a().d(bundle, str, str2);
            return false;
        }
        bundle.putString(str, str2);
        return false;
    }
}
