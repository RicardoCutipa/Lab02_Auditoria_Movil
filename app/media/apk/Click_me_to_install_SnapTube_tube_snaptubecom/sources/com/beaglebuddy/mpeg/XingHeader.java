package com.beaglebuddy.mpeg;

import com.beaglebuddy.exception.ParseException;
import com.beaglebuddy.mpeg.enums.BitrateType;
import com.beaglebuddy.util.Utility;
import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes.dex */
public class XingHeader {
    private static final int HEADER_FLAGS_SIZE = 4;
    private static final byte HEADER_FLAG_BYTE_INDEX = 7;
    private static final String HEADER_ID_INFO = "Info";
    private static final int HEADER_ID_SIZE = 4;
    private static final String HEADER_ID_XING = "Xing";
    public static final int HEADER_MAX_SIZE = 120;
    public static final int HEADER_MIN_SIZE = 8;
    private static final byte HEADER_NUM_BYTES_FLAG = 2;
    private static final int HEADER_NUM_BYTES_SIZE = 4;
    private static final byte HEADER_NUM_FRAMES_FLAG = 1;
    private static final int HEADER_NUM_FRAMES_SIZE = 4;
    private static final byte HEADER_QUALITY_INDICATOR_FLAG = 8;
    private static final int HEADER_QUALITY_INDICATOR_SIZE = 4;
    private static final byte HEADER_TABLE_OF_CONTENTS_FLAG = 4;
    private static final int HEADER_TABLE_OF_CONTENTS_SIZE = 100;
    private byte[] buffer;
    private String id;
    private int numBytes;
    private boolean numBytesPresent;
    private int numFrames;
    private boolean numFramesPresent;
    private int quality;
    private boolean qualityIndicatorPresent;
    private int size;
    private byte[] tableOfContents;
    private boolean tableOfContentsPresent;

    public XingHeader() {
        this.id = HEADER_ID_XING;
        this.numFramesPresent = false;
        this.numBytesPresent = false;
        this.tableOfContentsPresent = false;
        this.qualityIndicatorPresent = false;
        this.numFrames = 0;
        this.numBytes = 0;
        this.tableOfContents = null;
        this.quality = 0;
        this.size = 0;
        this.buffer = null;
    }

    private byte[] readBytes(InputStream inputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        if (inputStream.read(bArr) == i) {
            System.arraycopy(bArr, 0, this.buffer, this.size, i);
            this.size += i;
            return bArr;
        }
        throw new IOException("Unable to read the Xing header from the mpeg audio frame in the mp3 file.");
    }

    public BitrateType getBitrateType() {
        if (this.id.equals(HEADER_ID_INFO)) {
            return BitrateType.CBR;
        }
        return BitrateType.VBR;
    }

    public String getId() {
        return this.id;
    }

    public int getNumBytes() throws IllegalStateException {
        if (this.numBytesPresent) {
            return this.numBytes;
        }
        throw new IllegalStateException("The method getNumBytes() may not be invoked as the number of bytes present flag is false.");
    }

    public int getNumFrames() throws IllegalStateException {
        if (this.numFramesPresent) {
            return this.numFrames;
        }
        throw new IllegalStateException("The method getNumFrames() may not be invoked as the number of frames present flag is false.");
    }

    public int getQuality() throws IllegalStateException {
        if (this.qualityIndicatorPresent) {
            return this.quality;
        }
        throw new IllegalStateException("The method getQuality() may not be invoked as the quality indicator present flag is false.");
    }

    public int getSize() {
        return this.size;
    }

    public int getTOCOffset(int i) throws IllegalStateException {
        if (this.tableOfContentsPresent) {
            if (this.numBytesPresent) {
                return (int) ((this.tableOfContents[i] / 256.0d) * this.numBytes);
            }
            throw new IllegalStateException("The method getTOCOffset() may not be invoked as the number of bytes present flag is false.");
        }
        throw new IllegalStateException("The method getTOCOffset() may not be invoked as the table of contents present flag is false.");
    }

    public byte[] getTableOfContents() throws IllegalStateException {
        if (this.tableOfContentsPresent) {
            return this.tableOfContents;
        }
        throw new IllegalStateException("The method getTableOfContents() may not be invoked as the table of contents present flag is false.");
    }

    public boolean isNumBytesPresent() {
        return this.numBytesPresent;
    }

    public boolean isNumFramesPresent() {
        return this.numFramesPresent;
    }

    public boolean isQualityIndicatorPresent() {
        return this.qualityIndicatorPresent;
    }

    public boolean isTableOfContentsPresent() {
        return this.tableOfContentsPresent;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Xing header\n");
        stringBuffer.append("   size.....................: " + this.size + " bytes\n");
        stringBuffer.append("   bytes....................: " + Utility.hex(this.buffer, 30) + "\n");
        stringBuffer.append("   id.......................: " + this.id + "\n");
        stringBuffer.append("   num frames present.......: " + this.numFramesPresent + "\n");
        stringBuffer.append("   num bytes present........: " + this.numBytesPresent + "\n");
        stringBuffer.append("   table of contents present: " + this.tableOfContentsPresent + "\n");
        StringBuilder sb = new StringBuilder();
        sb.append("   quality present..........: ");
        sb.append(this.qualityIndicatorPresent);
        stringBuffer.append(sb.toString());
        if (this.numFramesPresent) {
            stringBuffer.append("\n   num frames...............: " + this.numFrames);
        }
        if (this.numBytesPresent) {
            stringBuffer.append("\n   num bytes................: " + this.numBytes);
        }
        if (this.qualityIndicatorPresent) {
            stringBuffer.append("\n   quality..................: " + this.quality);
        }
        if (this.tableOfContentsPresent) {
            stringBuffer.append("\n   num TOC entries..........: " + this.tableOfContents.length);
        }
        if (this.tableOfContentsPresent) {
            stringBuffer.append("\n   TOC entries..............: " + Utility.hex(this.tableOfContents, 30));
        }
        return stringBuffer.toString();
    }

    public XingHeader(InputStream inputStream) throws IOException, ParseException {
        this.buffer = new byte[120];
        byte[] readBytes = readBytes(inputStream, 4);
        String str = new String(readBytes);
        this.id = str;
        if (!str.equals(HEADER_ID_INFO) && !this.id.equals(HEADER_ID_XING)) {
            throw new ParseException("Invalid id, " + this.id + ", in Xing header.  It must be " + HEADER_ID_INFO + " or " + HEADER_ID_XING + ".", readBytes);
        }
        byte b = readBytes(inputStream, 4)[3];
        boolean z = (b & HEADER_NUM_FRAMES_FLAG) != 0;
        this.numFramesPresent = z;
        this.numBytesPresent = (b & HEADER_NUM_BYTES_FLAG) != 0;
        this.tableOfContentsPresent = (b & HEADER_TABLE_OF_CONTENTS_FLAG) != 0;
        this.qualityIndicatorPresent = (b & HEADER_QUALITY_INDICATOR_FLAG) != 0;
        if (z) {
            this.numFrames = Utility.bytesToInt(readBytes(inputStream, 4));
        }
        if (this.numBytesPresent) {
            this.numBytes = Utility.bytesToInt(readBytes(inputStream, 4));
        }
        if (this.tableOfContentsPresent) {
            this.tableOfContents = readBytes(inputStream, 100);
        }
        if (this.qualityIndicatorPresent) {
            int bytesToInt = Utility.bytesToInt(readBytes(inputStream, 4));
            this.quality = bytesToInt;
            if (bytesToInt < 0 || bytesToInt > 100) {
                throw new ParseException("Invalid quality value, " + this.quality + ", in the Xing header.  It must be 0 <= qaulity <= 100.", new byte[this.size]);
            }
        }
        int i = this.size;
        byte[] bArr = this.buffer;
        if (i != bArr.length) {
            byte[] bArr2 = new byte[i];
            System.arraycopy(bArr, 0, bArr2, 0, i);
            int i2 = this.size;
            byte[] bArr3 = new byte[i2];
            this.buffer = bArr3;
            System.arraycopy(bArr2, 0, bArr3, 0, i2);
        }
    }

    public XingHeader(byte[] bArr, int i) throws ParseException {
        try {
            String str = new String(bArr, i, 4);
            this.id = str;
            if (!str.equals(HEADER_ID_INFO) && !this.id.equals(HEADER_ID_XING)) {
                throw new ParseException("Invalid id, " + this.id + ", in Xing header.  It must be " + HEADER_ID_INFO + " or " + HEADER_ID_XING + ".", bArr);
            }
            byte b = bArr[i + 7];
            boolean z = true;
            boolean z2 = (b & HEADER_NUM_FRAMES_FLAG) != 0;
            this.numFramesPresent = z2;
            this.numBytesPresent = (b & HEADER_NUM_BYTES_FLAG) != 0;
            this.tableOfContentsPresent = (b & HEADER_TABLE_OF_CONTENTS_FLAG) != 0;
            if ((b & HEADER_QUALITY_INDICATOR_FLAG) == 0) {
                z = false;
            }
            this.qualityIndicatorPresent = z;
            this.size = 8;
            if (z2) {
                byte[] bArr2 = new byte[4];
                System.arraycopy(bArr, i + 8, bArr2, 0, 4);
                this.numFrames = Utility.bytesToInt(bArr2);
                this.size += 4;
            }
            if (this.numBytesPresent) {
                byte[] bArr3 = new byte[4];
                System.arraycopy(bArr, this.size + i, bArr3, 0, 4);
                this.numBytes = Utility.bytesToInt(bArr3);
                this.size += 4;
            }
            if (this.tableOfContentsPresent) {
                byte[] bArr4 = new byte[100];
                this.tableOfContents = bArr4;
                System.arraycopy(bArr, this.size + i, bArr4, 0, bArr4.length);
                this.size += this.tableOfContents.length;
            }
            if (this.qualityIndicatorPresent) {
                byte[] bArr5 = new byte[4];
                System.arraycopy(bArr, this.size + i, bArr5, 0, 4);
                int bytesToInt = Utility.bytesToInt(bArr5);
                this.quality = bytesToInt;
                this.size += 4;
                if (bytesToInt < 0 || bytesToInt > 100) {
                    throw new ParseException("Invalid quality value, " + this.quality + ", in the Xing header.  It must be 0 <= qaulity <= 100.", new byte[0]);
                }
            }
            int i2 = this.size;
            byte[] bArr6 = new byte[i2];
            this.buffer = bArr6;
            System.arraycopy(bArr, i, bArr6, 0, i2);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ParseException("Insufficient bytes to parse the Xing header.", bArr);
        }
    }
}
