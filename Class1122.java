/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.util.regex.Pattern;
import manthe.Class1014;
import manthe.Class1072;
import manthe.Class1093;
import manthe.Class130;
import manthe.Class1426;
import manthe.Class1516;
import manthe.Class28;
import manthe.Class336;
import manthe.Class81;
import manthe.Class865;
import manthe.Class917;
import manthe.Class938;
import manthe.Class969;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class Class1122
extends Class1014
implements Class1093,
Class81 {
    private final static int field_0 = 2;
    private final Color field_1 = new Color(250, 50, 56);
    private final Class1072 field_2 = new Class1072("", Class865.field_0, 1.0);
    private final Class1072 field_3 = new Class1072("_", Class865.field_0, 1.0);
    private final Class28 field_4 = new Class28();
    private final Class28 field_5 = new Class28();
    private final Class28 field_6 = new Class28();
    private boolean field_7 = false;
    private Pattern field_8;
    private String field_9 = "";
    private int field_10;
    private double field_11 = 0.0;
    private boolean field_12 = false;

    public Class1122(int n) {
        this.field_10 = n;
        Class130 class130 = new Class130(0.0, 0.0, 1, 3, new Class969(0, 2, 0, 2));
        class130.h();
        this.a(class130);
        this.field_2.j(false);
        this.b(this.field_2);
        this.field_3.c(this.r().b("_"));
        this.field_3.j(false);
        this.b(this.field_3);
        this.a(null, new Class1426(this));
    }

    public Class1122() {
        this(1000);
    }

    public Class1072 z() {
        return this.field_2;
    }

    @Override
    public void c(boolean bl) {
        if (this.e()) {
            Class917.a(this.t(), this.k(), this.q(), this.b());
            GL11.glEnable(3042);
            GL11.glDisable(3553);
            GL11.glBlendFunc(770, 771);
            Class917.a(this.y() ? c.darker() : c.brighter().brighter().brighter(), this);
            Class917.a(!this.a() ? this.field_1 : (this.P() != null ? this.P() : this.f()), this.A(), this, 4);
            GL11.glEnable(3553);
            GL11.glDisable(3042);
            super.c(bl);
            if (!this.field_9.isEmpty() && !this.y() && this.field_2.E().isEmpty()) {
                this.field_2.a(this.field_9, this.field_2.t(), this.field_2.k(), Color.LIGHT_GRAY);
            }
            GL11.glDisable(3089);
        }
    }

    @Override
    public void c() {
        super.c();
        if (this.d()) {
            return;
        }
        if (this.y()) {
            String string;
            if (this.field_4.a(600L)) {
                this.field_4.d();
                string = this.field_3.E();
                this.field_3.a(string.equals("_") ? "" : "_");
            }
            if (Keyboard.isKeyDown(14)) {
                if (!this.field_7 || this.field_6.a(25L) && this.field_5.a(500L)) {
                    this.field_3.a("_");
                    this.field_6.d();
                    string = this.field_2.E();
                    if (string.length() > 0) {
                        this.field_2.a(string.substring(0, string.length() - 1));
                    }
                }
                this.field_7 = true;
            } else {
                this.field_7 = false;
                this.field_5.d();
            }
        } else {
            this.field_3.a("");
        }
        double d3 = Class1516.field_2.field_9.u() != false ? 1.0 : (double)Class336.s().x();
        this.field_2.c(this.r().b(this.field_2.E()) * this.field_2.V() * d3);
        double d4 = this.field_2.q() - this.q();
        if (d4 > 0.0) {
            this.field_2.a(this.t() - d4);
        }
    }

    @Override
    public void b(double d3) {
        super.b(d3);
        this.field_2.b(d3);
        this.field_3.b(d3);
    }

    @Override
    public boolean a(char c2, int n) {
        Object object;
        if (this.d()) {
            return false;
        }
        if (!this.y()) {
            return super.a(c2, n);
        }
        if (n == 1) {
            this.e(false);
            return true;
        }
        if (c2 == '\u0016' && Keyboard.isKeyDown(29) && (object = Toolkit.getDefaultToolkit().getSystemClipboard().getContents(null)) != null && object.isDataFlavorSupported(DataFlavor.stringFlavor)) {
            try {
                this.field_2.a((String)object.getTransferData(DataFlavor.stringFlavor));
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        if ((c2 == '\u00a7' || c2 < ' ' || c2 == '\u007f') && n != 0) {
            return true;
        }
        object = this.field_2.E();
        if (((String)object).length() < this.field_10 && n != 14 && c2 != '\u0000') {
            this.field_2.a((String)object + c2);
        }
        return true;
    }

    @Override
    public boolean a(int n, int n6, int n10) {
        if (this.d()) {
            return false;
        }
        if (!this.g()) {
            this.e(false);
        }
        if (this.g() && n10 == 1) {
            this.field_2.a("");
        }
        return super.a(n, n6, n10);
    }

    @Override
    public double A() {
        return this.field_11;
    }

    @Override
    public void e(double d3) {
        this.field_11 = d3;
    }

    public void a(Pattern pattern) {
        this.field_8 = pattern;
    }

    public boolean a() {
        String string = this.z().E();
        return string == null || string.equals("") || this.field_8 == null || this.field_8.matcher(this.z().E()).matches();
    }

    public Class1072 C() {
        return this.field_2;
    }

    public int B() {
        return this.field_10;
    }

    public void a(int n) {
        this.field_10 = n;
    }

    @Override
    public boolean y() {
        return this.field_12;
    }

    @Override
    public void e(boolean bl) {
        this.field_12 = bl;
        Class938.field_6.H().b(Class1516.class).f(bl);
        Class1516.field_2.a(this, bl);
    }

    public String x() {
        return this.field_9;
    }

    public void a(String string) {
        this.field_9 = string;
    }
}

