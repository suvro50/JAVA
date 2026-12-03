import java.util.*;

public class Two_Divisors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }


        int max_a = Arrays.stream(a).max().getAsInt();
        int max_spf = Math.max(10000000, max_a);
        int[] spf = new int[max_spf + 1];


        for (int i = 0; i <= max_spf; i++) {
            spf[i] = i;
        }


        for (int i = 2; i * i <= max_spf; i++) {
            if (spf[i] == i) {
                for (int j = i * i; j <= max_spf; j += i) {
                    if (spf[j] == j) {
                        spf[j] = i;
                    }
                }
            }
        }


        List<Integer> d1 = new ArrayList<>();
        List<Integer> d2 = new ArrayList<>();

        for (int num : a) {
            if (num < 2) {
                d1.add(-1);
                d2.add(-1);
                continue;
            }

            Set<Integer> primes = new HashSet<>();
            int x = num;
            int p = spf[x];
            primes.add(p);
            x = x / p;

            while (x != 1 && primes.size() <= 1) {
                int next_p = spf[x];
                primes.add(next_p);
                if (primes.size() > 1) {
                    break;
                }

                while (x % next_p == 0) {
                    x = x / next_p;
                }
            }

            if (primes.size() == 1) {
                d1.add(-1);
                d2.add(-1);
            } else {
                int primeFactor = spf[num];
                int temp = num;
                int k = 0;

                while (temp % primeFactor == 0) {
                    k++;
                    temp = temp / primeFactor;
                }

                int m = num / (int) Math.pow(primeFactor, k);
                d1.add(primeFactor);
                d2.add(m);
            }
        }


        for (int i = 0; i < d1.size(); i++) {
            System.out.print(d1.get(i) + " ");
        }
        System.out.println();

        for (int i = 0; i < d2.size(); i++) {
            System.out.print(d2.get(i) + " ");
        }
    }
}

