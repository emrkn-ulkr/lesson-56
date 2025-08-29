import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Random rndm = new Random();
        int number = rndm.nextInt(99) + 1;
        Scanner in = new Scanner(System.in);

        int right = 0; // 5 olursa kullanıcı hakkı dolar.
        int selected;
        int[] wrong = new int[5];
        boolean isWin= false;
        boolean isWrong = false;

        System.out.println(number);
        while (right <5) {
            System.out.print("Lütfen Tahmin Ettiğiniz Sayıyı Giriniz:");
            selected = in.nextInt();
            if (selected < 1 || selected > 99) {
                System.out.println("Lütfen 1(dahil) ve 99(dahil) arasında bir sayı giriniz!");
                if(isWrong){
                    right++;
                    System.out.println("Fazla hatalı giriş yaptınız. Kalan Hakkınız:"+(5-right));

                }else{
                    isWrong = true;
                    System.out.println("Bir daha hatalı giriş yaparsanız hakkınızdan Düşecektir!");
                }
                continue;
            }
            if (selected == number) {
                isWin = true;
                System.out.println("Tebrikler Sayıyı Doğru bildiniz\n Sizin Seçiminiz:" + selected + "\n Bilgisayarın Seçimi:" + number);
                break;
            } else {

                System.out.println("Sayıyı Bilemediniz... Seçiminiz:" + selected);
                if (selected > number) {
                    System.out.println("Seçtiğiniz Sayıdan Daha Düşük Bir Sayı Deneyiniz. Seçtiğiniz Sayı:" + selected);
                } else {
                    System.out.println("Seçtiğiniz Sayıdan Daha Büyük Bir Sayı Deneyiniz. Seçtiğiniz Sayı:" + selected);
                }
                wrong[right++] = selected;
                System.out.println("Kalan Deneme Hakkınız:" + (5 - right));
                System.out.println("*****İşlem Yapma Hakkınız Tükendi*****");
            }
        }
       if(!isWin){
          System.out.println("Kaybettiniz");
          if(!isWrong){
              System.out.println("Tahminleriniz: "+ Arrays.toString(wrong));
          }

       }

    }
}