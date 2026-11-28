/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import manthe.Class1087;
import manthe.Class1089;
import manthe.Class1092;
import manthe.Class1095;
import manthe.Class1097;
import manthe.Class1098;
import manthe.Class1099;
import manthe.Class1101;
import manthe.Class1102;
import manthe.Class1106;
import manthe.Class1108;
import manthe.Class1110;
import manthe.Class1113;
import manthe.Class1115;
import manthe.Class1118;
import manthe.Class1120;
import manthe.Class1124;
import manthe.Class1125;
import manthe.Class1130;
import manthe.Class1133;
import manthe.Class1136;
import manthe.Class1137;
import manthe.Class1138;
import manthe.Class1139;
import manthe.Class1140;
import manthe.Class1143;
import manthe.Class1144;
import manthe.Class192;
import manthe.Class68;
import manthe.Class942;
import manthe.Class983;

public class Class1152 {
    private final Map<Class, Class942> field_0 = new HashMap<Class, Class942>();
    private final Map<Class, Integer> field_1 = new HashMap<Class, Integer>();
    private final Map<Class, Class68> field_2 = new HashMap<Class, Class68>();
    private final List<Class68> field_3 = new ArrayList<Class68>();
    private final int field_4 = 0;
    private int field_5 = 0;
    private boolean field_6;
    private Class1144 field_7;

    public void a() {
        this.field_7 = new Class1144();
        this.method_0(this.field_7);
    }

    public void c() {
        this.field_7.a(new Class983(this.field_7));
        this.method_0(new Class1143());
        this.method_0(new Class1092());
        this.method_0(new Class1106());
        this.method_0(new Class1097());
        this.method_0(new Class1124());
        this.method_0(new Class1087());
        this.method_0(new Class1095());
        this.method_0(new Class1120());
        this.method_0(new Class1139());
        this.method_0(new Class1099());
        this.method_0(new Class1089());
        this.method_0(new Class1113());
        this.method_0(new Class1138());
        this.method_0(new Class1118());
        this.method_0(new Class1133());
        this.method_0(new Class1098());
        this.method_0(new Class1102());
        this.method_0(new Class1101());
        this.method_0(new Class1137());
        this.method_0(new Class1130());
        this.method_0(new Class1110());
        this.method_0(new Class1136());
        this.method_0(new Class1125());
        if (Class192.c() > 13) {
            this.method_0(new Class1115());
            this.method_0(new Class1140());
            this.method_0(new Class1108());
        }
    }

    private void method_0(Class942 class942) {
        this.field_0.put(class942.a(), class942);
        this.field_1.put(class942.a(), this.field_5++);
        Class68 class68 = new Class68(class942.a());
        this.field_2.put(class942.a(), class68);
        this.field_3.add(class68);
    }

    public void a(Object object) {
        try {
            Class<?> clazz = object.getClass();
            if (this.field_0.containsKey(clazz)) {
                Class942 class942 = this.field_0.get(clazz);
                class942.a(object);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void a(boolean bl) {
        this.field_6 = bl;
    }

    public boolean b() {
        return this.field_6;
    }
}

