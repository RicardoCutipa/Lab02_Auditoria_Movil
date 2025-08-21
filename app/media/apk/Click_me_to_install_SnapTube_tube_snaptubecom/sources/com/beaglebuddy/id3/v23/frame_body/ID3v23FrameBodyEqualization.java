package com.beaglebuddy.id3.v23.frame_body;

import com.beaglebuddy.id3.enums.v23.FrameType;
import com.beaglebuddy.id3.pojo.v23.Level;
import com.beaglebuddy.util.Utility;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
/* loaded from: classes.dex */
public class ID3v23FrameBodyEqualization extends ID3v23FrameBody {
    private static byte DIRECTION_MASK = Byte.MIN_VALUE;
    private static byte FREQUENCY_MASK = Byte.MAX_VALUE;
    private List<Level> levels;
    private int numAdjustmentBits;

    public ID3v23FrameBodyEqualization() {
        this(16, new Vector());
    }

    private int getNumAdjustmentBytes() {
        int i;
        int i2 = this.numAdjustmentBits;
        int i3 = i2 / 8;
        if (i2 % 8 == 0) {
            i = 0;
        } else {
            i = 1;
        }
        return i3 + i;
    }

    public List<Level> getLevels() {
        return this.levels;
    }

    public int getNumAdjustmentBits() {
        return this.numAdjustmentBits;
    }

    @Override // com.beaglebuddy.id3.v23.frame_body.ID3v23FrameBody
    public void parse() throws IllegalArgumentException {
        int i;
        int i2;
        byte b;
        setNumAdjustmentBits(this.buffer[0]);
        this.levels = new Vector();
        int numAdjustmentBytes = getNumAdjustmentBytes();
        byte[] bArr = new byte[numAdjustmentBytes];
        int i3 = 1;
        while (true) {
            byte[] bArr2 = this.buffer;
            if (i3 < bArr2.length) {
                byte b2 = bArr2[i3];
                int i4 = (DIRECTION_MASK & b2) >> 7;
                short s = (short) ((b2 & FREQUENCY_MASK) << ((bArr2[i3 + 1] & 255) + 8));
                int i5 = i3 + 2;
                System.arraycopy(bArr2, i5, bArr, 0, numAdjustmentBytes);
                if (numAdjustmentBytes != 1) {
                    if (numAdjustmentBytes != 2) {
                        if (numAdjustmentBytes != 3) {
                            if (numAdjustmentBytes != 4) {
                                i = 0;
                            } else {
                                i2 = ((bArr[i5] & 255) << 24) + ((bArr[i3 + 3] & 255) << 16) + ((bArr[i3 + 4] & 255) << 8);
                                b = bArr[i3 + 5];
                            }
                        } else {
                            b = bArr[i3 + 3];
                            i2 = ((bArr[i5] & 255) << 16) + ((b & 255) << 8);
                        }
                    } else {
                        i2 = (bArr[i5] & 255) << 8;
                        b = bArr[i3 + 3];
                    }
                    i = i2 + (b & 255);
                } else {
                    i = bArr[i5] & 255;
                }
                i3 = i5 + numAdjustmentBytes;
                this.levels.add(new Level(Level.Direction.getDirection(i4), s, i));
            } else {
                this.dirty = false;
                return;
            }
        }
    }

    @Override // com.beaglebuddy.id3.v23.frame_body.ID3v23FrameBody
    public void setBuffer() {
        int i;
        if (isDirty()) {
            int numAdjustmentBytes = getNumAdjustmentBytes();
            int i2 = numAdjustmentBytes + 2;
            byte[] bArr = new byte[i2];
            byte[] bArr2 = new byte[(this.levels.size() * i2) + 1];
            this.buffer = bArr2;
            bArr2[0] = (byte) this.numAdjustmentBits;
            for (Level level : this.levels) {
                System.arraycopy(Utility.shortToBytes(level.getFrequency()), 0, bArr, 0, 2);
                if (level.getDirection().ordinal() == 1) {
                    i = bArr[0] | DIRECTION_MASK;
                } else {
                    i = bArr[0] & (~DIRECTION_MASK);
                }
                bArr[0] = (byte) i;
                System.arraycopy(Utility.intToBytes(level.getAdjustment()), 4 - getNumAdjustmentBytes(), bArr, 2, numAdjustmentBytes);
                System.arraycopy(bArr, 0, this.buffer, 1, i2);
            }
            this.dirty = false;
        }
    }

    public void setLevels(Level[] levelArr) {
        Vector vector = new Vector();
        if (levelArr != null) {
            for (Level level : levelArr) {
                vector.add(level);
            }
        }
        setLevels(vector);
    }

    public void setNumAdjustmentBits(int i) throws IllegalArgumentException {
        if (i > 0 && i <= 32) {
            this.dirty = true;
            this.numAdjustmentBits = i;
            return;
        }
        throw new IllegalArgumentException("The number of adjustment bits field in the " + this.frameType.getId() + " frame contains an invalid value, " + i + ".  It must be  0 < number of adjustment bits <= 32.");
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("frame body: equalization\n");
        stringBuffer.append("   bytes..............: " + this.buffer.length + " bytes\n");
        stringBuffer.append("                        " + Utility.hex(this.buffer, 24) + "\n");
        stringBuffer.append("   num adjustment bits: " + this.numAdjustmentBits + "\n");
        stringBuffer.append("   EQ levels..........: " + this.levels.size() + "\n");
        Iterator<Level> it2 = this.levels.iterator();
        while (it2.hasNext()) {
            stringBuffer.append("                        " + it2.next() + "\n");
        }
        return stringBuffer.toString();
    }

    public ID3v23FrameBodyEqualization(int i, Level[] levelArr) {
        super(FrameType.EQUALIZATION);
        setNumAdjustmentBits(i);
        setLevels(levelArr);
        this.dirty = true;
    }

    public void setLevels(List<Level> list) {
        int pow = ((int) Math.pow(2.0d, this.numAdjustmentBits)) - 1;
        for (Level level : list) {
            if (level.getAdjustment() > pow) {
                throw new IllegalArgumentException("The amount of adjustment field in the equalization level " + level + " in the " + this.frameType.getId() + " frame contains an invalid value, " + level.getAdjustment() + ".  It must be <= " + pow + ".");
            }
        }
        this.dirty = true;
        this.levels = list;
    }

    public ID3v23FrameBodyEqualization(int i, List<Level> list) {
        super(FrameType.EQUALIZATION);
        setNumAdjustmentBits(i);
        setLevels(list);
        this.dirty = true;
    }

    public ID3v23FrameBodyEqualization(InputStream inputStream, int i) throws IOException {
        super(inputStream, FrameType.EQUALIZATION, i);
    }
}
