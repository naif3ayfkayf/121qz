/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import manthe.Class1014;
import manthe.Class1025;
import manthe.Class1030;
import manthe.Class1040;
import manthe.Class1047;
import manthe.Class1050;
import manthe.Class1060;
import manthe.Class1066;
import manthe.Class1069;
import manthe.Class1094;
import manthe.Class1122;
import manthe.Class123;
import manthe.Class1273;
import manthe.Class130;
import manthe.Class1405;
import manthe.Class1416;
import manthe.Class148;
import manthe.Class1516;
import manthe.Class231;
import manthe.Class336;
import manthe.Class917;
import manthe.Class938;
import manthe.Class945;
import manthe.Class969;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class Class1038
extends Class1025 {
    private final Class1122 field_0;
    private final Class1030 field_1;
    private final Map<Class1014, Class123> field_2 = new HashMap<Class1014, Class123>();
    private final Map<Class1416, List<Class945>> field_3 = new HashMap<Class1416, List<Class945>>();
    private final Class1066 field_4;
    private final Class1066 field_5;
    private final List<Class1025> field_6 = new ArrayList<Class1025>();
    private final Class1025 field_7;
    private String field_8 = "";
    private boolean field_9;

    public Class1038() {
        super("Filter", false);
        Class1516 class1516 = Class938.field_6.H().b(Class1516.class);
        Class130 class130 = new Class130(0.0, 0.0, 5000, 3, new Class969(0, 0, 0, 0));
        class130.h();
        this.aj().a(class130);
        Class1066 class1066 = new Class1066(false);
        class1066.a(new Class130(0.0, 0.0, 5000, 2, new Class969(0, 0, 0, 0)));
        Class1050 class1050 = new Class1050("vapelogo", 0.45f, 4.0f, 3.0f, false);
        class1050.b(20.0);
        class1050.c(52.0);
        class1050.j(false);
        class1050.i(false);
        class1066.b(class1050);
        class1066.j(false);
        class1066.j(true);
        this.d(class1066);
        this.field_4 = new Class1066(false);
        this.field_4.a(new Class130(2.0, 0.0, 5000, 1, new Class969(0, 0, 0, 2)));
        Class1066 class10662 = new Class1066(false);
        class10662.a(new Class130(0.0, 0.0, 1, 2, new Class969(2, 0, 0, 0)));
        Class1040 class1040 = new Class1040("magnify", 16.0f, 16.0f, 0.8f, true);
        class1040.z().j(false);
        class10662.b(class1040);
        this.field_0 = new Class1122(33);
        this.c(100.0);
        this.b(20.0);
        this.field_0.b(16.0);
        this.field_0.c(100.0);
        this.field_0.a(new Class1273(this, class1516));
        class10662.b(this.field_0);
        this.field_4.b(class10662);
        this.field_1 = new Class1030(true);
        this.field_1.b(new Color(45, 45, 45, 240));
        this.field_1.j(false);
        this.field_1.c(100.0);
        this.field_1.b(130.0);
        class1040.c(16.0);
        class1040.b(16.0);
        this.k(true);
        this.aj().g(false);
        class1040.a(new Class231(this));
        this.a(true);
        this.field_5 = new Class1066(false);
        this.field_5.a(new Class130(0.0, 0.0, 1, 2, new Class969(2, 2, 0, 2)));
        this.d(this.field_5);
        this.d(this.field_4);
        this.method_0(new Class1060());
        this.method_0(new Class1047());
        this.field_7 = new Class1025("search-results", false);
        this.field_7.a(new Class130(0.0, 0.0, 5000, 1, new Class969(0, 0, 0, 0)));
        this.field_7.b(0.0);
        this.field_7.f(false);
        this.field_7.c(0.0);
        this.field_7.k(true);
        this.field_7.n(true);
        this.field_7.d(this.field_1);
        this.field_6.add(this.field_7);
        this.field_7.v().remove(this.field_7.Z());
    }

    private void method_0(Class1069 class1069) {
        this.field_6.add(class1069);
        this.field_5.b(class1069.al());
    }

    public List<Class1025> am() {
        return this.field_6;
    }

    private void method_1() {
        Iterator<Map.Entry<Class1014, Class123>> iterator = this.field_2.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<Class1014, Class123> entry = iterator.next();
            this.field_1.A().a((Class945)entry.getKey());
            Class1014 class1014 = entry.getKey();
            Class123 class123 = entry.getValue();
            class123.method_0().b(class1014);
            List<Class945> list = class123.method_0().v();
            list.clear();
            list.addAll((Collection<Class945>)this.field_3.get(class123.method_0()));
            class1014.a(class123.method_1());
            class1014.c(Class123.method_2(class123));
            iterator.remove();
        }
        this.field_2.clear();
        this.field_3.clear();
        this.field_1.A().J();
        if (!this.field_0.y()) {
            this.field_0.z().a("");
        }
    }

    private void method_2(Class1094 class1094) {
        if (this.field_2.containsKey(class1094)) {
            return;
        }
        Class1416 class1416 = class1094.s();
        if (class1416 == null) {
            return;
        }
        if (!this.field_3.containsKey(class1416)) {
            this.field_3.put(class1416, new ArrayList<Class945>(class1416.v()));
        }
        this.field_2.put(class1094, new Class123(class1094));
        class1416.a((Class945)class1094);
        class1094.a((Class148)null);
        this.field_1.d(class1094);
    }

    @Override
    public void c(double d3) {
        super.c(d3);
    }

    @Override
    public void c(boolean bl) {
        String string;
        this.f(false);
        this.aj().c(Class336.p().g());
        int n = 0;
        for (Class945 class945 : this.aj().v()) {
            n = (int)((double)n + class945.q());
        }
        int n6 = Class336.p().g() / 2 - n / 2 - (int)(this.field_4.q() / 3.0);
        this.a(n6);
        this.d(0.0);
        boolean bl2 = GL11.glIsEnabled(3042);
        if (!bl2) {
            GL11.glEnable(3042);
        }
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        Class917.a(new Color(30, 30, 30, 240), (double)n6, this.k() + 20.0, (double)(n6 + n), this.k() + 20.0, (double)(n6 + n), this.k(), (double)n6, this.k());
        GL11.glEnable(3553);
        if (!bl2) {
            GL11.glDisable(3042);
        }
        super.c(true);
        if (Keyboard.isKeyDown(29) && Keyboard.isKeyDown(33) || this.field_9) {
            this.field_0.e(true);
            this.field_9 = false;
        }
        if (!(string = this.field_0.z().E().toLowerCase()).equals(this.field_8)) {
            this.method_1();
        }
        this.field_8 = string;
        if (this.field_0.y()) {
            this.field_1.a(true);
            this.field_0.c(100.0);
        } else {
            this.field_1.a(false);
            this.field_0.c(0.0);
            this.method_1();
        }
        if (!(string.equals("") && !this.field_0.y() || string.equals(""))) {
            for (Class1405 class1405 : Class938.field_6.H().e()) {
                String string2 = class1405.H().toLowerCase();
                if (!string2.toLowerCase().contains(string) || class1405.l() == null) continue;
                Class1094 class1094 = class1405.l();
                this.method_2(class1094);
                class1094.c(100.0);
            }
        }
        this.aj().a(new Class130(0.0, 0.0, 1, 4, new Class969(0, 0, 0, 0)));
        this.field_7.a(this.field_4.t());
        this.field_7.d(this.field_4.k() + this.field_4.b());
        this.field_7.a(this.field_1.e());
        this.field_7.aj().b(this.field_1.b());
        this.field_7.aj().c(this.field_1.q());
        this.field_1.a(this.field_7.t());
        this.field_1.d(this.field_7.k());
    }

    @Override
    public boolean e() {
        return true;
    }

    static Class1122 method_3(Class1038 class1038) {
        return class1038.field_0;
    }

    static Class1025 method_4(Class1038 class1038) {
        return class1038.field_7;
    }

    static boolean method_5(Class1038 class1038, boolean bl) {
        class1038.field_9 = bl;
        return class1038.field_9;
    }
}

