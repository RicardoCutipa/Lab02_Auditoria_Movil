package o;

import androidx.fragment.app.FragmentTransaction;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import kotlin.io.FileAlreadyExistsException;
import kotlin.io.FileSystemException;
import kotlin.io.NoSuchFileException;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes5.dex */
public class ui2 extends ti2 {
    public static final File e(File file, File file2, boolean z, int i) {
        cr3.f(file, "<this>");
        cr3.f(file2, "target");
        if (file.exists()) {
            if (file2.exists()) {
                if (z) {
                    if (!file2.delete()) {
                        throw new FileAlreadyExistsException(file, file2, "Tried to overwrite the destination, but failed to delete it.");
                    }
                } else {
                    throw new FileAlreadyExistsException(file, file2, "The destination file already exists.");
                }
            }
            if (file.isDirectory()) {
                if (!file2.mkdirs()) {
                    throw new FileSystemException(file, file2, "Failed to create target directory.");
                }
            } else {
                File parentFile = file2.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    ye0.a(fileInputStream, fileOutputStream, i);
                    bu0.a(fileOutputStream, null);
                    bu0.a(fileInputStream, null);
                } finally {
                }
            }
            return file2;
        }
        throw new NoSuchFileException(file, null, "The source file doesn't exist.", 2, null);
    }

    public static /* synthetic */ File f(File file, File file2, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = FragmentTransaction.TRANSIT_EXIT_MASK;
        }
        return e(file, file2, z, i);
    }

    public static String g(File file) {
        cr3.f(file, "<this>");
        String name = file.getName();
        cr3.e(name, "getName(...)");
        return StringsKt__StringsKt.O0(name, '.', "");
    }

    public static String h(File file) {
        cr3.f(file, "<this>");
        String name = file.getName();
        cr3.e(name, "getName(...)");
        return StringsKt__StringsKt.Y0(name, ".", null, 2, null);
    }
}
