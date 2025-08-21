package org.mozilla.javascript;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public final class NativeMath extends IdScriptableObject {
    private static final int Id_E = 37;
    private static final int Id_LN10 = 39;
    private static final int Id_LN2 = 40;
    private static final int Id_LOG10E = 42;
    private static final int Id_LOG2E = 41;
    private static final int Id_PI = 38;
    private static final int Id_SQRT1_2 = 43;
    private static final int Id_SQRT2 = 44;
    private static final int Id_abs = 2;
    private static final int Id_acos = 3;
    private static final int Id_acosh = 30;
    private static final int Id_asin = 4;
    private static final int Id_asinh = 31;
    private static final int Id_atan = 5;
    private static final int Id_atan2 = 6;
    private static final int Id_atanh = 32;
    private static final int Id_cbrt = 20;
    private static final int Id_ceil = 7;
    private static final int Id_clz32 = 36;
    private static final int Id_cos = 8;
    private static final int Id_cosh = 21;
    private static final int Id_exp = 9;
    private static final int Id_expm1 = 22;
    private static final int Id_floor = 10;
    private static final int Id_fround = 35;
    private static final int Id_hypot = 23;
    private static final int Id_imul = 28;
    private static final int Id_log = 11;
    private static final int Id_log10 = 25;
    private static final int Id_log1p = 24;
    private static final int Id_log2 = 34;
    private static final int Id_max = 12;
    private static final int Id_min = 13;
    private static final int Id_pow = 14;
    private static final int Id_random = 15;
    private static final int Id_round = 16;
    private static final int Id_sign = 33;
    private static final int Id_sin = 17;
    private static final int Id_sinh = 26;
    private static final int Id_sqrt = 18;
    private static final int Id_tan = 19;
    private static final int Id_tanh = 27;
    private static final int Id_toSource = 1;
    private static final int Id_trunc = 29;
    private static final int LAST_METHOD_ID = 36;
    private static final double LOG2E = 1.4426950408889634d;
    private static final int MAX_ID = 44;
    private static final long serialVersionUID = -8838847185801131569L;
    private static final Object MATH_TAG = "Math";
    private static final Double Double32 = Double.valueOf(32.0d);

    private NativeMath() {
    }

    public static void init(Scriptable scriptable, boolean z) {
        NativeMath nativeMath = new NativeMath();
        nativeMath.activatePrototypeMap(44);
        nativeMath.setPrototype(ScriptableObject.getObjectPrototype(scriptable));
        nativeMath.setParentScope(scriptable);
        if (z) {
            nativeMath.sealObject();
        }
        ScriptableObject.defineProperty(scriptable, "Math", nativeMath, 2);
    }

    private static double js_hypot(Object[] objArr) {
        double d = 0.0d;
        if (objArr == null) {
            return 0.0d;
        }
        boolean z = false;
        boolean z2 = false;
        for (Object obj : objArr) {
            double number = ScriptRuntime.toNumber(obj);
            if (Double.isNaN(number)) {
                z2 = true;
            } else if (Double.isInfinite(number)) {
                z = true;
            } else {
                d += number * number;
            }
        }
        if (z) {
            return Double.POSITIVE_INFINITY;
        }
        if (z2) {
            return Double.NaN;
        }
        return Math.sqrt(d);
    }

    private static int js_imul(Object[] objArr) {
        if (objArr == null) {
            return 0;
        }
        return ScriptRuntime.toInt32(objArr, 0) * ScriptRuntime.toInt32(objArr, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0067, code lost:
        if (r21 < 1.0d) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static double js_pow(double r21, double r23) {
        /*
            r0 = r23
            boolean r2 = java.lang.Double.isNaN(r23)
            if (r2 == 0) goto Lb
            r15 = r0
            goto La1
        Lb:
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r4 = 0
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 != 0) goto L16
            r15 = r2
            goto La1
        L16:
            r7 = -9223372036854775808
            r9 = 0
            r11 = 1
            r13 = -4503599627370496(0xfff0000000000000, double:-Infinity)
            r15 = 9218868437227405312(0x7ff0000000000000, double:Infinity)
            int r17 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r17 != 0) goto L48
            double r2 = r2 / r21
            int r17 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r17 <= 0) goto L2d
            if (r6 <= 0) goto La1
            goto L45
        L2d:
            long r2 = (long) r0
            double r4 = (double) r2
            int r18 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r18 != 0) goto L3f
            long r0 = r2 & r11
            int r2 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r2 == 0) goto L3f
            if (r6 <= 0) goto L3c
            goto L3d
        L3c:
            r7 = r13
        L3d:
            r4 = r7
            goto L45
        L3f:
            if (r6 <= 0) goto L44
            r4 = 0
            goto L45
        L44:
            r4 = r15
        L45:
            r15 = r4
            goto La1
        L48:
            double r4 = java.lang.Math.pow(r21, r23)
            boolean r18 = java.lang.Double.isNaN(r4)
            if (r18 == 0) goto L45
            r18 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            int r20 = (r0 > r15 ? 1 : (r0 == r15 ? 0 : -1))
            if (r20 != 0) goto L6c
            int r0 = (r21 > r18 ? 1 : (r21 == r18 ? 0 : -1))
            if (r0 < 0) goto La1
            int r0 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r0 >= 0) goto L61
            goto La1
        L61:
            int r0 = (r18 > r21 ? 1 : (r18 == r21 ? 0 : -1))
            if (r0 >= 0) goto L45
            int r0 = (r21 > r2 ? 1 : (r21 == r2 ? 0 : -1))
            if (r0 >= 0) goto L45
        L69:
            r15 = 0
            goto La1
        L6c:
            int r20 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            if (r20 != 0) goto L82
            int r0 = (r21 > r18 ? 1 : (r21 == r18 ? 0 : -1))
            if (r0 < 0) goto L69
            int r0 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r0 >= 0) goto L79
            goto L69
        L79:
            int r0 = (r18 > r21 ? 1 : (r18 == r21 ? 0 : -1))
            if (r0 >= 0) goto L45
            int r0 = (r21 > r2 ? 1 : (r21 == r2 ? 0 : -1))
            if (r0 >= 0) goto L45
            goto La1
        L82:
            int r2 = (r21 > r15 ? 1 : (r21 == r15 ? 0 : -1))
            if (r2 != 0) goto L89
            if (r6 <= 0) goto L69
            goto La1
        L89:
            int r2 = (r21 > r13 ? 1 : (r21 == r13 ? 0 : -1))
            if (r2 != 0) goto L45
            long r2 = (long) r0
            double r4 = (double) r2
            int r18 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r18 != 0) goto L9f
            long r0 = r2 & r11
            int r2 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r2 == 0) goto L9f
            if (r6 <= 0) goto L9c
            goto L9d
        L9c:
            r13 = r7
        L9d:
            r15 = r13
            goto La1
        L9f:
            if (r6 <= 0) goto L69
        La1:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.NativeMath.js_pow(double, double):double");
    }

    private static double js_trunc(double d) {
        if (d < 0.0d) {
            return Math.ceil(d);
        }
        return Math.floor(d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x01dd, code lost:
        if (r13 != 0.0d) goto L115;
     */
    @Override // org.mozilla.javascript.IdScriptableObject, org.mozilla.javascript.IdFunctionCall
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execIdCall(org.mozilla.javascript.IdFunctionObject r20, org.mozilla.javascript.Context r21, org.mozilla.javascript.Scriptable r22, org.mozilla.javascript.Scriptable r23, java.lang.Object[] r24) {
        /*
            Method dump skipped, instructions count: 772
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.NativeMath.execIdCall(org.mozilla.javascript.IdFunctionObject, org.mozilla.javascript.Context, org.mozilla.javascript.Scriptable, org.mozilla.javascript.Scriptable, java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // org.mozilla.javascript.IdScriptableObject
    public int findPrototypeId(String str) {
        String str2;
        int i = 4;
        switch (str.length()) {
            case 1:
                if (str.charAt(0) == 'E') {
                    return 37;
                }
                str2 = null;
                i = 0;
                break;
            case 2:
                if (str.charAt(0) == 'P' && str.charAt(1) == 'I') {
                    return 38;
                }
                str2 = null;
                i = 0;
                break;
            case 3:
                char charAt = str.charAt(0);
                if (charAt != 'L') {
                    if (charAt != 'a') {
                        if (charAt != 'c') {
                            if (charAt != 'e') {
                                if (charAt != 'p') {
                                    if (charAt != 'l') {
                                        if (charAt != 'm') {
                                            if (charAt != 's') {
                                                if (charAt == 't' && str.charAt(2) == 'n' && str.charAt(1) == 'a') {
                                                    return 19;
                                                }
                                            } else if (str.charAt(2) == 'n' && str.charAt(1) == 'i') {
                                                return 17;
                                            }
                                        } else {
                                            char charAt2 = str.charAt(2);
                                            if (charAt2 == 'n') {
                                                if (str.charAt(1) == 'i') {
                                                    return 13;
                                                }
                                            } else if (charAt2 == 'x' && str.charAt(1) == 'a') {
                                                return 12;
                                            }
                                        }
                                    } else if (str.charAt(2) == 'g' && str.charAt(1) == 'o') {
                                        return 11;
                                    }
                                } else if (str.charAt(2) == 'w' && str.charAt(1) == 'o') {
                                    return 14;
                                }
                            } else if (str.charAt(2) == 'p' && str.charAt(1) == 'x') {
                                return 9;
                            }
                        } else if (str.charAt(2) == 's' && str.charAt(1) == 'o') {
                            return 8;
                        }
                    } else if (str.charAt(2) == 's' && str.charAt(1) == 'b') {
                        return 2;
                    }
                } else if (str.charAt(2) == '2' && str.charAt(1) == 'N') {
                    return 40;
                }
                str2 = null;
                i = 0;
                break;
            case 4:
                char charAt3 = str.charAt(1);
                if (charAt3 != 'N') {
                    if (charAt3 != 'e') {
                        if (charAt3 != 'i') {
                            if (charAt3 != 'm') {
                                if (charAt3 != 'o') {
                                    if (charAt3 != 'q') {
                                        if (charAt3 != 's') {
                                            if (charAt3 != 't') {
                                                switch (charAt3) {
                                                    case 'a':
                                                        str2 = "tanh";
                                                        i = 27;
                                                        break;
                                                    case 'b':
                                                        str2 = "cbrt";
                                                        i = 20;
                                                        break;
                                                    case 'c':
                                                        str2 = "acos";
                                                        i = 3;
                                                        break;
                                                }
                                            } else {
                                                str2 = "atan";
                                                i = 5;
                                                break;
                                            }
                                        } else {
                                            str2 = "asin";
                                            break;
                                        }
                                    } else {
                                        str2 = "sqrt";
                                        i = 18;
                                        break;
                                    }
                                } else {
                                    char charAt4 = str.charAt(0);
                                    if (charAt4 == 'c') {
                                        if (str.charAt(2) == 's' && str.charAt(3) == 'h') {
                                            return 21;
                                        }
                                    } else if (charAt4 == 'l' && str.charAt(2) == 'g' && str.charAt(3) == '2') {
                                        return 34;
                                    }
                                }
                            } else {
                                str2 = "imul";
                                i = 28;
                                break;
                            }
                        } else {
                            char charAt5 = str.charAt(3);
                            if (charAt5 == 'h') {
                                if (str.charAt(0) == 's' && str.charAt(2) == 'n') {
                                    return 26;
                                }
                            } else if (charAt5 == 'n' && str.charAt(0) == 's' && str.charAt(2) == 'g') {
                                return 33;
                            }
                        }
                        str2 = null;
                        i = 0;
                        break;
                    } else {
                        str2 = "ceil";
                        i = 7;
                        break;
                    }
                } else {
                    str2 = "LN10";
                    i = 39;
                    break;
                }
                break;
            case 5:
                char charAt6 = str.charAt(0);
                if (charAt6 != 'L') {
                    if (charAt6 != 'S') {
                        if (charAt6 != 'a') {
                            if (charAt6 != 'c') {
                                if (charAt6 != 'h') {
                                    if (charAt6 != 'l') {
                                        if (charAt6 != 'r') {
                                            if (charAt6 != 't') {
                                                if (charAt6 != 'e') {
                                                    if (charAt6 == 'f') {
                                                        str2 = "floor";
                                                        i = 10;
                                                        break;
                                                    }
                                                    str2 = null;
                                                    i = 0;
                                                    break;
                                                } else {
                                                    str2 = "expm1";
                                                    i = 22;
                                                    break;
                                                }
                                            } else {
                                                str2 = "trunc";
                                                i = 29;
                                                break;
                                            }
                                        } else {
                                            str2 = "round";
                                            i = 16;
                                            break;
                                        }
                                    } else {
                                        char charAt7 = str.charAt(4);
                                        if (charAt7 == '0') {
                                            str2 = "log10";
                                            i = 25;
                                            break;
                                        } else {
                                            if (charAt7 == 'p') {
                                                str2 = "log1p";
                                                i = 24;
                                                break;
                                            }
                                            str2 = null;
                                            i = 0;
                                        }
                                    }
                                } else {
                                    str2 = "hypot";
                                    i = 23;
                                    break;
                                }
                            } else {
                                str2 = "clz32";
                                i = 36;
                                break;
                            }
                        } else {
                            char charAt8 = str.charAt(1);
                            if (charAt8 == 'c') {
                                str2 = "acosh";
                                i = 30;
                                break;
                            } else if (charAt8 == 's') {
                                str2 = "asinh";
                                i = 31;
                                break;
                            } else {
                                if (charAt8 == 't') {
                                    char charAt9 = str.charAt(4);
                                    if (charAt9 == '2') {
                                        if (str.charAt(2) == 'a' && str.charAt(3) == 'n') {
                                            return 6;
                                        }
                                    } else if (charAt9 == 'h' && str.charAt(2) == 'a' && str.charAt(3) == 'n') {
                                        return 32;
                                    }
                                }
                                str2 = null;
                                i = 0;
                            }
                        }
                    } else {
                        str2 = "SQRT2";
                        i = 44;
                        break;
                    }
                } else {
                    str2 = "LOG2E";
                    i = 41;
                    break;
                }
                break;
            case 6:
                char charAt10 = str.charAt(0);
                if (charAt10 == 'L') {
                    str2 = "LOG10E";
                    i = 42;
                    break;
                } else if (charAt10 == 'f') {
                    str2 = "fround";
                    i = 35;
                    break;
                } else {
                    if (charAt10 == 'r') {
                        str2 = "random";
                        i = 15;
                        break;
                    }
                    str2 = null;
                    i = 0;
                    break;
                }
            case 7:
                str2 = "SQRT1_2";
                i = 43;
                break;
            case 8:
                str2 = "toSource";
                i = 1;
                break;
            default:
                str2 = null;
                i = 0;
                break;
        }
        if (str2 != null && str2 != str && !str2.equals(str)) {
            return 0;
        }
        return i;
    }

    @Override // org.mozilla.javascript.ScriptableObject, org.mozilla.javascript.Scriptable
    public String getClassName() {
        return "Math";
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public void initPrototypeId(int i) {
        double d;
        String str;
        String str2;
        String str3;
        if (i <= 36) {
            int i2 = 1;
            switch (i) {
                case 1:
                    str2 = "toSource";
                    str3 = str2;
                    i2 = 0;
                    break;
                case 2:
                    str3 = "abs";
                    break;
                case 3:
                    str3 = "acos";
                    break;
                case 4:
                    str3 = "asin";
                    break;
                case 5:
                    str3 = "atan";
                    break;
                case 6:
                    str3 = "atan2";
                    i2 = 2;
                    break;
                case 7:
                    str3 = "ceil";
                    break;
                case 8:
                    str3 = "cos";
                    break;
                case 9:
                    str3 = "exp";
                    break;
                case 10:
                    str3 = "floor";
                    break;
                case 11:
                    str3 = "log";
                    break;
                case 12:
                    str3 = "max";
                    i2 = 2;
                    break;
                case 13:
                    str3 = "min";
                    i2 = 2;
                    break;
                case 14:
                    str3 = "pow";
                    i2 = 2;
                    break;
                case 15:
                    str2 = "random";
                    str3 = str2;
                    i2 = 0;
                    break;
                case 16:
                    str3 = "round";
                    break;
                case 17:
                    str3 = "sin";
                    break;
                case 18:
                    str3 = "sqrt";
                    break;
                case 19:
                    str3 = "tan";
                    break;
                case 20:
                    str3 = "cbrt";
                    break;
                case 21:
                    str3 = "cosh";
                    break;
                case 22:
                    str3 = "expm1";
                    break;
                case 23:
                    str3 = "hypot";
                    i2 = 2;
                    break;
                case 24:
                    str3 = "log1p";
                    break;
                case 25:
                    str3 = "log10";
                    break;
                case 26:
                    str3 = "sinh";
                    break;
                case 27:
                    str3 = "tanh";
                    break;
                case 28:
                    str3 = "imul";
                    i2 = 2;
                    break;
                case 29:
                    str3 = "trunc";
                    break;
                case 30:
                    str3 = "acosh";
                    break;
                case 31:
                    str3 = "asinh";
                    break;
                case 32:
                    str3 = "atanh";
                    break;
                case 33:
                    str3 = "sign";
                    break;
                case 34:
                    str3 = "log2";
                    break;
                case 35:
                    str3 = "fround";
                    break;
                case 36:
                    str3 = "clz32";
                    break;
                default:
                    throw new IllegalStateException(String.valueOf(i));
            }
            initPrototypeMethod(MATH_TAG, i, str3, i2);
            return;
        }
        switch (i) {
            case 37:
                d = 2.718281828459045d;
                str = "E";
                break;
            case 38:
                d = 3.141592653589793d;
                str = "PI";
                break;
            case 39:
                d = 2.302585092994046d;
                str = "LN10";
                break;
            case 40:
                d = 0.6931471805599453d;
                str = "LN2";
                break;
            case 41:
                d = LOG2E;
                str = "LOG2E";
                break;
            case 42:
                d = 0.4342944819032518d;
                str = "LOG10E";
                break;
            case 43:
                d = 0.7071067811865476d;
                str = "SQRT1_2";
                break;
            case 44:
                d = 1.4142135623730951d;
                str = "SQRT2";
                break;
            default:
                throw new IllegalStateException(String.valueOf(i));
        }
        initPrototypeValue(i, str, ScriptRuntime.wrapNumber(d), 7);
    }
}
