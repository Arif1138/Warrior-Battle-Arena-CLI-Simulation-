package myjavaproject;

import java.util.Scanner;

class Savasci1{
	String isim;
	int can;
	int maxCan=100;
	
	
	Savasci1(String girilenİsim){
		this.isim=girilenİsim;
		this.can=100;
	}
	void hasarAl(int hasarMiktarı) {
		this.can -= hasarMiktarı;
		if(this.can <0) {
			this.can=0;
		}
		System.out.println(this.isim+" "+hasarMiktarı+" hasar aldı ");
	}
	
	void canYenileme(int iyileşmeMiktarı) {
		if(this.can+iyileşmeMiktarı>maxCan) {
			this.can=maxCan;
			System.out.println(this.isim+" tam sağlığına ulaştı");
		}else {
			this.can += iyileşmeMiktarı;
			System.out.println(this.isim+" "+iyileşmeMiktarı+" can iyileşti");
		}
		
		}
	void durumGöster() {
		System.out.println(this.isim+" | Can: %"+this.can);
	}
}

public class GelismisArena {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Arenaya kaç savaşçı katılacak");
		int savasciSayisi = input.nextInt();
		input.nextLine();
		
		Savasci1[] savasciListesi = new Savasci1[savasciSayisi];
		
		for(int i=0;i<savasciSayisi;i++) {
			System.out.println((i+1)+". Savaşçının ismini giriniz");
			String isim = input.nextLine();
			savasciListesi[i] = new Savasci1(isim);
		}
		System.out.println("\n----Mücadele başlıyor!----");
		
		while(true) {
			System.out.println("\nGüncel durum");
			for(int i=0;i<savasciListesi.length;i++) {
				System.out.println((i+1)+" - "+savasciListesi[i].isim+"("+savasciListesi[i].can+"Can)  ");
				}
			System.out.println();
			
			System.out.println("\nNe yapmak istersiniz");
			System.out.println("1 - Saldırı yap");
			System.out.println("2 - iyileştir");
			System.out.println("0 - çıkış");
			System.out.println("Seçiminiz: ");
			int secim = input.nextInt();
			
			if(secim == 0) {
				System.out.println("oyun bitti");
				break;
			}
			System.out.println("Hangi savaşçıya işlem yapılacak");
			int savasciNo=input.nextInt()-1;
			
			if(savasciNo<0 || savasciNo>=savasciSayisi) {
				System.out.println("Hata: geçersiz savaşçı numarası!");
				continue;
			}
			Savasci1 secilenSavasci = savasciListesi[savasciNo];
			
			if(secim ==1) {
				System.out.println("Ne kadar hasar verilsin");
				int hasar = input.nextInt();
				secilenSavasci.hasarAl(hasar);
			}else if(secim==2) {
				System.out.println("Ne kadar iyilrştirilsin");
				int sifa = input.nextInt();
				secilenSavasci.canYenileme(sifa);
			}
			
		}

	}

}
