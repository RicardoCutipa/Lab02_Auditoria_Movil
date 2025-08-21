package org.jsoup.nodes;

import com.snaptube.ads.mraid.SnapAdConstants;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import org.jsoup.SerializationException;
import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document;
/* loaded from: classes5.dex */
public class Attribute implements Map.Entry<String, String>, Cloneable {
    public static final String[] d = {"allowfullscreen", "async", "autofocus", "checked", "compact", "declare", "default", "defer", "disabled", "formnovalidate", SnapAdConstants.VALUE_CONTAINER_STATUS_HIDDEN, "inert", "ismap", "itemscope", "multiple", "muted", "nohref", "noresize", "noshade", "novalidate", "nowrap", MRAIDPresenter.OPEN, "readonly", "required", "reversed", "seamless", "selected", "sortable", "truespeed", "typemustmatch"};
    public static final Pattern e = Pattern.compile("[a-zA-Z_:][-a-zA-Z0-9_:.]*");
    public static final Pattern f = Pattern.compile("[^-a-zA-Z0-9_:.]");
    public static final Pattern g = Pattern.compile("[^\\x00-\\x1f\\x7f-\\x9f \"'/=]+");
    public static final Pattern h = Pattern.compile("[\\x00-\\x1f\\x7f-\\x9f \"'/=]");
    public String a;
    public String b;
    public Attributes c;

    public Attribute(String str, @Nullable String str2) {
        this(str, str2, null);
    }

    public static void b(String str, String str2, Appendable appendable, Document.OutputSettings outputSettings) {
        String validKey = getValidKey(str, outputSettings.syntax());
        if (validKey == null) {
            return;
        }
        c(validKey, str2, appendable, outputSettings);
    }

    public static void c(String str, String str2, Appendable appendable, Document.OutputSettings outputSettings) {
        appendable.append(str);
        if (!g(str, str2, outputSettings)) {
            appendable.append("=\"");
            Entities.d(appendable, Attributes.g(str2), outputSettings, true, false, false);
            appendable.append('\"');
        }
    }

    public static Attribute createFromEncoded(String str, String str2) {
        return new Attribute(str, Entities.f(str2, true), null);
    }

    public static boolean f(String str) {
        if (str.startsWith("data-") && str.length() > 5) {
            return true;
        }
        return false;
    }

    public static boolean g(String str, String str2, Document.OutputSettings outputSettings) {
        if (outputSettings.syntax() == Document.OutputSettings.Syntax.html && (str2 == null || ((str2.isEmpty() || str2.equalsIgnoreCase(str)) && isBooleanAttribute(str)))) {
            return true;
        }
        return false;
    }

    @Nullable
    public static String getValidKey(String str, Document.OutputSettings.Syntax syntax) {
        if (syntax == Document.OutputSettings.Syntax.xml) {
            Pattern pattern = e;
            if (!pattern.matcher(str).matches()) {
                String replaceAll = f.matcher(str).replaceAll("");
                if (!pattern.matcher(replaceAll).matches()) {
                    return null;
                }
                return replaceAll;
            }
        }
        if (syntax == Document.OutputSettings.Syntax.html) {
            Pattern pattern2 = g;
            if (!pattern2.matcher(str).matches()) {
                String replaceAll2 = h.matcher(str).replaceAll("");
                if (!pattern2.matcher(replaceAll2).matches()) {
                    return null;
                }
                return replaceAll2;
            }
        }
        return str;
    }

    public static boolean isBooleanAttribute(String str) {
        if (Arrays.binarySearch(d, str) >= 0) {
            return true;
        }
        return false;
    }

    public void a(Appendable appendable, Document.OutputSettings outputSettings) {
        b(this.a, this.b, appendable, outputSettings);
    }

    public boolean e() {
        return f(this.a);
    }

    @Override // java.util.Map.Entry
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Attribute attribute = (Attribute) obj;
        String str = this.a;
        if (str == null ? attribute.a != null : !str.equals(attribute.a)) {
            return false;
        }
        String str2 = this.b;
        String str3 = attribute.b;
        if (str2 != null) {
            return str2.equals(str3);
        }
        if (str3 == null) {
            return true;
        }
        return false;
    }

    public boolean hasDeclaredValue() {
        if (this.b != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        int i;
        String str = this.a;
        int i2 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i3 = i * 31;
        String str2 = this.b;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return i3 + i2;
    }

    public String html() {
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        try {
            a(borrowBuilder, new Document("").outputSettings());
            return StringUtil.releaseBuilder(borrowBuilder);
        } catch (IOException e2) {
            throw new SerializationException(e2);
        }
    }

    public void setKey(String str) {
        int j;
        Validate.notNull(str);
        String trim = str.trim();
        Validate.notEmpty(trim);
        Attributes attributes = this.c;
        if (attributes != null && (j = attributes.j(this.a)) != -1) {
            this.c.b[j] = trim;
        }
        this.a = trim;
    }

    public String toString() {
        return html();
    }

    public Attribute(String str, @Nullable String str2, @Nullable Attributes attributes) {
        Validate.notNull(str);
        String trim = str.trim();
        Validate.notEmpty(trim);
        this.a = trim;
        this.b = str2;
        this.c = attributes;
    }

    public Attribute clone() {
        try {
            return (Attribute) super.clone();
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // java.util.Map.Entry
    public String getKey() {
        return this.a;
    }

    @Override // java.util.Map.Entry
    public String getValue() {
        return Attributes.g(this.b);
    }

    @Override // java.util.Map.Entry
    public String setValue(@Nullable String str) {
        int j;
        String str2 = this.b;
        Attributes attributes = this.c;
        if (attributes != null && (j = attributes.j(this.a)) != -1) {
            str2 = this.c.get(this.a);
            this.c.c[j] = str;
        }
        this.b = str;
        return Attributes.g(str2);
    }
}
