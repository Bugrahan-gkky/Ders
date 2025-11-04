/**
 * Çalışma dosyası
 * Farklı örnekler için yorum satırlarını açıp kapatabilirsiniz.
 */

import java.util.*;

/**
 * Java ile kullanıcıdan aldığınız bir sayının tek mi çift mi olduğunu ekrana yazdıran programı yazınız.
 */
/*public class Main {
    public static void main(String[] args) {
        System.out.print("Bir sayı ver: ");
        Scanner scanner = new Scanner(System.in);
        int sayi = scanner.nextInt();
        boolean b = sayi < 0;
        if (b) {
            System.out.println("Negatif sayı girdiniz.");
            return;
        }
        if (sayi % 2 == 0) {
            System.out.println("Çift");
        } else {
            System.out.println("Tek");
        }
    }
}*/

/**
 * Java ile kullanıcıdan alınan notların ortalamasını hesaplayıp ortalamasının kaç olduğu ve geçme durumunu belirtiniz
 */
/*public class Main {
    public static void main(String[] args){
        System.out.print("Vize notunuzu giriniz:");
        Scanner scanner = new Scanner(System.in);
        int vize = scanner.nextInt();
        System.out.print("Final notunuzu giriniz:");
        int finalNotu = scanner.nextInt();
        boolean b = finalNotu < 50;
        if (b) {
            System.out.println("final notunuz 50'den küçük olduğu için kaldınız");
            return;
        }
        double ort = (vize * 0.4) + (finalNotu * 0.6);
        if (ort >= 50) {
            System.out.println("Ortalamanız: "+ort+"(Geçtiniz)");
        } else {
            System.out.println("Ortalamanız"+ort+"(Kaldınız)");
        }
    }
}*/
/**
 * Faktöriyel hesaplayan programı yazınız.
 */

/*public class Main {
    public static void main(String[] args){
        System.out.print("Hangi sayının faktöriyelini hesaplamak istiyorsunuz:");
        Scanner scanner = new Scanner(System.in);
        int sayi = scanner.nextInt();
        int faktoriyel = 1;
        for (int i = 1; i <= sayi; i++){
            faktoriyel *= i;
        }
        System.out.println(sayi+" sayısının faktöriyeli: "+faktoriyel);
    }
}*/

/**
*Dairenin alanını ve çevresini hesaplayan programı yazınız.
*/

/*public class Main {
    public static void main(String[] args){
        System.out.print("Dairenin yarıçapını giriniz:");
        Scanner scanner = new Scanner(System.in);
        double yaricap = scanner.nextDouble();
        double alan = Math.PI * yaricap * yaricap;
        double cevre = 2 * Math.PI * yaricap;
        System.out.print("Dairenin alanı: "+alan+"\nDairenin çevresi: "+cevre);
    }
}*/
/**
 * Switch Case kulllanmak
 */
/* class Main{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.print("Bir gün numarası giriniz (1-7): ");
        int sayi = scan.nextInt();
        switch (sayi){
            case 1:
                System.out.println("Pazartesi");
                break;
            case 2:
                System.out.println("Salı");
                break;
            case 3:
                System.out.println("Çarşamba");
                break;
            case 4:
                System.out.println("Perşembe");
                break;
            case 5:
                System.out.println("Cuma");
                break;
            case 6:
                System.out.println("Cumartesi");
                break;
            case 7:
                System.out.println("Pazar");
                break;
        }
    }
}*/
/**
 *Switch ile hesap makinesi
 */
/*public class Main {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.print("Birinci sayıyı giriniz: ");
        double sayi1 = scan.nextDouble();
        System.out.print("İkinci sayıyı giriniz: ");
        double sayi2 = scan.nextDouble();
        System.out.print("Yapmak istediğiniz işlemi giriniz (+, -, *, /): ");
        char islem = scan.next().charAt(0);
        switch (islem){
            case '+':
                System.out.println("Sonuç: " + (sayi1 + sayi2));
                break;
            case '-':
                System.out.println("Sonuç: " + (sayi1 - sayi2));
                break;
            case '*':
                System.out.println("Sonuç: " + (sayi1 * sayi2));
                break;
            case '/':
                if (sayi2 != 0) {
                    System.out.println("Sonuç: " + (sayi1 / sayi2));
                } else {
                    System.out.println("Hata: Bir sayı sıfıra bölünemez.");
                }
                break;
            default:
                System.out.println("Geçersiz işlem.");
        }
    }
}*/

/**
 * Döngü kullanımları(While ve Do While)
 * aşağıda sadece while kullandık do while ise üstü yap sonra koşula bak şeklidir
 */
/*public class Main {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.print("Aralık belirlemek için ilk sayıyı giriniz: ");
        int a = scan.nextInt();
        System.out.print("Aralık belirlemek için ikinci sayıyı giriniz: ");
        int b = scan.nextInt();
        while (a <= b){
            if (a == b){
                System.out.print(a);
                break;
            }
            System.out.print(a+",");
            a++;
        }

    }
}*/

/**
 * Dongü Kullaımları (For)
 * for(baslangic ; koşul ; artış/azalış)
 */
/*public class Main {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.print("Aralık belirlemek için ilk sayıyı giriniz: ");
        int a = scan.nextInt();
        System.out.print("Aralık belirlemek için ikinci sayıyı giriniz: ");
        int b = scan.nextInt();
        for(int i = a; i<=b; i++){
            if (i == b){
                System.out.print(i);
                break;
            }
            System.out.print(i+",");
        }
    }
}*/