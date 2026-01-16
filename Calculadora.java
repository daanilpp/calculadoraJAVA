package TrabajoCalculadora;
import java.util.Scanner;

public class Calculadora {

	public static void main(String[] args) {
		
		Scanner tec = new Scanner(System.in);
		String operacion;
		
		do {
			System.out.println(">>"); //Esperando entrada de datos
			operacion = tec.nextLine();
			
			if (!operacion.equalsIgnoreCase("salir")) {
				
				try {
					double resultado = operar(limpiarEspacios(operacion));
					
					if (resultado%1 == 0) {
						System.out.println((int)(resultado));
					} else {
						System.out.println(resultado);
					}
					
				} catch(Exception e) {
					System.out.println("Operación no valida.");
				}
				
			}
		} while (!operacion.equalsIgnoreCase("salir"));
		
		tec.close();
		
	}
	
	public static double operar(String formulaLimpia) {
		
		String op = "";
		int ind = 0;
		
		for (int i = 1;i < formulaLimpia.length()-1;i++) {
			
			char actual = formulaLimpia.charAt(i);
			char anterior = formulaLimpia.charAt(i-1);
			String caracter = formulaLimpia.substring(i,i+1);
			
			if (actual == '*' || actual == '/' || actual == '^' || actual == '%') {
				op = caracter;
				ind = i;
				break;
			} else if ((actual == '+' || actual == '-') && anterior != '(') {
				op = caracter;
				ind = i;
				break;
			}
		}
		
		Double a = Double.parseDouble(limpiarParentesis(formulaLimpia.substring(0,ind)));
		Double b = Double.parseDouble(limpiarParentesis(formulaLimpia.substring(ind+1)));
		Double resultado = 0.0;
		
		switch (op) {
			case "*":
				resultado = a*b;
				break;
			
			case "/":
				resultado = a/b;
				break;
			
			case "+":
				resultado = a+b;
				break;
		
			case "-":
				resultado = a-b;
				break;
			
			case "^":
				resultado = Math.pow(a,b);
				break;
				
			case "%":
				resultado = a%b;
				break;
		}
		
		return resultado;
		
	}
	
	public static String limpiarEspacios(String formula) {
		
		return formula.replace(" ", "");
		
	}
	
	public static String limpiarParentesis(String formula) {
		String formulaLimpia = formula.replace("(", "").replace(")","");
		return formulaLimpia.replace("--","").replace("+-","-").replace("-+", "-");
	}

}
