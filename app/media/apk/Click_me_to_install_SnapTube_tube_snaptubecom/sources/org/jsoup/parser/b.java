package org.jsoup.parser;

import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jsoup.helper.Validate;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.parser.Token;
/* loaded from: classes5.dex */
public abstract class b {
    public Parser a;
    public CharacterReader b;
    public a c;
    public Document d;
    public ArrayList e;
    public String f;
    public Token g;
    public ParseSettings h;
    public Map i;
    public Token.h j = new Token.h();
    public Token.g k = new Token.g();

    public Element a() {
        int size = this.e.size();
        if (size > 0) {
            return (Element) this.e.get(size - 1);
        }
        return this.d;
    }

    public boolean b(String str) {
        Element a;
        if (this.e.size() == 0 || (a = a()) == null || !a.normalName().equals(str)) {
            return false;
        }
        return true;
    }

    public abstract ParseSettings c();

    public void d(String str, Object... objArr) {
        ParseErrorList errors = this.a.getErrors();
        if (errors.canAddError()) {
            errors.add(new ParseError(this.b, str, objArr));
        }
    }

    public void e(Reader reader, String str, Parser parser) {
        Validate.notNull(reader, "String input must not be null");
        Validate.notNull(str, "BaseURI must not be null");
        Validate.notNull(parser);
        Document document = new Document(str);
        this.d = document;
        document.parser(parser);
        this.a = parser;
        this.h = parser.settings();
        CharacterReader characterReader = new CharacterReader(reader);
        this.b = characterReader;
        characterReader.trackNewlines(parser.isTrackErrors());
        this.g = null;
        this.c = new a(this.b, parser.getErrors());
        this.e = new ArrayList(32);
        this.i = new HashMap();
        this.f = str;
    }

    public boolean f(String str) {
        return false;
    }

    public abstract b g();

    public Document h(Reader reader, String str, Parser parser) {
        e(reader, str, parser);
        m();
        this.b.close();
        this.b = null;
        this.c = null;
        this.e = null;
        this.i = null;
        return this.d;
    }

    public abstract List i(String str, Element element, String str2, Parser parser);

    public abstract boolean j(Token token);

    public boolean k(String str) {
        Token token = this.g;
        Token.g gVar = this.k;
        if (token == gVar) {
            return j(new Token.g().D(str));
        }
        return j(gVar.m().D(str));
    }

    public boolean l(String str) {
        Token.h hVar = this.j;
        if (this.g == hVar) {
            return j(new Token.h().D(str));
        }
        return j(hVar.m().D(str));
    }

    public void m() {
        Token w;
        a aVar = this.c;
        Token.TokenType tokenType = Token.TokenType.EOF;
        do {
            w = aVar.w();
            j(w);
            w.m();
        } while (w.a != tokenType);
    }

    public Tag n(String str, ParseSettings parseSettings) {
        Tag tag = (Tag) this.i.get(str);
        if (tag == null) {
            Tag valueOf = Tag.valueOf(str, parseSettings);
            this.i.put(str, valueOf);
            return valueOf;
        }
        return tag;
    }

    public boolean processStartTag(String str, Attributes attributes) {
        Token.h hVar = this.j;
        if (this.g == hVar) {
            return j(new Token.h().J(str, attributes));
        }
        hVar.m();
        hVar.J(str, attributes);
        return j(hVar);
    }
}
