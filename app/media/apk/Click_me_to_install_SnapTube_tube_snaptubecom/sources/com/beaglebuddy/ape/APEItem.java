package com.beaglebuddy.ape;

import com.beaglebuddy.ape.APEFlags;
import com.beaglebuddy.util.Utility;
import java.io.UnsupportedEncodingException;
/* loaded from: classes.dex */
public class APEItem {
    private static final int SIZE_FLAGS = 4;
    private static final int SIZE_VALUE = 4;
    private APEFlags flags;
    private String key;
    private int size;
    private byte[] value;

    public APEItem(byte[] bArr, int i) {
        int littleEndianBytesToInt = Utility.littleEndianBytesToInt(bArr, i);
        this.flags = new APEFlags(bArr, i + 4);
        int i2 = i + 8;
        String string = getString(bArr, i2);
        this.key = string;
        this.size = string.length() + 9 + littleEndianBytesToInt;
        this.value = new byte[littleEndianBytesToInt];
        byte[] bArr2 = this.value;
        System.arraycopy(bArr, i2 + this.key.length() + 1, bArr2, 0, bArr2.length);
    }

    private static String getString(byte[] bArr, int i) {
        int i2 = i;
        while (i2 < bArr.length && bArr[i2] != 0) {
            i2++;
        }
        return new String(bArr, i, i2 - i);
    }

    public byte[] getBinaryValue() {
        return this.value;
    }

    public APEFlags getFlags() {
        return this.flags;
    }

    public String getKey() {
        return this.key;
    }

    public int getSize() {
        return this.size;
    }

    public String getTextValue() {
        try {
            return new String(this.value, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return new String(this.value);
        }
    }

    public APEFlags.Type getType() {
        return this.flags.getType();
    }

    public boolean isValueBinary() {
        if (this.flags.getType() == APEFlags.Type.BINARY) {
            return true;
        }
        return false;
    }

    public boolean isValueText() {
        if (this.flags.getType() != APEFlags.Type.BINARY) {
            return true;
        }
        return false;
    }

    public String toString() {
        String textValue;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("item\n");
        stringBuffer.append("      size.: " + this.size + " bytes\n");
        stringBuffer.append("      key..: " + this.key + "\n");
        StringBuilder sb = new StringBuilder();
        sb.append("      value: ");
        if (this.flags.getType() == APEFlags.Type.BINARY) {
            textValue = Utility.hex(this.value, 13);
        } else {
            textValue = getTextValue();
        }
        sb.append(textValue);
        sb.append("\n");
        stringBuffer.append(sb.toString());
        stringBuffer.append("      flags: " + this.flags);
        return stringBuffer.toString();
    }
}
