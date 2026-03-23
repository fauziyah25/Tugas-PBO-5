import java.util.Scanner;

public class NilaiMahasiswa{
	public static void main(String[] args) {
		Scanner masukan = new Scanner(System.in);
        
        System.out.println("----INPUT DATA----");
        
        System.out.print("NPM : ");
        String npm = masukan.nextLine();
        
        System.out.print("Nama Mahasiswa : ");
        String nama = masukan.nextLine();
        
        System.out.print("Nilai Kehadiran : ");
        Double kehadiran = masukan.nextDouble();
        
        System.out.print("Nilai Tugas : ");
        Double tugas = masukan.nextDouble();
        
        System.out.print("Nilai UTS : ");
        Double uts = masukan.nextDouble();
        
        System.out.print("Nilai UAS : ");
        Double uas = masukan.nextDouble();
        
        Double Rata2;
        
        Rata2 =(0.1*kehadiran)+(0.2*tugas)+(0.3*uts)+(0.4*uas);
        
        //Untuk Grade
        char grade;
        if (Rata2 >=76){
            grade = 'A';
        }else if (Rata2 >=66){
            grade = 'B';
        }else if(Rata2 >=56){
            grade = 'C';
        }else if (Rata2 >=46){
            grade = 'D';
        }else{
            grade = 'E';
        }
        
        //Untuk Keterangan
        String keterangan;
        if(grade == 'A'){
            keterangan = "ISTIMEWA";
        }else if(grade == 'B'){
            keterangan = "BAIK";
        }else if(grade == 'C'){
            keterangan = "CUKUP";
        }else if(grade == 'D'){
            keterangan = "KURANG";
        }else{
            keterangan = "KURANG SEKALI";
        }
        
        System.out.println("\nNPM Mahasiswa   : " + npm);
        System.out.println("Nama Mahasiswa  : " + nama);
        System.out.println("Nilai Rata-rata : " + Rata2);
        System.out.println("Grade           : " + grade);
        System.out.println("Keterangan      : " + keterangan);
	}
}





