/**
 * 5. Wzorując się na przykładzie 3 napisz program NajwiekszaOcena, który zadeklaruje i
 * wypełni tablicę z ocenami {3, 4, 2, 1, 5, 6, 2, 2, 3}, a następnie odnajdzie największą
 * ocenę, wypisze ją na ekranie oraz wskaże indeks, na której pozycji w tablicy znajduje
 * się ta ocena.
 */
public class NajwiekszaOcena {
    public static void main(String[] args) {
        int[] oceny = {3, 4, 2, 1, 5, 6, 2, 2, 3};
        int najweksza = oceny[0];
        int indeks = 0;
        for (int i = 0; i < oceny.length; i++) {
            if (oceny[i] >= najweksza) {
                najweksza = oceny[i];
                indeks = i;
            }
        }
        System.out.printf("Największa ocena %d na %d pozycji w tablicy.", najweksza, indeks);
    }
}
