package org.jsoup.nodes;

import java.io.IOException;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import org.jsoup.SerializationException;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document;
import org.jsoup.parser.ParseSettings;
/* loaded from: classes5.dex */
public class Attributes implements Iterable<Attribute>, Cloneable {
    public int a = 0;
    public String[] b = new String[3];
    public String[] c = new String[3];

    /* loaded from: classes5.dex */
    public class a implements Iterator {
        public int a = 0;

        public a() {
        }

        @Override // java.util.Iterator
        /* renamed from: a */
        public Attribute next() {
            Attributes attributes = Attributes.this;
            String[] strArr = attributes.b;
            int i = this.a;
            Attribute attribute = new Attribute(strArr[i], attributes.c[i], attributes);
            this.a++;
            return attribute;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (this.a < Attributes.this.a) {
                Attributes attributes = Attributes.this;
                if (!attributes.m(attributes.b[this.a])) {
                    break;
                }
                this.a++;
            }
            if (this.a < Attributes.this.a) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            Attributes attributes = Attributes.this;
            int i = this.a - 1;
            this.a = i;
            attributes.o(i);
        }
    }

    /* loaded from: classes5.dex */
    public static class b extends AbstractMap {
        public final Attributes a;

        /* renamed from: org.jsoup.nodes.Attributes$b$b  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public class C0587b extends AbstractSet {
            public C0587b() {
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return new a(b.this, null);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                int i = 0;
                while (new a(b.this, null).hasNext()) {
                    i++;
                }
                return i;
            }

            public /* synthetic */ C0587b(b bVar, a aVar) {
                this();
            }
        }

        public /* synthetic */ b(Attributes attributes, a aVar) {
            this(attributes);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: b */
        public String put(String str, String str2) {
            String str3;
            String h = Attributes.h(str);
            if (this.a.hasKey(h)) {
                str3 = this.a.get(h);
            } else {
                str3 = null;
            }
            this.a.put(h, str2);
            return str3;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set entrySet() {
            return new C0587b(this, null);
        }

        /* loaded from: classes5.dex */
        public class a implements Iterator {
            public Iterator a;
            public Attribute b;

            public a() {
                this.a = b.this.a.iterator();
            }

            @Override // java.util.Iterator
            /* renamed from: a */
            public Map.Entry next() {
                return new Attribute(this.b.getKey().substring(5), this.b.getValue());
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                while (this.a.hasNext()) {
                    Attribute attribute = (Attribute) this.a.next();
                    this.b = attribute;
                    if (attribute.e()) {
                        return true;
                    }
                }
                return false;
            }

            @Override // java.util.Iterator
            public void remove() {
                b.this.a.remove(this.b.getKey());
            }

            public /* synthetic */ a(b bVar, a aVar) {
                this();
            }
        }

        public b(Attributes attributes) {
            this.a = attributes;
        }
    }

    public static String g(String str) {
        if (str == null) {
            return "";
        }
        return str;
    }

    public static String h(String str) {
        return "data-" + str;
    }

    public static String l(String str) {
        return '/' + str;
    }

    public Attributes add(String str, @Nullable String str2) {
        f(this.a + 1);
        String[] strArr = this.b;
        int i = this.a;
        strArr[i] = str;
        this.c[i] = str2;
        this.a = i + 1;
        return this;
    }

    public void addAll(Attributes attributes) {
        if (attributes.size() == 0) {
            return;
        }
        f(this.a + attributes.a);
        Iterator<Attribute> it2 = attributes.iterator();
        while (it2.hasNext()) {
            put(it2.next());
        }
    }

    public List<Attribute> asList() {
        ArrayList arrayList = new ArrayList(this.a);
        for (int i = 0; i < this.a; i++) {
            if (!m(this.b[i])) {
                arrayList.add(new Attribute(this.b[i], this.c[i], this));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public Map<String, String> dataset() {
        return new b(this, null);
    }

    public int deduplicate(ParseSettings parseSettings) {
        Object obj;
        int i = 0;
        if (isEmpty()) {
            return 0;
        }
        boolean preserveAttributeCase = parseSettings.preserveAttributeCase();
        int i2 = 0;
        while (i < this.b.length) {
            int i3 = i + 1;
            int i4 = i3;
            while (true) {
                String[] strArr = this.b;
                if (i4 < strArr.length && (obj = strArr[i4]) != null) {
                    if (!preserveAttributeCase || !strArr[i].equals(obj)) {
                        if (!preserveAttributeCase) {
                            String[] strArr2 = this.b;
                            if (!strArr2[i].equalsIgnoreCase(strArr2[i4])) {
                            }
                        }
                        i4++;
                    }
                    i2++;
                    o(i4);
                    i4--;
                    i4++;
                }
            }
            i = i3;
        }
        return i2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Attributes attributes = (Attributes) obj;
        if (this.a != attributes.a) {
            return false;
        }
        for (int i = 0; i < this.a; i++) {
            int j = attributes.j(this.b[i]);
            if (j == -1) {
                return false;
            }
            String str = this.c[i];
            String str2 = attributes.c[j];
            if (str == null) {
                if (str2 != null) {
                    return false;
                }
            } else if (!str.equals(str2)) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i) {
        boolean z;
        if (i >= this.a) {
            z = true;
        } else {
            z = false;
        }
        Validate.isTrue(z);
        String[] strArr = this.b;
        int length = strArr.length;
        if (length >= i) {
            return;
        }
        int i2 = 3;
        if (length >= 3) {
            i2 = this.a * 2;
        }
        if (i <= i2) {
            i = i2;
        }
        this.b = (String[]) Arrays.copyOf(strArr, i);
        this.c = (String[]) Arrays.copyOf(this.c, i);
    }

    public String get(String str) {
        int j = j(str);
        if (j == -1) {
            return "";
        }
        return g(this.c[j]);
    }

    public String getIgnoreCase(String str) {
        int k = k(str);
        if (k == -1) {
            return "";
        }
        return g(this.c[k]);
    }

    public boolean hasDeclaredValueForKey(String str) {
        int j = j(str);
        if (j != -1 && this.c[j] != null) {
            return true;
        }
        return false;
    }

    public boolean hasDeclaredValueForKeyIgnoreCase(String str) {
        int k = k(str);
        if (k != -1 && this.c[k] != null) {
            return true;
        }
        return false;
    }

    public boolean hasKey(String str) {
        if (j(str) != -1) {
            return true;
        }
        return false;
    }

    public boolean hasKeyIgnoreCase(String str) {
        if (k(str) != -1) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((this.a * 31) + Arrays.hashCode(this.b)) * 31) + Arrays.hashCode(this.c);
    }

    public String html() {
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        try {
            i(borrowBuilder, new Document("").outputSettings());
            return StringUtil.releaseBuilder(borrowBuilder);
        } catch (IOException e) {
            throw new SerializationException(e);
        }
    }

    public final void i(Appendable appendable, Document.OutputSettings outputSettings) {
        String validKey;
        int i = this.a;
        for (int i2 = 0; i2 < i; i2++) {
            if (!m(this.b[i2]) && (validKey = Attribute.getValidKey(this.b[i2], outputSettings.syntax())) != null) {
                Attribute.c(validKey, this.c[i2], appendable.append(' '), outputSettings);
            }
        }
    }

    public boolean isEmpty() {
        if (this.a == 0) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Iterable
    public Iterator<Attribute> iterator() {
        return new a();
    }

    public int j(String str) {
        Validate.notNull(str);
        for (int i = 0; i < this.a; i++) {
            if (str.equals(this.b[i])) {
                return i;
            }
        }
        return -1;
    }

    public final int k(String str) {
        Validate.notNull(str);
        for (int i = 0; i < this.a; i++) {
            if (str.equalsIgnoreCase(this.b[i])) {
                return i;
            }
        }
        return -1;
    }

    public final boolean m(String str) {
        if (str == null || str.length() <= 1 || str.charAt(0) != '/') {
            return false;
        }
        return true;
    }

    public void n(String str, String str2) {
        int k = k(str);
        if (k != -1) {
            this.c[k] = str2;
            if (!this.b[k].equals(str)) {
                this.b[k] = str;
                return;
            }
            return;
        }
        add(str, str2);
    }

    public void normalize() {
        for (int i = 0; i < this.a; i++) {
            String[] strArr = this.b;
            strArr[i] = Normalizer.lowerCase(strArr[i]);
        }
    }

    public final void o(int i) {
        boolean z;
        if (i >= this.a) {
            z = true;
        } else {
            z = false;
        }
        Validate.isFalse(z);
        int i2 = (this.a - i) - 1;
        if (i2 > 0) {
            String[] strArr = this.b;
            int i3 = i + 1;
            System.arraycopy(strArr, i3, strArr, i, i2);
            String[] strArr2 = this.c;
            System.arraycopy(strArr2, i3, strArr2, i, i2);
        }
        int i4 = this.a - 1;
        this.a = i4;
        this.b[i4] = null;
        this.c[i4] = null;
    }

    public Attributes put(String str, @Nullable String str2) {
        Validate.notNull(str);
        int j = j(str);
        if (j != -1) {
            this.c[j] = str2;
        } else {
            add(str, str2);
        }
        return this;
    }

    public void remove(String str) {
        int j = j(str);
        if (j != -1) {
            o(j);
        }
    }

    public void removeIgnoreCase(String str) {
        int k = k(str);
        if (k != -1) {
            o(k);
        }
    }

    public int size() {
        return this.a;
    }

    public String toString() {
        return html();
    }

    public Attributes clone() {
        try {
            Attributes attributes = (Attributes) super.clone();
            attributes.a = this.a;
            this.b = (String[]) Arrays.copyOf(this.b, this.a);
            this.c = (String[]) Arrays.copyOf(this.c, this.a);
            return attributes;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public Attributes put(String str, boolean z) {
        if (z) {
            n(str, null);
        } else {
            remove(str);
        }
        return this;
    }

    public Attributes put(Attribute attribute) {
        Validate.notNull(attribute);
        put(attribute.getKey(), attribute.getValue());
        attribute.c = this;
        return this;
    }
}
