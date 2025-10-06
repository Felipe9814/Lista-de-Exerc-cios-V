import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
	    Scanner ler = new Scanner(System.in);
	    String [] hora = {"00:00" , "02:00" , "04:00" , "06:00" , "08:00" , "10:00" , "12:00" , "14:00" , "16:00" , "18:00" , "20:00" , "22:00" };
	    
	    double[] temp = new double[12] ;
	    double temp_1 = 0;
	    String hora_1 = "22:00";
	    double soma = 0 ;
	    
	    for (int i = 0 ; i < hora.length;){
		System.out.println("Aponte a temperatura atual:" + hora[i]);
		temp[i] = ler.nextDouble();
		
		if (temp[i] >= 4 && temp[i] <= 10 ) {
		    System.out.println("A temperatura atual valida é : "+ temp[i] + "c° no horario; " + hora[i]);
		         temp_1 = temp[i];
		         hora_1 = hora[i];
		         soma += temp[i];
		         i++;
		    
		}else{
		    System.out.println("Valor diferente do aceito entre 4c° e 10 c° !");
		    System.out.println ("ultima temperatura valida " + temp_1 + "c° no horario: " + hora_1 + "hr");
		}
		}
		double media = soma/12;
		System.out.printf("A media da temperatura esta em: %.2f c° \n " , media);
		ler.close();
		
	
}
}