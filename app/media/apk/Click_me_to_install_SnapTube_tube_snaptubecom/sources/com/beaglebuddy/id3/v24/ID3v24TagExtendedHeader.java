package com.beaglebuddy.id3.v24;

import com.beaglebuddy.id3.enums.v24.ImageEncodingRestriction;
import com.beaglebuddy.id3.enums.v24.ImageSizeRestriction;
import com.beaglebuddy.id3.enums.v24.TagSizeRestriction;
import com.beaglebuddy.id3.enums.v24.TextEncodingRestriction;
import com.beaglebuddy.id3.enums.v24.TextSizeRestriction;
import com.beaglebuddy.util.Utility;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
/* loaded from: classes.dex */
public class ID3v24TagExtendedHeader {
    private static final int TAG_EXTENDED_HEADER_BASE_SIZE = 6;
    private static final byte TAG_EXTENDED_HEADER_CRC_DATA_LENGTH = 5;
    private static final byte TAG_EXTENDED_HEADER_CRC_MASK = 32;
    private static final int TAG_EXTENDED_HEADER_NUM_FLAG_BYTES = 1;
    private static final byte TAG_EXTENDED_HEADER_RESTRICTIONS_IMAGE_ENCODING_MASK = 4;
    private static final byte TAG_EXTENDED_HEADER_RESTRICTIONS_IMAGE_SIZE_MASK = 3;
    private static final byte TAG_EXTENDED_HEADER_RESTRICTIONS_TAG_SIZE_MASK = -64;
    private static final byte TAG_EXTENDED_HEADER_RESTRICTIONS_TEXT_ENCODING_MASK = 32;
    private static final byte TAG_EXTENDED_HEADER_RESTRICTIONS_TEXT_SIZE_MASK = 24;
    private static final byte TAG_EXTENDED_HEADER_TAG_IS_UPDATE_DATA_LENGTH = 0;
    private static final byte TAG_EXTENDED_HEADER_TAG_IS_UPDATE_MASK = 64;
    private static final byte TAG_EXTENDED_HEADER_TAG_RESTRICTIONS_DATA_LENGTH = 1;
    private static final byte TAG_EXTENDED_HEADER_TAG_RESTRICTIONS_MASK = 16;
    private byte[] CRCData;
    private boolean CRCDataPresent;
    private boolean dirty;
    private byte[] extendedHeader;
    private ImageEncodingRestriction imageEncodingRestriction;
    private ImageSizeRestriction imageSizeRestriction;
    private boolean tagHasRestrictions;
    private boolean tagIsAnUpdate;
    private TagSizeRestriction tagSizeRestriction;
    private TextEncodingRestriction textEncodingRestriction;
    private TextSizeRestriction textSizeRestriction;

    public ID3v24TagExtendedHeader() {
        this.extendedHeader = new byte[6];
        this.tagIsAnUpdate = false;
        this.CRCDataPresent = false;
        this.tagHasRestrictions = false;
        this.CRCData = new byte[0];
        this.tagSizeRestriction = null;
        this.textEncodingRestriction = null;
        this.textSizeRestriction = null;
        this.imageEncodingRestriction = null;
        this.imageSizeRestriction = null;
        this.dirty = true;
    }

    public byte[] getCRCData() throws IllegalStateException {
        if (this.CRCDataPresent) {
            return this.CRCData;
        }
        throw new IllegalStateException("You may not get the \"CRC data\" field in the ID3v2.4 extended tag header when the CRCDataPresent flag is false.");
    }

    public ImageEncodingRestriction getImageEncodingRestriction() throws IllegalStateException {
        if (this.tagHasRestrictions) {
            return this.imageEncodingRestriction;
        }
        throw new IllegalStateException("You may not get the \"imageEncodingRestriction\" field in the ID3v2.4 extended tag header when the tagHasRestrictions flag is false.");
    }

    public ImageSizeRestriction getImageSizeRestriction() throws IllegalStateException {
        if (this.tagHasRestrictions) {
            return this.imageSizeRestriction;
        }
        throw new IllegalStateException("You may not get the \"imageSizeRestriction\" field in the ID3v2.4 extended tag header when the tagHasRestrictions flag is false.");
    }

    public int getSize() {
        if (this.dirty) {
            setBuffer();
        }
        return this.extendedHeader.length;
    }

    public TagSizeRestriction getTagSizeRestriction() throws IllegalStateException {
        if (this.tagHasRestrictions) {
            return this.tagSizeRestriction;
        }
        throw new IllegalStateException("You may not get the \"tagSizeRestriction\" field in the ID3v2.4 extended tag header when the tagHasRestrictions flag is false.");
    }

    public TextEncodingRestriction getTextEncodingRestriction() throws IllegalStateException {
        if (this.tagHasRestrictions) {
            return this.textEncodingRestriction;
        }
        throw new IllegalStateException("You may not get the \"textEncodingRestriction\" field in the ID3v2.4 extended tag header when the tagHasRestrictions flag is false.");
    }

    public TextSizeRestriction getTextSizeRestriction() throws IllegalStateException {
        if (this.tagHasRestrictions) {
            return this.textSizeRestriction;
        }
        throw new IllegalStateException("You may not get the \"textSizeRestriction\" field in the ID3v2.4 extended tag header when the tagHasRestrictions flag is false.");
    }

    public boolean isCRCDataPresent() {
        return this.CRCDataPresent;
    }

    public boolean isDirty() {
        return this.dirty;
    }

    public boolean isTagIsAnUpdate() throws IllegalStateException {
        return this.tagIsAnUpdate;
    }

    public void save(OutputStream outputStream) throws IOException {
        if (!this.dirty) {
            outputStream.write(this.extendedHeader);
            return;
        }
        throw new IllegalStateException("The ID3v2.4 tag extended header has been modified and requires setBuffer() to be called before it can be saved.");
    }

    public void setBuffer() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 6;
        int i7 = (this.tagIsAnUpdate ? 1 : 0) + 6;
        if (this.CRCDataPresent) {
            i = 6;
        } else {
            i = 0;
        }
        int i8 = i7 + i;
        if (this.tagHasRestrictions) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        int i9 = i8 + i2;
        this.extendedHeader = new byte[i9];
        System.arraycopy(Utility.synchsafeIntToBytes(i9 - 4), 0, this.extendedHeader, 0, 4);
        byte[] bArr = this.extendedHeader;
        bArr[4] = TAG_EXTENDED_HEADER_TAG_RESTRICTIONS_DATA_LENGTH;
        boolean z = this.tagIsAnUpdate;
        if (z) {
            i3 = bArr[5] | TAG_EXTENDED_HEADER_TAG_IS_UPDATE_MASK;
        } else {
            i3 = bArr[5] & (-65);
        }
        byte b = (byte) i3;
        bArr[5] = b;
        boolean z2 = this.CRCDataPresent;
        if (z2) {
            i4 = b | 32;
        } else {
            i4 = b & (-33);
        }
        byte b2 = (byte) i4;
        bArr[5] = b2;
        if (this.tagHasRestrictions) {
            i5 = b2 | TAG_EXTENDED_HEADER_TAG_RESTRICTIONS_MASK;
        } else {
            i5 = b2 & (-17);
        }
        bArr[5] = (byte) i5;
        if (z) {
            bArr[6] = TAG_EXTENDED_HEADER_TAG_IS_UPDATE_DATA_LENGTH;
            i6 = 7;
        }
        if (z2) {
            bArr[i6] = TAG_EXTENDED_HEADER_CRC_DATA_LENGTH;
            System.arraycopy(this.CRCData, 0, bArr, i6 + 1, 5);
            i6 += 6;
        }
        if (this.tagHasRestrictions) {
            byte[] bArr2 = this.extendedHeader;
            bArr2[i6] = TAG_EXTENDED_HEADER_TAG_RESTRICTIONS_DATA_LENGTH;
            int i10 = i6 + 1;
            bArr2[i10] = TAG_EXTENDED_HEADER_TAG_IS_UPDATE_DATA_LENGTH;
            TagSizeRestriction tagSizeRestriction = this.tagSizeRestriction;
            if (tagSizeRestriction != null) {
                bArr2[i10] = tagSizeRestriction.getMask();
            }
            TextEncodingRestriction textEncodingRestriction = this.textEncodingRestriction;
            if (textEncodingRestriction != null) {
                byte[] bArr3 = this.extendedHeader;
                bArr3[i10] = (byte) (textEncodingRestriction.getMask() | bArr3[i10]);
            }
            TextSizeRestriction textSizeRestriction = this.textSizeRestriction;
            if (textSizeRestriction != null) {
                byte[] bArr4 = this.extendedHeader;
                bArr4[i10] = (byte) (textSizeRestriction.getMask() | bArr4[i10]);
            }
            ImageEncodingRestriction imageEncodingRestriction = this.imageEncodingRestriction;
            if (imageEncodingRestriction != null) {
                byte[] bArr5 = this.extendedHeader;
                bArr5[i10] = (byte) (imageEncodingRestriction.getMask() | bArr5[i10]);
            }
            ImageSizeRestriction imageSizeRestriction = this.imageSizeRestriction;
            if (imageSizeRestriction != null) {
                byte[] bArr6 = this.extendedHeader;
                bArr6[i10] = (byte) (imageSizeRestriction.getMask() | bArr6[i10]);
            }
        }
        this.dirty = false;
    }

    public void setCRCData(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            if (bArr.length == 5) {
                this.CRCData = bArr;
                this.CRCDataPresent = true;
            } else {
                throw new IllegalArgumentException("Invalid CRC data length, " + bArr.length + ".  It must be 5 bytes long.");
            }
        } else {
            this.CRCData = new byte[0];
            this.CRCDataPresent = false;
        }
        this.dirty = true;
    }

    public void setCRCDataPresent(boolean z) {
        this.CRCDataPresent = z;
        if (!z) {
            this.CRCData = new byte[0];
        }
    }

    public void setImageEncodingRestriction(ImageEncodingRestriction imageEncodingRestriction) {
        if (this.tagHasRestrictions) {
            this.imageEncodingRestriction = imageEncodingRestriction;
            this.dirty = true;
            return;
        }
        throw new IllegalStateException("You may not set the \"imageEncodingRestriction\" field in the ID3v2.4 extended tag header when the tagHasRestrictions flag is false.");
    }

    public void setImageSizeRestriction(ImageSizeRestriction imageSizeRestriction) {
        this.imageSizeRestriction = imageSizeRestriction;
        this.dirty = true;
    }

    public void setTagHasRestrictions(boolean z) {
        if (this.tagHasRestrictions != z) {
            this.tagHasRestrictions = true;
            setTagSizeRestriction(TagSizeRestriction.TAG_SIZE_1_MB_AND_128_FRAMES);
            setTextEncodingRestriction(TextEncodingRestriction.NO_RESTRICTIONS);
            setTextSizeRestriction(TextSizeRestriction.NO_RESTRICTIONS);
            setImageEncodingRestriction(ImageEncodingRestriction.NO_RESTRICTIONS);
            setImageSizeRestriction(ImageSizeRestriction.NO_RESTRICTIONS);
            this.tagHasRestrictions = z;
            this.dirty = true;
        }
    }

    public void setTagIsAnUpdate(boolean z) {
        this.tagIsAnUpdate = z;
        this.dirty = true;
    }

    public void setTagSizeRestriction(TagSizeRestriction tagSizeRestriction) {
        this.tagSizeRestriction = tagSizeRestriction;
        this.dirty = true;
    }

    public void setTextEncodingRestriction(TextEncodingRestriction textEncodingRestriction) {
        this.textEncodingRestriction = textEncodingRestriction;
        this.dirty = true;
    }

    public void setTextSizeRestriction(TextSizeRestriction textSizeRestriction) {
        if (this.tagHasRestrictions) {
            this.textSizeRestriction = textSizeRestriction;
            this.dirty = true;
            return;
        }
        throw new IllegalStateException("You may not set the \"textSizeRestriction\" field in the ID3v2.4 extended tag header when the tagHasRestrictions flag is false.");
    }

    public boolean tagHasRestrictions() {
        return this.tagHasRestrictions;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("ID3v2.4 tag extended header\n");
        stringBuffer.append("   bytes.....................: " + getSize() + " bytes\n");
        stringBuffer.append("                               " + Utility.hex(this.extendedHeader, 30) + "\n");
        stringBuffer.append("   tag is an update..........: " + this.tagIsAnUpdate + "\n");
        stringBuffer.append("   crc data present..........: " + this.CRCDataPresent + "\n");
        stringBuffer.append("   tag has restrictions......: " + this.tagHasRestrictions + "\n");
        stringBuffer.append("   CRC.......................: " + Utility.hex(this.CRCData, 30) + "\n");
        stringBuffer.append("   tag size restriction......: " + this.tagSizeRestriction + "\n");
        stringBuffer.append("   text encoding restriction.: " + this.textEncodingRestriction + "\n");
        stringBuffer.append("   text size restriction.....: " + this.textSizeRestriction + "\n");
        stringBuffer.append("   image encoding restriction: " + this.imageEncodingRestriction + "\n");
        StringBuilder sb = new StringBuilder();
        sb.append("   image size restriction....: ");
        sb.append(this.imageSizeRestriction);
        stringBuffer.append(sb.toString());
        return stringBuffer.toString();
    }

    public void save(RandomAccessFile randomAccessFile) throws IOException {
        if (!this.dirty) {
            randomAccessFile.write(this.extendedHeader);
            return;
        }
        throw new IllegalStateException("The ID3v2.4 tag extended header has been modified and requires setBuffer() to be called before it can be saved.");
    }

    public ID3v24TagExtendedHeader(InputStream inputStream) throws IOException {
        this();
        if (inputStream.read(this.extendedHeader) == 6) {
            byte[] bArr = this.extendedHeader;
            if (bArr[4] == 1) {
                byte b = bArr[5];
                this.tagIsAnUpdate = (b & TAG_EXTENDED_HEADER_TAG_IS_UPDATE_MASK) != 0;
                this.CRCDataPresent = (b & 32) != 0;
                this.tagHasRestrictions = (b & TAG_EXTENDED_HEADER_TAG_RESTRICTIONS_MASK) != 0;
                int bytesToSynchsafeInt = Utility.bytesToSynchsafeInt(bArr, 0);
                if (this.tagIsAnUpdate) {
                    byte read = (byte) inputStream.read();
                    if (read == -1) {
                        throw new IOException("Unable to read the ID3v2.4 \"tag is an update\" data length byte from the ID3v2.4 extended tag header.");
                    }
                    if (read != 0) {
                        throw new IOException("Invalid \"tag is an update\" data length value, " + ((int) read) + ", read from the ID3v2.4 tag extended header.  It must be 0.");
                    }
                }
                if (this.CRCDataPresent) {
                    byte read2 = (byte) inputStream.read();
                    if (read2 == -1) {
                        throw new IOException("Unable to read the ID3v2.4 \"crc data present\" data length byte from the ID3v2.4 extended tag header.");
                    }
                    if (read2 == 5) {
                        byte[] bArr2 = new byte[5];
                        this.CRCData = bArr2;
                        if (inputStream.read(bArr2) != 5) {
                            throw new IOException("Unable to read the CRC data from the ID3v2.4 extended tag header.");
                        }
                        if (bytesToSynchsafeInt < 7) {
                            throw new IllegalStateException("The ID3v2.4 tag extended header has the CRC data present flag set to true but the specified size is " + bytesToSynchsafeInt + ".");
                        }
                    } else {
                        throw new IOException("Invalid \"crc data present\" data length value, " + ((int) read2) + ", read from the ID3v2.4 tag extended header.  It must be 5.");
                    }
                }
                if (this.tagHasRestrictions) {
                    byte read3 = (byte) inputStream.read();
                    if (read3 == -1) {
                        throw new IOException("Unable to read the ID3v2.4 \"tag has restrictions\" data length byte from the ID3v2.4 extended tag header.");
                    }
                    if (read3 == 1) {
                        byte read4 = (byte) inputStream.read();
                        if (read4 != -1) {
                            this.tagSizeRestriction = TagSizeRestriction.valueOf((read4 & TAG_EXTENDED_HEADER_RESTRICTIONS_TAG_SIZE_MASK) >> 6);
                            this.textEncodingRestriction = TextEncodingRestriction.valueOf((read4 & 32) >> 5);
                            this.textSizeRestriction = TextSizeRestriction.valueOf((read4 & TAG_EXTENDED_HEADER_RESTRICTIONS_TEXT_SIZE_MASK) >> 3);
                            this.imageEncodingRestriction = ImageEncodingRestriction.valueOf((read4 & TAG_EXTENDED_HEADER_RESTRICTIONS_IMAGE_ENCODING_MASK) >> 2);
                            this.imageSizeRestriction = ImageSizeRestriction.valueOf(read4 & TAG_EXTENDED_HEADER_RESTRICTIONS_IMAGE_SIZE_MASK);
                        } else {
                            throw new IOException("Unable to read the \"tag has restrictions\" flag from the ID3v2.4 extended tag header.");
                        }
                    } else {
                        throw new IOException("Invalid \"tag has restrictions\" data length value, " + ((int) read3) + ", read from the ID3v2.4 tag extended header.  It must be 1.");
                    }
                }
                setBuffer();
                return;
            }
            throw new IOException("Invalid value for the number of flag bytes, " + ((int) this.extendedHeader[0]) + " in the ID3v2.4 extended tag header.  It must be 1.");
        }
        throw new IOException("Unable to read the ID3v2.4 tag extended header.");
    }
}
