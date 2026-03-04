import java.util.Scanner;

public class atm {
    public static void main(String[] args){
        int secim = 0;
        double toplambakiye = 100000000 ;
        double cekilecektutar = 0;
        double yatirilicak_tutar = 0;
        System.out.println("hangi islemi yapicaksiniz: ");
        Scanner klavye = new Scanner(System.in);
        System.out.println("1 = Para Cek");
        System.out.println("2 = Para Yatir");
        System.out.println("3 = Bakiye Goruntule");
        secim = klavye.nextInt();
        switch (secim){
            case 1:
                System.out.println("cekilecek tutar: ");
                System.out.println("seciminiz: "+ secim);
                cekilecektutar = klavye.nextDouble();
                if (toplambakiye>=cekilecektutar && cekilecektutar>=0){
                    toplambakiye = toplambakiye - cekilecektutar;
                } else if (cekilecektutar<=0) {
                    System.out.println("negatif tutar cekilmez");
                } else{
                    System.out.println("yetersiz bakiye");
                }
                System.out.println("son bakiyeniz: "+ toplambakiye);
                break;
            case 2:
                System.out.println("toplam bakiyeniz: "+ " "+ toplambakiye);
                System.out.println("seciminiz: "+ secim);
                System.out.println("yatirilicak tutar: ");
                yatirilicak_tutar = klavye.nextDouble();
                if (yatirilicak_tutar>=0){
                    toplambakiye = toplambakiye +yatirilicak_tutar;
                    System.out.println("son bakiyeniz :"+ " " + toplambakiye);
                }else{
                    System.out.println("negatif para yatirilamaz");
                }
                break;
            case 3:
                System.out.println("toplam bakiyeniz: "+ " "+toplambakiye);
                break;
            default:
                System.out.println("seciminiz: "+ secim);
                System.out.println("geçersiz secim");
                break;



        }


    }
}