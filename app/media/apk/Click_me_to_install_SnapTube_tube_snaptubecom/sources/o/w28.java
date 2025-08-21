package o;

import com.mbridge.msdk.foundation.tools.SameMD5;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import org.mozilla.javascript.Token;
/* loaded from: classes4.dex */
public class w28 {
    public static final String b = "Dkdpgh4ZKsQB80/Mfvw36XI1R25-WUAlEi7NLboqYTOPuzmFjJnryx9HVGcaStCe=";
    public static final Integer[] a = new Integer[128];
    public static final byte[] c = {0, 1, 12};

    static {
        int i = 0;
        while (true) {
            Integer[] numArr = a;
            if (i < numArr.length) {
                if (i >= 48 && i <= 57) {
                    numArr[i] = Integer.valueOf(i - 48);
                } else if (i >= 97 && i <= 102) {
                    numArr[i] = Integer.valueOf(i - 87);
                } else {
                    numArr[i] = null;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public static String a(int i, int i2, int i3) {
        int i4 = ((i & 255) << 16) | ((i2 & 255) << 8) | i3;
        StringBuilder sb = new StringBuilder();
        String str = b;
        sb.append(String.valueOf(str.charAt((16515072 & i4) >> 18)));
        sb.append(str.charAt((258048 & i4) >> 12));
        sb.append(str.charAt((i4 & 4032) >> 6));
        sb.append(str.charAt(i4 & 63));
        return sb.toString();
    }

    public static String b(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
        return new String(new byte[]{(byte) i, (byte) i11, (byte) i2, (byte) i12, (byte) i3, (byte) i13, (byte) i4, (byte) i14, (byte) i5, (byte) i15, (byte) i6, (byte) i16, (byte) i7, (byte) i17, (byte) i8, (byte) i18, (byte) i9, (byte) i19, (byte) i10}, StandardCharsets.ISO_8859_1);
    }

    public static String c(int i, int i2, String str) {
        return ((char) i) + "" + ((char) i2) + str;
    }

    public static String d(String str, String str2) {
        ArrayList g = g(e(w00.b(h(c, str2.getBytes(StandardCharsets.ISO_8859_1)))));
        ArrayList g2 = g(e(g("d41d8cd98f00b204e9800998ecf8427e")));
        ArrayList f = f(str);
        int currentTimeMillis = ((int) System.currentTimeMillis()) / 1000;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int[] iArr = {64, 0, 1, 12, ((Integer) f.get(14)).intValue(), ((Integer) f.get(15)).intValue(), ((Integer) g2.get(14)).intValue(), ((Integer) g2.get(15)).intValue(), ((Integer) g.get(14)).intValue(), ((Integer) g.get(15)).intValue(), (currentTimeMillis >> 24) & 255, (currentTimeMillis >> 16) & 255, (currentTimeMillis >> 8) & 255, currentTimeMillis & 255, 32, 0, 190, Token.DOTDOT};
        int i = iArr[0];
        for (int i2 = 1; i2 < 18; i2++) {
            i ^= iArr[i2];
        }
        int[] copyOf = Arrays.copyOf(iArr, 19);
        copyOf[copyOf.length - 1] = i;
        for (int i3 = 0; i3 < copyOf.length; i3 += 2) {
            arrayList.add(Integer.valueOf(copyOf[i3]));
            int i4 = i3 + 1;
            if (i4 < copyOf.length) {
                arrayList2.add(Integer.valueOf(copyOf[i4]));
            }
        }
        ArrayList arrayList3 = new ArrayList(arrayList);
        arrayList3.addAll(arrayList2);
        String b2 = b(((Integer) arrayList3.get(0)).intValue(), ((Integer) arrayList3.get(1)).intValue(), ((Integer) arrayList3.get(2)).intValue(), ((Integer) arrayList3.get(3)).intValue(), ((Integer) arrayList3.get(4)).intValue(), ((Integer) arrayList3.get(5)).intValue(), ((Integer) arrayList3.get(6)).intValue(), ((Integer) arrayList3.get(7)).intValue(), ((Integer) arrayList3.get(8)).intValue(), ((Integer) arrayList3.get(9)).intValue(), ((Integer) arrayList3.get(10)).intValue(), ((Integer) arrayList3.get(11)).intValue(), ((Integer) arrayList3.get(12)).intValue(), ((Integer) arrayList3.get(13)).intValue(), ((Integer) arrayList3.get(14)).intValue(), ((Integer) arrayList3.get(15)).intValue(), ((Integer) arrayList3.get(16)).intValue(), ((Integer) arrayList3.get(17)).intValue(), ((Integer) arrayList3.get(18)).intValue());
        Charset charset = StandardCharsets.ISO_8859_1;
        String c2 = c(2, 255, new String(h(new byte[]{-1}, b2.getBytes(charset)), charset));
        for (int i5 = 0; i5 < c2.length(); i5 += 3) {
            sb.append(a(c2.charAt(i5), c2.charAt(i5 + 1), c2.charAt(i5 + 2)));
        }
        return sb.toString();
    }

    public static String e(Object obj) {
        byte[] i;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            if (obj instanceof String) {
                i = i(g((String) obj));
            } else if (obj instanceof ArrayList) {
                i = i((ArrayList) obj);
            } else {
                throw new IllegalArgumentException("Invalid input type. Expected String or ArrayList.");
            }
            messageDigest.update(i);
            byte[] digest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            int length = digest.length;
            for (int i2 = 0; i2 < length; i2++) {
                sb.append(String.format("%02x", Byte.valueOf(digest[i2])));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public static ArrayList f(String str) {
        return g(e(g(e(str))));
    }

    public static ArrayList g(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        if (str.length() > 32) {
            char[] charArray = str.toCharArray();
            int length = charArray.length;
            while (i < length) {
                arrayList.add(Integer.valueOf(charArray[i]));
                i++;
            }
        } else {
            while (i < str.length()) {
                Integer[] numArr = a;
                arrayList.add(Integer.valueOf(numArr[str.charAt(i + 1)].intValue() | (numArr[str.charAt(i)].intValue() << 4)));
                i += 2;
            }
        }
        return arrayList;
    }

    public static byte[] h(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[256];
        byte[] bArr4 = new byte[256];
        byte[] bArr5 = new byte[bArr2.length];
        for (int i = 0; i < 256; i++) {
            bArr3[i] = (byte) i;
            bArr4[i] = bArr[i % bArr.length];
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 256; i3++) {
            byte b2 = bArr3[i3];
            i2 = (i2 + b2 + bArr4[i3]) & 255;
            bArr3[i3] = bArr3[i2];
            bArr3[i2] = b2;
        }
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < bArr2.length; i6++) {
            i4 = (i4 + 1) & 255;
            byte b3 = bArr3[i4];
            i5 = (i5 + b3) & 255;
            bArr3[i4] = bArr3[i5];
            byte b4 = b3;
            bArr3[i5] = b4;
            bArr5[i6] = (byte) (bArr3[(bArr3[i4] + b4) & 255] ^ bArr2[i6]);
        }
        return bArr5;
    }

    public static byte[] i(ArrayList arrayList) {
        byte[] bArr = new byte[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            bArr[i] = ((Integer) arrayList.get(i)).byteValue();
        }
        return bArr;
    }
}
