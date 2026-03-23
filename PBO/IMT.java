import java.util.Scanner;

public class IMT{
	public static void main(String[] args) {
		Scanner masukan = new Scanner(System.in);
	    
	    System.out.print("Berat Badan (kg) : ");
        Double bb = masukan.nextDouble();
        
        System.out.print("Tinggi Badan (m) : ");
        Double tb = masukan.nextDouble();
        
        Double imt;
        imt = bb/(tb*tb);
        String kriteria;
        
        if(imt <= 18.4){
            kriteria = "Berat Badan Kurang";
        }else if (imt <= 24.9){
            kriteria = "Berat Badan Ideal";
        }else if (imt <= 29.9){
            kriteria = "Berat Badan Lebih";
        }else if(imt <= 39.9){
            kriteria = "Berat Badan Gemuk";
        }else{
            kriteria = "Berat Badan Sangat Gemuk";
        }
        
        System.out.println("IMT Kamu: " + kriteria);
	}
}

