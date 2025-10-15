public class App {
    public static void main(String[] args) {
        try{
           System.out.println("Venta de entradas CineTuring");
           System.out.print("Número de entradas: ");
            int entradas = Integer.parseInt(System.console().readLine());
            
            System.out.print("Día de la semana: ");
            String diaSemana = System.console().readLine().toLowerCase();
            
            System.out.print("¿Tiene tarjeta CineTuring? (s/n): ");
            String respuestaTarjeta = System.console().readLine().toLowerCase();
            boolean TarjetaCineTuring = respuestaTarjeta.equals("s");

            double precioIndividual = 8.0;
            double precioPareja = 11.0;
            double precioMiercoles = 5.0;
            double total = 0.0;
            double descuento = 0.0;

            switch (diaSemana) {
                case "miércoles":
                    precioIndividual = precioMiercoles;
                    total = entradas * precioIndividual;
                    break;
                    
                case "jueves":
                    int parejas = entradas / 2;
                    int individuales = entradas % 2;
                    total = (parejas * precioPareja) + (individuales * precioIndividual);
                    break;

                default:
                    total = entradas * precioIndividual;
                    break;
            }

            if (TarjetaCineTuring){
                descuento = total * 0.10;
            }

            double totalFinal = total - descuento;

            System.out.println("Aqui tiene sus entradas. Gracias por su compra.");

            System.out.printf("%-25s %13d %n", "Entradas individuales: ", entradas);
            System.out.printf("%-25s %10.2f %n", "Precio por entrada individuañ: ", precioIndividual);
            System.out.printf("%-25s %16.2f %n", "Total:  ", total);
            System.out.printf("%-25s %16.2f %n", "Descuento: ", descuento);
            System.out.printf("%-25s %16.2f %n", "A pagar: ", totalFinal);

        } catch(NumberFormatException e){
            System.out.println("Mal introducido");
        } catch(Exception e){
            System.out.println("Número mal introducido");
        }
    }
}       
