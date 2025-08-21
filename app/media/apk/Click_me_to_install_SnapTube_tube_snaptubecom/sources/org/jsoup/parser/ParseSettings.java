package org.jsoup.parser;

import org.jsoup.internal.Normalizer;
import org.jsoup.nodes.Attributes;
/* loaded from: classes5.dex */
public class ParseSettings {
    public static final ParseSettings htmlDefault = new ParseSettings(false, false);
    public static final ParseSettings preserveCase = new ParseSettings(true, true);
    public final boolean a;
    public final boolean b;

    public ParseSettings(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public static String a(String str) {
        return Normalizer.lowerCase(str.trim());
    }

    public Attributes b(Attributes attributes) {
        if (attributes != null && !this.b) {
            attributes.normalize();
        }
        return attributes;
    }

    public String normalizeAttribute(String str) {
        String trim = str.trim();
        if (!this.b) {
            return Normalizer.lowerCase(trim);
        }
        return trim;
    }

    public String normalizeTag(String str) {
        String trim = str.trim();
        if (!this.a) {
            return Normalizer.lowerCase(trim);
        }
        return trim;
    }

    public boolean preserveAttributeCase() {
        return this.b;
    }

    public boolean preserveTagCase() {
        return this.a;
    }

    public ParseSettings(ParseSettings parseSettings) {
        this(parseSettings.a, parseSettings.b);
    }
}
