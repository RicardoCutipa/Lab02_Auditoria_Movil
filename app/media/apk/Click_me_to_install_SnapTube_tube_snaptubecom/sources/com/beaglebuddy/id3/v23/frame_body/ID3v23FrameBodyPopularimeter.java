package com.beaglebuddy.id3.v23.frame_body;

import com.beaglebuddy.id3.enums.v23.Encoding;
import com.beaglebuddy.id3.enums.v23.FrameType;
import com.beaglebuddy.util.Utility;
import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes.dex */
public class ID3v23FrameBodyPopularimeter extends ID3v23FrameBody {
    public static final int BEST = 255;
    public static final int MIDDLE = 128;
    public static final int UNKNOWN = 0;
    public static final int WORST = 1;
    private int counter;
    private int rating;
    private String userEmail;

    public ID3v23FrameBodyPopularimeter() {
        this(".", 0, 0);
    }

    public int getCounter() {
        return this.counter;
    }

    public int getRating() {
        return this.rating;
    }

    public String getUserEmail() {
        return this.userEmail;
    }

    @Override // com.beaglebuddy.id3.v23.frame_body.ID3v23FrameBody
    public void parse() throws IllegalArgumentException {
        Encoding encoding = Encoding.ISO_8859_1;
        int nextNullTerminator = getNextNullTerminator(0, encoding);
        this.nullTerminatorIndex = nextNullTerminator;
        setUserEmail(new String(this.buffer, 0, nextNullTerminator, encoding.getCharacterSet()).trim());
        int i = this.nullTerminatorIndex + 1;
        this.nullTerminatorIndex = i;
        setRating(this.buffer[i] & 255);
        int i2 = this.nullTerminatorIndex;
        int i3 = i2 + 1;
        this.nullTerminatorIndex = i3;
        int i4 = i2 + 5;
        byte[] bArr = this.buffer;
        if (i4 <= bArr.length) {
            this.counter = ((bArr[i3] & 255) << 24) + ((bArr[i2 + 2] & 255) << 16) + ((bArr[i2 + 3] & 255) << 8) + (bArr[i2 + 4] & 255);
            if (bArr.length - i3 != 4) {
                throw new IllegalArgumentException("The size of the counter field in the " + this.frameType.getId() + " can not be " + this.buffer.length + " bytes.  It must be 4 bytes.");
            }
        }
        this.dirty = false;
    }

    @Override // com.beaglebuddy.id3.v23.frame_body.ID3v23FrameBody
    public void setBuffer() {
        int i;
        if (isDirty()) {
            byte[] stringToBytes = ID3v23FrameBodyUtility.stringToBytes(Encoding.ISO_8859_1, this.userEmail);
            int length = stringToBytes.length;
            int length2 = stringToBytes.length + 1;
            if (this.counter == 0) {
                i = 0;
            } else {
                i = 4;
            }
            byte[] bArr = new byte[length2 + i];
            this.buffer = bArr;
            System.arraycopy(stringToBytes, 0, bArr, 0, stringToBytes.length);
            this.buffer[length] = (byte) this.rating;
            int i2 = this.counter;
            if (i2 != 0) {
                System.arraycopy(Utility.intToBytes(i2), 0, this.buffer, length + 1, 4);
            }
            this.dirty = false;
        }
    }

    public void setCounter(int i) {
        if (i >= 0) {
            this.counter = i;
            this.dirty = true;
            return;
        }
        throw new IllegalArgumentException("The counter field in the " + this.frameType.getId() + " frame contains an invalid value, " + i + ".  It must be >= 0.");
    }

    public void setRating(int i) {
        if (i >= 0 && i <= 255) {
            this.rating = i;
            this.dirty = true;
            return;
        }
        throw new IllegalArgumentException("The rating field in the " + this.frameType.getId() + " frame contains an invalid value, " + i + ".  It must be 0 <= rating <= 255.");
    }

    public void setUserEmail(String str) {
        if (str != null && str.length() != 0) {
            this.userEmail = str;
            this.dirty = true;
            return;
        }
        throw new IllegalArgumentException("The user e-mail field in the " + this.frameType.getId() + " frame may not be empty.");
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("frame body: popularimeter\n");
        stringBuffer.append("   bytes...........: " + this.buffer.length + " bytes\n");
        stringBuffer.append("                     " + Utility.hex(this.buffer, 21) + "\n");
        stringBuffer.append("   user e-mail.....: " + this.userEmail + "\n");
        stringBuffer.append("   rating..........: " + this.rating + "\n");
        stringBuffer.append("   num times played: " + this.counter + "\n");
        return stringBuffer.toString();
    }

    public ID3v23FrameBodyPopularimeter(String str, int i, int i2) {
        super(FrameType.POPULARIMETER);
        setUserEmail(str);
        setRating(i);
        setCounter(i2);
        this.dirty = true;
    }

    public ID3v23FrameBodyPopularimeter(InputStream inputStream, int i) throws IOException {
        super(inputStream, FrameType.POPULARIMETER, i);
    }
}
