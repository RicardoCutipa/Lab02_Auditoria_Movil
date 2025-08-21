package org.jsoup.parser;

import org.jsoup.nodes.DocumentType;
import org.jsoup.parser.Token;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public enum TokeniserState {
    Data { // from class: org.jsoup.parser.TokeniserState.1
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char current = characterReader.current();
            if (current != 0) {
                if (current != '&') {
                    if (current != '<') {
                        if (current != 65535) {
                            aVar.l(characterReader.f());
                            return;
                        } else {
                            aVar.n(new Token.f());
                            return;
                        }
                    }
                    aVar.a(TokeniserState.TagOpen);
                    return;
                }
                aVar.a(TokeniserState.CharacterReferenceInData);
                return;
            }
            aVar.u(this);
            aVar.k(characterReader.d());
        }
    },
    CharacterReferenceInData { // from class: org.jsoup.parser.TokeniserState.2
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            TokeniserState.d(aVar, TokeniserState.Data);
        }
    },
    Rcdata { // from class: org.jsoup.parser.TokeniserState.3
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char current = characterReader.current();
            if (current != 0) {
                if (current != '&') {
                    if (current != '<') {
                        if (current != 65535) {
                            aVar.l(characterReader.f());
                            return;
                        } else {
                            aVar.n(new Token.f());
                            return;
                        }
                    }
                    aVar.a(TokeniserState.RcdataLessthanSign);
                    return;
                }
                aVar.a(TokeniserState.CharacterReferenceInRcdata);
                return;
            }
            aVar.u(this);
            characterReader.advance();
            aVar.k((char) 65533);
        }
    },
    CharacterReferenceInRcdata { // from class: org.jsoup.parser.TokeniserState.4
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            TokeniserState.d(aVar, TokeniserState.Rcdata);
        }
    },
    Rawtext { // from class: org.jsoup.parser.TokeniserState.5
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            TokeniserState.g(aVar, characterReader, this, TokeniserState.RawtextLessthanSign);
        }
    },
    ScriptData { // from class: org.jsoup.parser.TokeniserState.6
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            TokeniserState.g(aVar, characterReader, this, TokeniserState.ScriptDataLessthanSign);
        }
    },
    PLAINTEXT { // from class: org.jsoup.parser.TokeniserState.7
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char current = characterReader.current();
            if (current != 0) {
                if (current != 65535) {
                    aVar.l(characterReader.consumeTo((char) 0));
                    return;
                } else {
                    aVar.n(new Token.f());
                    return;
                }
            }
            aVar.u(this);
            characterReader.advance();
            aVar.k((char) 65533);
        }
    },
    TagOpen { // from class: org.jsoup.parser.TokeniserState.8
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char current = characterReader.current();
            if (current != '!') {
                if (current != '/') {
                    if (current != '?') {
                        if (characterReader.A()) {
                            aVar.i(true);
                            aVar.x(TokeniserState.TagName);
                            return;
                        }
                        aVar.u(this);
                        aVar.k('<');
                        aVar.x(TokeniserState.Data);
                        return;
                    }
                    aVar.f();
                    aVar.x(TokeniserState.BogusComment);
                    return;
                }
                aVar.a(TokeniserState.EndTagOpen);
                return;
            }
            aVar.a(TokeniserState.MarkupDeclarationOpen);
        }
    },
    EndTagOpen { // from class: org.jsoup.parser.TokeniserState.9
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            if (characterReader.isEmpty()) {
                aVar.s(this);
                aVar.l("</");
                aVar.x(TokeniserState.Data);
            } else if (characterReader.A()) {
                aVar.i(false);
                aVar.x(TokeniserState.TagName);
            } else if (characterReader.w('>')) {
                aVar.u(this);
                aVar.a(TokeniserState.Data);
            } else {
                aVar.u(this);
                aVar.f();
                aVar.n.p('/');
                aVar.x(TokeniserState.BogusComment);
            }
        }
    },
    TagName { // from class: org.jsoup.parser.TokeniserState.10
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            aVar.i.v(characterReader.l());
            char d = characterReader.d();
            if (d != 0) {
                if (d != ' ') {
                    if (d != '/') {
                        if (d != '<') {
                            if (d != '>') {
                                if (d != 65535) {
                                    if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                        aVar.i.u(d);
                                        return;
                                    }
                                } else {
                                    aVar.s(this);
                                    aVar.x(TokeniserState.Data);
                                    return;
                                }
                            }
                        } else {
                            characterReader.J();
                            aVar.u(this);
                        }
                        aVar.r();
                        aVar.x(TokeniserState.Data);
                        return;
                    }
                    aVar.x(TokeniserState.SelfClosingStartTag);
                    return;
                }
                aVar.x(TokeniserState.BeforeAttributeName);
                return;
            }
            aVar.i.v(TokeniserState.a);
        }
    },
    RcdataLessthanSign { // from class: org.jsoup.parser.TokeniserState.11
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            if (characterReader.w('/')) {
                aVar.j();
                aVar.a(TokeniserState.RCDATAEndTagOpen);
            } else if (characterReader.A() && aVar.b() != null && !characterReader.p(aVar.c())) {
                aVar.i = aVar.i(false).D(aVar.b());
                aVar.r();
                aVar.x(TokeniserState.TagOpen);
            } else {
                aVar.l("<");
                aVar.x(TokeniserState.Rcdata);
            }
        }
    },
    RCDATAEndTagOpen { // from class: org.jsoup.parser.TokeniserState.12
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            if (characterReader.A()) {
                aVar.i(false);
                aVar.i.u(characterReader.current());
                aVar.h.append(characterReader.current());
                aVar.a(TokeniserState.RCDATAEndTagName);
                return;
            }
            aVar.l("</");
            aVar.x(TokeniserState.Rcdata);
        }
    },
    RCDATAEndTagName { // from class: org.jsoup.parser.TokeniserState.13
        public final void h(a aVar, CharacterReader characterReader) {
            aVar.l("</");
            aVar.m(aVar.h);
            characterReader.J();
            aVar.x(TokeniserState.Rcdata);
        }

        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            if (characterReader.A()) {
                String i = characterReader.i();
                aVar.i.v(i);
                aVar.h.append(i);
                return;
            }
            char d = characterReader.d();
            if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
                if (d != '/') {
                    if (d != '>') {
                        h(aVar, characterReader);
                    } else if (aVar.v()) {
                        aVar.r();
                        aVar.x(TokeniserState.Data);
                    } else {
                        h(aVar, characterReader);
                    }
                } else if (aVar.v()) {
                    aVar.x(TokeniserState.SelfClosingStartTag);
                } else {
                    h(aVar, characterReader);
                }
            } else if (aVar.v()) {
                aVar.x(TokeniserState.BeforeAttributeName);
            } else {
                h(aVar, characterReader);
            }
        }
    },
    RawtextLessthanSign { // from class: org.jsoup.parser.TokeniserState.14
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            if (characterReader.w('/')) {
                aVar.j();
                aVar.a(TokeniserState.RawtextEndTagOpen);
                return;
            }
            aVar.k('<');
            aVar.x(TokeniserState.Rawtext);
        }
    },
    RawtextEndTagOpen { // from class: org.jsoup.parser.TokeniserState.15
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            TokeniserState.f(aVar, characterReader, TokeniserState.RawtextEndTagName, TokeniserState.Rawtext);
        }
    },
    RawtextEndTagName { // from class: org.jsoup.parser.TokeniserState.16
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            TokeniserState.c(aVar, characterReader, TokeniserState.Rawtext);
        }
    },
    ScriptDataLessthanSign { // from class: org.jsoup.parser.TokeniserState.17
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char d = characterReader.d();
            if (d != '!') {
                if (d != '/') {
                    if (d != 65535) {
                        aVar.l("<");
                        characterReader.J();
                        aVar.x(TokeniserState.ScriptData);
                        return;
                    }
                    aVar.l("<");
                    aVar.s(this);
                    aVar.x(TokeniserState.Data);
                    return;
                }
                aVar.j();
                aVar.x(TokeniserState.ScriptDataEndTagOpen);
                return;
            }
            aVar.l("<!");
            aVar.x(TokeniserState.ScriptDataEscapeStart);
        }
    },
    ScriptDataEndTagOpen { // from class: org.jsoup.parser.TokeniserState.18
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            TokeniserState.f(aVar, characterReader, TokeniserState.ScriptDataEndTagName, TokeniserState.ScriptData);
        }
    },
    ScriptDataEndTagName { // from class: org.jsoup.parser.TokeniserState.19
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            TokeniserState.c(aVar, characterReader, TokeniserState.ScriptData);
        }
    },
    ScriptDataEscapeStart { // from class: org.jsoup.parser.TokeniserState.20
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            if (characterReader.w('-')) {
                aVar.k('-');
                aVar.a(TokeniserState.ScriptDataEscapeStartDash);
                return;
            }
            aVar.x(TokeniserState.ScriptData);
        }
    },
    ScriptDataEscapeStartDash { // from class: org.jsoup.parser.TokeniserState.21
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            if (characterReader.w('-')) {
                aVar.k('-');
                aVar.a(TokeniserState.ScriptDataEscapedDashDash);
                return;
            }
            aVar.x(TokeniserState.ScriptData);
        }
    },
    ScriptDataEscaped { // from class: org.jsoup.parser.TokeniserState.22
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            if (characterReader.isEmpty()) {
                aVar.s(this);
                aVar.x(TokeniserState.Data);
                return;
            }
            char current = characterReader.current();
            if (current != 0) {
                if (current != '-') {
                    if (current != '<') {
                        aVar.l(characterReader.consumeToAny('-', '<', 0));
                        return;
                    } else {
                        aVar.a(TokeniserState.ScriptDataEscapedLessthanSign);
                        return;
                    }
                }
                aVar.k('-');
                aVar.a(TokeniserState.ScriptDataEscapedDash);
                return;
            }
            aVar.u(this);
            characterReader.advance();
            aVar.k((char) 65533);
        }
    },
    ScriptDataEscapedDash { // from class: org.jsoup.parser.TokeniserState.23
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            if (characterReader.isEmpty()) {
                aVar.s(this);
                aVar.x(TokeniserState.Data);
                return;
            }
            char d = characterReader.d();
            if (d != 0) {
                if (d != '-') {
                    if (d != '<') {
                        aVar.k(d);
                        aVar.x(TokeniserState.ScriptDataEscaped);
                        return;
                    }
                    aVar.x(TokeniserState.ScriptDataEscapedLessthanSign);
                    return;
                }
                aVar.k(d);
                aVar.x(TokeniserState.ScriptDataEscapedDashDash);
                return;
            }
            aVar.u(this);
            aVar.k((char) 65533);
            aVar.x(TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataEscapedDashDash { // from class: org.jsoup.parser.TokeniserState.24
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            if (characterReader.isEmpty()) {
                aVar.s(this);
                aVar.x(TokeniserState.Data);
                return;
            }
            char d = characterReader.d();
            if (d != 0) {
                if (d != '-') {
                    if (d != '<') {
                        if (d != '>') {
                            aVar.k(d);
                            aVar.x(TokeniserState.ScriptDataEscaped);
                            return;
                        }
                        aVar.k(d);
                        aVar.x(TokeniserState.ScriptData);
                        return;
                    }
                    aVar.x(TokeniserState.ScriptDataEscapedLessthanSign);
                    return;
                }
                aVar.k(d);
                return;
            }
            aVar.u(this);
            aVar.k((char) 65533);
            aVar.x(TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataEscapedLessthanSign { // from class: org.jsoup.parser.TokeniserState.25
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            if (characterReader.A()) {
                aVar.j();
                aVar.h.append(characterReader.current());
                aVar.l("<");
                aVar.k(characterReader.current());
                aVar.a(TokeniserState.ScriptDataDoubleEscapeStart);
            } else if (characterReader.w('/')) {
                aVar.j();
                aVar.a(TokeniserState.ScriptDataEscapedEndTagOpen);
            } else {
                aVar.k('<');
                aVar.x(TokeniserState.ScriptDataEscaped);
            }
        }
    },
    ScriptDataEscapedEndTagOpen { // from class: org.jsoup.parser.TokeniserState.26
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            if (characterReader.A()) {
                aVar.i(false);
                aVar.i.u(characterReader.current());
                aVar.h.append(characterReader.current());
                aVar.a(TokeniserState.ScriptDataEscapedEndTagName);
                return;
            }
            aVar.l("</");
            aVar.x(TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataEscapedEndTagName { // from class: org.jsoup.parser.TokeniserState.27
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            TokeniserState.c(aVar, characterReader, TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataDoubleEscapeStart { // from class: org.jsoup.parser.TokeniserState.28
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            TokeniserState.b(aVar, characterReader, TokeniserState.ScriptDataDoubleEscaped, TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataDoubleEscaped { // from class: org.jsoup.parser.TokeniserState.29
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char current = characterReader.current();
            if (current != 0) {
                if (current != '-') {
                    if (current != '<') {
                        if (current != 65535) {
                            aVar.l(characterReader.consumeToAny('-', '<', 0));
                            return;
                        }
                        aVar.s(this);
                        aVar.x(TokeniserState.Data);
                        return;
                    }
                    aVar.k(current);
                    aVar.a(TokeniserState.ScriptDataDoubleEscapedLessthanSign);
                    return;
                }
                aVar.k(current);
                aVar.a(TokeniserState.ScriptDataDoubleEscapedDash);
                return;
            }
            aVar.u(this);
            characterReader.advance();
            aVar.k((char) 65533);
        }
    },
    ScriptDataDoubleEscapedDash { // from class: org.jsoup.parser.TokeniserState.30
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char d = characterReader.d();
            if (d != 0) {
                if (d != '-') {
                    if (d != '<') {
                        if (d != 65535) {
                            aVar.k(d);
                            aVar.x(TokeniserState.ScriptDataDoubleEscaped);
                            return;
                        }
                        aVar.s(this);
                        aVar.x(TokeniserState.Data);
                        return;
                    }
                    aVar.k(d);
                    aVar.x(TokeniserState.ScriptDataDoubleEscapedLessthanSign);
                    return;
                }
                aVar.k(d);
                aVar.x(TokeniserState.ScriptDataDoubleEscapedDashDash);
                return;
            }
            aVar.u(this);
            aVar.k((char) 65533);
            aVar.x(TokeniserState.ScriptDataDoubleEscaped);
        }
    },
    ScriptDataDoubleEscapedDashDash { // from class: org.jsoup.parser.TokeniserState.31
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char d = characterReader.d();
            if (d != 0) {
                if (d != '-') {
                    if (d != '<') {
                        if (d != '>') {
                            if (d != 65535) {
                                aVar.k(d);
                                aVar.x(TokeniserState.ScriptDataDoubleEscaped);
                                return;
                            }
                            aVar.s(this);
                            aVar.x(TokeniserState.Data);
                            return;
                        }
                        aVar.k(d);
                        aVar.x(TokeniserState.ScriptData);
                        return;
                    }
                    aVar.k(d);
                    aVar.x(TokeniserState.ScriptDataDoubleEscapedLessthanSign);
                    return;
                }
                aVar.k(d);
                return;
            }
            aVar.u(this);
            aVar.k((char) 65533);
            aVar.x(TokeniserState.ScriptDataDoubleEscaped);
        }
    },
    ScriptDataDoubleEscapedLessthanSign { // from class: org.jsoup.parser.TokeniserState.32
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            if (characterReader.w('/')) {
                aVar.k('/');
                aVar.j();
                aVar.a(TokeniserState.ScriptDataDoubleEscapeEnd);
                return;
            }
            aVar.x(TokeniserState.ScriptDataDoubleEscaped);
        }
    },
    ScriptDataDoubleEscapeEnd { // from class: org.jsoup.parser.TokeniserState.33
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            TokeniserState.b(aVar, characterReader, TokeniserState.ScriptDataEscaped, TokeniserState.ScriptDataDoubleEscaped);
        }
    },
    BeforeAttributeName { // from class: org.jsoup.parser.TokeniserState.34
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char d = characterReader.d();
            if (d != 0) {
                if (d != ' ') {
                    if (d != '\"' && d != '\'') {
                        if (d != '/') {
                            if (d != 65535) {
                                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                    switch (d) {
                                        case '<':
                                            characterReader.J();
                                            aVar.u(this);
                                            aVar.r();
                                            aVar.x(TokeniserState.Data);
                                            return;
                                        case '=':
                                            break;
                                        case '>':
                                            aVar.r();
                                            aVar.x(TokeniserState.Data);
                                            return;
                                        default:
                                            aVar.i.E();
                                            characterReader.J();
                                            aVar.x(TokeniserState.AttributeName);
                                            return;
                                    }
                                } else {
                                    return;
                                }
                            } else {
                                aVar.s(this);
                                aVar.x(TokeniserState.Data);
                                return;
                            }
                        } else {
                            aVar.x(TokeniserState.SelfClosingStartTag);
                            return;
                        }
                    }
                    aVar.u(this);
                    aVar.i.E();
                    aVar.i.p(d);
                    aVar.x(TokeniserState.AttributeName);
                    return;
                }
                return;
            }
            characterReader.J();
            aVar.u(this);
            aVar.i.E();
            aVar.x(TokeniserState.AttributeName);
        }
    },
    AttributeName { // from class: org.jsoup.parser.TokeniserState.35
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            aVar.i.q(characterReader.n(TokeniserState.attributeNameCharsSorted));
            char d = characterReader.d();
            if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        if (d != 65535) {
                            switch (d) {
                                case '<':
                                    break;
                                case '=':
                                    aVar.x(TokeniserState.BeforeAttributeValue);
                                    return;
                                case '>':
                                    aVar.r();
                                    aVar.x(TokeniserState.Data);
                                    return;
                                default:
                                    aVar.i.p(d);
                                    return;
                            }
                        } else {
                            aVar.s(this);
                            aVar.x(TokeniserState.Data);
                            return;
                        }
                    } else {
                        aVar.x(TokeniserState.SelfClosingStartTag);
                        return;
                    }
                }
                aVar.u(this);
                aVar.i.p(d);
                return;
            }
            aVar.x(TokeniserState.AfterAttributeName);
        }
    },
    AfterAttributeName { // from class: org.jsoup.parser.TokeniserState.36
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char d = characterReader.d();
            if (d != 0) {
                if (d != ' ') {
                    if (d != '\"' && d != '\'') {
                        if (d != '/') {
                            if (d != 65535) {
                                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                    switch (d) {
                                        case '<':
                                            break;
                                        case '=':
                                            aVar.x(TokeniserState.BeforeAttributeValue);
                                            return;
                                        case '>':
                                            aVar.r();
                                            aVar.x(TokeniserState.Data);
                                            return;
                                        default:
                                            aVar.i.E();
                                            characterReader.J();
                                            aVar.x(TokeniserState.AttributeName);
                                            return;
                                    }
                                } else {
                                    return;
                                }
                            } else {
                                aVar.s(this);
                                aVar.x(TokeniserState.Data);
                                return;
                            }
                        } else {
                            aVar.x(TokeniserState.SelfClosingStartTag);
                            return;
                        }
                    }
                    aVar.u(this);
                    aVar.i.E();
                    aVar.i.p(d);
                    aVar.x(TokeniserState.AttributeName);
                    return;
                }
                return;
            }
            aVar.u(this);
            aVar.i.p((char) 65533);
            aVar.x(TokeniserState.AttributeName);
        }
    },
    BeforeAttributeValue { // from class: org.jsoup.parser.TokeniserState.37
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char d = characterReader.d();
            if (d != 0) {
                if (d != ' ') {
                    if (d != '\"') {
                        if (d != '`') {
                            if (d != 65535) {
                                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                    if (d != '&') {
                                        if (d != '\'') {
                                            switch (d) {
                                                case '<':
                                                case '=':
                                                    break;
                                                case '>':
                                                    aVar.u(this);
                                                    aVar.r();
                                                    aVar.x(TokeniserState.Data);
                                                    return;
                                                default:
                                                    characterReader.J();
                                                    aVar.x(TokeniserState.AttributeValue_unquoted);
                                                    return;
                                            }
                                        } else {
                                            aVar.x(TokeniserState.AttributeValue_singleQuoted);
                                            return;
                                        }
                                    } else {
                                        characterReader.J();
                                        aVar.x(TokeniserState.AttributeValue_unquoted);
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            } else {
                                aVar.s(this);
                                aVar.r();
                                aVar.x(TokeniserState.Data);
                                return;
                            }
                        }
                        aVar.u(this);
                        aVar.i.r(d);
                        aVar.x(TokeniserState.AttributeValue_unquoted);
                        return;
                    }
                    aVar.x(TokeniserState.AttributeValue_doubleQuoted);
                    return;
                }
                return;
            }
            aVar.u(this);
            aVar.i.r((char) 65533);
            aVar.x(TokeniserState.AttributeValue_unquoted);
        }
    },
    AttributeValue_doubleQuoted { // from class: org.jsoup.parser.TokeniserState.38
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            String e = characterReader.e(false);
            if (e.length() > 0) {
                aVar.i.s(e);
            } else {
                aVar.i.H();
            }
            char d = characterReader.d();
            if (d != 0) {
                if (d != '\"') {
                    if (d != '&') {
                        if (d != 65535) {
                            aVar.i.r(d);
                            return;
                        }
                        aVar.s(this);
                        aVar.x(TokeniserState.Data);
                        return;
                    }
                    int[] e2 = aVar.e('\"', true);
                    if (e2 != null) {
                        aVar.i.t(e2);
                        return;
                    } else {
                        aVar.i.r('&');
                        return;
                    }
                }
                aVar.x(TokeniserState.AfterAttributeValue_quoted);
                return;
            }
            aVar.u(this);
            aVar.i.r((char) 65533);
        }
    },
    AttributeValue_singleQuoted { // from class: org.jsoup.parser.TokeniserState.39
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            String e = characterReader.e(true);
            if (e.length() > 0) {
                aVar.i.s(e);
            } else {
                aVar.i.H();
            }
            char d = characterReader.d();
            if (d != 0) {
                if (d != 65535) {
                    if (d != '&') {
                        if (d != '\'') {
                            aVar.i.r(d);
                            return;
                        } else {
                            aVar.x(TokeniserState.AfterAttributeValue_quoted);
                            return;
                        }
                    }
                    int[] e2 = aVar.e('\'', true);
                    if (e2 != null) {
                        aVar.i.t(e2);
                        return;
                    } else {
                        aVar.i.r('&');
                        return;
                    }
                }
                aVar.s(this);
                aVar.x(TokeniserState.Data);
                return;
            }
            aVar.u(this);
            aVar.i.r((char) 65533);
        }
    },
    AttributeValue_unquoted { // from class: org.jsoup.parser.TokeniserState.40
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            String n = characterReader.n(TokeniserState.attributeValueUnquoted);
            if (n.length() > 0) {
                aVar.i.s(n);
            }
            char d = characterReader.d();
            if (d != 0) {
                if (d != ' ') {
                    if (d != '\"' && d != '`') {
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                if (d != '&') {
                                    if (d != '\'') {
                                        switch (d) {
                                            case '<':
                                            case '=':
                                                break;
                                            case '>':
                                                aVar.r();
                                                aVar.x(TokeniserState.Data);
                                                return;
                                            default:
                                                aVar.i.r(d);
                                                return;
                                        }
                                    }
                                } else {
                                    int[] e = aVar.e('>', true);
                                    if (e != null) {
                                        aVar.i.t(e);
                                        return;
                                    } else {
                                        aVar.i.r('&');
                                        return;
                                    }
                                }
                            }
                        } else {
                            aVar.s(this);
                            aVar.x(TokeniserState.Data);
                            return;
                        }
                    }
                    aVar.u(this);
                    aVar.i.r(d);
                    return;
                }
                aVar.x(TokeniserState.BeforeAttributeName);
                return;
            }
            aVar.u(this);
            aVar.i.r((char) 65533);
        }
    },
    AfterAttributeValue_quoted { // from class: org.jsoup.parser.TokeniserState.41
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char d = characterReader.d();
            if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
                if (d != '/') {
                    if (d != '>') {
                        if (d != 65535) {
                            characterReader.J();
                            aVar.u(this);
                            aVar.x(TokeniserState.BeforeAttributeName);
                            return;
                        }
                        aVar.s(this);
                        aVar.x(TokeniserState.Data);
                        return;
                    }
                    aVar.r();
                    aVar.x(TokeniserState.Data);
                    return;
                }
                aVar.x(TokeniserState.SelfClosingStartTag);
                return;
            }
            aVar.x(TokeniserState.BeforeAttributeName);
        }
    },
    SelfClosingStartTag { // from class: org.jsoup.parser.TokeniserState.42
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char d = characterReader.d();
            if (d != '>') {
                if (d != 65535) {
                    characterReader.J();
                    aVar.u(this);
                    aVar.x(TokeniserState.BeforeAttributeName);
                    return;
                }
                aVar.s(this);
                aVar.x(TokeniserState.Data);
                return;
            }
            aVar.i.k = true;
            aVar.r();
            aVar.x(TokeniserState.Data);
        }
    },
    BogusComment { // from class: org.jsoup.parser.TokeniserState.43
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            aVar.n.q(characterReader.consumeTo('>'));
            char current = characterReader.current();
            if (current == '>' || current == 65535) {
                characterReader.d();
                aVar.p();
                aVar.x(TokeniserState.Data);
            }
        }
    },
    MarkupDeclarationOpen { // from class: org.jsoup.parser.TokeniserState.44
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            if (characterReader.u("--")) {
                aVar.g();
                aVar.x(TokeniserState.CommentStart);
            } else if (characterReader.v("DOCTYPE")) {
                aVar.x(TokeniserState.Doctype);
            } else if (characterReader.u("[CDATA[")) {
                aVar.j();
                aVar.x(TokeniserState.CdataSection);
            } else {
                aVar.u(this);
                aVar.f();
                aVar.x(TokeniserState.BogusComment);
            }
        }
    },
    CommentStart { // from class: org.jsoup.parser.TokeniserState.45
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char d = characterReader.d();
            if (d != 0) {
                if (d != '-') {
                    if (d != '>') {
                        if (d != 65535) {
                            characterReader.J();
                            aVar.x(TokeniserState.Comment);
                            return;
                        }
                        aVar.s(this);
                        aVar.p();
                        aVar.x(TokeniserState.Data);
                        return;
                    }
                    aVar.u(this);
                    aVar.p();
                    aVar.x(TokeniserState.Data);
                    return;
                }
                aVar.x(TokeniserState.CommentStartDash);
                return;
            }
            aVar.u(this);
            aVar.n.p((char) 65533);
            aVar.x(TokeniserState.Comment);
        }
    },
    CommentStartDash { // from class: org.jsoup.parser.TokeniserState.46
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char d = characterReader.d();
            if (d != 0) {
                if (d != '-') {
                    if (d != '>') {
                        if (d != 65535) {
                            aVar.n.p(d);
                            aVar.x(TokeniserState.Comment);
                            return;
                        }
                        aVar.s(this);
                        aVar.p();
                        aVar.x(TokeniserState.Data);
                        return;
                    }
                    aVar.u(this);
                    aVar.p();
                    aVar.x(TokeniserState.Data);
                    return;
                }
                aVar.x(TokeniserState.CommentStartDash);
                return;
            }
            aVar.u(this);
            aVar.n.p((char) 65533);
            aVar.x(TokeniserState.Comment);
        }
    },
    Comment { // from class: org.jsoup.parser.TokeniserState.47
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char current = characterReader.current();
            if (current != 0) {
                if (current != '-') {
                    if (current != 65535) {
                        aVar.n.q(characterReader.consumeToAny('-', 0));
                        return;
                    }
                    aVar.s(this);
                    aVar.p();
                    aVar.x(TokeniserState.Data);
                    return;
                }
                aVar.a(TokeniserState.CommentEndDash);
                return;
            }
            aVar.u(this);
            characterReader.advance();
            aVar.n.p((char) 65533);
        }
    },
    CommentEndDash { // from class: org.jsoup.parser.TokeniserState.48
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char d = characterReader.d();
            if (d != 0) {
                if (d != '-') {
                    if (d != 65535) {
                        aVar.n.p('-').p(d);
                        aVar.x(TokeniserState.Comment);
                        return;
                    }
                    aVar.s(this);
                    aVar.p();
                    aVar.x(TokeniserState.Data);
                    return;
                }
                aVar.x(TokeniserState.CommentEnd);
                return;
            }
            aVar.u(this);
            aVar.n.p('-').p((char) 65533);
            aVar.x(TokeniserState.Comment);
        }
    },
    CommentEnd { // from class: org.jsoup.parser.TokeniserState.49
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char d = characterReader.d();
            if (d != 0) {
                if (d != '!') {
                    if (d != '-') {
                        if (d != '>') {
                            if (d != 65535) {
                                aVar.u(this);
                                aVar.n.q("--").p(d);
                                aVar.x(TokeniserState.Comment);
                                return;
                            }
                            aVar.s(this);
                            aVar.p();
                            aVar.x(TokeniserState.Data);
                            return;
                        }
                        aVar.p();
                        aVar.x(TokeniserState.Data);
                        return;
                    }
                    aVar.u(this);
                    aVar.n.p('-');
                    return;
                }
                aVar.u(this);
                aVar.x(TokeniserState.CommentEndBang);
                return;
            }
            aVar.u(this);
            aVar.n.q("--").p((char) 65533);
            aVar.x(TokeniserState.Comment);
        }
    },
    CommentEndBang { // from class: org.jsoup.parser.TokeniserState.50
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char d = characterReader.d();
            if (d != 0) {
                if (d != '-') {
                    if (d != '>') {
                        if (d != 65535) {
                            aVar.n.q("--!").p(d);
                            aVar.x(TokeniserState.Comment);
                            return;
                        }
                        aVar.s(this);
                        aVar.p();
                        aVar.x(TokeniserState.Data);
                        return;
                    }
                    aVar.p();
                    aVar.x(TokeniserState.Data);
                    return;
                }
                aVar.n.q("--!");
                aVar.x(TokeniserState.CommentEndDash);
                return;
            }
            aVar.u(this);
            aVar.n.q("--!").p((char) 65533);
            aVar.x(TokeniserState.Comment);
        }
    },
    Doctype { // from class: org.jsoup.parser.TokeniserState.51
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char d = characterReader.d();
            if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
                if (d != '>') {
                    if (d != 65535) {
                        aVar.u(this);
                        aVar.x(TokeniserState.BeforeDoctypeName);
                        return;
                    }
                    aVar.s(this);
                }
                aVar.u(this);
                aVar.h();
                aVar.m.f = true;
                aVar.q();
                aVar.x(TokeniserState.Data);
                return;
            }
            aVar.x(TokeniserState.BeforeDoctypeName);
        }
    },
    BeforeDoctypeName { // from class: org.jsoup.parser.TokeniserState.52
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            if (characterReader.A()) {
                aVar.h();
                aVar.x(TokeniserState.DoctypeName);
                return;
            }
            char d = characterReader.d();
            if (d != 0) {
                if (d != ' ') {
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            aVar.h();
                            aVar.m.b.append(d);
                            aVar.x(TokeniserState.DoctypeName);
                            return;
                        }
                        return;
                    }
                    aVar.s(this);
                    aVar.h();
                    aVar.m.f = true;
                    aVar.q();
                    aVar.x(TokeniserState.Data);
                    return;
                }
                return;
            }
            aVar.u(this);
            aVar.h();
            aVar.m.b.append((char) 65533);
            aVar.x(TokeniserState.DoctypeName);
        }
    },
    DoctypeName { // from class: org.jsoup.parser.TokeniserState.53
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            if (characterReader.D()) {
                aVar.m.b.append(characterReader.i());
                return;
            }
            char d = characterReader.d();
            if (d != 0) {
                if (d != ' ') {
                    if (d != '>') {
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                aVar.m.b.append(d);
                                return;
                            }
                        } else {
                            aVar.s(this);
                            aVar.m.f = true;
                            aVar.q();
                            aVar.x(TokeniserState.Data);
                            return;
                        }
                    } else {
                        aVar.q();
                        aVar.x(TokeniserState.Data);
                        return;
                    }
                }
                aVar.x(TokeniserState.AfterDoctypeName);
                return;
            }
            aVar.u(this);
            aVar.m.b.append((char) 65533);
        }
    },
    AfterDoctypeName { // from class: org.jsoup.parser.TokeniserState.54
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            if (characterReader.isEmpty()) {
                aVar.s(this);
                aVar.m.f = true;
                aVar.q();
                aVar.x(TokeniserState.Data);
            } else if (characterReader.y('\t', '\n', '\r', '\f', ' ')) {
                characterReader.advance();
            } else if (characterReader.w('>')) {
                aVar.q();
                aVar.a(TokeniserState.Data);
            } else if (characterReader.v("PUBLIC")) {
                aVar.m.c = "PUBLIC";
                aVar.x(TokeniserState.AfterDoctypePublicKeyword);
            } else if (characterReader.v(DocumentType.SYSTEM_KEY)) {
                aVar.m.c = DocumentType.SYSTEM_KEY;
                aVar.x(TokeniserState.AfterDoctypeSystemKeyword);
            } else {
                aVar.u(this);
                aVar.m.f = true;
                aVar.a(TokeniserState.BogusDoctype);
            }
        }
    },
    AfterDoctypePublicKeyword { // from class: org.jsoup.parser.TokeniserState.55
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char d = characterReader.d();
            if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
                if (d != '\"') {
                    if (d != '\'') {
                        if (d != '>') {
                            if (d != 65535) {
                                aVar.u(this);
                                aVar.m.f = true;
                                aVar.x(TokeniserState.BogusDoctype);
                                return;
                            }
                            aVar.s(this);
                            aVar.m.f = true;
                            aVar.q();
                            aVar.x(TokeniserState.Data);
                            return;
                        }
                        aVar.u(this);
                        aVar.m.f = true;
                        aVar.q();
                        aVar.x(TokeniserState.Data);
                        return;
                    }
                    aVar.u(this);
                    aVar.x(TokeniserState.DoctypePublicIdentifier_singleQuoted);
                    return;
                }
                aVar.u(this);
                aVar.x(TokeniserState.DoctypePublicIdentifier_doubleQuoted);
                return;
            }
            aVar.x(TokeniserState.BeforeDoctypePublicIdentifier);
        }
    },
    BeforeDoctypePublicIdentifier { // from class: org.jsoup.parser.TokeniserState.56
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char d = characterReader.d();
            if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
                if (d != '\"') {
                    if (d != '\'') {
                        if (d != '>') {
                            if (d != 65535) {
                                aVar.u(this);
                                aVar.m.f = true;
                                aVar.x(TokeniserState.BogusDoctype);
                                return;
                            }
                            aVar.s(this);
                            aVar.m.f = true;
                            aVar.q();
                            aVar.x(TokeniserState.Data);
                            return;
                        }
                        aVar.u(this);
                        aVar.m.f = true;
                        aVar.q();
                        aVar.x(TokeniserState.Data);
                        return;
                    }
                    aVar.x(TokeniserState.DoctypePublicIdentifier_singleQuoted);
                    return;
                }
                aVar.x(TokeniserState.DoctypePublicIdentifier_doubleQuoted);
            }
        }
    },
    DoctypePublicIdentifier_doubleQuoted { // from class: org.jsoup.parser.TokeniserState.57
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char d = characterReader.d();
            if (d != 0) {
                if (d != '\"') {
                    if (d != '>') {
                        if (d != 65535) {
                            aVar.m.d.append(d);
                            return;
                        }
                        aVar.s(this);
                        aVar.m.f = true;
                        aVar.q();
                        aVar.x(TokeniserState.Data);
                        return;
                    }
                    aVar.u(this);
                    aVar.m.f = true;
                    aVar.q();
                    aVar.x(TokeniserState.Data);
                    return;
                }
                aVar.x(TokeniserState.AfterDoctypePublicIdentifier);
                return;
            }
            aVar.u(this);
            aVar.m.d.append((char) 65533);
        }
    },
    DoctypePublicIdentifier_singleQuoted { // from class: org.jsoup.parser.TokeniserState.58
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char d = characterReader.d();
            if (d != 0) {
                if (d != '\'') {
                    if (d != '>') {
                        if (d != 65535) {
                            aVar.m.d.append(d);
                            return;
                        }
                        aVar.s(this);
                        aVar.m.f = true;
                        aVar.q();
                        aVar.x(TokeniserState.Data);
                        return;
                    }
                    aVar.u(this);
                    aVar.m.f = true;
                    aVar.q();
                    aVar.x(TokeniserState.Data);
                    return;
                }
                aVar.x(TokeniserState.AfterDoctypePublicIdentifier);
                return;
            }
            aVar.u(this);
            aVar.m.d.append((char) 65533);
        }
    },
    AfterDoctypePublicIdentifier { // from class: org.jsoup.parser.TokeniserState.59
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char d = characterReader.d();
            if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
                if (d != '\"') {
                    if (d != '\'') {
                        if (d != '>') {
                            if (d != 65535) {
                                aVar.u(this);
                                aVar.m.f = true;
                                aVar.x(TokeniserState.BogusDoctype);
                                return;
                            }
                            aVar.s(this);
                            aVar.m.f = true;
                            aVar.q();
                            aVar.x(TokeniserState.Data);
                            return;
                        }
                        aVar.q();
                        aVar.x(TokeniserState.Data);
                        return;
                    }
                    aVar.u(this);
                    aVar.x(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
                    return;
                }
                aVar.u(this);
                aVar.x(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
                return;
            }
            aVar.x(TokeniserState.BetweenDoctypePublicAndSystemIdentifiers);
        }
    },
    BetweenDoctypePublicAndSystemIdentifiers { // from class: org.jsoup.parser.TokeniserState.60
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char d = characterReader.d();
            if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
                if (d != '\"') {
                    if (d != '\'') {
                        if (d != '>') {
                            if (d != 65535) {
                                aVar.u(this);
                                aVar.m.f = true;
                                aVar.x(TokeniserState.BogusDoctype);
                                return;
                            }
                            aVar.s(this);
                            aVar.m.f = true;
                            aVar.q();
                            aVar.x(TokeniserState.Data);
                            return;
                        }
                        aVar.q();
                        aVar.x(TokeniserState.Data);
                        return;
                    }
                    aVar.u(this);
                    aVar.x(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
                    return;
                }
                aVar.u(this);
                aVar.x(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
            }
        }
    },
    AfterDoctypeSystemKeyword { // from class: org.jsoup.parser.TokeniserState.61
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char d = characterReader.d();
            if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
                if (d != '\"') {
                    if (d != '\'') {
                        if (d != '>') {
                            if (d != 65535) {
                                aVar.u(this);
                                aVar.m.f = true;
                                aVar.q();
                                return;
                            }
                            aVar.s(this);
                            aVar.m.f = true;
                            aVar.q();
                            aVar.x(TokeniserState.Data);
                            return;
                        }
                        aVar.u(this);
                        aVar.m.f = true;
                        aVar.q();
                        aVar.x(TokeniserState.Data);
                        return;
                    }
                    aVar.u(this);
                    aVar.x(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
                    return;
                }
                aVar.u(this);
                aVar.x(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
                return;
            }
            aVar.x(TokeniserState.BeforeDoctypeSystemIdentifier);
        }
    },
    BeforeDoctypeSystemIdentifier { // from class: org.jsoup.parser.TokeniserState.62
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char d = characterReader.d();
            if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
                if (d != '\"') {
                    if (d != '\'') {
                        if (d != '>') {
                            if (d != 65535) {
                                aVar.u(this);
                                aVar.m.f = true;
                                aVar.x(TokeniserState.BogusDoctype);
                                return;
                            }
                            aVar.s(this);
                            aVar.m.f = true;
                            aVar.q();
                            aVar.x(TokeniserState.Data);
                            return;
                        }
                        aVar.u(this);
                        aVar.m.f = true;
                        aVar.q();
                        aVar.x(TokeniserState.Data);
                        return;
                    }
                    aVar.x(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
                    return;
                }
                aVar.x(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
            }
        }
    },
    DoctypeSystemIdentifier_doubleQuoted { // from class: org.jsoup.parser.TokeniserState.63
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char d = characterReader.d();
            if (d != 0) {
                if (d != '\"') {
                    if (d != '>') {
                        if (d != 65535) {
                            aVar.m.e.append(d);
                            return;
                        }
                        aVar.s(this);
                        aVar.m.f = true;
                        aVar.q();
                        aVar.x(TokeniserState.Data);
                        return;
                    }
                    aVar.u(this);
                    aVar.m.f = true;
                    aVar.q();
                    aVar.x(TokeniserState.Data);
                    return;
                }
                aVar.x(TokeniserState.AfterDoctypeSystemIdentifier);
                return;
            }
            aVar.u(this);
            aVar.m.e.append((char) 65533);
        }
    },
    DoctypeSystemIdentifier_singleQuoted { // from class: org.jsoup.parser.TokeniserState.64
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char d = characterReader.d();
            if (d != 0) {
                if (d != '\'') {
                    if (d != '>') {
                        if (d != 65535) {
                            aVar.m.e.append(d);
                            return;
                        }
                        aVar.s(this);
                        aVar.m.f = true;
                        aVar.q();
                        aVar.x(TokeniserState.Data);
                        return;
                    }
                    aVar.u(this);
                    aVar.m.f = true;
                    aVar.q();
                    aVar.x(TokeniserState.Data);
                    return;
                }
                aVar.x(TokeniserState.AfterDoctypeSystemIdentifier);
                return;
            }
            aVar.u(this);
            aVar.m.e.append((char) 65533);
        }
    },
    AfterDoctypeSystemIdentifier { // from class: org.jsoup.parser.TokeniserState.65
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char d = characterReader.d();
            if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
                if (d != '>') {
                    if (d != 65535) {
                        aVar.u(this);
                        aVar.x(TokeniserState.BogusDoctype);
                        return;
                    }
                    aVar.s(this);
                    aVar.m.f = true;
                    aVar.q();
                    aVar.x(TokeniserState.Data);
                    return;
                }
                aVar.q();
                aVar.x(TokeniserState.Data);
            }
        }
    },
    BogusDoctype { // from class: org.jsoup.parser.TokeniserState.66
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            char d = characterReader.d();
            if (d != '>') {
                if (d == 65535) {
                    aVar.q();
                    aVar.x(TokeniserState.Data);
                    return;
                }
                return;
            }
            aVar.q();
            aVar.x(TokeniserState.Data);
        }
    },
    CdataSection { // from class: org.jsoup.parser.TokeniserState.67
        @Override // org.jsoup.parser.TokeniserState
        public void read(a aVar, CharacterReader characterReader) {
            aVar.h.append(characterReader.m("]]>"));
            if (characterReader.u("]]>") || characterReader.isEmpty()) {
                aVar.n(new Token.b(aVar.h.toString()));
                aVar.x(TokeniserState.Data);
            }
        }
    };
    
    static final char nullChar = 0;
    static final char[] attributeNameCharsSorted = {'\t', '\n', '\f', '\r', ' ', '\"', '\'', '/', '<', '=', '>'};
    static final char[] attributeValueUnquoted = {0, '\t', '\n', '\f', '\r', ' ', '\"', '&', '\'', '<', '=', '>', '`'};
    public static final String a = String.valueOf((char) 65533);

    public static void b(a aVar, CharacterReader characterReader, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        if (characterReader.D()) {
            String i = characterReader.i();
            aVar.h.append(i);
            aVar.l(i);
            return;
        }
        char d = characterReader.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ' && d != '/' && d != '>') {
            characterReader.J();
            aVar.x(tokeniserState2);
            return;
        }
        if (aVar.h.toString().equals("script")) {
            aVar.x(tokeniserState);
        } else {
            aVar.x(tokeniserState2);
        }
        aVar.k(d);
    }

    public static void c(a aVar, CharacterReader characterReader, TokeniserState tokeniserState) {
        if (characterReader.D()) {
            String i = characterReader.i();
            aVar.i.v(i);
            aVar.h.append(i);
            return;
        }
        if (aVar.v() && !characterReader.isEmpty()) {
            char d = characterReader.d();
            if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
                if (d != '/') {
                    if (d != '>') {
                        aVar.h.append(d);
                    } else {
                        aVar.r();
                        aVar.x(Data);
                        return;
                    }
                } else {
                    aVar.x(SelfClosingStartTag);
                    return;
                }
            } else {
                aVar.x(BeforeAttributeName);
                return;
            }
        }
        aVar.l("</");
        aVar.m(aVar.h);
        aVar.x(tokeniserState);
    }

    public static void d(a aVar, TokeniserState tokeniserState) {
        int[] e = aVar.e(null, false);
        if (e == null) {
            aVar.k('&');
        } else {
            aVar.o(e);
        }
        aVar.x(tokeniserState);
    }

    public static void f(a aVar, CharacterReader characterReader, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        if (characterReader.A()) {
            aVar.i(false);
            aVar.x(tokeniserState);
            return;
        }
        aVar.l("</");
        aVar.x(tokeniserState2);
    }

    public static void g(a aVar, CharacterReader characterReader, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        char current = characterReader.current();
        if (current != 0) {
            if (current != '<') {
                if (current != 65535) {
                    aVar.l(characterReader.k());
                    return;
                } else {
                    aVar.n(new Token.f());
                    return;
                }
            }
            aVar.a(tokeniserState2);
            return;
        }
        aVar.u(tokeniserState);
        characterReader.advance();
        aVar.k((char) 65533);
    }

    public abstract void read(a aVar, CharacterReader characterReader);
}
