package o;

import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes4.dex */
public class l51 {
    public static Pattern a = Pattern.compile("([0-9]*\\.?[0-9]*)");
    public static Pattern b = Pattern.compile("([0-9]+)\\:([0-9]+)");
    public static Pattern c = Pattern.compile("([0-9]+)\\:([0-9]+)\\s*Hrs");
    public static Pattern d = Pattern.compile("([0-9]+)\\s*hrs\\s*([0-9]+)\\s*mins");
    public static Pattern e = Pattern.compile("(\\d+)\\s*[m|M]ins?");
    public static Pattern f = Pattern.compile("\\s*(\\d+)\\s*");

    public static int a(String str) {
        int intValue;
        long intValue2;
        long intValue3;
        long intValue4;
        int intValue5;
        long j;
        long intValue6;
        long seconds;
        if (oq7.g(str)) {
            return 0;
        }
        String trim = str.trim();
        if (trim.endsWith("Hrs")) {
            Matcher matcher = c.matcher(trim);
            if (matcher.find()) {
                intValue2 = Integer.valueOf(matcher.group(1)).intValue() * TimeUnit.HOURS.toSeconds(1L);
                intValue6 = Integer.valueOf(matcher.group(2)).intValue();
                seconds = TimeUnit.MINUTES.toSeconds(1L);
                intValue3 = intValue6 * seconds;
                j = intValue2 + intValue3;
                return (int) j;
            }
            j = 0;
            return (int) j;
        }
        Matcher matcher2 = e.matcher(trim);
        if (matcher2.matches()) {
            intValue = Integer.valueOf(matcher2.group(1)).intValue() * 60;
        } else {
            if (trim.endsWith("mins")) {
                Matcher matcher3 = d.matcher(trim);
                if (matcher3.find()) {
                    intValue2 = Integer.valueOf(matcher3.group(1)).intValue() * TimeUnit.HOURS.toSeconds(1L);
                    intValue6 = Integer.valueOf(matcher3.group(2)).intValue();
                    seconds = TimeUnit.MINUTES.toSeconds(1L);
                    intValue3 = intValue6 * seconds;
                    j = intValue2 + intValue3;
                    return (int) j;
                }
            } else {
                if (trim.matches("([0-9]+)\\:([0-9]+)\\:([0-9]+)")) {
                    Matcher matcher4 = Pattern.compile("([0-9]+)\\:([0-9]+)\\:([0-9]+)").matcher(trim);
                    if (matcher4.find()) {
                        intValue4 = (Integer.valueOf(matcher4.group(1)).intValue() * TimeUnit.HOURS.toSeconds(1L)) + (Integer.valueOf(matcher4.group(2)).intValue() * TimeUnit.MINUTES.toSeconds(1L));
                        intValue5 = Integer.valueOf(matcher4.group(3)).intValue();
                        j = intValue4 + intValue5;
                    }
                } else if (trim.matches("([0-9]+)\\:([0-9]+)\\:([0-9]+)\\s*Mins")) {
                    Matcher matcher5 = Pattern.compile("([0-9]+)\\:([0-9]+)\\:([0-9]+)\\s*Mins").matcher(trim);
                    if (matcher5.find()) {
                        intValue4 = (Integer.valueOf(matcher5.group(1)).intValue() * TimeUnit.HOURS.toSeconds(1L)) + (Integer.valueOf(matcher5.group(2)).intValue() * TimeUnit.MINUTES.toSeconds(1L));
                        intValue5 = Integer.valueOf(matcher5.group(3)).intValue();
                        j = intValue4 + intValue5;
                    }
                } else {
                    Matcher matcher6 = b.matcher(trim);
                    if (matcher6.find()) {
                        intValue2 = Integer.valueOf(matcher6.group(1)).intValue() * TimeUnit.MINUTES.toSeconds(1L);
                        intValue3 = Integer.valueOf(matcher6.group(2)).intValue();
                        j = intValue2 + intValue3;
                    } else {
                        Matcher matcher7 = f.matcher(trim);
                        if (matcher7.matches()) {
                            intValue = Integer.valueOf(matcher7.group(1)).intValue();
                        }
                    }
                }
                return (int) j;
            }
            j = 0;
            return (int) j;
        }
        j = intValue;
        return (int) j;
    }
}
