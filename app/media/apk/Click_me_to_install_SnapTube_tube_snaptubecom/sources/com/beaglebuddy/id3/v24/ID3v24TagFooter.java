package com.beaglebuddy.id3.v24;

import com.beaglebuddy.exception.ParseException;
import com.beaglebuddy.id3.enums.ID3TagVersion;
import com.beaglebuddy.util.Utility;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
/* loaded from: classes.dex */
public class ID3v24TagFooter {
    private static final byte TAG_FOOTER_EXPERIMENTAL_INDICATOR_MASK = 32;
    private static final byte TAG_FOOTER_EXTENDED_HEADER_PRESENT_MASK = 64;
    private static final byte TAG_FOOTER_FOOTER_PRESENT_MASK = 16;
    public static final int TAG_FOOTER_SIZE = 10;
    private static final byte TAG_FOOTER_UNSYNCHRONIZATION_MASK = Byte.MIN_VALUE;
    private boolean dirty;
    private boolean experimentalIndicator;
    private boolean extendedHeaderPresent;
    private byte[] footer;
    private boolean footerPresent;
    private int tagSize;
    private boolean unsynchronization;
    private ID3TagVersion version;

    public ID3v24TagFooter() {
        this.footer = new byte[10];
        ID3TagVersion iD3TagVersion = ID3TagVersion.ID3V2_4_FOOTER;
        this.version = iD3TagVersion;
        this.tagSize = 0;
        this.unsynchronization = false;
        this.extendedHeaderPresent = false;
        this.experimentalIndicator = false;
        this.footerPresent = true;
        this.dirty = true;
        System.arraycopy(iD3TagVersion.getIdBytes(), 0, this.footer, 0, 5);
    }

    public int getSize() {
        return 10;
    }

    public int getTagSize() {
        return this.tagSize;
    }

    public ID3TagVersion getVersion() {
        return this.version;
    }

    public boolean isDirty() {
        return this.dirty;
    }

    public boolean isExperimentalIndicator() {
        return this.experimentalIndicator;
    }

    public boolean isExtendedHeaderPresent() {
        return this.extendedHeaderPresent;
    }

    public boolean isFooterPresent() {
        return this.footerPresent;
    }

    public boolean isUnsynchronization() {
        return this.unsynchronization;
    }

    public void save(OutputStream outputStream) throws IOException {
        if (!this.dirty) {
            outputStream.write(this.footer);
            this.dirty = false;
            return;
        }
        throw new IllegalStateException("The ID3v2.4 tag footer has been modified and requires setBuffer() to be called before it can be saved.");
    }

    public void setBuffer() {
        int i;
        int i2;
        int i3;
        int i4;
        System.arraycopy(this.version.getIdBytes(), 0, this.footer, 0, 5);
        byte[] bArr = this.footer;
        if (this.unsynchronization) {
            i = bArr[5] | TAG_FOOTER_UNSYNCHRONIZATION_MASK;
        } else {
            i = bArr[5] & Byte.MAX_VALUE;
        }
        byte b = (byte) i;
        bArr[5] = b;
        if (this.extendedHeaderPresent) {
            i2 = b | TAG_FOOTER_EXTENDED_HEADER_PRESENT_MASK;
        } else {
            i2 = b & (-65);
        }
        byte b2 = (byte) i2;
        bArr[5] = b2;
        if (this.experimentalIndicator) {
            i3 = b2 | TAG_FOOTER_EXPERIMENTAL_INDICATOR_MASK;
        } else {
            i3 = b2 & (-33);
        }
        byte b3 = (byte) i3;
        bArr[5] = b3;
        if (this.footerPresent) {
            i4 = b3 | TAG_FOOTER_FOOTER_PRESENT_MASK;
        } else {
            i4 = b3 & (-17);
        }
        bArr[5] = (byte) i4;
        System.arraycopy(Utility.synchsafeIntToBytes(this.tagSize), 0, this.footer, 6, 4);
        this.dirty = false;
    }

    public void setExperimentalIndicator(boolean z) {
        if (this.experimentalIndicator != z) {
            this.experimentalIndicator = z;
            this.dirty = true;
        }
    }

    public void setExtendedHeaderPresent(boolean z) {
        if (this.extendedHeaderPresent != z) {
            this.extendedHeaderPresent = z;
            this.dirty = true;
        }
    }

    public void setTagSize(int i) {
        if (i >= 0) {
            if (this.tagSize != i) {
                this.tagSize = i;
                this.dirty = true;
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Invalid ID3v2.4 tag size, " + i + ". It must be > 0.");
    }

    public void setUnsynchronization(boolean z) {
        if (this.unsynchronization != z) {
            this.unsynchronization = z;
            this.dirty = true;
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("ID3v2.4 tag footer\n");
        stringBuffer.append("   bytes..................: " + this.footer.length + " bytes\n");
        stringBuffer.append("                            " + Utility.hex(this.footer, 27) + "\n");
        stringBuffer.append("   version................: " + this.version + "\n");
        stringBuffer.append("   tag size...............: " + this.tagSize + " bytes\n");
        stringBuffer.append("   unsynchronization......: " + this.unsynchronization + "\n");
        stringBuffer.append("   extended header present: " + this.extendedHeaderPresent + "\n");
        stringBuffer.append("   experimental indicator.: " + this.experimentalIndicator + "\n");
        stringBuffer.append("   footer present.........: " + this.footerPresent + "\n");
        return stringBuffer.toString();
    }

    public void save(RandomAccessFile randomAccessFile) throws IOException {
        if (!this.dirty) {
            randomAccessFile.write(this.footer);
            this.dirty = false;
            return;
        }
        throw new IllegalStateException("The ID3v2.4 tag footer has been modified and requires setBuffer() to be called before it can be saved.");
    }

    public ID3v24TagFooter(ID3v24TagHeader iD3v24TagHeader) {
        this();
        this.tagSize = iD3v24TagHeader.getTagSize();
        this.unsynchronization = iD3v24TagHeader.isUnsynchronization();
        this.extendedHeaderPresent = iD3v24TagHeader.isExtendedHeaderPresent();
        this.experimentalIndicator = iD3v24TagHeader.isExperimentalIndicator();
        this.footerPresent = true;
        this.dirty = true;
    }

    public ID3v24TagFooter(InputStream inputStream) throws IOException, ParseException {
        this();
        ID3TagVersion readVersion = ID3TagVersion.readVersion(inputStream);
        this.version = readVersion;
        if (readVersion == ID3TagVersion.ID3V2_4_FOOTER) {
            byte[] bArr = new byte[5];
            if (inputStream.read(bArr) == 5) {
                System.arraycopy(bArr, 0, this.footer, 5, 5);
                byte b = bArr[0];
                this.unsynchronization = (b & TAG_FOOTER_UNSYNCHRONIZATION_MASK) != 0;
                this.extendedHeaderPresent = (b & TAG_FOOTER_EXTENDED_HEADER_PRESENT_MASK) != 0;
                this.experimentalIndicator = (b & TAG_FOOTER_EXPERIMENTAL_INDICATOR_MASK) != 0;
                this.footerPresent = (b & TAG_FOOTER_FOOTER_PRESENT_MASK) != 0;
                this.tagSize = Utility.bytesToSynchsafeInt(bArr, 1);
                this.dirty = false;
                return;
            }
            throw new IOException("Unable to read in the ID3v2.4 tag footer from the .mp3 file.");
        }
        throw new ParseException("Invalid ID3v2.4 tag footer id.");
    }
}
