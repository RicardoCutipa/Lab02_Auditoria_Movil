package com.snaptube.extractor.pluginlib.sites.youtube.deobfuscation;

import com.snaptube.extractor.pluginlib.sites.youtube.ParsingException;
import java.util.Arrays;
import o.at3;
import o.eb9;
import o.h08;
import o.hu5;
import o.kk1;
/* loaded from: classes3.dex */
public abstract class a implements kk1 {
    public String a;
    public String b;
    public ParsingException c;

    public static String b(String str, String str2, String str3) {
        String[] a = FunctionExtractor.a(str2, str);
        if (a.length == 0) {
            return null;
        }
        return hu5.d(Arrays.asList(a), str2, str3);
    }

    public static String d(String str, String str2, String str3) {
        String b;
        try {
            b = b(str, str2, str3);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!h08.b(b)) {
            return b;
        }
        return str2;
    }

    @Override // o.kk1
    public String a(String str, String str2) {
        ParsingException parsingException = this.c;
        if (parsingException == null) {
            if (this.b == null) {
                try {
                    String c = c(str);
                    this.a = c;
                    this.b = d(c, eb9.a(str, c), str);
                } catch (ParsingException e) {
                    this.c = e;
                    throw e;
                } catch (Exception e2) {
                    this.c = new ParsingException("Could not get throttling parameter deobfuscation JavaScript function", e2);
                    throw e2;
                }
            }
            try {
                return at3.b(this.b, this.a, str2);
            } catch (Exception e3) {
                throw new ParsingException("Could not run throttling parameter deobfuscation JavaScript function", e3);
            }
        }
        throw parsingException;
    }

    public abstract String c(String str);
}
