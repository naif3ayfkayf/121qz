/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1324;
import manthe.Class1342;
import manthe.Class1516;
import manthe.Class938;
import manthe.Class977;

public class Class1347
extends Class1342 {
    public Class1347(String string) {
        super(string);
        this.e(false);
        this.G = Class1347.b.field_2;
    }

    @Override
    public void Q() {
        if (!this.L()) {
            this.c("");
            return;
        }
        String[] stringArray = this.N().split(" ");
        String string = stringArray[0];
        String string2 = stringArray.length > 1 ? stringArray[1] : stringArray[0];
        Class938.field_6.b().b(new Class977(string, string2));
        Class1516.b(Class1324.class).ak();
        this.c("");
    }

    @Override
    public double l() {
        return this.e() - 35.0;
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return 20.0;
    }
}

