package Algs.DynamicProgramming;

public class Main {
    public static void main(String[] args) {
        PaintedNode A = new PaintedNode("A","A");
        PaintedNode B = new PaintedNode("B","B");
        PaintedNode C = new PaintedNode("C","C");
        PaintedNode D = new PaintedNode("D","D");
        PaintedNode E = new PaintedNode("E","E");
        PaintedNode F = new PaintedNode("F","F");
        PaintedNode G = new PaintedNode("G", "G");

        A.make_friend(B);
        A.make_friend(C);
        A.make_friend(D);

        B.make_friend(C);
        B.make_friend(D);
        B.make_friend(E);

        C.make_friend(E);
        C.make_friend(D);
        C.make_friend(F);

        D.make_friend(F);
        D.make_friend(G);

        E.make_friend(F);
        E.make_friend(G);

        F.make_friend(G);

        System.out.println(FindingAndCountingPaths.execute_recursive(A,G));

    }
}
