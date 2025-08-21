package org.jsoup.parser;
/* loaded from: classes5.dex */
public class ParseError {
    public int a;
    public String b;
    public String c;

    public ParseError(CharacterReader characterReader, String str) {
        this.a = characterReader.pos();
        this.b = characterReader.q();
        this.c = str;
    }

    public String getCursorPos() {
        return this.b;
    }

    public String getErrorMessage() {
        return this.c;
    }

    public int getPosition() {
        return this.a;
    }

    public String toString() {
        return "<" + this.b + ">: " + this.c;
    }

    public ParseError(CharacterReader characterReader, String str, Object... objArr) {
        this.a = characterReader.pos();
        this.b = characterReader.q();
        this.c = String.format(str, objArr);
    }
}
