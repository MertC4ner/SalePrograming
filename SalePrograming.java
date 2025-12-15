
package com.mycompany.saleprograming;

import java.util.Scanner;

public class SalePrograming {

    public static void main(String[] args) {

        int n,m,k,a,s;
        double depoMazot = 1000, depoBenzin = 1000, depoLPG = 1000, kasa = 10000, depoKapasite = 5000;
        double mazot = 50;
        double benzin = 40;
        double lpg = 30;
        
        Scanner abc = new Scanner(System.in);
        
        do{

            System.out.println("====== MENU ======");
            System.out.println("1- YAKIT AL\n2- YAKIT SAT\n3- DEPO DURUM\n4- KASA DURUM\n5- CIKIS\n");
            System.out.print("Bir Secim Yapiniz:");
            n = abc.nextInt();
            System.out.println("\n\n");
            switch(n){
                case 1:
                    System.out.println("--- YAKIT AL ---");
                    System.out.println("1- Benzin Fiyati: " + benzin + "\n2- Mazot Fiyati: " + mazot + "\n3- LPG Fiyati: " + lpg);
                    System.out.print("\nHangi Yakit Alinacak? (1-2-3)\n\nMenu'den Deger Giriniz: ");
                    m = abc.nextInt();
                    System.out.println("\n\n");
                    switch(m){

                        case 1:
                            System.out.println("-- Benzin Alma --");
                            System.out.print("Alinacak Yakit Litresini Girin:");
                            a = abc.nextInt();
                            double tutarb = a * benzin;
                                if(a + depoBenzin < depoKapasite){
                                    if(tutarb > kasa){
                                    System.out.println("\nKasada Yeterli Nakit Yok !!!");
                                    System.out.println("Kasada Bulunan Nakit: " + kasa);
                                    System.out.println("Odenmesi Gereken Tutar: " + tutarb);
                                    }else{
                                    System.out.println("Odenecek Tutar: " + tutarb);
                                    kasa -= tutarb;
                                    System.out.println("Kasadaki Guncel Nakit: " + kasa);
                                    }
                                }else{
                                    System.out.println("DEPO KAPASITESINI ASIYOR !!!");
                                    System.out.println("Depodaki Benzin: " + depoBenzin);
                                    System.out.println("Almak Istenen Benzin: " + a);
                                }
                                
                            
                                break;
                            
                        case 2:
                            System.out.println("-- Mazot Alma --");
                            System.out.print("Alinacak Yakit Litresini Girin:");
                            a = abc.nextInt();
                            double tutarm = a * mazot;
                                if(a + depoMazot < depoKapasite){
                                    if(tutarm > kasa){
                                    System.out.println("\nKasada Yeterli Nakit Yok !!!");
                                    System.out.println("Kasada Bulunan Nakit: " + kasa);
                                    System.out.println("Odenmesi Gereken Tutar: " + tutarm);
                                    }else{
                                    System.out.println("Odenecek Tutar: " + tutarm);
                                    kasa -= tutarm;
                                    System.out.println("Kasadaki Guncel Nakit: " + kasa);
                                    }
                                }else{
                                    System.out.println("DEPO KAPASITESINI ASIYOR !!!");
                                    System.out.println("Depodaki Mazot: " + depoMazot);
                                    System.out.println("Almak Istenen Mazot: " + a);
                                }
                                
                                break;
                            
                        case 3:
                            System.out.println("-- LPG Alma --");
                            System.out.print("Alinacak Yakit Litresini Girin:");
                            a = abc.nextInt();
                            double tutarl = a * lpg;
                                if(a + depoBenzin < depoKapasite){
                                    if(tutarl > kasa){
                                    System.out.println("\nKasada Yeterli Nakit Yok !!!");
                                    System.out.println("Kasada Bulunan Nakit: " + kasa);
                                    System.out.println("Odenmesi Gereken Tutar: " + tutarl);
                                    }else{
                                    System.out.println("Odenecek Tutar: " + tutarl);
                                    kasa -= tutarl;
                                    System.out.println("Kasadaki Guncel Nakit: " + kasa);
                                    }
                                }else{
                                    System.out.println("DEPO KAPASITESINI ASIYOR !!!");
                                    System.out.println("Depodaki LPG: " + depoLPG);
                                    System.out.println("Almak Istenen LPG: " + a);
                                }
                                
                                break;
                                
                        default:
                            System.out.println("Menu'den Bir Deger Girmelisiniz");
                            break;
                    }
                    break;
                    
                case 2:
                    System.out.println("--- YAKIT SAT ---");
                    System.out.println("1- Benzin Fiyati: " + benzin + "\n2- Mazot Fiyati: " + mazot + "\n3- LPG Fiyati: " + lpg);
                    System.out.println("\nHangi Yakit Satilacak? (1-2-3)\n");
                    k = abc.nextInt();
                    
                    switch(k){
                        case 1:
                            System.out.println("-- Benzin Satma --");
                            System.out.print("Satilacak Yakit Litresini Girin:");
                            a = abc.nextInt();
                            double tutarb = a * benzin;
                            
                                if(depoBenzin < a){
                                    System.out.println("Depoda Yeterli Yakit Yok !!!");
                                    System.out.println("Depodaki Mevcut Benzin: " + depoBenzin);
                                    System.out.println("Satilmak Istenen Benzin: " + a);
                                }else{
                                    depoBenzin += a;
                                    System.out.println("Alinacak Tutar: " + tutarb);
                                }
                            
                                break;
                            
                        case 2:
                            System.out.println("-- Mazot Satma --");
                            System.out.print("Satilacak Yakit Litresini Girin:");
                            a = abc.nextInt();
                            double tutarm = a * mazot;
                            
                                if(depoMazot < a){
                                    System.out.println("Depoda Yeterli Yakit Yok !!!");
                                    System.out.println("Depodaki Mevcut Benzin: " + depoMazot);
                                    System.out.println("Satilmak Istenen Benzin: " + a);
                                }else{
                                    depoMazot += a;
                                    System.out.println("Alinacak Tutar: " + tutarm);
                                }

                                break;
                            
                        case 3:
                            System.out.println("-- LPG Satma --");
                            System.out.print("Satilacak Yakit Litresini Girin:");
                            a = abc.nextInt();
                            double tutarl = a * lpg;
                            if(depoLPG < a){
                                    System.out.println("Depoda Yeterli Yakit Yok !!!");
                                    System.out.println("Depodaki Mevcut Benzin: " + depoLPG);
                                    System.out.println("Satilmak Istenen Benzin: " + a);
                                }else{
                                    depoLPG += a;
                                    System.out.println("Alinacak Tutar: " + tutarl);
                                }

                                break;
                                
                        default:
                            System.out.println("Menu'den Bir Deger Girmelisiniz");
                            break;        
                    }
                    break;
                case 3:
                    System.out.println("--- DEPO DURUM ---\n");
                    System.out.println("Depodaki Mazot Miktari: " + depoMazot + " Litre");
                    System.out.println("Depodaki Benzin Miktari: " + depoBenzin + " Litre");
                    System.out.println("Depodaki LPG Miktari: " + depoLPG + " Litre");
                    break;

                case 4:
                        System.out.println("Kasadaki Guncel Nakit: " + kasa);
                        break;
                
                case 5:
                    System.out.println("CIKIS YAPILDI");
                    break;
                    
                default:
                    System.out.println("MENU'den Bir Deger Secin");
            }
            
            System.out.println("\n-------------------\n");
        }while(n != 5);
    }
}
