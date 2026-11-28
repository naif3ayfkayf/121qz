/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import manthe.on;
import manthe.qa_0;
import manthe.y_0;
import manthe.yb_0;
import org.objectweb.asm.Label;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LineNumberNode;
import org.objectweb.asm.tree.LocalVariableNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;

public class vp {
    private Class n;
    private ClassNode i;
    private MethodNode q;
    private List<y_0> g = new ArrayList<y_0>();
    private LabelNode j = new LabelNode(new Label());
    private boolean c;
    private y_0 e;
    private Class m;
    private int f;
    private InsnList r;
    private boolean k;
    private String l;
    private int a;
    private String p;
    private static String o;
    private static int d;
    private boolean h;
    private static int[] b;

    public vp(int n, Class clazz, ClassNode classNode, qa_0 qa_02, boolean bl, y_0 ... y_0Array) {
        for (MethodNode methodNode : classNode.methods) {
            if (!qa_02.a(methodNode.name, methodNode.desc)) continue;
            this.q = methodNode;
        }
        if (this.q == null) {
            on.a("Couldnt find method node");
        }
        this.f = n;
        this.n = clazz;
        this.i = classNode;
        y_0[] y_0Array2 = y_0Array;
        int n6 = y_0Array2.length;
        int n10 = 0;
        while (true) {
            if (n10 >= n6) {
                this.h = bl;
                return;
            }
            y_0 y_02 = y_0Array2[n10];
            y_02.a(classNode, this.q);
            this.g.add(y_02);
            ++n10;
        }
    }

    public void a() {
        this.p = this.n.getName().replace(".", "/");
        if (this.f == 0) {
            for (y_0 object22 : this.g) {
                if (!(object22 instanceof yb_0)) continue;
                ((yb_0)object22).a(this.j);
            }
        }
        InsnList insnList = new InsnList();
        LabelNode labelNode = new LabelNode(new Label());
        this.a = ++this.q.maxLocals;
        TypeInsnNode typeInsnNode = new TypeInsnNode(187, this.p);
        InsnNode insnNode = new InsnNode(89);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(");
        for (y_0 y_02 : this.g) {
            stringBuilder.append(y_02.c());
        }
        stringBuilder.append(")V");
        MethodInsnNode methodInsnNode = new MethodInsnNode(183, this.p, "<init>", stringBuilder.toString(), false);
        VarInsnNode varInsnNode = new VarInsnNode(58, this.a);
        VarInsnNode varInsnNode2 = new VarInsnNode(25, this.a);
        MethodInsnNode methodInsnNode2 = new MethodInsnNode(182, this.p, o, "()Z", false);
        insnList.add(this.j);
        if (this.f == 0 && !this.h) {
            for (LocalVariableNode localVariableNode : this.q.localVariables) {
                if (localVariableNode.index != 0) continue;
                localVariableNode.start = this.j;
            }
        }
        insnList.add(typeInsnNode);
        insnList.add(insnNode);
        Iterator<Object> iterator = this.g.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                insnList.add(methodInsnNode);
                insnList.add(methodInsnNode2);
                this.r = insnList;
                return;
            }
            y_0 y_03 = (y_0)iterator.next();
            insnList.add(y_03.e());
        }
    }

    public vp b() {
        if (this.f == 0) {
            for (AbstractInsnNode abstractInsnNode : this.q.instructions) {
                if (!(abstractInsnNode instanceof LabelNode)) continue;
                this.q.instructions.insertBefore(abstractInsnNode, this.r);
            }
        } else if (this.f == -1) {
            Iterator iterator = this.q.instructions.iterator();
            while (iterator.hasNext()) {
                iterator.next();
                if (iterator.hasNext()) continue;
                while (iterator.hasPrevious()) {
                    AbstractInsnNode abstractInsnNode = (AbstractInsnNode)iterator.previous();
                    if (!(abstractInsnNode instanceof LineNumberNode)) continue;
                    this.q.instructions.insertBefore(abstractInsnNode, this.r);
                    return this;
                }
            }
        } else {
            for (AbstractInsnNode abstractInsnNode : this.q.instructions) {
                if (!(abstractInsnNode instanceof LineNumberNode)) continue;
                LineNumberNode lineNumberNode = (LineNumberNode)abstractInsnNode;
                if (lineNumberNode.line != this.f) continue;
                this.q.instructions.insertBefore((AbstractInsnNode)lineNumberNode, this.r);
                return this;
            }
        }
        return this;
    }

    public static int b(String string) {
        switch (string) {
            case "D": {
                return 24;
            }
            case "I": {
                return 21;
            }
            case "F": {
                return 23;
            }
            case "Z": {
                return 21;
            }
            case "J": {
                return 22;
            }
        }
        return 25;
    }

    public static int d(String string) {
        switch (string) {
            case "D": {
                return 57;
            }
            case "I": {
                return 21;
            }
            case "F": {
                return 56;
            }
            case "Z": {
                return 54;
            }
            case "J": {
                return 55;
            }
        }
        return 58;
    }

    public static int c(String string) {
        int n = string.indexOf(")") + 1;
        switch (string = string.substring(n, n + 1)) {
            case "I": 
            case "Z": {
                return 172;
            }
            case "F": {
                return 174;
            }
            case "D": {
                return 175;
            }
            case "V": {
                return 177;
            }
            case "J": {
                return 173;
            }
        }
        return 176;
    }

    public static String e(String string) {
        int n = string.indexOf(")") + 1;
        string = string.substring(n, n + 1);
        return string;
    }

    public static List<String> a(String string) {
        ArrayList<String> arrayList = new ArrayList<String>();
        char[] cArray = string.toCharArray();
        for (int i = 0; i < cArray.length; ++i) {
            char c2 = cArray[i];
            if (c2 == '(') continue;
            if (c2 == ')') break;
            if (c2 == 'L') {
                String string2 = "";
                while ((c2 = cArray[i++]) != ';') {
                    string2 = string2 + c2;
                }
                --i;
                arrayList.add(string2);
                continue;
            }
            arrayList.add(Character.toString(c2));
        }
        return arrayList;
    }

    static {
        d = 1;
        o = "fire";
        vp.b(new int[5]);
    }

    public static void b(int[] nArray) {
        b = nArray;
    }

    public static int[] c() {
        return b;
    }
}

