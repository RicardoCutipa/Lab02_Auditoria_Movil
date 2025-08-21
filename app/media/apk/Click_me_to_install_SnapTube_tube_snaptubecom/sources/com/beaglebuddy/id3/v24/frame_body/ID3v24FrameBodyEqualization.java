package com.beaglebuddy.id3.v24.frame_body;

import com.beaglebuddy.id3.enums.v24.Encoding;
import com.beaglebuddy.id3.enums.v24.FrameType;
import com.beaglebuddy.id3.pojo.v24.Level;
import com.beaglebuddy.util.Utility;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
/* loaded from: classes.dex */
public class ID3v24FrameBodyEqualization extends ID3v24FrameBody {
    private String identification;
    private InterpolationMethod interpolationMethod;
    private List<Level> levels;

    /* loaded from: classes.dex */
    public enum InterpolationMethod {
        BAND,
        LINEAR;

        public static InterpolationMethod getInterpolationMethod(int i) {
            InterpolationMethod[] values;
            for (InterpolationMethod interpolationMethod : values()) {
                if (i == interpolationMethod.ordinal()) {
                    return interpolationMethod;
                }
            }
            throw new IllegalArgumentException("Invalid ID3v2.4 interpolation method " + i + ".  It must be either 0 or 1.");
        }

        @Override // java.lang.Enum
        public String toString() {
            return "" + ordinal() + " - " + super.toString().toLowerCase();
        }
    }

    public ID3v24FrameBodyEqualization() {
        this(InterpolationMethod.LINEAR, "standard", new Vector());
    }

    public String getIdentification() {
        return this.identification;
    }

    public InterpolationMethod getInterpolationMethod() {
        return this.interpolationMethod;
    }

    public List<Level> getLevels() {
        return this.levels;
    }

    @Override // com.beaglebuddy.id3.v24.frame_body.ID3v24FrameBody
    public void parse() throws IllegalArgumentException {
        setInterpolationMethod(InterpolationMethod.getInterpolationMethod(this.buffer[0]));
        Encoding encoding = Encoding.ISO_8859_1;
        int nextNullTerminator = getNextNullTerminator(1, encoding);
        this.nullTerminatorIndex = nextNullTerminator;
        setIdentification(new String(this.buffer, 1, nextNullTerminator - 1, encoding.getCharacterSet()).trim());
        int i = this.nullTerminatorIndex + 1;
        this.levels = new Vector();
        while (true) {
            byte[] bArr = this.buffer;
            if (i < bArr.length) {
                short bytesToShort = Utility.bytesToShort(bArr, i);
                short bytesToShort2 = Utility.bytesToShort(this.buffer, i + 2);
                i += 4;
                this.levels.add(new Level((short) (bytesToShort / 2), bytesToShort2 * 512.0d));
            } else {
                this.dirty = false;
                return;
            }
        }
    }

    @Override // com.beaglebuddy.id3.v24.frame_body.ID3v24FrameBody
    public void setBuffer() {
        if (isDirty()) {
            byte[] stringToBytes = ID3v24FrameBodyUtility.stringToBytes(Encoding.ISO_8859_1, this.identification);
            byte[] bArr = new byte[stringToBytes.length + 1 + (this.levels.size() * 4)];
            this.buffer = bArr;
            bArr[0] = (byte) this.interpolationMethod.ordinal();
            System.arraycopy(stringToBytes, 0, this.buffer, 1, stringToBytes.length);
            int length = stringToBytes.length + 1;
            for (Level level : this.levels) {
                System.arraycopy(Utility.shortToBytes((short) (level.getFrequency() * 2)), 0, this.buffer, length, 2);
                length += 2;
                System.arraycopy(Utility.shortToBytes((short) (level.getVolume() * 512.0d)), 0, this.buffer, length, 2);
            }
            this.dirty = false;
        }
    }

    public void setIdentification(String str) {
        this.identification = str;
        this.dirty = true;
    }

    public void setInterpolationMethod(InterpolationMethod interpolationMethod) {
        this.interpolationMethod = interpolationMethod;
        this.dirty = true;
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

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("frame body: equalization\n");
        stringBuffer.append("   bytes...............: " + this.buffer.length + " bytes\n");
        stringBuffer.append("                         " + Utility.hex(this.buffer, 25) + "\n");
        stringBuffer.append("   interpolation method: " + this.interpolationMethod + "\n");
        stringBuffer.append("   identification......: " + this.identification + "\n");
        stringBuffer.append("   EQ levels...........: " + this.levels.size() + "\n");
        Iterator<Level> it2 = this.levels.iterator();
        while (it2.hasNext()) {
            stringBuffer.append("                         " + it2.next() + "\n");
        }
        return stringBuffer.toString();
    }

    public ID3v24FrameBodyEqualization(InterpolationMethod interpolationMethod, String str, Level[] levelArr) {
        super(FrameType.EQUALIZATION);
        setInterpolationMethod(interpolationMethod);
        setIdentification(str);
        setLevels(levelArr);
        this.dirty = true;
    }

    public void setLevels(List<Level> list) {
        if (list == null) {
            list = new Vector<>();
        }
        this.levels = list;
        this.dirty = true;
    }

    public ID3v24FrameBodyEqualization(InterpolationMethod interpolationMethod, String str, List<Level> list) {
        super(FrameType.EQUALIZATION);
        setInterpolationMethod(interpolationMethod);
        setIdentification(str);
        setLevels(list);
        this.dirty = true;
    }

    public ID3v24FrameBodyEqualization(InputStream inputStream, int i) throws IOException {
        super(inputStream, FrameType.EQUALIZATION, i);
    }
}
