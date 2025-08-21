package org.mozilla.javascript;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.extractor.pluginlib.models.Format;
import io.intercom.android.sdk.models.carousel.ActionType;
import java.text.Collator;
import java.text.Normalizer;
import java.util.Locale;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.TopLevel;
import org.mozilla.javascript.regexp.NativeRegExp;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public final class NativeString extends IdScriptableObject {
    private static final int ConstructorId_charAt = -5;
    private static final int ConstructorId_charCodeAt = -6;
    private static final int ConstructorId_concat = -14;
    private static final int ConstructorId_equalsIgnoreCase = -30;
    private static final int ConstructorId_fromCharCode = -1;
    private static final int ConstructorId_fromCodePoint = -2;
    private static final int ConstructorId_indexOf = -7;
    private static final int ConstructorId_lastIndexOf = -8;
    private static final int ConstructorId_localeCompare = -34;
    private static final int ConstructorId_match = -31;
    private static final int ConstructorId_replace = -33;
    private static final int ConstructorId_search = -32;
    private static final int ConstructorId_slice = -15;
    private static final int ConstructorId_split = -9;
    private static final int ConstructorId_substr = -13;
    private static final int ConstructorId_substring = -10;
    private static final int ConstructorId_toLocaleLowerCase = -35;
    private static final int ConstructorId_toLowerCase = -11;
    private static final int ConstructorId_toUpperCase = -12;
    private static final int Id_anchor = 28;
    private static final int Id_big = 21;
    private static final int Id_blink = 22;
    private static final int Id_bold = 16;
    private static final int Id_charAt = 5;
    private static final int Id_charCodeAt = 6;
    private static final int Id_codePointAt = 45;
    private static final int Id_concat = 14;
    private static final int Id_constructor = 1;
    private static final int Id_endsWith = 42;
    private static final int Id_equals = 29;
    private static final int Id_equalsIgnoreCase = 30;
    private static final int Id_fixed = 18;
    private static final int Id_fontcolor = 26;
    private static final int Id_fontsize = 25;
    private static final int Id_includes = 40;
    private static final int Id_indexOf = 7;
    private static final int Id_italics = 17;
    private static final int Id_lastIndexOf = 8;
    private static final int Id_length = 1;
    private static final int Id_link = 27;
    private static final int Id_localeCompare = 34;
    private static final int Id_match = 31;
    private static final int Id_normalize = 43;
    private static final int Id_padEnd = 47;
    private static final int Id_padStart = 46;
    private static final int Id_repeat = 44;
    private static final int Id_replace = 33;
    private static final int Id_search = 32;
    private static final int Id_slice = 15;
    private static final int Id_small = 20;
    private static final int Id_split = 9;
    private static final int Id_startsWith = 41;
    private static final int Id_strike = 19;
    private static final int Id_sub = 24;
    private static final int Id_substr = 13;
    private static final int Id_substring = 10;
    private static final int Id_sup = 23;
    private static final int Id_toLocaleLowerCase = 35;
    private static final int Id_toLocaleUpperCase = 36;
    private static final int Id_toLowerCase = 11;
    private static final int Id_toSource = 3;
    private static final int Id_toString = 2;
    private static final int Id_toUpperCase = 12;
    private static final int Id_trim = 37;
    private static final int Id_trimEnd = 50;
    private static final int Id_trimLeft = 38;
    private static final int Id_trimRight = 39;
    private static final int Id_trimStart = 49;
    private static final int Id_valueOf = 4;
    private static final int MAX_INSTANCE_ID = 1;
    private static final int MAX_PROTOTYPE_ID = 50;
    private static final Object STRING_TAG = "String";
    private static final int SymbolId_iterator = 48;
    private static final long serialVersionUID = 920268368584188687L;
    private CharSequence string;

    public NativeString(CharSequence charSequence) {
        this.string = charSequence;
    }

    private ScriptableObject defaultIndexPropertyDescriptor(Object obj) {
        Scriptable parentScope = getParentScope();
        if (parentScope == null) {
            parentScope = this;
        }
        NativeObject nativeObject = new NativeObject();
        ScriptRuntime.setBuiltinProtoAndParent(nativeObject, parentScope, TopLevel.Builtins.Object);
        nativeObject.defineProperty("value", obj, 0);
        Boolean bool = Boolean.FALSE;
        nativeObject.defineProperty("writable", bool, 0);
        nativeObject.defineProperty("enumerable", Boolean.TRUE, 0);
        nativeObject.defineProperty("configurable", bool, 0);
        return nativeObject;
    }

    public static void init(Scriptable scriptable, boolean z) {
        new NativeString("").exportAsJSClass(50, scriptable, z);
    }

    private static String js_concat(String str, Object[] objArr) {
        int length = objArr.length;
        if (length == 0) {
            return str;
        }
        if (length == 1) {
            return str.concat(ScriptRuntime.toString(objArr[0]));
        }
        int length2 = str.length();
        String[] strArr = new String[length];
        for (int i = 0; i != length; i++) {
            String scriptRuntime = ScriptRuntime.toString(objArr[i]);
            strArr[i] = scriptRuntime;
            length2 += scriptRuntime.length();
        }
        StringBuilder sb = new StringBuilder(length2);
        sb.append(str);
        for (int i2 = 0; i2 != length; i2++) {
            sb.append(strArr[i2]);
        }
        return sb.toString();
    }

    private static int js_indexOf(int i, String str, Object[] objArr) {
        int length;
        String scriptRuntime = ScriptRuntime.toString(objArr, 0);
        double integer = ScriptRuntime.toInteger(objArr, 1);
        if (i != 41 && i != 42 && scriptRuntime.length() == 0) {
            if (integer > str.length()) {
                return str.length();
            }
            return (int) integer;
        } else if (i != 41 && i != 42 && integer > str.length()) {
            return -1;
        } else {
            if (integer < 0.0d) {
                integer = 0.0d;
            } else {
                if (integer > str.length()) {
                    length = str.length();
                } else if (i == 42 && (Double.isNaN(integer) || integer > str.length())) {
                    length = str.length();
                }
                integer = length;
            }
            if (42 == i) {
                if (objArr.length == 0 || objArr.length == 1 || (objArr.length == 2 && objArr[1] == Undefined.instance)) {
                    integer = str.length();
                }
                if (str.substring(0, (int) integer).endsWith(scriptRuntime)) {
                    return 0;
                }
                return -1;
            } else if (i == 41) {
                if (str.startsWith(scriptRuntime, (int) integer)) {
                    return 0;
                }
                return -1;
            } else {
                return str.indexOf(scriptRuntime, (int) integer);
            }
        }
    }

    private static int js_lastIndexOf(String str, Object[] objArr) {
        String scriptRuntime = ScriptRuntime.toString(objArr, 0);
        double number = ScriptRuntime.toNumber(objArr, 1);
        if (!Double.isNaN(number) && number <= str.length()) {
            if (number < 0.0d) {
                number = 0.0d;
            }
        } else {
            number = str.length();
        }
        return str.lastIndexOf(scriptRuntime, (int) number);
    }

    private static String js_pad(Context context, Scriptable scriptable, IdFunctionObject idFunctionObject, Object[] objArr, boolean z) {
        String str;
        String scriptRuntime = ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(context, scriptable, idFunctionObject));
        long length = ScriptRuntime.toLength(objArr, 0);
        if (length <= scriptRuntime.length()) {
            return scriptRuntime;
        }
        if (objArr.length >= 2 && !Undefined.isUndefined(objArr[1])) {
            str = ScriptRuntime.toString(objArr[1]);
            if (str.length() < 1) {
                return scriptRuntime;
            }
        } else {
            str = " ";
        }
        int length2 = (int) (length - scriptRuntime.length());
        StringBuilder sb = new StringBuilder();
        do {
            sb.append(str);
        } while (sb.length() < length2);
        sb.setLength(length2);
        if (z) {
            sb.append(scriptRuntime);
            return sb.toString();
        }
        return sb.insert(0, scriptRuntime).toString();
    }

    private static String js_repeat(Context context, Scriptable scriptable, IdFunctionObject idFunctionObject, Object[] objArr) {
        String scriptRuntime = ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(context, scriptable, idFunctionObject));
        double integer = ScriptRuntime.toInteger(objArr, 0);
        if (integer >= 0.0d && integer != Double.POSITIVE_INFINITY) {
            if (integer != 0.0d && scriptRuntime.length() != 0) {
                long length = scriptRuntime.length() * ((long) integer);
                if (integer <= 2.147483647E9d && length <= 2147483647L) {
                    StringBuilder sb = new StringBuilder((int) length);
                    sb.append(scriptRuntime);
                    int i = (int) integer;
                    int i2 = 1;
                    while (i2 <= i / 2) {
                        sb.append((CharSequence) sb);
                        i2 *= 2;
                    }
                    if (i2 < i) {
                        sb.append(sb.substring(0, scriptRuntime.length() * (i - i2)));
                    }
                    return sb.toString();
                }
                throw ScriptRuntime.rangeError("Invalid size or count value");
            }
            return "";
        }
        throw ScriptRuntime.rangeError("Invalid count value");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003c, code lost:
        if (r6 < 0.0d) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003f, code lost:
        r1 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0044, code lost:
        if (r6 > r1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0048, code lost:
        if (r1 >= r4) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x004a, code lost:
        r1 = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.CharSequence js_slice(java.lang.CharSequence r10, java.lang.Object[] r11) {
        /*
            int r0 = r11.length
            r1 = 0
            r3 = 1
            if (r0 >= r3) goto L8
            r4 = r1
            goto Lf
        L8:
            r0 = 0
            r0 = r11[r0]
            double r4 = org.mozilla.javascript.ScriptRuntime.toInteger(r0)
        Lf:
            int r0 = r10.length()
            int r6 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r6 >= 0) goto L1f
            double r6 = (double) r0
            double r4 = r4 + r6
            int r6 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r6 >= 0) goto L25
            r4 = r1
            goto L25
        L1f:
            double r6 = (double) r0
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 <= 0) goto L25
            r4 = r6
        L25:
            int r6 = r11.length
            r7 = 2
            if (r6 < r7) goto L4c
            r11 = r11[r3]
            java.lang.Object r3 = org.mozilla.javascript.Undefined.instance
            if (r11 != r3) goto L30
            goto L4c
        L30:
            double r6 = org.mozilla.javascript.ScriptRuntime.toInteger(r11)
            int r11 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r11 >= 0) goto L41
            double r8 = (double) r0
            double r6 = r6 + r8
            int r11 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r11 >= 0) goto L3f
            goto L46
        L3f:
            r1 = r6
            goto L46
        L41:
            double r1 = (double) r0
            int r11 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r11 <= 0) goto L3f
        L46:
            int r11 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r11 >= 0) goto L4d
            r1 = r4
            goto L4d
        L4c:
            double r1 = (double) r0
        L4d:
            int r11 = (int) r4
            int r0 = (int) r1
            java.lang.CharSequence r10 = r10.subSequence(r11, r0)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.NativeString.js_slice(java.lang.CharSequence, java.lang.Object[]):java.lang.CharSequence");
    }

    private static CharSequence js_substr(CharSequence charSequence, Object[] objArr) {
        if (objArr.length < 1) {
            return charSequence;
        }
        double integer = ScriptRuntime.toInteger(objArr[0]);
        int length = charSequence.length();
        double d = 0.0d;
        if (integer < 0.0d) {
            integer += length;
            if (integer < 0.0d) {
                integer = 0.0d;
            }
        } else {
            double d2 = length;
            if (integer > d2) {
                integer = d2;
            }
        }
        double d3 = length;
        if (objArr.length > 1) {
            Object obj = objArr[1];
            if (!Undefined.isUndefined(obj)) {
                double integer2 = ScriptRuntime.toInteger(obj);
                if (integer2 >= 0.0d) {
                    d = integer2;
                }
                double d4 = d + integer;
                if (d4 <= d3) {
                    d3 = d4;
                }
            }
        }
        return charSequence.subSequence((int) integer, (int) d3);
    }

    private static CharSequence js_substring(Context context, CharSequence charSequence, Object[] objArr) {
        Object obj;
        int length = charSequence.length();
        double integer = ScriptRuntime.toInteger(objArr, 0);
        double d = 0.0d;
        if (integer < 0.0d) {
            integer = 0.0d;
        } else {
            double d2 = length;
            if (integer > d2) {
                integer = d2;
            }
        }
        if (objArr.length > 1 && (obj = objArr[1]) != Undefined.instance) {
            double integer2 = ScriptRuntime.toInteger(obj);
            if (integer2 >= 0.0d) {
                d = length;
                if (integer2 <= d) {
                    d = integer2;
                }
            }
            if (d < integer) {
                if (context.getLanguageVersion() != 120) {
                    double d3 = integer;
                    integer = d;
                    d = d3;
                } else {
                    d = integer;
                }
            }
        } else {
            d = length;
        }
        return charSequence.subSequence((int) integer, (int) d);
    }

    private static NativeString realThis(Scriptable scriptable, IdFunctionObject idFunctionObject) {
        if (scriptable instanceof NativeString) {
            return (NativeString) scriptable;
        }
        throw IdScriptableObject.incompatibleCallError(idFunctionObject);
    }

    private static String tagify(Scriptable scriptable, String str, String str2, Object[] objArr) {
        String scriptRuntime = ScriptRuntime.toString(scriptable);
        StringBuilder sb = new StringBuilder();
        sb.append('<');
        sb.append(str);
        if (str2 != null) {
            sb.append(' ');
            sb.append(str2);
            sb.append("=\"");
            sb.append(ScriptRuntime.toString(objArr, 0));
            sb.append('\"');
        }
        sb.append('>');
        sb.append(scriptRuntime);
        sb.append("</");
        sb.append(str);
        sb.append('>');
        return sb.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // org.mozilla.javascript.IdScriptableObject, org.mozilla.javascript.IdFunctionCall
    public Object execIdCall(IdFunctionObject idFunctionObject, Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        boolean equalsIgnoreCase;
        if (!idFunctionObject.hasTag(STRING_TAG)) {
            return super.execIdCall(idFunctionObject, context, scriptable, scriptable2, objArr);
        }
        int methodId = idFunctionObject.methodId();
        Scriptable scriptable3 = scriptable2;
        Object[] objArr2 = objArr;
        while (true) {
            CharSequence charSequence = "";
            int i = 0;
            if (methodId == -2) {
                int length = objArr2.length;
                if (length < 1) {
                    return "";
                }
                int[] iArr = new int[length];
                for (int i2 = 0; i2 != length; i2++) {
                    Object obj = objArr2[i2];
                    int int32 = ScriptRuntime.toInt32(obj);
                    if (!ScriptRuntime.eqNumber(ScriptRuntime.toNumber(obj), Integer.valueOf(int32)) || !Character.isValidCodePoint(int32)) {
                        throw ScriptRuntime.rangeError("Invalid code point " + ScriptRuntime.toString(obj));
                    }
                    iArr[i2] = int32;
                }
                return new String(iArr, 0, length);
            } else if (methodId != -1) {
                switch (methodId) {
                    case ConstructorId_toLocaleLowerCase /* -35 */:
                    case ConstructorId_localeCompare /* -34 */:
                    case ConstructorId_replace /* -33 */:
                    case ConstructorId_search /* -32 */:
                    case ConstructorId_match /* -31 */:
                    case ConstructorId_equalsIgnoreCase /* -30 */:
                        break;
                    default:
                        switch (methodId) {
                            case ConstructorId_slice /* -15 */:
                            case ConstructorId_concat /* -14 */:
                            case ConstructorId_substr /* -13 */:
                            case -12:
                            case -11:
                            case -10:
                            case -9:
                            case -8:
                            case -7:
                            case -6:
                            case -5:
                                break;
                            default:
                                int i3 = 3;
                                switch (methodId) {
                                    case 1:
                                        if (objArr2.length != 0) {
                                            if (ScriptRuntime.isSymbol(objArr2[0]) && scriptable3 != null) {
                                                charSequence = objArr2[0].toString();
                                            } else {
                                                charSequence = ScriptRuntime.toCharSequence(objArr2[0]);
                                            }
                                        }
                                        if (scriptable3 == null) {
                                            return new NativeString(charSequence);
                                        }
                                        return charSequence instanceof String ? charSequence : charSequence.toString();
                                    case 2:
                                    case 4:
                                        CharSequence charSequence2 = realThis(scriptable3, idFunctionObject).string;
                                        return charSequence2 instanceof String ? charSequence2 : charSequence2.toString();
                                    case 3:
                                        CharSequence charSequence3 = realThis(scriptable3, idFunctionObject).string;
                                        return "(new String(\"" + ScriptRuntime.escapeString(charSequence3.toString()) + "\"))";
                                    case 5:
                                    case 6:
                                        CharSequence charSequence4 = ScriptRuntime.toCharSequence(ScriptRuntimeES6.requireObjectCoercible(context, scriptable3, idFunctionObject));
                                        double integer = ScriptRuntime.toInteger(objArr2, 0);
                                        if (integer < 0.0d || integer >= charSequence4.length()) {
                                            if (methodId == 5) {
                                                return "";
                                            }
                                            return ScriptRuntime.NaNobj;
                                        }
                                        char charAt = charSequence4.charAt((int) integer);
                                        if (methodId == 5) {
                                            return String.valueOf(charAt);
                                        }
                                        return ScriptRuntime.wrapInt(charAt);
                                    case 7:
                                        return ScriptRuntime.wrapInt(js_indexOf(7, ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(context, scriptable3, idFunctionObject)), objArr2));
                                    case 8:
                                        return ScriptRuntime.wrapInt(js_lastIndexOf(ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(context, scriptable3, idFunctionObject)), objArr2));
                                    case 9:
                                        return ScriptRuntime.checkRegExpProxy(context).js_split(context, scriptable, ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(context, scriptable3, idFunctionObject)), objArr2);
                                    case 10:
                                        return js_substring(context, ScriptRuntime.toCharSequence(ScriptRuntimeES6.requireObjectCoercible(context, scriptable3, idFunctionObject)), objArr2);
                                    case 11:
                                        return ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(context, scriptable3, idFunctionObject)).toLowerCase(Locale.ROOT);
                                    case 12:
                                        return ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(context, scriptable3, idFunctionObject)).toUpperCase(Locale.ROOT);
                                    case 13:
                                        return js_substr(ScriptRuntime.toCharSequence(ScriptRuntimeES6.requireObjectCoercible(context, scriptable3, idFunctionObject)), objArr2);
                                    case 14:
                                        return js_concat(ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(context, scriptable3, idFunctionObject)), objArr2);
                                    case 15:
                                        return js_slice(ScriptRuntime.toCharSequence(ScriptRuntimeES6.requireObjectCoercible(context, scriptable3, idFunctionObject)), objArr2);
                                    case 16:
                                        return tagify(scriptable3, "b", null, null);
                                    case 17:
                                        return tagify(scriptable3, "i", null, null);
                                    case 18:
                                        return tagify(scriptable3, TtmlNode.TAG_TT, null, null);
                                    case 19:
                                        return tagify(scriptable3, "strike", null, null);
                                    case 20:
                                        return tagify(scriptable3, "small", null, null);
                                    case 21:
                                        return tagify(scriptable3, "big", null, null);
                                    case 22:
                                        return tagify(scriptable3, "blink", null, null);
                                    case 23:
                                        return tagify(scriptable3, "sup", null, null);
                                    case 24:
                                        return tagify(scriptable3, "sub", null, null);
                                    case 25:
                                        return tagify(scriptable3, "font", Format.Fields.SIZE, objArr2);
                                    case 26:
                                        return tagify(scriptable3, "font", TtmlNode.ATTR_TTS_COLOR, objArr2);
                                    case 27:
                                        return tagify(scriptable3, "a", "href", objArr2);
                                    case 28:
                                        return tagify(scriptable3, "a", "name", objArr2);
                                    case 29:
                                    case 30:
                                        String scriptRuntime = ScriptRuntime.toString(scriptable3);
                                        String scriptRuntime2 = ScriptRuntime.toString(objArr2, 0);
                                        if (methodId == 29) {
                                            equalsIgnoreCase = scriptRuntime.equals(scriptRuntime2);
                                        } else {
                                            equalsIgnoreCase = scriptRuntime.equalsIgnoreCase(scriptRuntime2);
                                        }
                                        return ScriptRuntime.wrapBoolean(equalsIgnoreCase);
                                    case 31:
                                    case 32:
                                    case 33:
                                        if (methodId == 31) {
                                            i3 = 1;
                                        } else if (methodId != 32) {
                                            i3 = 2;
                                        }
                                        ScriptRuntimeES6.requireObjectCoercible(context, scriptable3, idFunctionObject);
                                        return ScriptRuntime.checkRegExpProxy(context).action(context, scriptable, scriptable3, objArr2, i3);
                                    case 34:
                                        String scriptRuntime3 = ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(context, scriptable3, idFunctionObject));
                                        Collator collator = Collator.getInstance(context.getLocale());
                                        collator.setStrength(3);
                                        collator.setDecomposition(1);
                                        return ScriptRuntime.wrapNumber(collator.compare(scriptRuntime3, ScriptRuntime.toString(objArr2, 0)));
                                    case 35:
                                        return ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(context, scriptable3, idFunctionObject)).toLowerCase(context.getLocale());
                                    case 36:
                                        return ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(context, scriptable3, idFunctionObject)).toUpperCase(context.getLocale());
                                    case 37:
                                        String scriptRuntime4 = ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(context, scriptable3, idFunctionObject));
                                        char[] charArray = scriptRuntime4.toCharArray();
                                        while (i < charArray.length && ScriptRuntime.isJSWhitespaceOrLineTerminator(charArray[i])) {
                                            i++;
                                        }
                                        int length2 = charArray.length;
                                        while (length2 > i && ScriptRuntime.isJSWhitespaceOrLineTerminator(charArray[length2 - 1])) {
                                            length2--;
                                        }
                                        return scriptRuntime4.substring(i, length2);
                                    case 38:
                                    case 49:
                                        String scriptRuntime5 = ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(context, scriptable3, idFunctionObject));
                                        char[] charArray2 = scriptRuntime5.toCharArray();
                                        while (i < charArray2.length && ScriptRuntime.isJSWhitespaceOrLineTerminator(charArray2[i])) {
                                            i++;
                                        }
                                        return scriptRuntime5.substring(i, charArray2.length);
                                    case 39:
                                    case 50:
                                        String scriptRuntime6 = ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(context, scriptable3, idFunctionObject));
                                        char[] charArray3 = scriptRuntime6.toCharArray();
                                        int length3 = charArray3.length;
                                        while (length3 > 0 && ScriptRuntime.isJSWhitespaceOrLineTerminator(charArray3[length3 - 1])) {
                                            length3--;
                                        }
                                        return scriptRuntime6.substring(0, length3);
                                    case 40:
                                    case 41:
                                    case 42:
                                        String scriptRuntime7 = ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(context, scriptable3, idFunctionObject));
                                        if (objArr2.length > 0 && (objArr2[0] instanceof NativeRegExp)) {
                                            throw ScriptRuntime.typeError2("msg.first.arg.not.regexp", String.class.getSimpleName(), idFunctionObject.getFunctionName());
                                        }
                                        int js_indexOf = js_indexOf(methodId, scriptRuntime7, objArr2);
                                        if (methodId == 40) {
                                            return Boolean.valueOf(js_indexOf != -1);
                                        } else if (methodId == 41) {
                                            return Boolean.valueOf(js_indexOf == 0);
                                        } else if (methodId == 42) {
                                            return Boolean.valueOf(js_indexOf != -1);
                                        }
                                        break;
                                    case 43:
                                        if (objArr2.length != 0 && !Undefined.isUndefined(objArr2[0])) {
                                            String scriptRuntime8 = ScriptRuntime.toString(objArr2, 0);
                                            Normalizer.Form form = Normalizer.Form.NFD;
                                            if (!form.name().equals(scriptRuntime8)) {
                                                form = Normalizer.Form.NFKC;
                                                if (!form.name().equals(scriptRuntime8)) {
                                                    form = Normalizer.Form.NFKD;
                                                    if (!form.name().equals(scriptRuntime8)) {
                                                        form = Normalizer.Form.NFC;
                                                        if (!form.name().equals(scriptRuntime8)) {
                                                            throw ScriptRuntime.rangeError("The normalization form should be one of 'NFC', 'NFD', 'NFKC', 'NFKD'.");
                                                        }
                                                    }
                                                }
                                            }
                                            return Normalizer.normalize(ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(context, scriptable3, idFunctionObject)), form);
                                        }
                                        return Normalizer.normalize(ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(context, scriptable3, idFunctionObject)), Normalizer.Form.NFC);
                                    case 44:
                                        return js_repeat(context, scriptable3, idFunctionObject, objArr2);
                                    case 45:
                                        String scriptRuntime9 = ScriptRuntime.toString(ScriptRuntimeES6.requireObjectCoercible(context, scriptable3, idFunctionObject));
                                        double integer2 = ScriptRuntime.toInteger(objArr2, 0);
                                        if (integer2 >= 0.0d && integer2 < scriptRuntime9.length()) {
                                            return Integer.valueOf(scriptRuntime9.codePointAt((int) integer2));
                                        }
                                        return Undefined.instance;
                                    case 46:
                                    case 47:
                                        break;
                                    case 48:
                                        return new NativeStringIterator(scriptable, ScriptRuntimeES6.requireObjectCoercible(context, scriptable3, idFunctionObject));
                                    default:
                                        throw new IllegalArgumentException("String.prototype has no method: " + idFunctionObject.getFunctionName());
                                }
                                return js_pad(context, scriptable3, idFunctionObject, objArr2, methodId == 46);
                        }
                }
                if (objArr2.length > 0) {
                    scriptable3 = ScriptRuntime.toObject(context, scriptable, ScriptRuntime.toCharSequence(objArr2[0]));
                    int length4 = objArr2.length - 1;
                    Object[] objArr3 = new Object[length4];
                    while (i < length4) {
                        int i4 = i + 1;
                        objArr3[i] = objArr2[i4];
                        i = i4;
                    }
                    objArr2 = objArr3;
                } else {
                    scriptable3 = ScriptRuntime.toObject(context, scriptable, ScriptRuntime.toCharSequence(scriptable3));
                }
                methodId = -methodId;
            } else {
                int length5 = objArr2.length;
                if (length5 < 1) {
                    return "";
                }
                char[] cArr = new char[length5];
                while (i != length5) {
                    cArr[i] = ScriptRuntime.toUint16(objArr2[i]);
                    i++;
                }
                return new String(cArr);
            }
        }
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public void fillConstructorProperties(IdFunctionObject idFunctionObject) {
        Object obj = STRING_TAG;
        addIdFunctionProperty(idFunctionObject, obj, -1, "fromCharCode", 1);
        addIdFunctionProperty(idFunctionObject, obj, -2, "fromCodePoint", 1);
        addIdFunctionProperty(idFunctionObject, obj, -5, "charAt", 2);
        addIdFunctionProperty(idFunctionObject, obj, -6, "charCodeAt", 2);
        addIdFunctionProperty(idFunctionObject, obj, -7, "indexOf", 2);
        addIdFunctionProperty(idFunctionObject, obj, -8, "lastIndexOf", 2);
        addIdFunctionProperty(idFunctionObject, obj, -9, "split", 3);
        addIdFunctionProperty(idFunctionObject, obj, -10, "substring", 3);
        addIdFunctionProperty(idFunctionObject, obj, -11, "toLowerCase", 1);
        addIdFunctionProperty(idFunctionObject, obj, -12, "toUpperCase", 1);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_substr, "substr", 3);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_concat, "concat", 2);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_slice, "slice", 3);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_equalsIgnoreCase, "equalsIgnoreCase", 2);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_match, "match", 2);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_search, "search", 2);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_replace, "replace", 2);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_localeCompare, "localeCompare", 2);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_toLocaleLowerCase, "toLocaleLowerCase", 1);
        super.fillConstructorProperties(idFunctionObject);
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public int findInstanceIdInfo(String str) {
        if (str.equals("length")) {
            return IdScriptableObject.instanceIdInfo(7, 1);
        }
        return super.findInstanceIdInfo(str);
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public int findPrototypeId(Symbol symbol) {
        return SymbolKey.ITERATOR.equals(symbol) ? 48 : 0;
    }

    @Override // org.mozilla.javascript.ScriptableObject, org.mozilla.javascript.Scriptable
    public Object get(int i, Scriptable scriptable) {
        if (i >= 0 && i < this.string.length()) {
            return String.valueOf(this.string.charAt(i));
        }
        return super.get(i, scriptable);
    }

    @Override // org.mozilla.javascript.ScriptableObject
    public int getAttributes(int i) {
        if (i >= 0 && i < this.string.length()) {
            if (Context.getContext().getLanguageVersion() < 200) {
                return 7;
            }
            return 5;
        }
        return super.getAttributes(i);
    }

    @Override // org.mozilla.javascript.ScriptableObject, org.mozilla.javascript.Scriptable
    public String getClassName() {
        return "String";
    }

    @Override // org.mozilla.javascript.IdScriptableObject, org.mozilla.javascript.ScriptableObject
    public Object[] getIds(boolean z, boolean z2) {
        Context currentContext = Context.getCurrentContext();
        if (currentContext != null && currentContext.getLanguageVersion() >= 200) {
            Object[] ids = super.getIds(z, z2);
            Object[] objArr = new Object[ids.length + this.string.length()];
            int i = 0;
            while (i < this.string.length()) {
                objArr[i] = Integer.valueOf(i);
                i++;
            }
            System.arraycopy(ids, 0, objArr, i, ids.length);
            return objArr;
        }
        return super.getIds(z, z2);
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public String getInstanceIdName(int i) {
        if (i == 1) {
            return "length";
        }
        return super.getInstanceIdName(i);
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public Object getInstanceIdValue(int i) {
        if (i == 1) {
            return ScriptRuntime.wrapInt(this.string.length());
        }
        return super.getInstanceIdValue(i);
    }

    public int getLength() {
        return this.string.length();
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public int getMaxInstanceId() {
        return 1;
    }

    @Override // org.mozilla.javascript.IdScriptableObject, org.mozilla.javascript.ScriptableObject
    public ScriptableObject getOwnPropertyDescriptor(Context context, Object obj) {
        int i;
        if (!(obj instanceof Symbol) && context != null && context.getLanguageVersion() >= 200) {
            ScriptRuntime.StringIdOrIndex stringIdOrIndex = ScriptRuntime.toStringIdOrIndex(context, obj);
            if (stringIdOrIndex.stringId == null && (i = stringIdOrIndex.index) >= 0 && i < this.string.length()) {
                return defaultIndexPropertyDescriptor(String.valueOf(this.string.charAt(stringIdOrIndex.index)));
            }
        }
        return super.getOwnPropertyDescriptor(context, obj);
    }

    @Override // org.mozilla.javascript.ScriptableObject, org.mozilla.javascript.Scriptable
    public boolean has(int i, Scriptable scriptable) {
        if (i >= 0 && i < this.string.length()) {
            return true;
        }
        return super.has(i, scriptable);
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public void initPrototypeId(int i) {
        String str;
        String str2;
        String str3;
        String str4;
        int i2;
        if (i == 48) {
            initPrototypeMethod(STRING_TAG, i, SymbolKey.ITERATOR, "[Symbol.iterator]", 0);
            return;
        }
        switch (i) {
            case 1:
                str = "constructor";
                str4 = str;
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 2:
                str2 = "toString";
                str4 = str2;
                i2 = 0;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 3:
                str2 = "toSource";
                str4 = str2;
                i2 = 0;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 4:
                str2 = "valueOf";
                str4 = str2;
                i2 = 0;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 5:
                str = "charAt";
                str4 = str;
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 6:
                str = "charCodeAt";
                str4 = str;
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 7:
                str = "indexOf";
                str4 = str;
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 8:
                str = "lastIndexOf";
                str4 = str;
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 9:
                str3 = "split";
                str4 = str3;
                i2 = 2;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 10:
                str3 = "substring";
                str4 = str3;
                i2 = 2;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 11:
                str2 = "toLowerCase";
                str4 = str2;
                i2 = 0;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 12:
                str2 = "toUpperCase";
                str4 = str2;
                i2 = 0;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 13:
                str3 = "substr";
                str4 = str3;
                i2 = 2;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 14:
                str = "concat";
                str4 = str;
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 15:
                str3 = "slice";
                str4 = str3;
                i2 = 2;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 16:
                str2 = TtmlNode.BOLD;
                str4 = str2;
                i2 = 0;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 17:
                str2 = "italics";
                str4 = str2;
                i2 = 0;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 18:
                str2 = "fixed";
                str4 = str2;
                i2 = 0;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 19:
                str2 = "strike";
                str4 = str2;
                i2 = 0;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 20:
                str2 = "small";
                str4 = str2;
                i2 = 0;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 21:
                str2 = "big";
                str4 = str2;
                i2 = 0;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 22:
                str2 = "blink";
                str4 = str2;
                i2 = 0;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 23:
                str2 = "sup";
                str4 = str2;
                i2 = 0;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 24:
                str2 = "sub";
                str4 = str2;
                i2 = 0;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 25:
                str2 = "fontsize";
                str4 = str2;
                i2 = 0;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 26:
                str2 = "fontcolor";
                str4 = str2;
                i2 = 0;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 27:
                str2 = ActionType.LINK;
                str4 = str2;
                i2 = 0;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 28:
                str2 = "anchor";
                str4 = str2;
                i2 = 0;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 29:
                str = "equals";
                str4 = str;
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 30:
                str = "equalsIgnoreCase";
                str4 = str;
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 31:
                str = "match";
                str4 = str;
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 32:
                str = "search";
                str4 = str;
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 33:
                str3 = "replace";
                str4 = str3;
                i2 = 2;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 34:
                str = "localeCompare";
                str4 = str;
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 35:
                str2 = "toLocaleLowerCase";
                str4 = str2;
                i2 = 0;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 36:
                str2 = "toLocaleUpperCase";
                str4 = str2;
                i2 = 0;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 37:
                str2 = "trim";
                str4 = str2;
                i2 = 0;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 38:
                str2 = "trimLeft";
                str4 = str2;
                i2 = 0;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 39:
                str2 = "trimRight";
                str4 = str2;
                i2 = 0;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 40:
                str = "includes";
                str4 = str;
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 41:
                str = "startsWith";
                str4 = str;
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 42:
                str = "endsWith";
                str4 = str;
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 43:
                str2 = "normalize";
                str4 = str2;
                i2 = 0;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 44:
                str = "repeat";
                str4 = str;
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 45:
                str = "codePointAt";
                str4 = str;
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 46:
                str = "padStart";
                str4 = str;
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 47:
                str = "padEnd";
                str4 = str;
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 48:
            default:
                throw new IllegalArgumentException(String.valueOf(i));
            case 49:
                str2 = "trimStart";
                str4 = str2;
                i2 = 0;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
            case 50:
                str2 = "trimEnd";
                str4 = str2;
                i2 = 0;
                initPrototypeMethod(STRING_TAG, i, str4, (String) null, i2);
                return;
        }
    }

    @Override // org.mozilla.javascript.ScriptableObject, org.mozilla.javascript.Scriptable
    public void put(int i, Scriptable scriptable, Object obj) {
        if (i >= 0 && i < this.string.length()) {
            return;
        }
        super.put(i, scriptable, obj);
    }

    public CharSequence toCharSequence() {
        return this.string;
    }

    public String toString() {
        CharSequence charSequence = this.string;
        if (charSequence instanceof String) {
            return (String) charSequence;
        }
        return charSequence.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // org.mozilla.javascript.IdScriptableObject
    public int findPrototypeId(String str) {
        String str2;
        int i = 6;
        switch (str.length()) {
            case 3:
                char charAt = str.charAt(2);
                if (charAt == 'b') {
                    if (str.charAt(0) == 's' && str.charAt(1) == 'u') {
                        return 24;
                    }
                } else if (charAt == 'g') {
                    if (str.charAt(0) == 'b' && str.charAt(1) == 'i') {
                        return 21;
                    }
                } else if (charAt == 'p' && str.charAt(0) == 's' && str.charAt(1) == 'u') {
                    return 23;
                }
                str2 = null;
                i = 0;
                break;
            case 4:
                char charAt2 = str.charAt(0);
                if (charAt2 != 'b') {
                    if (charAt2 != 'l') {
                        if (charAt2 == 't') {
                            str2 = "trim";
                            i = 37;
                            break;
                        }
                        str2 = null;
                        i = 0;
                        break;
                    } else {
                        str2 = ActionType.LINK;
                        i = 27;
                        break;
                    }
                } else {
                    str2 = TtmlNode.BOLD;
                    i = 16;
                    break;
                }
            case 5:
                char charAt3 = str.charAt(4);
                if (charAt3 == 'd') {
                    str2 = "fixed";
                    i = 18;
                    break;
                } else if (charAt3 == 'e') {
                    str2 = "slice";
                    i = 15;
                    break;
                } else if (charAt3 == 'h') {
                    str2 = "match";
                    i = 31;
                    break;
                } else if (charAt3 == 't') {
                    str2 = "split";
                    i = 9;
                    break;
                } else if (charAt3 == 'k') {
                    str2 = "blink";
                    i = 22;
                    break;
                } else {
                    if (charAt3 == 'l') {
                        str2 = "small";
                        i = 20;
                        break;
                    }
                    str2 = null;
                    i = 0;
                    break;
                }
            case 6:
                char charAt4 = str.charAt(1);
                if (charAt4 == 'a') {
                    str2 = "padEnd";
                    i = 47;
                    break;
                } else if (charAt4 == 'e') {
                    char charAt5 = str.charAt(0);
                    if (charAt5 == 'r') {
                        str2 = "repeat";
                        i = 44;
                        break;
                    } else {
                        if (charAt5 == 's') {
                            str2 = "search";
                            i = 32;
                            break;
                        }
                        str2 = null;
                        i = 0;
                    }
                } else if (charAt4 == 'h') {
                    str2 = "charAt";
                    i = 5;
                    break;
                } else if (charAt4 == 'q') {
                    str2 = "equals";
                    i = 29;
                    break;
                } else if (charAt4 == 'n') {
                    str2 = "anchor";
                    i = 28;
                    break;
                } else if (charAt4 == 'o') {
                    str2 = "concat";
                    i = 14;
                    break;
                } else if (charAt4 == 't') {
                    str2 = "strike";
                    i = 19;
                    break;
                } else {
                    if (charAt4 == 'u') {
                        str2 = "substr";
                        i = 13;
                        break;
                    }
                    str2 = null;
                    i = 0;
                    break;
                }
            case 7:
                char charAt6 = str.charAt(1);
                if (charAt6 == 'a') {
                    str2 = "valueOf";
                    i = 4;
                    break;
                } else if (charAt6 == 'e') {
                    str2 = "replace";
                    i = 33;
                    break;
                } else if (charAt6 == 'n') {
                    str2 = "indexOf";
                    i = 7;
                    break;
                } else if (charAt6 == 'r') {
                    str2 = "trimEnd";
                    i = 50;
                    break;
                } else {
                    if (charAt6 == 't') {
                        str2 = "italics";
                        i = 17;
                        break;
                    }
                    str2 = null;
                    i = 0;
                    break;
                }
            case 8:
                char charAt7 = str.charAt(6);
                if (charAt7 == 'c') {
                    str2 = "toSource";
                    i = 3;
                    break;
                } else if (charAt7 == 'n') {
                    str2 = "toString";
                    i = 2;
                    break;
                } else if (charAt7 == 'r') {
                    str2 = "padStart";
                    i = 46;
                    break;
                } else if (charAt7 == 't') {
                    str2 = "endsWith";
                    i = 42;
                    break;
                } else if (charAt7 == 'z') {
                    str2 = "fontsize";
                    i = 25;
                    break;
                } else if (charAt7 == 'e') {
                    str2 = "includes";
                    i = 40;
                    break;
                } else {
                    if (charAt7 == 'f') {
                        str2 = "trimLeft";
                        i = 38;
                        break;
                    }
                    str2 = null;
                    i = 0;
                    break;
                }
            case 9:
                char charAt8 = str.charAt(4);
                if (charAt8 == 'R') {
                    str2 = "trimRight";
                    i = 39;
                    break;
                } else if (charAt8 == 'S') {
                    str2 = "trimStart";
                    i = 49;
                    break;
                } else if (charAt8 == 'a') {
                    str2 = "normalize";
                    i = 43;
                    break;
                } else if (charAt8 == 'c') {
                    str2 = "fontcolor";
                    i = 26;
                    break;
                } else {
                    if (charAt8 == 't') {
                        str2 = "substring";
                        i = 10;
                        break;
                    }
                    str2 = null;
                    i = 0;
                    break;
                }
            case 10:
                char charAt9 = str.charAt(0);
                if (charAt9 != 'c') {
                    if (charAt9 == 's') {
                        str2 = "startsWith";
                        i = 41;
                        break;
                    }
                    str2 = null;
                    i = 0;
                    break;
                } else {
                    str2 = "charCodeAt";
                    break;
                }
            case 11:
                char charAt10 = str.charAt(2);
                if (charAt10 == 'L') {
                    str2 = "toLowerCase";
                    i = 11;
                    break;
                } else if (charAt10 == 'U') {
                    str2 = "toUpperCase";
                    i = 12;
                    break;
                } else if (charAt10 == 'd') {
                    str2 = "codePointAt";
                    i = 45;
                    break;
                } else if (charAt10 == 'n') {
                    str2 = "constructor";
                    i = 1;
                    break;
                } else {
                    if (charAt10 == 's') {
                        str2 = "lastIndexOf";
                        i = 8;
                        break;
                    }
                    str2 = null;
                    i = 0;
                    break;
                }
            case 12:
            case 14:
            case 15:
            default:
                str2 = null;
                i = 0;
                break;
            case 13:
                str2 = "localeCompare";
                i = 34;
                break;
            case 16:
                str2 = "equalsIgnoreCase";
                i = 30;
                break;
            case 17:
                char charAt11 = str.charAt(8);
                if (charAt11 != 'L') {
                    if (charAt11 == 'U') {
                        str2 = "toLocaleUpperCase";
                        i = 36;
                        break;
                    }
                    str2 = null;
                    i = 0;
                    break;
                } else {
                    str2 = "toLocaleLowerCase";
                    i = 35;
                    break;
                }
        }
        if (str2 == null || str2 == str || str2.equals(str)) {
            return i;
        }
        return 0;
    }
}
