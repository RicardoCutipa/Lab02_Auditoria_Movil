package o;

import kotlin.text.Regex;
/* loaded from: classes5.dex */
public final class jv6 {
    public static final jv6 a = new jv6();
    public static final Regex b;

    static {
        String str = "[eE][+-]?(\\p{Digit}+)";
        b = new Regex("[\\x00-\\x20]*[+-]?(NaN|Infinity|((" + ("((\\p{Digit}+)(\\.)?((\\p{Digit}+)?)(" + str + ")?)|(\\.((\\p{Digit}+))(" + str + ")?)|((" + ("(0[xX](\\p{XDigit}+)(\\.)?)|(0[xX](\\p{XDigit}+)?(\\.)(\\p{XDigit}+))") + ")[pP][+-]?(\\p{Digit}+))") + ")[fFdD]?))[\\x00-\\x20]*");
    }
}
