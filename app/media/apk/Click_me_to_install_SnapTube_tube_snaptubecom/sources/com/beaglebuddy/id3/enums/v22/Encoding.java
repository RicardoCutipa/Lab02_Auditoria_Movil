package com.beaglebuddy.id3.enums.v22;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.charset.Charset;
/* loaded from: classes.dex */
public enum Encoding {
    ISO_8859_1("ISO-8859-1", Charset.forName("ISO-8859-1"), 1),
    UTF_16(C.UTF16_NAME, Charset.forName(C.UTF16_NAME), 2);
    
    private Charset characterSet;
    private String name;
    private int numBytesInNullTerminator;

    Encoding(String str, Charset charset, int i) {
        this.name = str;
        this.characterSet = charset;
        this.numBytesInNullTerminator = i;
    }

    public Charset getCharacterSet() {
        return this.characterSet;
    }

    public String getName() {
        return this.name;
    }

    public int getNumBytesInNullTerminator() {
        return this.numBytesInNullTerminator;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "" + ordinal() + " - " + this.name;
    }

    public static Encoding valueOf(byte b) throws IllegalArgumentException {
        Encoding[] values;
        for (Encoding encoding : values()) {
            if (b == encoding.ordinal()) {
                return encoding;
            }
        }
        throw new IllegalArgumentException("Invalid ID3v2.2 encoding " + ((int) b) + ".  It must be either 0 or 1.");
    }
}
