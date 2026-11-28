/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import manthe.Class106;
import manthe.Class1186;
import manthe.Class133;
import manthe.Class1405;
import manthe.Class177;
import manthe.Class336;
import manthe.Class341;
import manthe.Class347;
import manthe.Class363;
import manthe.Class388;
import manthe.Class494;
import manthe.Class498;
import manthe.Class514;
import manthe.Class773;
import manthe.Class872;
import manthe.Class898;
import manthe.Class938;
import manthe.Class970;
import manthe.Class971;
import org.lwjgl.opengl.GL11;

public class Class1505
extends Class1405 {
    private Class133 field_0 = Class133.a(this, "Show distance", true);
    private Class498 field_1;
    private List<Class872> field_2 = new CopyOnWriteArrayList<Class872>();
    private HashMap<Class872, Class898> field_3 = new HashMap();

    public Class1505() {
        super("BedPlates", new Color(245, 0, 37).getRGB(), Class106.field_6);
        this.a(10L, true);
        this.a(this.field_0);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void q() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[UNCONDITIONALDOLOOP]], but top level block is 2[DOLOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         *     at com.hash1337.Deobfuscator.runCfr(Deobfuscator.java:90)
         *     at com.hash1337.Deobfuscator.process(Deobfuscator.java:76)
         *     at com.hash1337.Main.main(Main.java:28)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Exception decompiling
     */
    private void method_0() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[DOLOOP]], but top level block is 2[UNCONDITIONALDOLOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         *     at com.hash1337.Deobfuscator.runCfr(Deobfuscator.java:90)
         *     at com.hash1337.Deobfuscator.process(Deobfuscator.java:76)
         *     at com.hash1337.Main.main(Main.java:28)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private void method_1(Class898 class898) {
        Class363 class363 = Class336.k();
        double d3 = Class336.r().m();
        double d4 = Class336.r().n();
        double d5 = Class336.r().j();
        double d6 = (double)class898.a().d() - d3 + 0.5;
        double d7 = (double)class898.a().e() - d4;
        double d8 = (double)class898.a().c() - d5 + 0.5;
        Class514 class514 = Class336.O();
        double d10 = class363.T() + (class363.z() - class363.T()) * (double)class514.g() - d3;
        double d11 = class363.R() + (class363.l() - class363.R()) * (double)class514.g() - d4;
        double d12 = class363.X() + (class363.g() - class363.X()) * (double)class514.g() - d5;
        Class336.M().a(1.0);
        for (int i = 1; i < 4; ++i) {
            List<Class1186> list = class898.a(i);
            for (int j = 0; j < list.size(); ++j) {
                Class1186 class1186 = list.get(j);
                Class177.a(class1186.field_0, class1186.field_1);
            }
        }
        Color color = new Color(0, 0, 0, 170);
        double d13 = Class971.a(d6, d7, d8, d10, d11, d12);
        double d14 = d13 / 5.0;
        double d15 = 0.01666666753590107 * (d14 * 0.3 * 3.0);
        GL11.glPushMatrix();
        Class388.f();
        GL11.glTranslated((double)(d6 + 0.0), (double)(d7 + 1.0), (double)d8);
        GL11.glNormal3f(0.0f, 1.0f, 0.0f);
        if (Class336.s().i() == 2) {
            GL11.glRotatef((float)(-Class336.r().i()), 0.0f, 1.0f, 0.0f);
            GL11.glRotatef((float)Class336.r().g(), -1.0f, 0.0f, 0.0f);
        } else {
            GL11.glRotatef((float)(-Class336.r().i()), 0.0f, 1.0f, 0.0f);
            GL11.glRotatef((float)Class336.r().g(), 1.0f, 0.0f, 0.0f);
        }
        GL11.glScaled((double)(-d15), (double)(-d15), (double)d15);
        Class347.l();
        Class347.a(false);
        Class347.u();
        Class347.r();
        Class347.a(770, 771, 1, 0);
        Class347.l();
        ArrayList<Class1186> arrayList = new ArrayList<Class1186>();
        for (int i = 1; i < 4; ++i) {
            List<Class1186> list = class898.a(i);
            int n = 0;
            for (int j = 0; j < list.size(); ++j) {
                Class1186 class1186 = list.get(j);
                if (class1186.method_0()) continue;
                ++n;
                if (arrayList.contains(class1186)) continue;
                arrayList.add(class1186);
            }
            if (n == 0) break;
        }
        String string = (int)d13 + "m";
        int n = Math.max(arrayList.size(), 1);
        float f10 = 22.0f;
        float f11 = n * 18 + 6;
        if (this.field_0.u().booleanValue()) {
            f11 = Math.max((float)(Class336.m().c(string) + 4), f11);
        }
        float f12 = -f11 / 2.0f;
        float f13 = -f10;
        if (this.field_0.u().booleanValue()) {
            f13 -= 8.0f;
            f10 += 8.0f;
        }
        Class970.a((double)f12, (double)f13, (double)f11, (double)f10, color);
        float f14 = f12 + 4.0f;
        float f15 = f13 + f10 - 20.0f;
        for (Class1186 class1186 : arrayList) {
            if (class1186.method_0()) continue;
            Class177.a(class1186.field_0, class1186.field_1, f14, f15, 16, 16);
            f14 += 18.0f;
        }
        if (arrayList.size() == 0) {
            Class970.a(f12 + f11 / 2.0f - 5.0f, f15 + 3.0f, 10.0f, 1.5f, 1.0f, new Color(120, 120, 120, 255));
        }
        if (this.field_0.u().booleanValue()) {
            Class336.m().a(string, (double)(f12 + f11 / 2.0f), (double)(f13 + 2.0f), -1);
        }
        Class347.p();
        Class347.n();
        Class347.g();
        Class347.a(true);
        Class347.n();
        Class347.f();
        Class347.a(1.0f, 1.0f, 1.0f, 1.0f);
        Class388.h();
        GL11.glPopMatrix();
        Class336.M().b(1.0);
    }

    @Override
    public void a(Class773 class773) {
        Object object;
        Class494 class494 = Class336.t();
        if (class494.e()) {
            return;
        }
        if (!class494.equals(this.field_1)) {
            this.field_2.clear();
            this.field_3.clear();
            return;
        }
        for (Class872 class872 : this.field_2) {
            object = class494.b(class872.d(), class872.e(), class872.c());
            int n = Class341.a((Class341)object);
            if (n == 26) continue;
            this.field_2.remove(class872);
            this.field_3.remove(class872);
        }
        try {
            this.method_0();
            for (Class872 class872 : this.field_3.keySet()) {
                object = this.field_3.get(class872);
                this.method_1((Class898)object);
            }
        }
        catch (Exception exception) {
            Class938.a(exception);
        }
    }

    private Class898 lambda$updateExisting$0(Class872 class872, Class872 class8722) {
        return this.field_3.put(class8722, new Class898(class872));
    }
}

