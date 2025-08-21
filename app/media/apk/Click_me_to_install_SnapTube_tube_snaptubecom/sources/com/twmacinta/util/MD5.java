package com.twmacinta.util;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import o.kg4;
import o.x14;
/* loaded from: classes4.dex */
public class MD5 {
    public static byte[] c = {Byte.MIN_VALUE, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    public static boolean d = false;
    public static boolean e = true;
    public static final char[] f = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public MD5State a;
    public MD5State b;

    public MD5(Context context) {
        if (e) {
            l(context);
        }
        d();
    }

    private native void Transform_native(int[] iArr, byte[] bArr, int i, int i2);

    public static final synchronized void l(Context context) {
        synchronized (MD5.class) {
            if (!e) {
                return;
            }
            d = m(context);
            e = false;
        }
    }

    public static final synchronized boolean m(Context context) {
        boolean d2;
        synchronized (MD5.class) {
            d2 = x14.d(context, "fastmd5_v1");
        }
        return d2;
    }

    public static String n(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = f;
            cArr[i] = cArr2[(b >>> 4) & 15];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public static byte[] o(Context context, File file) {
        if (file.exists()) {
            kg4 kg4Var = null;
            try {
                long length = file.length();
                if (length < 512) {
                    length = 512;
                }
                if (length > PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                    length = 65536;
                }
                byte[] bArr = new byte[(int) length];
                kg4 kg4Var2 = new kg4(context, new FileInputStream(file));
                while (kg4Var2.read(bArr) != -1) {
                    try {
                    } catch (IOException e2) {
                        e = e2;
                        kg4Var = kg4Var2;
                        if (kg4Var != null) {
                            try {
                                kg4Var.close();
                            } catch (Exception unused) {
                            }
                        }
                        throw e;
                    }
                }
                kg4Var2.close();
                return kg4Var2.a();
            } catch (IOException e3) {
                e = e3;
            }
        } else {
            throw new FileNotFoundException(file.toString());
        }
    }

    public final void a(byte[] bArr, int i, int[] iArr) {
        iArr[0] = (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | (bArr[i + 3] << 24);
        iArr[1] = (bArr[i + 4] & 255) | ((bArr[i + 5] & 255) << 8) | ((bArr[i + 6] & 255) << 16) | (bArr[i + 7] << 24);
        iArr[2] = (bArr[i + 8] & 255) | ((bArr[i + 9] & 255) << 8) | ((bArr[i + 10] & 255) << 16) | (bArr[i + 11] << 24);
        iArr[3] = (bArr[i + 12] & 255) | ((bArr[i + 13] & 255) << 8) | ((bArr[i + 14] & 255) << 16) | (bArr[i + 15] << 24);
        iArr[4] = (bArr[i + 16] & 255) | ((bArr[i + 17] & 255) << 8) | ((bArr[i + 18] & 255) << 16) | (bArr[i + 19] << 24);
        iArr[5] = (bArr[i + 20] & 255) | ((bArr[i + 21] & 255) << 8) | ((bArr[i + 22] & 255) << 16) | (bArr[i + 23] << 24);
        iArr[6] = (bArr[i + 24] & 255) | ((bArr[i + 25] & 255) << 8) | ((bArr[i + 26] & 255) << 16) | (bArr[i + 27] << 24);
        iArr[7] = (bArr[i + 28] & 255) | ((bArr[i + 29] & 255) << 8) | ((bArr[i + 30] & 255) << 16) | (bArr[i + 31] << 24);
        iArr[8] = (bArr[i + 32] & 255) | ((bArr[i + 33] & 255) << 8) | ((bArr[i + 34] & 255) << 16) | (bArr[i + 35] << 24);
        iArr[9] = (bArr[i + 36] & 255) | ((bArr[i + 37] & 255) << 8) | ((bArr[i + 38] & 255) << 16) | (bArr[i + 39] << 24);
        iArr[10] = (bArr[i + 40] & 255) | ((bArr[i + 41] & 255) << 8) | ((bArr[i + 42] & 255) << 16) | (bArr[i + 43] << 24);
        iArr[11] = (bArr[i + 44] & 255) | ((bArr[i + 45] & 255) << 8) | ((bArr[i + 46] & 255) << 16) | (bArr[i + 47] << 24);
        iArr[12] = (bArr[i + 48] & 255) | ((bArr[i + 49] & 255) << 8) | ((bArr[i + 50] & 255) << 16) | (bArr[i + 51] << 24);
        iArr[13] = (bArr[i + 52] & 255) | ((bArr[i + 53] & 255) << 8) | ((bArr[i + 54] & 255) << 16) | (bArr[i + 55] << 24);
        iArr[14] = (bArr[i + 56] & 255) | ((bArr[i + 57] & 255) << 8) | ((bArr[i + 58] & 255) << 16) | (bArr[i + 59] << 24);
        iArr[15] = (bArr[i + 63] << 24) | (bArr[i + 60] & 255) | ((bArr[i + 61] & 255) << 8) | ((bArr[i + 62] & 255) << 16);
    }

    public final byte[] b(int[] iArr, int i) {
        byte[] bArr = new byte[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3 += 4) {
            int i4 = iArr[i2];
            bArr[i3] = (byte) (i4 & 255);
            bArr[i3 + 1] = (byte) ((i4 >>> 8) & 255);
            bArr[i3 + 2] = (byte) ((i4 >>> 16) & 255);
            bArr[i3 + 3] = (byte) ((i4 >>> 24) & 255);
            i2++;
        }
        return bArr;
    }

    public synchronized byte[] c() {
        int i;
        try {
            if (this.b == null) {
                MD5State mD5State = new MD5State(this.a);
                long j = mD5State.count;
                byte[] b = b(new int[]{(int) (j << 3), (int) (j >> 29)}, 8);
                int i2 = (int) (mD5State.count & 63);
                if (i2 < 56) {
                    i = 56 - i2;
                } else {
                    i = 120 - i2;
                }
                h(mD5State, c, 0, i);
                h(mD5State, b, 0, 8);
                this.b = mD5State;
            }
        } catch (Throwable th) {
            throw th;
        }
        return b(this.b.state, 16);
    }

    public synchronized void d() {
        this.a = new MD5State();
        this.b = null;
    }

    public final void e(MD5State mD5State, byte[] bArr, int i, int[] iArr) {
        int[] iArr2 = mD5State.state;
        int i2 = iArr2[0];
        int i3 = iArr2[1];
        int i4 = iArr2[2];
        int i5 = iArr2[3];
        a(bArr, i, iArr);
        int i6 = (i3 & i4) | ((~i3) & i5);
        int i7 = iArr[0];
        int i8 = i2 + ((i6 + i7) - 680876936);
        int i9 = ((i8 >>> 25) | (i8 << 7)) + i3;
        int i10 = (i9 & i3) | ((~i9) & i4);
        int i11 = iArr[1];
        int i12 = i5 + ((i10 + i11) - 389564586);
        int i13 = ((i12 >>> 20) | (i12 << 12)) + i9;
        int i14 = (i13 & i9) | ((~i13) & i3);
        int i15 = iArr[2];
        int i16 = i4 + i14 + i15 + 606105819;
        int i17 = ((i16 >>> 15) | (i16 << 17)) + i13;
        int i18 = (i17 & i13) | ((~i17) & i9);
        int i19 = iArr[3];
        int i20 = i3 + ((i18 + i19) - 1044525330);
        int i21 = ((i20 >>> 10) | (i20 << 22)) + i17;
        int i22 = (i21 & i17) | ((~i21) & i13);
        int i23 = iArr[4];
        int i24 = i9 + ((i22 + i23) - 176418897);
        int i25 = ((i24 >>> 25) | (i24 << 7)) + i21;
        int i26 = iArr[5];
        int i27 = i13 + (((~i25) & i17) | (i25 & i21)) + i26 + 1200080426;
        int i28 = ((i27 >>> 20) | (i27 << 12)) + i25;
        int i29 = (i28 & i25) | ((~i28) & i21);
        int i30 = iArr[6];
        int i31 = i17 + ((i29 + i30) - 1473231341);
        int i32 = ((i31 << 17) | (i31 >>> 15)) + i28;
        int i33 = (i32 & i28) | ((~i32) & i25);
        int i34 = iArr[7];
        int i35 = i21 + ((i33 + i34) - 45705983);
        int i36 = ((i35 >>> 10) | (i35 << 22)) + i32;
        int i37 = (i36 & i32) | ((~i36) & i28);
        int i38 = iArr[8];
        int i39 = i25 + i37 + i38 + 1770035416;
        int i40 = ((i39 >>> 25) | (i39 << 7)) + i36;
        int i41 = (~i40) & i32;
        int i42 = iArr[9];
        int i43 = i28 + (((i41 | (i40 & i36)) + i42) - 1958414417);
        int i44 = ((i43 << 12) | (i43 >>> 20)) + i40;
        int i45 = iArr[10];
        int i46 = i32 + ((((i44 & i40) | ((~i44) & i36)) + i45) - 42063);
        int i47 = ((i46 << 17) | (i46 >>> 15)) + i44;
        int i48 = iArr[11];
        int i49 = i36 + ((((i47 & i44) | ((~i47) & i40)) + i48) - 1990404162);
        int i50 = ((i49 << 22) | (i49 >>> 10)) + i47;
        int i51 = iArr[12];
        int i52 = i40 + ((i50 & i47) | ((~i50) & i44)) + i51 + 1804603682;
        int i53 = ((i52 >>> 25) | (i52 << 7)) + i50;
        int i54 = (i53 & i50) | ((~i53) & i47);
        int i55 = iArr[13];
        int i56 = i44 + ((i54 + i55) - 40341101);
        int i57 = ((i56 >>> 20) | (i56 << 12)) + i53;
        int i58 = ~i57;
        int i59 = iArr[14];
        int i60 = i47 + ((((i57 & i53) | (i58 & i50)) + i59) - 1502002290);
        int i61 = ((i60 >>> 15) | (i60 << 17)) + i57;
        int i62 = ~i61;
        int i63 = iArr[15];
        int i64 = i50 + ((i61 & i57) | (i62 & i53)) + i63 + 1236535329;
        int i65 = ((i64 >>> 10) | (i64 << 22)) + i61;
        int i66 = i53 + ((((i65 & i57) | (i58 & i61)) + i11) - 165796510);
        int i67 = ((i66 >>> 27) | (i66 << 5)) + i65;
        int i68 = i57 + ((((i67 & i61) | (i62 & i65)) + i30) - 1069501632);
        int i69 = ((i68 >>> 23) | (i68 << 9)) + i67;
        int i70 = i61 + ((i69 & i65) | ((~i65) & i67)) + i48 + 643717713;
        int i71 = ((i70 >>> 18) | (i70 << 14)) + i69;
        int i72 = i65 + ((((i71 & i67) | ((~i67) & i69)) + i7) - 373897302);
        int i73 = ((i72 >>> 12) | (i72 << 20)) + i71;
        int i74 = i67 + ((((i73 & i69) | ((~i69) & i71)) + i26) - 701558691);
        int i75 = ((i74 >>> 27) | (i74 << 5)) + i73;
        int i76 = i69 + ((i75 & i71) | ((~i71) & i73)) + i45 + 38016083;
        int i77 = ((i76 >>> 23) | (i76 << 9)) + i75;
        int i78 = i71 + ((((i77 & i73) | ((~i73) & i75)) + i63) - 660478335);
        int i79 = ((i78 >>> 18) | (i78 << 14)) + i77;
        int i80 = i73 + ((((i79 & i75) | ((~i75) & i77)) + i23) - 405537848);
        int i81 = ((i80 >>> 12) | (i80 << 20)) + i79;
        int i82 = i75 + ((i81 & i77) | ((~i77) & i79)) + i42 + 568446438;
        int i83 = ((i82 >>> 27) | (i82 << 5)) + i81;
        int i84 = i77 + ((((i83 & i79) | ((~i79) & i81)) + i59) - 1019803690);
        int i85 = ((i84 >>> 23) | (i84 << 9)) + i83;
        int i86 = i79 + ((((i85 & i81) | ((~i81) & i83)) + i19) - 187363961);
        int i87 = ((i86 >>> 18) | (i86 << 14)) + i85;
        int i88 = i81 + ((i87 & i83) | ((~i83) & i85)) + i38 + 1163531501;
        int i89 = ((i88 >>> 12) | (i88 << 20)) + i87;
        int i90 = i83 + ((((i89 & i85) | ((~i85) & i87)) + i55) - 1444681467);
        int i91 = ((i90 >>> 27) | (i90 << 5)) + i89;
        int i92 = i85 + ((((i91 & i87) | ((~i87) & i89)) + i15) - 51403784);
        int i93 = ((i92 >>> 23) | (i92 << 9)) + i91;
        int i94 = i87 + ((i93 & i89) | ((~i89) & i91)) + i34 + 1735328473;
        int i95 = ((i94 >>> 18) | (i94 << 14)) + i93;
        int i96 = i89 + ((((i95 & i91) | ((~i91) & i93)) + i51) - 1926607734);
        int i97 = ((i96 >>> 12) | (i96 << 20)) + i95;
        int i98 = i91 + ((((i97 ^ i95) ^ i93) + i26) - 378558);
        int i99 = ((i98 >>> 28) | (i98 << 4)) + i97;
        int i100 = i93 + ((((i99 ^ i97) ^ i95) + i38) - 2022574463);
        int i101 = ((i100 >>> 21) | (i100 << 11)) + i99;
        int i102 = i95 + ((i101 ^ i99) ^ i97) + i48 + 1839030562;
        int i103 = ((i102 >>> 16) | (i102 << 16)) + i101;
        int i104 = i97 + ((((i103 ^ i101) ^ i99) + i59) - 35309556);
        int i105 = ((i104 >>> 9) | (i104 << 23)) + i103;
        int i106 = i99 + ((((i105 ^ i103) ^ i101) + i11) - 1530992060);
        int i107 = ((i106 >>> 28) | (i106 << 4)) + i105;
        int i108 = i101 + ((i107 ^ i105) ^ i103) + i23 + 1272893353;
        int i109 = ((i108 >>> 21) | (i108 << 11)) + i107;
        int i110 = i103 + ((((i109 ^ i107) ^ i105) + i34) - 155497632);
        int i111 = ((i110 >>> 16) | (i110 << 16)) + i109;
        int i112 = i105 + ((((i111 ^ i109) ^ i107) + i45) - 1094730640);
        int i113 = ((i112 >>> 9) | (i112 << 23)) + i111;
        int i114 = i107 + ((i113 ^ i111) ^ i109) + i55 + 681279174;
        int i115 = ((i114 >>> 28) | (i114 << 4)) + i113;
        int i116 = i109 + ((((i115 ^ i113) ^ i111) + i7) - 358537222);
        int i117 = ((i116 >>> 21) | (i116 << 11)) + i115;
        int i118 = i111 + ((((i117 ^ i115) ^ i113) + i19) - 722521979);
        int i119 = ((i118 >>> 16) | (i118 << 16)) + i117;
        int i120 = i113 + ((i119 ^ i117) ^ i115) + i30 + 76029189;
        int i121 = ((i120 >>> 9) | (i120 << 23)) + i119;
        int i122 = i115 + ((((i121 ^ i119) ^ i117) + i42) - 640364487);
        int i123 = ((i122 >>> 28) | (i122 << 4)) + i121;
        int i124 = i117 + ((((i123 ^ i121) ^ i119) + i51) - 421815835);
        int i125 = ((i124 >>> 21) | (i124 << 11)) + i123;
        int i126 = i119 + ((i125 ^ i123) ^ i121) + i63 + 530742520;
        int i127 = ((i126 >>> 16) | (i126 << 16)) + i125;
        int i128 = i121 + ((((i127 ^ i125) ^ i123) + i15) - 995338651);
        int i129 = ((i128 >>> 9) | (i128 << 23)) + i127;
        int i130 = i123 + (((((~i125) | i129) ^ i127) + i7) - 198630844);
        int i131 = ((i130 >>> 26) | (i130 << 6)) + i129;
        int i132 = i125 + (((~i127) | i131) ^ i129) + i34 + 1126891415;
        int i133 = ((i132 >>> 22) | (i132 << 10)) + i131;
        int i134 = i127 + (((((~i129) | i133) ^ i131) + i59) - 1416354905);
        int i135 = ((i134 >>> 17) | (i134 << 15)) + i133;
        int i136 = i129 + (((((~i131) | i135) ^ i133) + i26) - 57434055);
        int i137 = ((i136 >>> 11) | (i136 << 21)) + i135;
        int i138 = i131 + (((~i133) | i137) ^ i135) + i51 + 1700485571;
        int i139 = ((i138 >>> 26) | (i138 << 6)) + i137;
        int i140 = i133 + (((((~i135) | i139) ^ i137) + i19) - 1894986606);
        int i141 = ((i140 >>> 22) | (i140 << 10)) + i139;
        int i142 = i135 + (((((~i137) | i141) ^ i139) + i45) - 1051523);
        int i143 = ((i142 >>> 17) | (i142 << 15)) + i141;
        int i144 = i137 + (((((~i139) | i143) ^ i141) + i11) - 2054922799);
        int i145 = ((i144 >>> 11) | (i144 << 21)) + i143;
        int i146 = i139 + (((~i141) | i145) ^ i143) + i38 + 1873313359;
        int i147 = ((i146 >>> 26) | (i146 << 6)) + i145;
        int i148 = i141 + (((((~i143) | i147) ^ i145) + i63) - 30611744);
        int i149 = ((i148 >>> 22) | (i148 << 10)) + i147;
        int i150 = i143 + (((((~i145) | i149) ^ i147) + i30) - 1560198380);
        int i151 = ((i150 << 15) | (i150 >>> 17)) + i149;
        int i152 = i145 + (((~i147) | i151) ^ i149) + i55 + 1309151649;
        int i153 = ((i152 << 21) | (i152 >>> 11)) + i151;
        int i154 = i147 + (((((~i149) | i153) ^ i151) + i23) - 145523070);
        int i155 = ((i154 << 6) | (i154 >>> 26)) + i153;
        int i156 = i149 + (((((~i151) | i155) ^ i153) + i48) - 1120210379);
        int i157 = ((i156 >>> 22) | (i156 << 10)) + i155;
        int i158 = i151 + (((~i153) | i157) ^ i155) + i15 + 718787259;
        int i159 = ((i158 >>> 17) | (i158 << 15)) + i157;
        int i160 = i153 + (((((~i155) | i159) ^ i157) + i42) - 343485551);
        int[] iArr3 = mD5State.state;
        iArr3[0] = iArr3[0] + i155;
        int i161 = iArr3[1];
        iArr3[1] = i161 + ((i160 >>> 11) | (i160 << 21)) + i159;
        iArr3[2] = iArr3[2] + i159;
        iArr3[3] = iArr3[3] + i157;
    }

    public void f(byte b) {
        j(new byte[]{b}, 1);
    }

    public void g(int i) {
        f((byte) (i & 255));
    }

    public void h(MD5State mD5State, byte[] bArr, int i, int i2) {
        int i3;
        this.b = null;
        this.a = mD5State;
        if (i2 - i > bArr.length) {
            i2 = bArr.length - i;
        }
        long j = mD5State.count;
        int i4 = (int) (63 & j);
        mD5State.count = j + i2;
        int i5 = 64 - i4;
        int i6 = 0;
        if (i2 >= i5) {
            if (d) {
                if (i5 == 64) {
                    i5 = 0;
                } else {
                    for (int i7 = 0; i7 < i5; i7++) {
                        mD5State.buffer[i7 + i4] = bArr[i7 + i];
                    }
                    Transform_native(mD5State.state, mD5State.buffer, 0, 64);
                }
                int i8 = i2 - i5;
                i3 = ((i8 / 64) * 64) + i5;
                int i9 = i5 + i;
                while (i8 > 65536) {
                    Transform_native(mD5State.state, bArr, i9, 65536);
                    i8 -= 65536;
                    i9 += 65536;
                }
                Transform_native(mD5State.state, bArr, i9, i8);
            } else {
                int[] iArr = new int[16];
                if (i5 == 64) {
                    i5 = 0;
                } else {
                    for (int i10 = 0; i10 < i5; i10++) {
                        mD5State.buffer[i10 + i4] = bArr[i10 + i];
                    }
                    e(mD5State, mD5State.buffer, 0, iArr);
                }
                i3 = i5;
                while (i3 + 63 < i2) {
                    e(mD5State, bArr, i3 + i, iArr);
                    i3 += 64;
                }
            }
            i6 = i3;
            i4 = 0;
        }
        if (i6 < i2) {
            for (int i11 = i6; i11 < i2; i11++) {
                mD5State.buffer[(i4 + i11) - i6] = bArr[i11 + i];
            }
        }
    }

    public void i(byte[] bArr) {
        k(bArr, 0, bArr.length);
    }

    public void j(byte[] bArr, int i) {
        h(this.a, bArr, 0, i);
    }

    public void k(byte[] bArr, int i, int i2) {
        h(this.a, bArr, i, i2);
    }

    public MD5(Context context, MD5State mD5State) {
        if (mD5State != null) {
            if (e) {
                l(context);
            }
            this.a = mD5State;
            this.b = null;
            return;
        }
        throw new IllegalArgumentException("state cannot be null");
    }
}
