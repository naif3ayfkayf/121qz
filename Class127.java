/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import manthe.Class842;

public class Class127 {
    private final List<Class842> field_0;
    private boolean field_1 = false;

    public Class127(Class842 ... class842Array) {
        this.field_1 = class842Array.length > 4;
        this.field_0 = new ArrayList<Class842>(Arrays.asList(class842Array));
    }

    public Class127(List<Class842> list) {
        this.field_1 = list.size() > 4;
        this.field_0 = list;
    }

    public boolean a() {
        return this.field_1;
    }

    public void a(boolean bl) {
        this.field_1 = bl;
    }
}

