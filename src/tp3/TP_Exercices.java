package tp3;

import java.util.*;

public class TP_Exercices {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choix;

        do {
            System.out.println("\n=== MENU DES EXERCICES ===");
            System.out.println("1. Somme de la série harmonique");
            System.out.println("2. Triangle isocèle d’étoiles");
            System.out.println("3. Carrés des nombres impairs");
            System.out.println("4. Outils sur tableaux de doubles");
            System.out.println("5. Rotation d’une matrice NxN");
            System.out.println("6. Fenêtre glissante - valeurs distinctes");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();

            switch (choix) {
                case 1: exercice1(sc); break;
                case 2: exercice2(sc); break;
                case 3: exercice3(sc); break;
                case 4: exercice4(); break;
                case 5: exercice5(sc); break;
                case 6: exercice6(sc); break;
                case 0: System.out.println("Fin du programme."); break;
                default: System.out.println("Choix invalide !");
            }

        } while (choix != 0);
        sc.close();
    }

    public static void exercice1(Scanner sc) {
        System.out.print("Entrez n : ");
        int n = sc.nextInt();
        double somme = 0.0;
        for (int i = 1; i <= n; i++) somme += 1.0 / i;
        System.out.printf("Somme des %d premiers termes = %.10f%n", n, somme);
    }

    public static void exercice2(Scanner sc) {
        System.out.print("Hauteur du triangle : ");
        int h = sc.nextInt();
        for (int i = 0; i < h; i++) {
            for (int j = 0; j < 2*i+1; j++) System.out.print('*');
            System.out.println();
        }
    }

    public static void exercice3(Scanner sc) {
        System.out.print("Combien de valeurs : ");
        int n = sc.nextInt();
        int odd = 1;
        for (int i = 0; i < n; i++) {
            System.out.printf("%d a pour carre %d%n", odd, odd*odd);
            odd += 2;
        }
    }

    public static void exercice4() {
        double[][] t1 = {{1,2,3},{4,5,6}};
        double[][] t2 = {{7,8,9},{1,2,3}};
        affiche(t1); affiche(t2);
        System.out.println(Arrays.toString(sommeLignes(t1)));
        affiche(somme(t1,t2));
    }

    public static void affiche(double[][] t) {
        for(double[] ligne : t){
            for(double v:ligne) System.out.print(v+" ");
            System.out.println();
        }
    }

    public static boolean regulier(double[][] t){
        int taille = t[0].length;
        for(double[] ligne : t) if(ligne.length != taille) return false;
        return true;
    }

    public static double[] sommeLignes(double[][] t){
        double[] res = new double[t.length];
        for(int i=0;i<t.length;i++){
            double somme=0;
            for(int j=0;j<t[i].length;j++) somme+=t[i][j];
            res[i]=somme;
        }
        return res;
    }

    public static double[][] somme(double[][] t1,double[][] t2){
        if(!regulier(t1)||!regulier(t2)||t1.length!=t2.length||t1[0].length!=t2[0].length) return null;
        double[][] res = new double[t1.length][t1[0].length];
        for(int i=0;i<t1.length;i++)
            for(int j=0;j<t1[i].length;j++) res[i][j]=t1[i][j]+t2[i][j];
        return res;
    }

    public static void exercice5(Scanner sc){
        int N=sc.nextInt();
        int[][] A = new int[N][N];
        for(int i=0;i<N;i++) for(int j=0;j<N;j++) A[i][j]=sc.nextInt();
        rotate90ClockwiseInPlace(A);
        for(int[] ligne:A){
            for(int val:ligne) System.out.print(val+" ");
            System.out.println();
        }
    }

    public static void rotate90ClockwiseInPlace(int[][] A){
        int N=A.length;
        for(int i=0;i<N;i++) for(int j=i+1;j<N;j++){
            int tmp=A[i][j]; A[i][j]=A[j][i]; A[j][i]=tmp;
        }
        for(int i=0;i<N;i++) for(int j=0;j<N/2;j++){
            int tmp=A[i][j]; A[i][j]=A[i][N-1-j]; A[i][N-1-j]=tmp;
        }
    }

    public static void exercice6(Scanner sc){
        int n=sc.nextInt();
        int k=sc.nextInt();
        int[] T=new int[n];
        for(int i=0;i<n;i++) T[i]=sc.nextInt();
        int MAXV=100000;
        int[] freq=new int[MAXV+1];
        int distinct=0;
        for(int i=0;i<k;i++){ if(freq[T[i]]==0) distinct++; freq[T[i]]++; }
        System.out.print(distinct);
        for(int i=k;i<n;i++){
            int out=T[i-k], in=T[i];
            freq[out]--; if(freq[out]==0) distinct--;
            if(freq[in]==0) distinct++; freq[in]++;
            System.out.print(" "+distinct);
        }
        System.out.println();
    }
}
