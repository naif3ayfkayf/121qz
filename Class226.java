/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.HashMap;
import manthe.Class1150;
import manthe.Class1154;
import manthe.Class1156;
import manthe.Class1166;
import manthe.Class1171;
import manthe.Class1172;
import manthe.Class1174;
import manthe.Class1175;
import manthe.Class1176;
import manthe.Class1179;
import manthe.Class1181;
import manthe.Class1189;
import manthe.Class1190;
import manthe.Class1192;
import manthe.Class1209;
import manthe.Class1231;
import manthe.Class1260;
import manthe.Class15;
import manthe.Class187;
import manthe.Class227;
import manthe.Class761;
import manthe.Class827;

public class Class226
extends Class227 {
    private final HashMap<Class<? extends Class761>, Class187> field_0 = new HashMap();
    private boolean field_1;
    private static int[] field_2;

    public Class226() {
        Class1179.b(Class15.field_2);
        Class1179.b(Class15.field_26);
        Class1179.b(Class15.field_262);
        Class1179.b(Class15.field_15);
    }

    public void e() {
        Class1156 class1156 = new Class1156();
        this.a.add(class1156);
    }

    public void c() {
        this.a.clear();
        this.a.add(new Class1190());
        this.a.add(new Class1209());
        this.a.add(new Class1150());
        this.a.add(new Class1189());
        this.a.add(new Class1171());
        this.a.add(new Class1166());
        this.a.add(new Class1231());
        this.a.add(new Class1181());
        this.a.add(new Class1172());
        this.a.add(new Class1174());
        this.a.add(new Class1154());
        this.a.add(new Class1176());
        this.a.add(new Class1192());
        this.a.add(new Class1175());
        this.a(Class827.class, new Class1260());
    }

    public boolean f() {
        return this.field_1;
    }

    public void a(boolean bl) {
        this.field_1 = bl;
    }

    public Class187 a(Class<? extends Class761> clazz) {
        return this.field_0.get(clazz);
    }

    public void a(Class<? extends Class761> clazz, Class187 class187) {
        this.field_0.put(clazz, class187);
    }

    public static void b(int[] nArray) {
        field_2 = nArray;
    }

    public static int[] d() {
        return field_2;
    }

    static {
        if (Class226.d() == null) {
            Class226.b(new int[3]);
        }
    }
}

