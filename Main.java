import java.io.*;
import java.util.*;

public class Main {
   
    static int[] pai;         
    static int[] tamanho;      
    static boolean[] temCapital; 

    public static void main(String[] args) throws IOException {
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        pai = new int[n + 1];
        tamanho = new int[n + 1];
        temCapital = new boolean[n + 1];

        for (int i = 1; i <= n; i++) {
            pai[i] = i;
            tamanho[i] = 1;
            temCapital[i] = false;
        }

        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < k; i++) {
            int capitalIndex = Integer.parseInt(st.nextToken());
            temCapital[capitalIndex] = true;
        }

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            union(u, v);
        }

        int maiorTamanhoComCapital = 0;
        int somaNosLivres = 0;
        long totalArestasMaximas = 0;

        for (int i = 1; i <= n; i++) {
            if (pai[i] == i) {
                if (temCapital[i]) {
                  
                    if (tamanho[i] > maiorTamanhoComCapital) {
                       
                        if (maiorTamanhoComCapital > 0) {
                            totalArestasMaximas += calcularArestasCompletas(maiorTamanhoComCapital);
                        }
                        maiorTamanhoComCapital = tamanho[i];

                    } else {
                        totalArestasMaximas += calcularArestasCompletas(tamanho[i]);
                    }
                } else {
                    somaNosLivres += tamanho[i];

                }
            }
        }

        int tamanhoFinalDoMaior = maiorTamanhoComCapital + somaNosLivres;
        totalArestasMaximas += calcularArestasCompletas(tamanhoFinalDoMaior);

        System.out.println(totalArestasMaximas - m);
    }

    static int find(int i) {
        if (pai[i] == i) return i;
        return pai[i] = find(pai[i]);
    }

    static void union(int i, int j) {
        int liderA = find(i);
        int liderB = find(j);

        if (liderA != liderB) {
         
            pai[liderB] = liderA;
            tamanho[liderA] += tamanho[liderB];
            
            if (temCapital[liderB]) {
                temCapital[liderA] = true;

            }
        }
    }

    static long calcularArestasCompletas(long n) {
        return (n * (n - 1)) / 2;
    }
}
