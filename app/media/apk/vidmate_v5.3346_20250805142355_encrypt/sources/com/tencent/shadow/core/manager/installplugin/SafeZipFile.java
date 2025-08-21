package com.tencent.shadow.core.manager.installplugin;

import c.b;
import java.io.File;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
/* loaded from: classes.dex */
public class SafeZipFile extends ZipFile {

    /* loaded from: classes.dex */
    public static class SafeZipEntryIterator implements Enumeration<ZipEntry> {
        private final Enumeration<? extends ZipEntry> delegate;

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.delegate.hasMoreElements();
        }

        private SafeZipEntryIterator(Enumeration<? extends ZipEntry> enumeration) {
            this.delegate = enumeration;
        }

        @Override // java.util.Enumeration
        public ZipEntry nextElement() {
            String name;
            ZipEntry nextElement = this.delegate.nextElement();
            if (nextElement == null || (name = nextElement.getName()) == null || !(name.contains("../") || name.contains("..\\"))) {
                return nextElement;
            }
            StringBuilder c6 = b.c("非法entry路径:");
            c6.append(nextElement.getName());
            throw new SecurityException(c6.toString());
        }
    }

    public SafeZipFile(File file) {
        super(file);
    }

    @Override // java.util.zip.ZipFile
    public Enumeration<? extends ZipEntry> entries() {
        return new SafeZipEntryIterator(super.entries());
    }
}
