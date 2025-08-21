package com.beaglebuddy.ape;

import com.beaglebuddy.exception.ParseException;
import com.beaglebuddy.util.Utility;
import java.io.UnsupportedEncodingException;
/* loaded from: classes.dex */
public class APEFooter {
    private static final String ID = "APETAGEX";
    public static final int SIZE = 32;
    private static final int SIZE_ID = 8;
    private static final int SIZE_NUM_ITEMS = 4;
    private static final int SIZE_TAG_SIZE = 4;
    private static final int SIZE_VERSION = 4;
    private APEFlags flags;
    private String id;
    private int numItems;
    private int size;
    private int tagSize;
    private int version;

    public APEFooter(byte[] bArr) throws ParseException {
        this(bArr, "footer");
    }

    public APEFlags getFlags() {
        return this.flags;
    }

    public int getNumItems() {
        return this.numItems;
    }

    public int getSize() {
        return this.size;
    }

    public int getTagSize() {
        return this.tagSize;
    }

    public int getVersion() {
        return this.version;
    }

    public String toString() {
        return toString("footer");
    }

    public APEFooter(byte[] bArr, String str) throws ParseException {
        if (bArr.length >= 32) {
            try {
                this.id = new String(bArr, 0, 8, "ISO-8859-1");
            } catch (UnsupportedEncodingException unused) {
                this.id = new String(bArr, 0, 8);
            }
            if (this.id.equals(ID)) {
                int littleEndianBytesToInt = Utility.littleEndianBytesToInt(bArr, 8);
                this.version = littleEndianBytesToInt;
                if (littleEndianBytesToInt == 1000) {
                    this.version = 1;
                } else if (littleEndianBytesToInt == 2000) {
                    this.version = 2;
                } else {
                    throw new ParseException("Invalid version, " + this.version + ", in APE " + str + ".");
                }
                this.tagSize = Utility.littleEndianBytesToInt(bArr, 12);
                this.numItems = Utility.littleEndianBytesToInt(bArr, 16);
                this.flags = new APEFlags(bArr, 20);
                if (str.equals("footer") && !this.flags.isFooter()) {
                    throw new ParseException("Invalid APE footer flag type.");
                }
                if (str.equals("header") && !this.flags.isHeader()) {
                    throw new ParseException("Invalid APE header flag type.");
                }
                this.size = 32;
                return;
            }
            throw new ParseException("Invalid id, " + this.id + ", in APE " + str + ".");
        }
        throw new ParseException("Invalid size, " + bArr.length + ", of APE " + str + ".");
    }

    public String toString(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str + "\n");
        stringBuffer.append("      size.....: " + this.size + " bytes\n");
        stringBuffer.append("      id.......: " + this.id + "\n");
        stringBuffer.append("      version..: APEv" + this.version + "\n");
        stringBuffer.append("      tag size.: " + this.tagSize + " bytes\n");
        stringBuffer.append("      num items: " + this.numItems + "\n");
        StringBuilder sb = new StringBuilder();
        sb.append("      flags....: ");
        sb.append(this.flags);
        stringBuffer.append(sb.toString());
        return stringBuffer.toString();
    }
}
