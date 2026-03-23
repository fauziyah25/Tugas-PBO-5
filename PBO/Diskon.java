import java.util.Scanner;

public class Diskon{
	public static void main(String[] args) {
		Scanner masukan = new Scanner(System.in);
		
		System.out.print("Total Pembelian : Rp. ");
        Double total = masukan.nextDouble();
        
        Double potongan, jumlahBayar;
        if (total < 50000){
            potongan = 0.05*total;
        }else{
            potongan = 0.20*total;
        }
        System.out.println("Besarnya Potongan = Rp." + potongan);
        
        jumlahBayar = total - potongan;
        System.out.println("Jumlah yang harus dibayarkan = Rp." + jumlahBayar);
	}
}
