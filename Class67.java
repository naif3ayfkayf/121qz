/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.FileDialog;
import java.awt.Frame;
import manthe.Class1079;
import manthe.Class1247;

class Class67
implements Class1247 {
    final Class1079 field_0;

    Class67(Class1079 class1079) {
        this.field_0 = class1079;
    }

    @Override
    public void a(int n, int n6, int n10) {
        if (n10 != 0) {
            return;
        }
        FileDialog fileDialog = new FileDialog((Frame)null);
        fileDialog.setFile("*.txt");
        fileDialog.setVisible(true);
        fileDialog.setMode(0);
        if (fileDialog.getFile() != null) {
            String string = fileDialog.getDirectory() + fileDialog.getFile();
            this.field_0.a(string);
        }
    }
}

